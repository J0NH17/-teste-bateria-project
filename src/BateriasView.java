
import java.util.Scanner;

public class BateriasView {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Bateria bt = new Bateria();

        System.out.println("veja a bateria ! \n");

        int op = 0;
        do {
            tabela();
            op = s.nextInt();
            op =ops(op, bt);
        } while (op != 5);
        
        s.close();
    }

    public static void tabela() {

        System.out.print("_______________bateria_____________\n"
                + "1. ver status da bateria\n"
                + "2. carregar bateria \n"
                + "3. usar bateria \n"
                + "4. segredo...\n"
                + "5. sair \n"
                + "__________________________________\n");

    }
    // objts podem nos parametros só colocar qual obj e um nome pra ele ! 
    //chamei de AA pq é tamanho de pilhas fica facíl de lembrar ... eu espero que sim ! （￣︶￣）↗　
   
    public static int ops(int op,Bateria aa){
        switch (op) {
            case 1:
                System.out.println(aa.status()+"\n");
                break;
            case 2:
                aa.carregar();
                break;
            case 3:
                aa.usar();
                break;
            case 4:
                if (aa.getNivel()>50){
                    System.out.println(" ⚡ ! VOCÊ TOMOU UM CHOQUE ! ⚡ \n");
                    return op =5;
                
                }else{
                System.out.println("Você colocou a lingua na bateria para testar e tomou um leve choque  ! \n"
                        + "isso é perigoso! ,não faça isso denovo (ㆆ_ㆆ) ");
                break;
                }
            case 5:
                System.out.println("Programa encerrado ! obrigado por testar （￣︶￣）↗　 ");
                break;
            default:
                System.out.println("Opção inválida! (╬▔皿▔)╯ ");
             
        }
         return op; 
    
    }
}
