// import java.io.*;
// import java.net.*;
// import java.util.*;

// public class Lab3_HttpStatusHeadersContent {

//     public static void main(String[] args) {
//         try {
//             URL url = new URL("https://www.google.com");
//             HttpURLConnection con = (HttpURLConnection) url.openConnection();t

//             // Status information
//             System.out.println("Status Code : " + con.getResponseCode());
//             System.out.println("Response Message : " + con.getResponseMessage());

//             // Printing headers
//             System.out.println("\n--- HTTP Headers ---");
//             Map<String, List<String>> headers = con.getHeaderFields();
//             for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
//                 System.out.println(entry.getKey() + " : " + entry.getValue());
//             }

//             // Reading content
//             System.out.println("\n--- Content ---");
//             BufferedReader br = new BufferedReader(
//                     new InputStreamReader(con.getInputStream()));
//             String line;
//             while ((line = br.readLine()) != null) {
//                 System.out.println(line);
//             }
//             br.close();

//         } catch (Exception e) {
//             System.out.println("Error: " + e.getMessage());
//         }
//     }
// }