package app;

import bruteForce.BruteForce;
import cipher.CaesarCipher;

import manager.FileManager;
import util.ValidatorUtil;

import java.util.Scanner;

import static constants.AppConstants.*;


public class Main {
    public static void main(String[] args) {
        FileManager fileManager = new FileManager();
        ValidatorUtil validatorUtil = new ValidatorUtil();
        CaesarCipher caesarCipher = new CaesarCipher(fileManager, validatorUtil);
        BruteForce bruteForce = new BruteForce(fileManager, validatorUtil, caesarCipher);


        boolean active = true;
        System.out.println(WELCOME);

        while (active) {
            try {
                Scanner consolScanner = new Scanner(System.in);
                System.out.println(CHOICE);
                System.out.println(MENU_ENCRYPT);
                System.out.println(MENU_DECRYPT);
                System.out.println(MENU_BRUTE_FORCE);
                System.out.println(EXIT);

                if (!consolScanner.hasNextInt()) {
                    System.out.println(ERROR_INPUT);               //проверяем выбор
                    consolScanner.nextLine();
                    continue;
                }

                int choice = consolScanner.nextInt();
                consolScanner.nextLine();
                switch (choice) {
                    case 1:
                       encryption(caesarCipher, consolScanner);
                        break;
                    case 2:
                        decryption(caesarCipher, consolScanner);
                        break;
                    case 3:
                        brute_Force(bruteForce, consolScanner);
                    case 0:
                        System.out.println(EXIT_SUCCESS);
                        active = false;
                        break;
                    default:
                        System.out.println(ERROR_INPUT);
                }
            } catch (Exception e) {
                System.out.println(UNKNOWN_ERROR);
                e.printStackTrace();
            }
        }
    }

    private static void encryption(CaesarCipher caesarCipher, Scanner scanner) {
        try {
            System.out.println(INPUT_PATH);
            String inputFile = scanner.nextLine();

            System.out.println(INPUT_KEY);
            int key = scanner.nextInt();

            caesarCipher.encrypt(inputFile, key);
            scanner.nextLine();

        } catch (Exception e) {
            System.out.println(FILE_ERROR);
            e.printStackTrace();
        }
    }

    private static void decryption(CaesarCipher caesarCipher, Scanner scanner) {
        try {
            System.out.println(INPUT_PATH);
            String inputFile = scanner.nextLine();

            System.out.println(INPUT_DECRYPTION_KEY);
            int key = scanner.nextInt();

            caesarCipher.decrypt(inputFile, key);
            scanner.nextLine();

        } catch (Exception e) {
            System.out.println(FILE_ERROR);
            e.printStackTrace();
        }
    }

    private static void brute_Force(BruteForce bruteForce, Scanner scanner) {
        try {
            System.out.println(INPUT_PATH);
            String inputFile = scanner.nextLine();

            bruteForce.bruteForce(inputFile);
        } catch (Exception e) {
            System.out.println(BRTE_FORCE_ERROR);
            e.printStackTrace();
        }
    }
}
