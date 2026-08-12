package util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Validadores {

    public static boolean data(String texto) {

        try {

            DateTimeFormatter formato
                    = DateTimeFormatter
                            .ofPattern("dd/MM/uuuu")
                            .withResolverStyle(
                                    ResolverStyle.STRICT
                            );

            LocalDate.parse(texto, formato);

            return true;

        } catch (DateTimeParseException e) {

            return false;
        }
    }

    public static boolean hora(String texto) {

        try {

            DateTimeFormatter formato
                    = DateTimeFormatter.ofPattern("HH:mm");

            LocalTime.parse(texto, formato);

            return true;

        } catch (DateTimeParseException e) {

            return false;
        }
    }

    public static boolean cpf(String texto) {

        String cpf = texto.replaceAll("\\D", "");

        if (cpf.length() != 11) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf.charAt(i))
                    * (10 - i);
        }

        int primeiroDigito = 11 - (soma % 11);

        if (primeiroDigito >= 10) {
            primeiroDigito = 0;
        }

        if (primeiroDigito
                != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        soma = 0;

        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf.charAt(i))
                    * (11 - i);
        }

        int segundoDigito = 11 - (soma % 11);

        if (segundoDigito >= 10) {
            segundoDigito = 0;
        }

        return segundoDigito
                == Character.getNumericValue(cpf.charAt(10));
    }

    public static boolean telefone(String texto) {

        String telefone = texto.replaceAll("\\D", "");

        return telefone.length() == 10
                || telefone.length() == 11;
    }
}
