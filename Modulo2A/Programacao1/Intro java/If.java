//package aula2;

public class If {
    public static void main(String[] args) {
        int valor = 7;

        if(valor == 8){
            System.out.println("Valor = 8");
            System.out.println("Gostou?");
        }
        else{
            if(valor>8) {
                System.out.println("Valor > 8");
            }
            else
                System.out.println("Valor < 8");
        }
    }
}
