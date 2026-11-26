import java.util.Scanner;

public class AlineaA {
    static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String[] pessoas = lerPessoas(sc);
        String[] redes = lerRedesSociais(sc);
        int [][] minutos = lerMinutos(sc, pessoas.length, redes.length); //chamamento metodos

        for (int i = 0; i < pessoas.length; i++){
            System.out.println(i + " -> " + pessoas[i]);
        }
        for (int j = 0; j < redes.length; j++) {
            System.out.println(j + " -> " + redes[j]);
        }
        for (int i = 0; i < minutos.length; i++){
            for (int j = 0; j < minutos[i].length; j++){
                System.out.println(minutos[i][j] + " ");
            }
            System.out.println();
        } //ciclos for para testar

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
}
