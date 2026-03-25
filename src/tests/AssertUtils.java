package tests;

public final class AssertUtils {
    private AssertUtils() {
    }

    public static void equalsInt(String mensagem, int esperado, int atual) {
        if (esperado != atual) {
            throw new AssertionError(mensagem + " | esperado=" + esperado + " atual=" + atual);
        }
    }

    public static void equalsDouble(String mensagem, double esperado, double atual, double tolerancia) {
        if (Math.abs(esperado - atual) > tolerancia) {
            throw new AssertionError(mensagem + " | esperado=" + esperado + " atual=" + atual);
        }
    }

    public static void isTrue(String mensagem, boolean valor) {
        if (!valor) {
            throw new AssertionError(mensagem);
        }
    }

    public static void isFalse(String mensagem, boolean valor) {
        if (valor) {
            throw new AssertionError(mensagem);
        }
    }
}
