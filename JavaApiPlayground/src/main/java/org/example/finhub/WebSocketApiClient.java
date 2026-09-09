///**
// * /**
// *  *
// *  */
// * //package org.example.finhub;
//         * //
//         * //import jakarta.websocket.*;
//         * //import java.net.URI;
//         * //import java.nio.ByteBuffer;
//         * //
//         * //@ClientEndpoint
//         * //public class WebSocketApiClient {
//         * //
//         * //    Session userSession = null;
//         * //    private MessageHandler messageHandler;
//         * //
//         * //    public WebSocketApiClient(URI endpointURL){
//         * //        try{
//         * //            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
//         * //            container.connectToServer(this, endpointURL);
//         * //        }catch (Exception e){
//         * //            throw new RuntimeException(e);
//         * //        }
//         * //    }
//         * //
//         * //    /**
//         * //     * Callback hook for connection open events
//         * //     * @param userSession
//         * //     */
//         * //    @OnOpen
//         * //    public void onOpen(Session userSession){
//         * //        System.out.println("Opening Websockets");
//         * //        this.userSession = userSession;
//         * //    }
//         * //
//         * //    /**
//         * //     * Callback hook for connection close event
//         * //     * @param userSession
//         * //     * @param reason
//         * //     */
//         * //    @OnClose
//         * //    public void onClose(Session userSession, CloseReason reason){
//         * //        System.out.println("Closing Websocket. Reason: " + reason.getReasonPhrase());
//         * //        this.userSession = null;
//         * //    }
//         * //
//         * //    /**
//         * //     * Callback hook for messagge event
//         * //     * @param message
//         * //     */
//         * //    @OnMessage
//         * //    public void onMessage(String message){
//         * //        if(this.messageHandler != null){
//         * //            System.out.println("Message Received: " + message);
//         * //            this.messageHandler.handleMessage(message);
//         * //        }
//         * //    }
//         * //
//         * //    @OnMessage
//         * //    public void onMessage(ByteBuffer byteBuffer){
//         * //        System.out.println("Handle Byte Buffer");
//         * //    }
//         * //
//         * //    /**
//         * //     * Register Message Handler
//         * //     * @param messageHandler
//         * //     */
//         * //    public void addMessageHandler(MessageHandler messageHandler){
//         * //        this.messageHandler = messageHandler;
//         * //    }
//         * //
//         * //    /**
//         * //     * Sends a message
//         * //     * @param message
//         * //     */
//         * //    public void sendMessage(String message){
//         * //        System.out.println("Sending Message");
//         * //        if(userSession != null && userSession.isOpen()){
//         * //            this.userSession.getAsyncRemote().sendText(message);
//         * //            System.out.println("Message Sent");
//         * //            System.out.flush();
//         * //        }else{
//         * //            System.out.println("Cannot Send Message");
//         * //            System.out.flush();
//         * //
//         * //        }
//         * //    }
//         * //
//         * //    public static interface MessageHandler{
//         * //        public void handleMessage(String message);
//         * //    }
//         * //}
// */