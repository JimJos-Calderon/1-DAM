package tres;

public class ejemplo8 {
    public static void main(String[] args) {
        int i=0;
        buclenext:
        while (i<100){
            i++;
            for (int j=0; j<i; j++){
                System.out.print("*");
                if (i==5){
                    break buclenext;
                }
            }
            System.out.println("fin de la pasada del while exterior ");
        }
    }

}
