package Test3;

import java.io.File;

public class Main {

    public static void main(String[] args) {

        DiaryManager diary = new DiaryManager();
        String diaryFile = "my_diary.txt";
        String backupFile = "diary_backup.txt";


        try {
            File file = new File(diaryFile);
            if (!file.exists()) {
                file.createNewFile();
            }
        }
        catch (Exception e) {
            System.out.println("Error creating file");
        }


        diary.writeNote(diaryFile, "Today I started learning ");
        diary.writeNote(diaryFile, "It was confusing");
        diary.writeNote(diaryFile, "I successfully created and copied a file!");


        diary.createBackup(diaryFile, backupFile);
    }
}
