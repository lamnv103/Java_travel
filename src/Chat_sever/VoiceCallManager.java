package Chat_sever;

import javax.sound.sampled.*;
import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class VoiceCallManager {
    
    // Audio format constants
    private static final float SAMPLE_RATE = 44100;
    private static final int SAMPLE_SIZE_IN_BITS = 16;
    private static final int CHANNELS = 1;
    private static final boolean SIGNED = true;
    private static final boolean BIG_ENDIAN = false;
    
    // Network constants
    private static final int BUFFER_SIZE = 4096;
    
    // Audio format
    private final AudioFormat audioFormat;
    
    // Call state
    private AtomicBoolean isCallActive = new AtomicBoolean(false);
    private Socket callSocket;
    private DataInputStream callInputStream;
    private DataOutputStream callOutputStream;
    
    // Audio lines
    private TargetDataLine micLine;
    private SourceDataLine speakerLine;
    
    // Threads
    private Thread sendingThread;
    private Thread receivingThread;
    
    // Callback for call status changes
    private CallStatusListener statusListener;
    
    /**
     * Create a new VoiceCallManager
     */
    public VoiceCallManager() {
        // Initialize audio format
        audioFormat = new AudioFormat(SAMPLE_RATE, SAMPLE_SIZE_IN_BITS, CHANNELS, SIGNED, BIG_ENDIAN);
    }
    
    /**
     * Set a listener for call status changes
     * @param listener The listener to set
     */
    public void setCallStatusListener(CallStatusListener listener) {
        this.statusListener = listener;
    }
    
    /**
     * Start a call as the caller
     * @param ipAddress The IP address of the callee
     * @param port The port to connect to
     * @throws IOException If an I/O error occurs
     * @throws LineUnavailableException If the audio line is unavailable
     */
    public void startCall(String ipAddress, int port) throws IOException, LineUnavailableException {
        if (isCallActive.get()) {
            throw new IllegalStateException("Call is already active");
        }
        
        try {
            // Connect to the callee
            callSocket = new Socket(ipAddress, port);
            callInputStream = new DataInputStream(callSocket.getInputStream());
            callOutputStream = new DataOutputStream(callSocket.getOutputStream());
            
            // Initialize audio
            initializeAudio();
            
            // Start the call
            isCallActive.set(true);
            
            // Notify listener
            if (statusListener != null) {
                statusListener.onCallStarted(false); // false = outgoing call
            }
            
            // Start sending and receiving threads
            startSendingThread();
            startReceivingThread();
        } catch (Exception e) {
            // Clean up resources if initialization fails
            closeResources();
            throw e;
        }
    }
    
    /**
     * Accept an incoming call
     * @param callSocket The socket for the incoming call
     * @throws IOException If an I/O error occurs
     * @throws LineUnavailableException If the audio line is unavailable
     */
    public void acceptCall(Socket callSocket) throws IOException, LineUnavailableException {
        if (isCallActive.get()) {
            throw new IllegalStateException("Call is already active");
        }
        
        try {
            // Set the call socket
            this.callSocket = callSocket;
            callInputStream = new DataInputStream(callSocket.getInputStream());
            callOutputStream = new DataOutputStream(callSocket.getOutputStream());
            
            // Initialize audio
            initializeAudio();
            
            // Start the call
            isCallActive.set(true);
            
            // Notify listener
            if (statusListener != null) {
                statusListener.onCallStarted(true); // true = incoming call
            }
            
            // Start sending and receiving threads
            startSendingThread();
            startReceivingThread();
        } catch (Exception e) {
            // Clean up resources if initialization fails
            closeResources();
            throw e;
        }
    }
    
    /**
     * End the current call
     */
    public void endCall() {
        if (!isCallActive.get()) {
            return;
        }
        
        // Set call inactive
        isCallActive.set(false);
        
        // Close resources
        closeResources();
        
        // Notify listener
        if (statusListener != null) {
            statusListener.onCallEnded();
        }
    }
    
    /**
     * Close all resources used by the call
     */
    private void closeResources() {
        // Close audio lines
        if (micLine != null) {
            micLine.stop();
            micLine.close();
            micLine = null;
        }
        
        if (speakerLine != null) {
            speakerLine.stop();
            speakerLine.close();
            speakerLine = null;
        }
        
        // Close socket and streams
        try {
            if (callInputStream != null) {
                callInputStream.close();
                callInputStream = null;
            }
            
            if (callOutputStream != null) {
                callOutputStream.close();
                callOutputStream = null;
            }
            
            if (callSocket != null) {
                callSocket.close();
                callSocket = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Check if a call is active
     * @return true if a call is active, false otherwise
     */
    public boolean isCallActive() {
        return isCallActive.get();
    }
    
    /**
     * Initialize audio for the call
     * @throws LineUnavailableException If the audio line is unavailable
     */
    private void initializeAudio() throws LineUnavailableException {
        // Initialize microphone
        DataLine.Info micInfo = new DataLine.Info(TargetDataLine.class, audioFormat);
        if (!AudioSystem.isLineSupported(micInfo)) {
            throw new LineUnavailableException("Microphone not supported");
        }
        
        micLine = (TargetDataLine) AudioSystem.getLine(micInfo);
        micLine.open(audioFormat);
        micLine.start();
        
        // Initialize speaker
        DataLine.Info speakerInfo = new DataLine.Info(SourceDataLine.class, audioFormat);
        if (!AudioSystem.isLineSupported(speakerInfo)) {
            throw new LineUnavailableException("Speaker not supported");
        }
        
        speakerLine = (SourceDataLine) AudioSystem.getLine(speakerInfo);
        speakerLine.open(audioFormat);
        speakerLine.start();
    }
    
    /**
     * Start the thread for sending audio
     */
    private void startSendingThread() {
        sendingThread = new Thread(() -> {
            try {
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                
                while (isCallActive.get()) {
                    // Read from microphone
                    bytesRead = micLine.read(buffer, 0, buffer.length);
                    
                    if (bytesRead > 0 && isCallActive.get()) {
                        // Send data size first
                        callOutputStream.writeInt(bytesRead);
                        
                        // Send audio data
                        callOutputStream.write(buffer, 0, bytesRead);
                        callOutputStream.flush();
                    }
                }
            } catch (IOException e) {
                if (isCallActive.get()) {
                    e.printStackTrace();
                    endCall();
                }
            }
        });
        
        sendingThread.setDaemon(true);
        sendingThread.start();
    }
    
    /**
     * Start the thread for receiving audio
     */
    private void startReceivingThread() {
        receivingThread = new Thread(() -> {
            try {
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                
                while (isCallActive.get()) {
                    try {
                        // Read data size first
                        bytesRead = callInputStream.readInt();
                        
                        if (bytesRead > 0 && bytesRead <= BUFFER_SIZE && isCallActive.get()) {
                            // Read audio data
                            callInputStream.readFully(buffer, 0, bytesRead);
                            
                            // Play to speaker
                            speakerLine.write(buffer, 0, bytesRead);
                        }
                    } catch (EOFException e) {
                        // End of stream reached
                        break;
                    }
                }
            } catch (IOException e) {
                if (isCallActive.get()) {
                    e.printStackTrace();
                    endCall();
                }
            }
        });
        
        receivingThread.setDaemon(true);
        receivingThread.start();
    }
    
    /**
     * Interface for call status listeners
     */
    public interface CallStatusListener {
        /**
         * Called when a call starts
         * @param isIncoming true if the call is incoming, false if outgoing
         */
        void onCallStarted(boolean isIncoming);
        
        /**
         * Called when a call ends
         */
        void onCallEnded();
    }
    
    /**
     * Server for listening for incoming calls
     */
    public static class CallServer {
        private ServerSocket serverSocket;
        private int port;
        private AtomicBoolean isRunning = new AtomicBoolean(false);
        private IncomingCallListener callListener;
        private Thread listeningThread;
        
        /**
         * Create a new call server
         * @param port The port to listen on
         */
        public CallServer(int port) {
            this.port = port;
        }
        
        /**
         * Set a listener for incoming calls
         * @param listener The listener to set
         */
        public void setIncomingCallListener(IncomingCallListener listener) {
            this.callListener = listener;
        }
        
        /**
         * Start the call server
         * @throws IOException If an I/O error occurs
         */
        public void start() throws IOException {
            if (isRunning.get()) {
                return;
            }
            
            serverSocket = new ServerSocket(port);
            isRunning.set(true);
            
            // Start listening thread
            listeningThread = new Thread(() -> {
                while (isRunning.get()) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        
                        // Notify listener of incoming call
                        if (callListener != null) {
                            callListener.onIncomingCall(clientSocket);
                        } else {
                            // No listener, reject the call
                            clientSocket.close();
                        }
                    } catch (IOException e) {
                        if (isRunning.get()) {
                            e.printStackTrace();
                        }
                    }
                }
            });
            
            listeningThread.setDaemon(true);
            listeningThread.start();
        }
        
        /**
         * Stop the call server
         */
        public void stop() {
            isRunning.set(false);
            
            try {
                if (serverSocket != null) {
                    serverSocket.close();
                    serverSocket = null;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            
            // Wait for listening thread to terminate
            if (listeningThread != null && listeningThread.isAlive()) {
                try {
                    listeningThread.join(1000); // Wait up to 1 second
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        /**
         * Check if the server is running
         * @return true if the server is running, false otherwise
         */
        public boolean isRunning() {
            return isRunning.get();
        }
        
        /**
         * Interface for incoming call listeners
         */
        public interface IncomingCallListener {
            /**
             * Called when there is an incoming call
             * @param callSocket The socket for the incoming call
             */
            void onIncomingCall(Socket callSocket);
        }
    }
}