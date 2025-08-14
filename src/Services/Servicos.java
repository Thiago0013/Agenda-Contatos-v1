package Services;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Servicos {
    public static int lerInteiro(Scanner scanner) {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("ERRO: letras e outros símbolos não são permitidos! " + e);
            scanner.nextLine();
            return -1;
        }
    }

    public static void linha(){
        System.out.println("=====================================");
    }
}
