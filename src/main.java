import java.util.Scanner;
public class main {
    public static void main(String [] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Olá, informe seu nome !");
        String name = scanner.next();
        System.out.println("informe sua idade!");
        var age = scanner.nextInt();
        System.out.println("você tem alguma doença?");
        var Illness = scanner.nextBoolean();
        var canDrive = age >=65 || (Illness && age > 4);
        System.out.printf("você pode se aposentar? (%s) \n" , canDrive);
        









    }
    
    
}
