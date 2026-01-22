public class pruebaxd {
    public static void main(String[] args) {
        for (int i = 1; i <= 10000; i++) {
            for (int j = 1; j <= 10000; j++) {
                if (j!=i && sumaDivisores(i)==j && sumaDivisores(j)==i) {
                    System.out.println(i+" "+j);
                }
            }
        }
    }

    public static int sumaDivisores(int num){
        int sumaDivisores=0;
        for (int i = 1; i < num; i++) {
            if(num%i==0){
                sumaDivisores+=i;
            }
            
        }
        return sumaDivisores;
    }
}
