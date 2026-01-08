public class RobustFileConfigReader {

import java.io.*;

    public class ConfigReader {
        public static void main(String[] args) {
            BufferedReader reader = null;

            try {
                reader = new BufferedReader(new FileReader("config.txt"));

                // Read version number
                int version = Integer.parseInt(reader.readLine());
                if (version < 2) throw new Exception("Config version too old!");

                // Read file path
                String path = reader.readLine();
                if (!new File(path).exists()) throw new IOException("File path does not exist: " + path);

                System.out.println("Config version: " + version);
                System.out.println("Path is valid: " + path);

            } catch (FileNotFoundException e) {
                System.out.println("Error: config.txt not found!");
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: First line must be a number!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Config read attempt finished.");
                try {
                    if (reader != null) reader.close();
                } catch (IOException ignored) {}
            }
        }
    }

}
