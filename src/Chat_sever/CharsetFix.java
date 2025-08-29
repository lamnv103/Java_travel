package Chat_sever;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class CharsetFix {

    // Class for UTF-8 DataInputStream
    public static class UTF8DataInputStream extends FilterInputStream {
        public UTF8DataInputStream(InputStream in) {
            super(in);
        }

        public String readUTF() throws IOException {
            int length = ((in.read() & 0xFF) << 8) | (in.read() & 0xFF);
            if (length < 0) {
                throw new EOFException("End of stream reached");
            }
            byte[] bytes = new byte[length];
            int bytesRead = readFully(bytes, 0, length);
            if (bytesRead < length) {
                throw new EOFException("Unexpected end of stream");
            }
            return new String(bytes, StandardCharsets.UTF_8);
        }
        
        // Read fully implementation
        private int readFully(byte[] b, int off, int len) throws IOException {
            int totalRead = 0;
            while (totalRead < len) {
                int bytesRead = in.read(b, off + totalRead, len - totalRead);
                if (bytesRead < 0) {
                    break; // End of stream
                }
                totalRead += bytesRead;
            }
            return totalRead;
        }

        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            return in.read(b, off, len);
        }

        @Override
        public void close() throws IOException {
            in.close();
        }

        // Class for UTF-8 DataOutputStream
        public static class UTF8DataOutputStream extends FilterOutputStream {
            public UTF8DataOutputStream(OutputStream out) {
                super(out);
            }

            public void writeUTF(String str) throws IOException {
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                int len = bytes.length;
                if (len > 65535) {
                    throw new UTFDataFormatException("Encoded string too long: " + len + " bytes");
                }

                // Write length
                out.write((len >>> 8) & 0xFF);
                out.write((len) & 0xFF);

                // Write UTF-8 bytes
                out.write(bytes);
                out.flush();
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                out.write(b, off, len);
            }

            @Override
            public void flush() throws IOException {
                out.flush();
            }

            @Override
            public void close() throws IOException {
                out.close();
            }
        }

        // Print charset information
        public static void printCharsetInfo() {
            System.out.println("Default Charset: " + Charset.defaultCharset());
            System.out.println("File Encoding: " + System.getProperty("file.encoding"));
            System.out.println("Available Charsets:");
            for (String charsetName : Charset.availableCharsets().keySet()) {
                System.out.println("  " + charsetName);
            }
        }
    }

    // Check if UTF-8 is supported
    public static boolean isUTF8Supported() {
        return Charset.defaultCharset().equals(StandardCharsets.UTF_8);
    }


}