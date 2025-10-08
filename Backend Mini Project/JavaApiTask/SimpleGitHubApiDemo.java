import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class SimpleGitHubApiDemo {
    public static void main(String[] args) {
        try {
            String user = "octocat"; // Example GitHub user
            String apiUrl = "https://api.github.com/users/" + user + "/repos";
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/vnd.github.v3+json");

            if (conn.getResponseCode() != 200) {
                System.out.println("Failed : HTTP error code : " + conn.getResponseCode());
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));
            StringBuilder sb = new StringBuilder();
            String output;
            while ((output = br.readLine()) != null) {
                sb.append(output);
            }
            conn.disconnect();

            // Simple JSON parsing (prints repo names)
            String json = sb.toString();
            System.out.println("GitHub Repositories for user: " + user);
            int idx = 0;
            while ((idx = json.indexOf("\"name\":\"", idx)) != -1) {
                int start = idx + 8;
                int end = json.indexOf('"', start);
                if (end > start) {
                    String name = json.substring(start, end);
                    System.out.println("- " + name);
                }
                idx = end;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
