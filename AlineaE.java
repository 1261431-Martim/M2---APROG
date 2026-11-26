public class AlineaE {
    static void main(String[] args) {
        int[][] minutos = {
            {45, 80, 30, 10},
            {215, 215, 200, 0},
            {60, 40, 245, 35}
        };
        String[] pessoas = {"Ana", "Bruno", "Carla"};

        mostrarAcimaDaMedia(pessoas, minutos);

    }


    public static double mediaRede (int[][] minutos, int rede){
        int soma = 0;
        for (int i = 0; i < minutos.length; i++){
            soma = soma + minutos[i][rede];
        }
        return (double) soma / minutos.length;
    }
    public static boolean acimaDaMediaEmTodas (int[][] minutos, int pessoa){
        for (int j = 0; j < minutos[pessoa].length; j++){
            if (minutos[pessoa][j] <= mediaRede(minutos, j)){
                return false;
            }
        }
        return true;
    }
    public static void mostrarAcimaDaMedia (String[] pessoas, int[][] minutos){
        System.out.println("e) Users consistently above average");
        boolean existem = false; // existem -> existem pessoas com minutos acima da media
        for (int i = 0; i < pessoas.length; i++){
            if (acimaDaMediaEmTodas(minutos, i)){
                System.out.println(pessoas[i]);
                existem = true;
            }
        }
        if (existem == false){
            System.out.println("none");
        }
        System.out.println();
        
    }
}
