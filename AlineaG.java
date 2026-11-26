public class AlineaG {
    static void main(String[] args) {
        
    }


    public static double percentagem (int minutosRede, int totalPessoa){
        return (double) minutosRede /totalPessoa * 100;
    }
    public static void mostrarPercentagens (String[] pessoas, int[][] minutos, String[] redes){
        System.out.println("g) Percentage of use");

        System.out.printf("%-12s", "");
        for (int j = 0; j < redes.length; j++){
            System.out.printf("%12s", redes[j]);
        }
        System.out.println();

        for (int i = 0; i < pessoas.length; i++){
            System.out.printf("%-12s", pessoas[i]);
            int total= totalMinutosPessoa (minutos, i); // o metodo esta na alinea C

            for (int k = 0; k < minutos[i].length; k++){
                if (minutos[i][k] > 0){
                    System.out.printf("%11.2f%%", percentagem(minutos[i][k], total));
                }else{
                    System.out.printf("%12s", "");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
