import java.io.*;
import java.net.*;
import com.google.gson.*;

// Simple model for repository
class Repository {
    String name;
    String description;
    String html_url;
}

public class GitHubRepoFetcher {
    public static void main(String[] args) {
        String username = "octocat"; // Change to any GitHub username
        try {
            // Make API call
            URL url = new URL("https://api.github.com/users/" + username + "/repos");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            StringBuilder json = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }
            }

            // Parse JSON
            Repository[] repos = new Gson().fromJson(json.toString(), Repository[].class);

            // Print results
            for (Repository repo : repos) {
                System.out.println("Name: " + repo.name);
                System.out.println("Description: " + (repo.description != null ? repo.description : "No description"));
                System.out.println("URL: " + repo.html_url);
                System.out.println("---------------------------");
            }
        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
