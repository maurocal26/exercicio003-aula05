// Mauricio Cosme Abraham Lavin
// RA: 1261937575

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero");
        float n1 = sc.nextFloat();

        System.out.println("Digite outro numero");
        float n2 = sc.nextFloat();
        
        System.out.println("Digite uma opção (1-Soma, 2-Subtração, 3-Multiplicação, 4-Divisão):");
        int opcao = sc.nextInt();
        
     switch (opcao) {
        case 1:
                System.out.println("Soma: " + (n1 + n2));
                break;

        case 2:

                System.out.println("Subtração: " + (n1 - n2));
                break;

        case 3:
                System.out.println("Multiplicação: " + (n1 * n2));
                break;

        case 4:
                if (n2 == 0) {
                    System.out.println("Não é possível dividir por zero.");
                } else {
                    System.out.println("Divisão: " + (n1 / n2));
                }
                break;
     
        default:
                System.out.println("Opção inválida.");
                break;
        }
        sc.close();


        
        
      }
  }
