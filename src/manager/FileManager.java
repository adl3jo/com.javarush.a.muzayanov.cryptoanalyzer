package manager;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static constants.AppConstants.*;

public class FileManager {

    public static final String fileNameEncrypted = "_encrypted";
    public static final String fileNameDecrypted = "_decrypted";

    public String readFile(String filePath) {
        try {
            byte[] bytes = Files.readAllBytes(Paths.get(filePath));
            return new String(bytes);
        } catch (IOException e) {
            System.out.println(FILE_ERROR);
            e.printStackTrace();
        }
        return filePath;
    }

    public void writeFile(String filePath, String content) {
        try {
            Files.write(Paths.get(filePath), content.getBytes());
        } catch (IOException e) {
            System.out.println(FILE_ERROR);
        }
    }


    public File createOutputFile(String inputFilePath, char operation) {
        Path parentDirectory = Paths.get(inputFilePath).getParent();

        String fileNameResult = "";
        if (operation == '+') {
            fileNameResult = fileNameEncrypted;
        } else if (operation == '-') {
            fileNameResult = fileNameDecrypted;
        } else {
            throw new IllegalArgumentException(UNKNOWN_ERROR + operation);
        }


        String originalFileName = Paths.get(inputFilePath).getFileName().toString();


        int dotIndex = originalFileName.lastIndexOf('.');
        String newFileName;
        if (dotIndex > 0) {
            String nameWithoutExt = originalFileName.substring(0, dotIndex);
            String extension = originalFileName.substring(dotIndex);
            newFileName = nameWithoutExt + fileNameResult + extension;
        } else {
            newFileName = originalFileName + fileNameResult;
        }
        return parentDirectory.resolve(newFileName).toFile();
    }
}
