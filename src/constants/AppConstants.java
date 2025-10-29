package constants;

public interface AppConstants {

    public static final char[] RUSSIAN_ALPHABET = {'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к',
            'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю',
            'я', '.', ',', '"', ':', '-', '!', '?', ' ', '\n'};

    // меню и выбор
    String WELCOME = " Добро пожаловать!" + "\n *** ШИФР ЦЕЗАРЯ ***";
    String MENU_ENCRYPT = "1. Зашифровать файл";
    String MENU_DECRYPT = "2. Расшифровать файл";
    String MENU_BRUTE_FORCE = "3. BruteForce";
    String EXIT = "0. Выход.";
    String EXIT_SUCCESS = "Выход из программы, До свидания!";
    String ERROR_INPUT = "Ошибка: введите число от 0 до 3.";
    String ERROR_KEY = "Ошибка: введите целое число";
    String CHOICE = "\nВыберите действие: ";

    // ReaderWriter
    String INPUT_PATH = "Введите путь исходному файлу: (без двойных ковычек \"\") ";
    String INPUT_KEY = "Введите ключ: ";
    String INPUT_DECRYPTION_KEY = "Введите ключ для дешифрование: ";

    //результаты выполнения при работе
    String ENCRYPT_SUCCESS = "Файл успешно зашифрован и сохранён  ";
    String DECRYPT_SUCCESS = "Файл успешно расшифрован и сохранён ";
    String BRUTE_FORCE_SUCCESS = "Взлом завершён, результат сохранён ";
    String UNKNOWN_ERROR = "Неизвестная ошибка.";
    String FILE_ERROR = "Ошибка при работе с файлами: ";
    String SUCCESSFULLY_ENCRYPTED = "Ваш файл усешно зашифрован. Путь к вашему файлу: ";
    String SUCCESSFULLY_DECRYPTED = "Ваш файл усешно дешифрован. Путь к вашему файлу: ";
    String BRTE_FORCE_ERROR = "Ошибка при brute force: ";

}
