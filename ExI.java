public class ExI {
    static void main(String[] args) {

    }

    public static int[] totaisPorRede(int[][] minutos) {
        int[] totais = new int[minutos[0].length];
        for (int i = 0; i < minutos.length; i++) {
            for (int j = 0; j < minutos[i].length; j++) {
                totais[j] = totais[j] + minutos[i][j];
            }
        }
        return totais;
    }


    public static int[] utilizadoresPorRede(int[][] minutos) {
        int[] utilizadores = new int[minutos[0].length];
        for (int i = 0; i < minutos.length; i++) {
            for (int j = 0; j < minutos[i].length; j++) {
                if (minutos[i][j] > 0) {
                    utilizadores[j]++;
                }
            }
        }
        return utilizadores;
    }


    public static boolean vemAntes(int a, int b, int[] totais, int[] utilizadores, String[] redes) {
        if (totais[a] != totais[b]) {
            return totais[a] > totais[b];
        }
        if (utilizadores[a] != utilizadores[b]) {
            return utilizadores[a] > utilizadores[b];
        }
        return redes[a].compareTo(redes[b]) < 0;
    }

    public static int[] ordenarRedes(int[] totais, int[] utilizadores, String[] redes) {
        int[] ordem = new int[redes.length];
        for (int i = 0; i < ordem.length; i++) {
            ordem[i] = i;
        }
        for (int i = 0; i < ordem.length - 1; i++) {
            for (int j = 0; j < ordem.length - 1 - i; j++) {
                if (vemAntes(ordem[j + 1], ordem[j], totais, utilizadores, redes)) {
                    int aux = ordem[j];
                    ordem[j] = ordem[j + 1];
                    ordem[j + 1] = aux;
                }
            }
        }
        return ordem;
    }


    public static String barra(double percentagem) {
        int n = (int) Math.round(percentagem / 5);
        String asteriscos = "";
        for (int i = 0; i < n; i++) {
            asteriscos = asteriscos + "*";
        }
        return asteriscos;
    }

    public static void mostrarGrafico(String[] redes, int[][] minutos) {
        int[] totais = totaisPorRede(minutos);
        int[] utilizadores = utilizadoresPorRede(minutos);
        int[] ordem = ordenarRedes(totais, utilizadores, redes);

        int totalGeral = 0;
        for (int j = 0; j < totais.length; j++) {
            totalGeral = totalGeral + totais[j];
        }

        System.out.println("i) Use of social networks");
        for (int k = 0; k < ordem.length; k++) {
            int rede = ordem[k];
            double pct = (double) totais[rede] * 100 / totalGeral;
            System.out.printf("%-13s|%s  %.2f%%%n", redes[rede], barra(pct), pct);
        }
        System.out.printf("%13s+----+----+----+----+%n", "");
        System.out.printf("%13s%6s%5s%5s%5s%n", "%", "25", "50", "75", "100");
    }
}
