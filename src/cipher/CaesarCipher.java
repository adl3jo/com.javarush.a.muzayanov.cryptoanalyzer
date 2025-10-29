package cipher;


import manager.FileManager;
import util.ValidatorUtil;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static constants.AppConstants.*;
import static util.ValidatorUtil.validKey;

public class CaesarCipher {
    private final ValidatorUtil validator;
    private final FileManager fileManager;


    public CaesarCipher(FileManager fileManager, ValidatorUtil validator) {
        this.validator = validator;
        this.fileManager = fileManager;
        this.charIndexMap = initializeCharIndexMap();
    }

    private final Map<Character, Integer> charIndexMap; // мапа для копирование массива


    private Map<Character, Integer> initializeCharIndexMap() {                     // копируем наш массив в мапу.
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < RUSSIAN_ALPHABET.length; i++) {
            map.put(RUSSIAN_ALPHABET[i], i);
        }
        return map;
    }


    public String searchIndex(String text, int key) {
        key = validKey(key);
        StringBuilder res = new StringBuilder();

        for (char character : text.toLowerCase().toCharArray()) {
            Integer index = charIndexMap.get(character);              // ищем индекс символа в намшем мапе
            if (index != null) {
                int newIndex = (index + key) % RUSSIAN_ALPHABET.length;
                res.append(RUSSIAN_ALPHABET[newIndex]);
            }
        }
        return res.toString();
    }

    public void encrypt(String inputFile, int key) throws IllegalAccessException {
        validator.validInputFail(inputFile);
        validator.validKey(key);

        String text = fileManager.readFile(inputFile);
        String encrypted = searchIndex(text, key);

        File outputFile = fileManager.createOutputFile(inputFile, '+');
        fileManager.writeFile(outputFile.getAbsolutePath(), encrypted);

        System.out.println(SUCCESSFULLY_ENCRYPTED + outputFile.getAbsolutePath());

    }

    public void decrypt(String inputFile, int key) throws IllegalAccessException {
        validator.validInputFail(inputFile);
        validator.validKey(key);

        String text = fileManager.readFile(inputFile);
        String decrypted = searchIndex(text, -key);

        File outputFile = fileManager.createOutputFile(inputFile, '-');
        fileManager.writeFile(outputFile.getAbsolutePath(), decrypted);

        System.out.println(SUCCESSFULLY_DECRYPTED + outputFile.getAbsolutePath());
    }
}

