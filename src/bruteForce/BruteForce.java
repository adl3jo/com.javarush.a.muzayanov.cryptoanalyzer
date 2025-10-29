package bruteForce;

import cipher.CaesarCipher;
import manager.FileManager;
import util.ValidatorUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static constants.AppConstants.BRUTE_FORCE_SUCCESS;
import static constants.AppConstants.RUSSIAN_ALPHABET;


public class BruteForce {
        private final ValidatorUtil validator;
        private final FileManager fileManager;
        private final CaesarCipher caesarCipher;


        public BruteForce(FileManager fileManager, ValidatorUtil validator, CaesarCipher caesarCipher) {
            this.validator = validator;
            this.fileManager = fileManager;
            this.caesarCipher = caesarCipher;
        }



    public void bruteForce(String inputFile) throws IllegalAccessException, IOException {

        validator.validInputFail(inputFile);

        String encryptedText = fileManager.readFile(inputFile);

        Path inputPath = Paths.get(inputFile);
        Path parentDirectory = inputPath.getParent();                                             // создаем папку с файлами brute force
        Path bruteForceDir = parentDirectory.resolve("brute_force_muzayanov");

        Files.createDirectories(bruteForceDir);                                                   // Создаем директорию если его нет


        String originalFileName = inputPath.getFileName().toString();
        int dotIndex = originalFileName.lastIndexOf('.');
        String baseName = (dotIndex > 0) ? originalFileName.substring(0, dotIndex) : originalFileName;


        for (int key = 1; key < RUSSIAN_ALPHABET.length; key++) {                                   // перебираем все ключи (кроме 0)
            String decryptedText = caesarCipher.searchIndex(encryptedText, -key);


            String outputFileName = String.format("%s_brute_force_key_%d.txt", baseName, key);
            Path outputFilePath = bruteForceDir.resolve(outputFileName);

            fileManager.writeFile(outputFilePath.toString(), decryptedText);
        }

        System.out.println(BRUTE_FORCE_SUCCESS + bruteForceDir.toString());
        System.out.println("Общая кол-во созданных файлов: " + (RUSSIAN_ALPHABET.length - 1));
    }

}
