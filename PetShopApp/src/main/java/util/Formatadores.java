package util;

import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;

public class Formatadores {

    public static DefaultFormatterFactory cpf() {
        return criarMascara("###.###.###-##");
    }

    public static DefaultFormatterFactory telefone() {
        return criarMascara("(##) ####-####");
    }

    public static DefaultFormatterFactory celular() {
        return criarMascara("(##) #####-####");
    }

    public static DefaultFormatterFactory cep() {
        return criarMascara("#####-###");
    }

    public static DefaultFormatterFactory data() {
        return criarMascara("##/##/####");
    }

    public static DefaultFormatterFactory hora() {
        return criarMascara("##:##");
    }

    private static DefaultFormatterFactory criarMascara(String mascara) {

        try {

            MaskFormatter formatter
                    = new MaskFormatter(mascara);

            formatter.setPlaceholderCharacter('_');

            return new DefaultFormatterFactory(formatter);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
