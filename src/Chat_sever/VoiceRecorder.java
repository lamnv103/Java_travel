package Chat_sever;

import javax.sound.sampled.*;
import java.io.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class VoiceRecorder {
    private static final float SAMPLE_RATE = 44100;
    private static final int SAMPLE_SIZE_IN_BITS = 16;
    private static final int CHANNELS = 1;
    private static final boolean SIGNED = true;
    private static final boolean BIG_ENDIAN = false;
    
    private TargetDataLine line;
    private AudioFormat format;
    private AtomicBoolean isRecording = new AtomicBoolean(false);
    private File outputFile;
    private Thread recordingThread;
    
    public VoiceRecorder() {
        // Initialize audio format
        format = new AudioFormat(SAMPLE_RATE, SAMPLE_SIZE_IN_BITS, CHANNELS, SIGNED, BIG_ENDIAN);
    }
    
    /**
     * Start recording audio to a file
     * @param outputFile The file to save the recording to
     * @throws LineUnavailableException If the audio line is unavailable
     */
    public void startRecording(File outputFile) throws LineUnavailableException {
        // Stop any existing recording
        if (isRecording.get()) {
            stopRecording();
        }
        
        this.outputFile = outputFile;
        
        // Get and open the target data line for recording
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        if (!AudioSystem.isLineSupported(info)) {
            throw new LineUnavailableException("Line not supported");
        }
        
        // Get the line
        line = (TargetDataLine) AudioSystem.getLine(info);
        
        // Open the line
        line.open(format);
        
        // Start the line
        line.start();
        
        // Set recording flag
        isRecording.set(true);
        
        AudioFileFormat.Type fileType = AudioFileFormat.Type.WAVE;
        
        // Start recording thread
        recordingThread = new Thread(() -> {
            try (AudioInputStream ais = new AudioInputStream(line);
                 ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                
                int bufferSize = (int) format.getSampleRate() * format.getFrameSize();
                byte[] buffer = new byte[bufferSize];
                int bytesRead;
                
                // Read data from the line and write to the output stream
                while (isRecording.get() && (bytesRead = ais.read(buffer, 0, buffer.length)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
                
                // Convert to byte array
                byte[] audioData = out.toByteArray();
                
                // Write to file
                try (ByteArrayInputStream bais = new ByteArrayInputStream(audioData)) {
                    AudioInputStream audioInputStream = new AudioInputStream(
                            bais, format, audioData.length / format.getFrameSize());
                    AudioSystem.write(audioInputStream, fileType, outputFile);
                }
                
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        
        recordingThread.setDaemon(true);
        recordingThread.start();
    }
    
    /**
     * Stop the current recording
     */
    public void stopRecording() {
        isRecording.set(false);
        
        if (line != null) {
            line.stop();
            line.close();
            line = null;
        }
        
        // Wait for recording thread to finish
        if (recordingThread != null && recordingThread.isAlive()) {
            try {
                recordingThread.join(1000); // Wait up to 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    /**
     * Play an audio file
     * @param audioFile The audio file to play
     * @param onComplete Callback to run when playback completes
     * @throws UnsupportedAudioFileException If the audio file format is not supported
     * @throws IOException If an I/O error occurs
     * @throws LineUnavailableException If the audio line is unavailable
     */
    public static void playAudioFile(File audioFile, Runnable onComplete) 
            throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        
        // Get audio input stream
        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile);
        AudioFormat format = audioInputStream.getFormat();
        
        // Get data line info
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
        
        // Get line
        SourceDataLine line = (SourceDataLine) AudioSystem.getLine(info);
        
        // Open and start the line
        line.open(format);
        line.start();
        
        // Create a thread for playback
        Thread playThread = new Thread(() -> {
            try {
                // Buffer for reading data
                int bufferSize = (int) format.getSampleRate() * format.getFrameSize();
                byte[] buffer = new byte[bufferSize];
                int bytesRead;
                
                // Read and play
                while ((bytesRead = audioInputStream.read(buffer, 0, buffer.length)) != -1) {
                    line.write(buffer, 0, bytesRead);
                }
                
                // Wait for all data to be played
                line.drain();
                
                // Close resources
                line.stop();
                line.close();
                audioInputStream.close();
                
                // Run completion callback
                if (onComplete != null) {
                    onComplete.run();
                }
                
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        
        playThread.setDaemon(true);
        playThread.start();
    }
    
    /**
     * Get the current recording status
     * @return true if currently recording, false otherwise
     */
    public boolean isRecording() {
        return isRecording.get();
    }
    
    /**
     * Get the output file of the current or last recording
     * @return The output file
     */
    public File getOutputFile() {
        return outputFile;
    }
    
    /**
     * Get the audio format used for recording
     * @return The audio format
     */
    public AudioFormat getAudioFormat() {
        return format;
    }
}