import java.util.Scanner;

public class Main{

    static int calculator(int n1, int n2, String op){
        int result = 0;
        switch (op){
            case "-":
                 result = n1 - n2;
                 break;

            case "+":
                result = n1 + n2;
                break;
            case "*":
                result = n1 * n2;
                break;
            case "%":
                result = n1 % n2;
                break;
        }

        return result;
    }


    public static void main(String[] agrs){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro Numero: ");
        int n1 = sc.nextInt();
        System.out.println("Digite o Segundo Numero: ");
        int n2 = sc.nextInt();

        sc.nextLine();

        System.out.println("Digite a operacao:  - / + / * / % ");
        String op = sc.nextLine();

        int result = calculator(n1,n2,op);
        System.out.println("A resultado é: " + result);

        sc.close();

    }


}

