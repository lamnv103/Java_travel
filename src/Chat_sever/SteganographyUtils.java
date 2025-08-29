package Chat_sever;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public class SteganographyUtils {
    
    // Constants
    private static final String PASSWORD_HASH_ALGORITHM = "SHA-256";
    private static final int HEADER_LENGTH = 32; // 32 bits for message length
    
    /**
     * Hide a message in an image
     * @param sourceImageFile The source image file
     * @param message The message to hide
     * @param password Optional password to encrypt the message (can be null)
     * @param outputImageFile The output image file
     * @throws IOException If an I/O error occurs
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    public static void hideMessage(File sourceImageFile, String message, String password, File outputImageFile) 
            throws IOException, NoSuchAlgorithmException {
        
        // Load the source image
        BufferedImage sourceImage = ImageIO.read(sourceImageFile);
        if (sourceImage == null) {
            throw new IOException("Could not read source image");
        }
        
        // Create a copy of the image to hide data in
        BufferedImage stegoImage = new BufferedImage(
            sourceImage.getWidth(), 
            sourceImage.getHeight(), 
            BufferedImage.TYPE_INT_ARGB
        );
        
        // Copy the source image
        Graphics2D g = stegoImage.createGraphics();
        g.drawImage(sourceImage, 0, 0, null);
        g.dispose();
        
        // Encrypt the message if a password is provided
        String dataToHide = message;
        if (password != null && !password.isEmpty()) {
            try {
                // Use a simple XOR encryption with the password hash
                dataToHide = xorEncrypt(message, hashPassword(password));
            } catch (Exception e) {
                throw new IOException("Error encrypting message: " + e.getMessage());
            }
        }
        
        // Convert message to binary
        String binaryMessage = stringToBinary(dataToHide);
        
        // Check if message can fit in the image
        int maxBits = sourceImage.getWidth() * sourceImage.getHeight() * 3; // 3 color channels
        if (binaryMessage.length() + HEADER_LENGTH > maxBits) {
            throw new IOException("Message is too large for this image");
        }
        
        // Add message length at the beginning (32 bits for length)
        String binaryLength = Integer.toBinaryString(binaryMessage.length());
        while (binaryLength.length() < HEADER_LENGTH) {
            binaryLength = "0" + binaryLength;
        }
        
        String binaryData = binaryLength + binaryMessage;
        
        // Generate a pseudo-random sequence for bit distribution
        Random random = new Random();
        if (password != null && !password.isEmpty()) {
            // Use password as seed for deterministic randomness
            random.setSeed(password.hashCode());
        }
        
        // Create a list of all pixel positions
        int totalPixels = stegoImage.getWidth() * stegoImage.getHeight();
        int[] pixelIndices = new int[totalPixels];
        for (int i = 0; i < totalPixels; i++) {
            pixelIndices[i] = i;
        }
        
        // Shuffle the pixel indices
        for (int i = totalPixels - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = pixelIndices[i];
            pixelIndices[i] = pixelIndices[j];
            pixelIndices[j] = temp;
        }
        
        // Hide the binary data in the image
        int bitIndex = 0;
        
        while (bitIndex < binaryData.length()) {
            // Get the next pixel position
            int pixelIndex = pixelIndices[bitIndex % totalPixels];
            int x = pixelIndex % stegoImage.getWidth();
            int y = pixelIndex / stegoImage.getWidth();
            
            // Get the pixel
            int pixel = stegoImage.getRGB(x, y);
            
            // Determine which color channel to modify
            int channelIndex = bitIndex % 3;
            
            // Extract color components
            int alpha = (pixel >> 24) & 0xFF;
            int red = (pixel >> 16) & 0xFF;
            int green = (pixel >> 8) & 0xFF;
            int blue = pixel & 0xFF;
            
            // Modify the least significant bit of the selected channel
            if (channelIndex == 0) {
                // Modify red channel
                red = (red & 0xFE) | (binaryData.charAt(bitIndex) == '1' ? 1 : 0);
            } else if (channelIndex == 1) {
                // Modify green channel
                green = (green & 0xFE) | (binaryData.charAt(bitIndex) == '1' ? 1 : 0);
            } else {
                // Modify blue channel
                blue = (blue & 0xFE) | (binaryData.charAt(bitIndex) == '1' ? 1 : 0);
            }
            
            // Update the pixel
            pixel = (alpha << 24) | (red << 16) | (green << 8) | blue;
            stegoImage.setRGB(x, y, pixel);
            
            bitIndex++;
        }
        
        // Save the steganography image
        String formatName = getImageFormat(outputImageFile);
        ImageIO.write(stegoImage, formatName, outputImageFile);
    }
    
    /**
     * Extract a hidden message from an image
     * @param stegoImageFile The steganography image file
     * @param password Optional password to decrypt the message (can be null)
     * @return The extracted message
     * @throws IOException If an I/O error occurs
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    public static String extractMessage(File stegoImageFile, String password) 
            throws IOException, NoSuchAlgorithmException {
        
        // Load the steganography image
        BufferedImage stegoImage = ImageIO.read(stegoImageFile);
        if (stegoImage == null) {
            throw new IOException("Could not read steganography image");
        }
        
        // Generate the same pseudo-random sequence for bit extraction
        Random random = new Random();
        if (password != null && !password.isEmpty()) {
            // Use password as seed for deterministic randomness
            random.setSeed(password.hashCode());
        }
        
        // Create a list of all pixel positions
        int totalPixels = stegoImage.getWidth() * stegoImage.getHeight();
        int[] pixelIndices = new int[totalPixels];
        for (int i = 0; i < totalPixels; i++) {
            pixelIndices[i] = i;
        }
        
        // Shuffle the pixel indices
        for (int i = totalPixels - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = pixelIndices[i];
            pixelIndices[i] = pixelIndices[j];
            pixelIndices[j] = temp;
        }
        
        // Extract the message length first (32 bits)
        StringBuilder binaryLengthBuilder = new StringBuilder(HEADER_LENGTH);
        
        for (int i = 0; i < HEADER_LENGTH; i++) {
            // Get the next pixel position
            int pixelIndex = pixelIndices[i % totalPixels];
            int x = pixelIndex % stegoImage.getWidth();
            int y = pixelIndex / stegoImage.getWidth();
            
            // Get the pixel
            int pixel = stegoImage.getRGB(x, y);
            
            // Determine which color channel to read
            int channelIndex = i % 3;
            
            // Extract the least significant bit from the appropriate channel
            int bit;
            if (channelIndex == 0) {
                // Read from red channel
                bit = (pixel >> 16) & 0x01;
            } else if (channelIndex == 1) {
                // Read from green channel
                bit = (pixel >> 8) & 0x01;
            } else {
                // Read from blue channel
                bit = pixel & 0x01;
            }
            
            binaryLengthBuilder.append(bit);
        }
        
        // Convert binary length to integer
        int messageLength;
        try {
            messageLength = Integer.parseInt(binaryLengthBuilder.toString(), 2);
            if (messageLength <= 0 || messageLength > totalPixels * 3 - HEADER_LENGTH) {
                throw new IOException("Invalid message length detected: " + messageLength);
            }
        } catch (NumberFormatException e) {
            throw new IOException("Error parsing message length: " + e.getMessage() + 
                                 ", binary: " + binaryLengthBuilder.toString());
        }
        
        // Now extract the actual message
        StringBuilder binaryMessageBuilder = new StringBuilder(messageLength);
        
        for (int i = 0; i < messageLength; i++) {
            // Get the next pixel position
            int pixelIndex = pixelIndices[(i + HEADER_LENGTH) % totalPixels];
            int x = pixelIndex % stegoImage.getWidth();
            int y = pixelIndex / stegoImage.getWidth();
            
            // Get the pixel
            int pixel = stegoImage.getRGB(x, y);
            
            // Determine which color channel to read
            int channelIndex = (i + HEADER_LENGTH) % 3;
            
            // Extract the least significant bit from the appropriate channel
            int bit;
            if (channelIndex == 0) {
                // Read from red channel
                bit = (pixel >> 16) & 0x01;
            } else if (channelIndex == 1) {
                // Read from green channel
                bit = (pixel >> 8) & 0x01;
            } else {
                // Read from blue channel
                bit = pixel & 0x01;
            }
            
            binaryMessageBuilder.append(bit);
        }
        
        // Convert binary message to string
        String extractedMessage = binaryToString(binaryMessageBuilder.toString());
        
        // Decrypt the message if a password is provided
        if (password != null && !password.isEmpty()) {
            try {
                // Use the same XOR encryption with the password hash
                extractedMessage = xorEncrypt(extractedMessage, hashPassword(password));
            } catch (Exception e) {
                throw new IOException("Error decrypting message: " + e.getMessage());
            }
        }
        
        return extractedMessage;
    }
    
    /**
     * Convert a string to its binary representation
     * @param message The string to convert
     * @return Binary representation of the string
     */
    private static String stringToBinary(String message) {
        StringBuilder binary = new StringBuilder();
        
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        for (byte b : bytes) {
            int val = b & 0xFF; // Ensure we treat byte as unsigned
            for (int i = 7; i >= 0; i--) { // Process bits from MSB to LSB
                binary.append((val & (1 << i)) != 0 ? '1' : '0');
            }
        }
        return binary.toString();
    }
    
    /**
     * Convert a binary string to a regular string
     * @param binary The binary string to convert
     * @return The converted string
     */
    private static String binaryToString(String binary) {
        StringBuilder message = new StringBuilder();
        
        // Ensure binary length is a multiple of 8
        int remainder = binary.length() % 8;
        if (remainder != 0) {
            // Pad with zeros if necessary
            StringBuilder paddedBinary = new StringBuilder(binary);
            for (int i = 0; i < (8 - remainder); i++) {
                paddedBinary.append('0');
            }
            binary = paddedBinary.toString();
        }
        
        // Convert each 8 bits to a character
        for (int i = 0; i < binary.length(); i += 8) {
            String byteStr = binary.substring(i, i + 8);
            int byteVal = Integer.parseInt(byteStr, 2);
            message.append((char) byteVal);
        }
        
        return message.toString();
    }
    
    /**
     * Hash a password using SHA-256
     * @param password The password to hash
     * @return The hashed password
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    private static String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(PASSWORD_HASH_ALGORITHM);
        byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
        
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        
        return hexString.toString();
    }
    
    /**
     * Simple XOR encryption/decryption
     * @param message The message to encrypt/decrypt
     * @param key The encryption key
     * @return The encrypted/decrypted message
     */
    private static String xorEncrypt(String message, String key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            char k = key.charAt(i % key.length());
            result.append((char) (c ^ k));
        }
        return result.toString();
    }
    
    /**
     * Get the image format from a file
     * @param file The image file
     * @return The image format (e.g., "png", "jpg")
     */
    private static String getImageFormat(File file) {
        String name = file.getName();
        int lastDotIndex = name.lastIndexOf('.');
        if (lastDotIndex > 0) {
            String extension = name.substring(lastDotIndex + 1).toLowerCase();
            if (extension.equals("jpg")) {
                return "jpeg";
            }
            return extension;
        }
        return "png"; // Default format
    }
    
    /**
     * Check if an image contains a hidden message
     * @param imageFile The image file to check
     * @return true if the image likely contains a hidden message, false otherwise
     */
    public static boolean containsHiddenMessage(File imageFile) {
        try {
            BufferedImage image = ImageIO.read(imageFile);
            if (image == null) {
                return false;
            }
            
            // Try to extract the message length
            StringBuilder binaryLengthBuilder = new StringBuilder();
            
            // Read the first 32 bits to get the message length
            for (int y = 0; y < image.getHeight() && binaryLengthBuilder.length() < 32; y++) {
                for (int x = 0; x < image.getWidth() && binaryLengthBuilder.length() < 32; x++) {
                    int pixel = image.getRGB(x, y);
                    int channelIndex = binaryLengthBuilder.length() % 3;
                    
                    int bit;
                    if (channelIndex == 0) {
                        bit = (pixel >> 16) & 0x01;
                    } else if (channelIndex == 1) {
                        bit = (pixel >> 8) & 0x01;
                    } else {
                        bit = pixel & 0x01;
                    }
                    
                    binaryLengthBuilder.append(bit);
                }
            }
            
            // Try to parse the message length
            try {
                int messageLength = Integer.parseInt(binaryLengthBuilder.toString(), 2);
                // Check if the message length is reasonable
                return messageLength > 0 && messageLength < image.getWidth() * image.getHeight() * 3 - 32;
            } catch (NumberFormatException e) {
                return false;
            }
            
        } catch (IOException e) {
            return false;
        }
    }
}