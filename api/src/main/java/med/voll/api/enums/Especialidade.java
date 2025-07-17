package med.voll.api.enums;

import java.util.Arrays;

public enum Especialidade {

    ORTOPEDIA,
    CARDIOLOGIA,
    GINECOLOGIA,
    DEMATOLOGIA;

    public static boolean verify(String especialidade){
        return Arrays.stream(Especialidade.values())
                .anyMatch(e -> e.name().equalsIgnoreCase(especialidade));
    }
}
