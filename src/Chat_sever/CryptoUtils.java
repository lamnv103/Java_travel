package Chat_sever;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class CryptoUtils {
    
    // AES constants
    private static final String AES_ALGORITHM = "AES";
    private static final String AES_TRANSFORMATION = "AES/GCM/NoPadding"; // Using GCM mode for better security
    private static final int AES_KEY_SIZE = 256; // 256-bit AES key
    private static final int GCM_TAG_LENGTH = 128; // GCM authentication tag length
    private static final int GCM_IV_LENGTH = 12; // GCM IV length in bytes
    
    // RSA constants
    private static final String RSA_ALGORITHM = "RSA";
    private static final String RSA_TRANSFORMATION = "RSA/ECB/PKCS1Padding";
    private static final int RSA_KEY_SIZE = 2048; // 2048-bit RSA key
    
    /**
     * Generate a random AES key
     * @return Base64 encoded AES key
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    public static String generateAESKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(AES_ALGORITHM);
        keyGen.init(AES_KEY_SIZE);
        SecretKey key = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }
    
    /**
     * Generate an AES key from a password
     * @param password The password to derive the key from
     * @return Base64 encoded AES key
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    public static String generateAESKeyFromPassword(String password) throws NoSuchAlgorithmException {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(keyBytes);
    }
    
    /**
     * Encrypt a message using AES-GCM
     * @param message The message to encrypt
     * @param keyBase64 Base64 encoded AES key
     * @return Base64 encoded encrypted message with IV prepended
     * @throws Exception If encryption fails
     */
    public static String encryptAES(String message, String keyBase64) throws Exception {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be null or empty");
        }
        if (keyBase64 == null || keyBase64.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be null or empty");
        }
        
        byte[] keyBytes = Base64.getDecoder().decode(keyBase64);
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, AES_ALGORITHM);
        
        // Generate a random IV
        SecureRandom random = new SecureRandom();
        byte[] iv = new byte[GCM_IV_LENGTH];
        random.nextBytes(iv);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        
        Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);
        
        byte[] encryptedBytes = cipher.doFinal(message.getBytes());
        
        // Combine IV and encrypted data
        byte[] combined = new byte[iv.length + encryptedBytes.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);
        
        return Base64.getEncoder().encodeToString(combined);
    }
    
    /**
     * Decrypt a message using AES-GCM
     * @param encryptedBase64 Base64 encoded encrypted message with IV prepended
     * @param keyBase64 Base64 encoded AES key
     * @return Decrypted message
     * @throws Exception If decryption fails
     */
    public static String decryptAES(String encryptedBase64, String keyBase64) throws Exception {
        if (encryptedBase64 == null || encryptedBase64.isEmpty()) {
            throw new IllegalArgumentException("Encrypted message cannot be null or empty");
        }
        if (keyBase64 == null || keyBase64.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be null or empty");
        }
        
        byte[] keyBytes = Base64.getDecoder().decode(keyBase64);
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, AES_ALGORITHM);
        
        byte[] combined = Base64.getDecoder().decode(encryptedBase64);
        if (combined.length < GCM_IV_LENGTH) {
            throw new IllegalArgumentException("Invalid encrypted message format");
        }
        
        // Extract IV and encrypted data
        byte[] iv = new byte[GCM_IV_LENGTH];
        byte[] encryptedBytes = new byte[combined.length - GCM_IV_LENGTH];
        System.arraycopy(combined, 0, iv, 0, GCM_IV_LENGTH);
        System.arraycopy(combined, GCM_IV_LENGTH, encryptedBytes, 0, encryptedBytes.length);
        
        GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        
        Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);
        
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes);
    }
    
    /**
     * Generate an RSA key pair
     * @return KeyPair object containing public and private keys
     * @throws NoSuchAlgorithmException If the algorithm is not available
     */
    public static KeyPair generateRSAKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance(RSA_ALGORITHM);
        keyGen.initialize(RSA_KEY_SIZE, new SecureRandom());
        return keyGen.generateKeyPair();
    }
    
    /**
     * Get Base64 encoded public key from a KeyPair
     * @param keyPair The KeyPair object
     * @return Base64 encoded public key
     */
    public static String getPublicKeyBase64(KeyPair keyPair) {
        if (keyPair == null) {
            throw new IllegalArgumentException("KeyPair cannot be null");
        }
        return Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
    }
    
    /**
     * Get Base64 encoded private key from a KeyPair
     * @param keyPair The KeyPair object
     * @return Base64 encoded private key
     */
    public static String getPrivateKeyBase64(KeyPair keyPair) {
        if (keyPair == null) {
            throw new IllegalArgumentException("KeyPair cannot be null");
        }
        return Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded());
    }
    
    /**
     * Encrypt a message using RSA public key
     * @param message The message to encrypt
     * @param publicKeyBase64 Base64 encoded public key
     * @return Base64 encoded encrypted message
     * @throws Exception If encryption fails
     */
    public static String encryptRSA(String message, String publicKeyBase64) throws Exception {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be null or empty");
        }
        if (publicKeyBase64 == null || publicKeyBase64.isEmpty()) {
            throw new IllegalArgumentException("Public key cannot be null or empty");
        }
        
        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyBase64);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
        PublicKey publicKey = keyFactory.generatePublic(keySpec);
        
        Cipher cipher = Cipher.getInstance(RSA_TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        
        // RSA has a size limitation, so we need to encrypt in chunks
        // For RSA-2048, the maximum size is around 245 bytes
        byte[] messageBytes = message.getBytes();
        int maxBlockSize = 245;
        int messageLength = messageBytes.length;
        int blockCount = (messageLength + maxBlockSize - 1) / maxBlockSize;
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        // Write the number of blocks
        outputStream.write(blockCount);
        
        for (int i = 0; i < blockCount; i++) {
            int offset = i * maxBlockSize;
            int blockSize = Math.min(maxBlockSize, messageLength - offset);
            byte[] block = new byte[blockSize];
            System.arraycopy(messageBytes, offset, block, 0, blockSize);
            
            byte[] encryptedBlock = cipher.doFinal(block);
            
            // Write the size of the encrypted block
            outputStream.write(encryptedBlock.length >> 8);
            outputStream.write(encryptedBlock.length);
            
            // Write the encrypted block
            outputStream.write(encryptedBlock);
        }
        
        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }
    
    /**
     * Decrypt a message using RSA private key
     * @param encryptedBase64 Base64 encoded encrypted message
     * @param privateKeyBase64 Base64 encoded private key
     * @return Decrypted message
     * @throws Exception If decryption fails
     */
    public static String decryptRSA(String encryptedBase64, String privateKeyBase64) throws Exception {
        if (encryptedBase64 == null || encryptedBase64.isEmpty()) {
            throw new IllegalArgumentException("Encrypted message cannot be null or empty");
        }
        if (privateKeyBase64 == null || privateKeyBase64.isEmpty()) {
            throw new IllegalArgumentException("Private key cannot be null or empty");
        }
        
        byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyBase64);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
        
        Cipher cipher = Cipher.getInstance(RSA_TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedBase64);
        ByteArrayInputStream inputStream = new ByteArrayInputStream(encryptedBytes);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        // Read the number of blocks
        int blockCount = inputStream.read();
        
        for (int i = 0; i < blockCount; i++) {
            // Read the size of the encrypted block
            int blockSize = (inputStream.read() << 8) | inputStream.read();
            
            // Read the encrypted block
            byte[] encryptedBlock = new byte[blockSize];
            inputStream.read(encryptedBlock);
            
            // Decrypt the block
            byte[] decryptedBlock = cipher.doFinal(encryptedBlock);
            
            // Write the decrypted block
            outputStream.write(decryptedBlock);
        }
        
        return new String(outputStream.toByteArray());
    }
    
    /**
     * Hybrid encryption: Encrypt a message with AES, then encrypt the AES key with RSA
     * This allows for secure transmission of messages of any size
     * @param message The message to encrypt
     * @param publicKeyBase64 Base64 encoded RSA public key
     * @return Object containing the encrypted message and encrypted AES key
     * @throws Exception If encryption fails
     */
    public static HybridEncryptedData hybridEncrypt(String message, String publicKeyBase64) throws Exception {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be null or empty");
        }
        if (publicKeyBase64 == null || publicKeyBase64.isEmpty()) {
            throw new IllegalArgumentException("Public key cannot be null or empty");
        }
        
        // Generate a random AES key
        String aesKey = generateAESKey();
        
        // Encrypt the message with AES
        String encryptedMessage = encryptAES(message, aesKey);
        
        // Encrypt the AES key with RSA
        String encryptedKey = encryptRSA(aesKey, publicKeyBase64);
        
        return new HybridEncryptedData(encryptedMessage, encryptedKey);
    }
    
    /**
     * Hybrid decryption: Decrypt the AES key with RSA, then decrypt the message with AES
     * @param encryptedData Object containing the encrypted message and encrypted AES key
     * @param privateKeyBase64 Base64 encoded RSA private key
     * @return Decrypted message
     * @throws Exception If decryption fails
     */
    public static String hybridDecrypt(HybridEncryptedData encryptedData, String privateKeyBase64) throws Exception {
        if (encryptedData == null) {
            throw new IllegalArgumentException("Encrypted data cannot be null");
        }
        if (privateKeyBase64 == null || privateKeyBase64.isEmpty()) {
            throw new IllegalArgumentException("Private key cannot be null or empty");
        }
        
        // Decrypt the AES key with RSA
        String aesKey = decryptRSA(encryptedData.getEncryptedKey(), privateKeyBase64);
        
        // Decrypt the message with AES
        return decryptAES(encryptedData.getEncryptedMessage(), aesKey);
    }
    
    /**
     * Class to hold hybrid encrypted data
     */
    public static class HybridEncryptedData {
        private final String encryptedMessage;
        private final String encryptedKey;
        
        public HybridEncryptedData(String encryptedMessage, String encryptedKey) {
            this.encryptedMessage = encryptedMessage;
            this.encryptedKey = encryptedKey;
        }
        
        public String getEncryptedMessage() {
            return encryptedMessage;
        }
        
        public String getEncryptedKey() {
            return encryptedKey;
        }
        
        @Override
        public String toString() {
            // Format: encryptedKey:encryptedMessage
            return encryptedKey + ":" + encryptedMessage;
        }
        
        public static HybridEncryptedData fromString(String data) {
            if (data == null || data.isEmpty()) {
                throw new IllegalArgumentException("Data cannot be null or empty");
            }
            
            String[] parts = data.split(":", 2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid hybrid encrypted data format");
            }
            return new HybridEncryptedData(parts[1], parts[0]);
        }
    }
}