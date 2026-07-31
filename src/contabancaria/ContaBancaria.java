package contabancaria;
import java.util.Scanner;
public class ContaBancaria {
 public static void main(String[] args) {
     
     Scanner teclado = new Scanner(System.in);
     
     String titular = "Leonardo";
     float saldo = 0;
     String extrato = " ";
     
     int opcao;
     
     do{
        System.out.println(
            "----Bem vindo----\n" +
            "Selecione uma opcao\n" +          
            "\n" +
            "1 - Depositar\n" +
            "2 - Sacar\n" +
            "3 - Transferir\n" +
            "4 - Consultar saldo\n" +
            "5 - Alterar titular\n" +
            "6 - Extrato\n" +
            "7 - Sair");
        
        opcao = teclado.nextInt();
        switch(opcao){
            case 1: 
                //depositar
                
               System.out.print("Qual valor sera depositado? ");
               float valorDeposito = teclado.nextFloat();

               if (valorDeposito > 0) {
                   saldo += valorDeposito;
                   extrato += "Deposito: R$ " + valorDeposito + "\n";
                   System.out.println("Deposito realizado com sucesso.");
               } else {
                   System.out.println("Valor invalido.");
               }
                break;
                
            case 2: 
                //sacar
                
                System.out.print("Qual valor sera sacado? ");
                float valorSaque = teclado.nextFloat();

                if (valorSaque > 0 && valorSaque <= saldo) {
                    saldo -= valorSaque;
                    extrato += "Saque: R$ " + valorSaque + "\n";
                    System.out.println("Saque realizado.");
                } else {
                    System.out.println("Operacao invalida.");
                }

                break;
                
            case 3: 
                //transferir
                
                System.out.print("Qual valor sera transferido? ");
                float valorTransferencia = teclado.nextFloat();

                if (valorTransferencia > 0 && valorTransferencia <= saldo) {
                    saldo -= valorTransferencia;
                    extrato += "Transferencia: R$ " + valorTransferencia + "\n";
                    System.out.println("Transferencia realizada.");
                } else {
                    System.out.println("Operacao invalida.");
                }
                break;
                
            case 4: 
                //Consultar saldo
                
                System.out.printf("Saldo: R$ %.2f%n", saldo);
                break;
                
            case 5: 
                //Alterar titular
                
                teclado.nextLine();
                System.out.print("Novo titular: ");
                titular = teclado.nextLine();
                System.out.println("Titular alterado com sucesso.");
                break;
                
            case 6:
                //Extrato
                
                System.out.println("===== EXTRATO =====");
                System.out.println("Titular: " + titular);
                System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                System.out.println(extrato);
                break;
                
            case 7:
            System.out.println("Programa encerrado.");
            break;
            
            default:
                System.out.println("Opcao invalida.");
                break;
        }
        
     } while(opcao != 7);
     
     }
    
}
