// Importação do reconhecimento de entrada peo teclado
import java.util.Scanner;
//Declaração da classe principal (método main)
public class Area {
    public static void main(String[] args) throws Exception {

        //Instanciamento da entrada pelo teclado
        Scanner entrada = new Scanner(System.in);

        //Declaração de variáveis
        double lado;
        double base;
        double altura;
        double resultado;

        //Opção escolhida
        int opcao;

        //Menu
        System.out.println("=== CÁLCULO DA ÁREA DE FIGURAS GEOMÉTICAS ===");
        System.out.println("=== Escolha o sólido no qual você deseja calcular a área ===");
        System.out.println("Digite 1 para calcular a área do quadrado ");
        System.out.println("Digite 2 para calcular a área do retângulo ");
        System.out.println("Digite 3 para calcular a área do triângulo (não equilátero) ");
        System.out.println("Digite 4 para calcular a diagonal do quadrado ");

        //Atribuição de valor pela entrada e limpeza de buffer
        opcao = entrada.nextInt();
        entrada.nextLine();

        //Estruturas condicionais e calculos matemáticos
        //Área do quadrado
        if (opcao == 1) {

            System.out.println("Informe a medida do lado do quadrado em centímetros: ");
            lado = entrada.nextDouble();
            resultado = lado*lado;
            System.out.println("A área é: " + resultado);
            System.out.println("Sistema encerrando....  Obrigado por utilizar!!!");
            
        }

        //Área do retângulo
        if (opcao == 2) {

            System.out.println("Informe a medida da base do retângulo em centímetros: ");
            base = entrada.nextDouble();
            System.out.println("Informe a medida da altura do retângulo em centímetros: ");
            altura = entrada.nextDouble();
            resultado = base*altura;
            System.out.println("A área é: " + resultado);
            System.out.println("Sistema encerrando....  Obrigado por utilizar!!!");
            
        }

        //Área do triângulo
        if (opcao == 3) {

            System.out.println("Informe a medida da base do triângulo (não equilátero) em centímetros: ");
            base = entrada.nextDouble();
            System.out.println("Informe a medida da altura do triângulo (não equilátero) em centímetros: ");
            altura = entrada.nextDouble();
            resultado = (base*altura)/2;
            System.out.println("A área é: " + resultado);
            System.out.println("Sistema encerrando....  Obrigado por utilizar!!!");
            
        }

        //Diagonal do quadrado
        if (opcao == 4) {

            System.out.println("Informe a medida do lado do quadrado em centímetros: ");
            lado = entrada.nextDouble();
            resultado = lado*Math.sqrt(2);
            System.out.println("A área é: " + resultado);
            System.out.println("Sistema encerrando....  Obrigado por utilizar!!!");
            
        }

        



        //Encerraento da entrada
        entrada.close();
        
    }
}
