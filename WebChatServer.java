import java.net.InetSocketAddress;
import java.util.*;
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;

public class WebChatServer extends WebSocketServer {

    private static Set<WebSocket> clients = new HashSet<>();

    public WebChatServer(int port) {
        super(new InetSocketAddress(port));
    }

    public static void main(String[] args) {
        WebChatServer server = new WebChatServer(5000);
        server.start();
        System.out.println("WebSocket Chat Server running on port 5000");
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        clients.add(conn);
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        clients.remove(conn);
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        for (WebSocket client : clients) {
            client.send(message);
        }
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {}

    @Override
    public void onStart() {}
}
