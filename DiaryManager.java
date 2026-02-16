package Test3;


    import java.io.*;

    public class DiaryManager {

        public void writeNote(String fileName, String note) {

            try (FileWriter writer = new FileWriter(fileName, true)) {
                writer.write(note + "\n");
            }
            catch (IOException e) {
                System.out.println("Error: Could not save note.");
            }
        }
        public void createBackup(String sourceFile, String backupFile) {

            try (
                    BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(backupFile))
            ) {

                String line;
                while ((line = reader.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                }

                System.out.println("Backup created successfully");

            }
            catch (IOException e) {
                System.out.println("Error: Could not create backup.");
            }
        }
    }

