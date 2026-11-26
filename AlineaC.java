public class AlineaC {
    static void main(String[] args) {
        String[] pessoas = {"Ana", "Barros", "Carla", "Daniel", "Elsa"};
        int[][] minutos = {
                    {45, 80, 30, 10},
                    {215, 215, 200, 0},
                    {60, 40, 245, 35},
                    {0, 120, 0, 35},
                    {85, 20, 45, 15}
        };
        mostrarTotalMinutosPessoa(pessoas, minutos); //testar

    }
    public static int totalMinutosPessoa (int[][] minutos, int pessoa){
        int total = 0;
        for (int j = 0; j < minutos[pessoa].length; j++){
            total = total + minutos[pessoa][j];
        }
        return total;
    }
    public static void mostrarTotalMinutosPessoa (String[] pessoas, int[][] minutos){
        System.out.println("c) Daily usage");
        for (int i = 0; i < pessoas.length; i++){
            int total = totalMinutosPessoa(minutos, i);
            double media = (double) total / minutos[i].length;
            System.out.printf("%-12s: %5d min (%5.1f min average/network)%n", pessoas[i], total, media);
        }
    }

}
