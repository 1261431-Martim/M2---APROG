import java.util.Scanner;

public class alineasrestantes {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String[] pessoas = lerPessoas(sc);
        String[] redes = lerRedesSociais(sc);
        int [][] minutos = lerMinutos(sc, pessoas.length, redes.length); //chamamento metodos

        mostrarTabela(pessoas, redes, minutos);
        mostrarUtilizadoresMaisAtivos(pessoas, redes, minutos);
        mostrarRedesMaisUtilizadas(pessoas, redes, minutos);
        mostrarPerfis(pessoas, minutos);
        mostrarUtilizadoresEquilibrados(pessoas, minutos);
        sc.close();
    }

    public static String[] lerPessoas (Scanner sc){
        String linha = sc.nextLine();
        String[] pessoas = linha.split(",");
        return pessoas;
    }

    public static String[] lerRedesSociais (Scanner sc){
        String linha = sc.nextLine();
        String[] redes = linha.split(",");
        return redes;
    }

    public static int[][] lerMinutos (Scanner sc, int nLinhas, int nColunas){
        int[][] minutos  = new int [nLinhas][nColunas];

        for (int i = 0; i < nLinhas; i++){
            for (int j = 0; j < nColunas; j++){
                minutos [i][j] = sc.nextInt();
            }
        }
        return minutos;
    }

    // b) Tabela de utilização diária
    public static void mostrarTabela(String[] pessoas, String[] redes, int[][] minutos) {
        System.out.println("b) Social Media Usage (minutes/day)");
        System.out.printf("%-13s", "");
        for (int j = 0; j < redes.length; j++) {
            System.out.printf("%13s", redes[j]);
        }
        System.out.println();
        for (int i = 0; i < pessoas.length; i++) {
            System.out.printf("%-13s", pessoas[i]);
            for (int j = 0; j < redes.length; j++) {
                System.out.printf("%13d", minutos[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // d) Máximo de cada coluna e todos os utilizadores empatados
    public static void mostrarUtilizadoresMaisAtivos(String[] pessoas, String[] redes, int[][] minutos) {
        System.out.println("d) Most active Users");
        for (int j = 0; j < redes.length; j++) {
            int maximo = maximoColuna(minutos, j);
            System.out.printf("%-13s:", redes[j]);
            for (int i = 0; i < pessoas.length; i++) {
                if (minutos[i][j] == maximo) {
                    System.out.print(" \"" + pessoas[i] + "\"");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // f) Máximo de cada linha e todas as redes empatadas
    public static void mostrarRedesMaisUtilizadas(String[] pessoas, String[] redes, int[][] minutos) {
        System.out.println("f) Most used social network");
        for (int i = 0; i < pessoas.length; i++) {
            int maximo = maximoLinha(minutos[i]);
            System.out.printf("%-13s:", pessoas[i]);
            for (int j = 0; j < redes.length; j++) {
                if (minutos[i][j] == maximo) {
                    System.out.print(" [" + redes[j] + "]");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // h) Uma linha por pessoa, na coluna do respetivo perfil
    public static void mostrarPerfis(String[] pessoas, int[][] minutos) {
        System.out.println("h) Users profile");
        System.out.printf("%-13s%-13s%-13s%s%n", "Moderate", "Regular", "Intensive", "Very Intensive");
        System.out.println("------------|------------|------------|------------");
        for (int i = 0; i < pessoas.length; i++) {
            int perfil = determinarPerfil(totalLinha(minutos[i]));
            for (int j = 0; j < perfil; j++) {
                System.out.printf("%13s", "");
            }
            System.out.println(pessoas[i]);
        }
        System.out.println();
    }

    // j) Menor amplitude entre os tempos de utilização
    public static void mostrarUtilizadoresEquilibrados(String[] pessoas, int[][] minutos) {
        int[] diferencas = new int[pessoas.length];
        for (int i = 0; i < pessoas.length; i++) {
            diferencas[i] = maximoLinha(minutos[i]) - minimoLinha(minutos[i]);
        }
        int menorDiferenca = minimoLinha(diferencas);
        System.out.println("j) Most balanced users");
        System.out.print("{");
        boolean primeiro = true;
        for (int i = 0; i < pessoas.length; i++) {
            if (diferencas[i] == menorDiferenca) {
                if (!primeiro) {
                    System.out.print(", ");
                }
                System.out.print("\"" + pessoas[i] + "\"");
                primeiro = false;
            }
        }
        System.out.println("}");
    }

    // Métodos auxiliares de cálculo
    public static int maximoColuna(int[][] matriz, int coluna) {
        int maximo = matriz[0][coluna];
        for (int i = 1; i < matriz.length; i++) {
            if (matriz[i][coluna] > maximo) {
                maximo = matriz[i][coluna];
            }
        }
        return maximo;
    }

    public static int maximoLinha(int[] valores) {
        int maximo = valores[0];
        for (int j = 1; j < valores.length; j++) {
            if (valores[j] > maximo) {
                maximo = valores[j];
            }
        }
        return maximo;
    }

    public static int minimoLinha(int[] valores) {
        int minimo = valores[0];
        for (int j = 1; j < valores.length; j++) {
            if (valores[j] < minimo) {
                minimo = valores[j];
            }
        }
        return minimo;
    }

    public static int totalLinha(int[] valores) {
        int total = 0;
        for (int j = 0; j < valores.length; j++) {
            total += valores[j];
        }
        return total;
    }

    public static int determinarPerfil(int total) {
        if (total < 90) {
            return 0;
        } else if (total <= 180) {
            return 1;
        } else if (total <= 300) {
            return 2;
        } else {
            return 3;
        }
    }
}
