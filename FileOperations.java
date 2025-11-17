    import java.io.*;

    public class FileOperations {
        public static void main(String[] args) {
            // Writing to a file
            try {
                FileWriter writer = new FileWriter("output.txt");
                writer.write("Hello, World!");
                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Reading from a file
            try {
                FileReader reader = new FileReader("output.txt");
                BufferedReader bufferedReader = new BufferedReader(reader);
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    System.out.println(line);
                }
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
