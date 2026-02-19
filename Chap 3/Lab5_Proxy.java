import java.io.IOException;
import java.net.*;
import java.util.List;

public class Lab5_Proxy {

    static class LocalProxySelector extends ProxySelector {
        @Override
        public List<Proxy> select(URI uri) {
            SocketAddress addr = new InetSocketAddress("proxy.example.com", 8000);
            return List.of(new Proxy(Proxy.Type.HTTP, addr));
        }
        @Override
        public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {}
    }

    public static void main(String[] args) {
        ProxySelector.setDefault(new LocalProxySelector());
        System.out.println("Custom ProxySelector Installed.");
    }
}
