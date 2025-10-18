import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.Headers;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws Exception {
        int port = 8000;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        System.out.println("Sonisons hero page server started at http://localhost:" + port);

        server.createContext("/", (exchange) -> {
            String path = exchange.getRequestURI().getPath();
            if ("/".equals(path) || "/index.html".equals(path)) {
                sendFile(exchange, "index.html", "text/html; charset=utf-8");
            } else if (path.endsWith(".css")) {
                sendFile(exchange, path.substring(1), "text/css; charset=utf-8");
            } else if (path.endsWith(".js")) {
                sendFile(exchange, path.substring(1), "application/javascript; charset=utf-8");
            } else if (path.endsWith(".png") || path.endsWith(".jpg") || path.endsWith(".svg")) {
                String contentType = Files.probeContentType(Paths.get(path.substring(1)));
                sendFile(exchange, path.substring(1), contentType == null ? "application/octet-stream" : contentType);
            } else {
                // 404
                byte[] resp = "404 - Not Found".getBytes("UTF-8");
                exchange.sendResponseHeaders(404, resp.length);
                OutputStream os = exchange.getResponseBody();
                os.write(resp);
                os.close();
            }
        });

        server.setExecutor(null);
        server.start();
    }

    static void sendFile(HttpExchange exchange, String filename, String contentType) throws IOException {
        File f = new File(filename);
        if (!f.exists() || f.isDirectory()) {
            byte[] resp = ("404 - " + filename + " not found").getBytes("UTF-8");
            exchange.sendResponseHeaders(404, resp.length);
            exchange.getResponseBody().write(resp);
            exchange.close();
            return;
        }
        Headers h = exchange.getResponseHeaders();
        h.add("Content-Type", contentType);
        byte[] bytes = Files.readAllBytes(f.toPath());
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}
