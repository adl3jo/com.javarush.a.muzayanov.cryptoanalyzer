package util;

import constants.AppConstants;

import static constants.AppConstants.FILE_ERROR;
import static constants.AppConstants.RUSSIAN_ALPHABET;

public class ValidatorUtil {
    public void validInputFail(String inputFail) throws IllegalAccessException {
        if (inputFail == null || inputFail.isEmpty()) {
            throw new IllegalAccessException(FILE_ERROR);
        }
    }

    public static int validKey(int key) {                        // проверяем валидность ключа
        int size = RUSSIAN_ALPHABET.length;
        int k = key % size;
        k = (k < 0) ? k + size : k;
        return k;
    }

}
