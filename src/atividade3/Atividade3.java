package atividade3;
import java.util.Scanner;
public class Atividade3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pet pet = new Pet();

        //CADASTRO DO PET
        System.out.println("=== CADASTRO DO PET ===");
        System.out.print("Nome: ");
        pet.setNome(sc.nextLine());

        System.out.print("Especie: ");
        pet.setEspecie(sc.nextLine());

        System.out.print("Idade (anos): ");
        pet.setIdade(sc.nextInt());

        System.out.print("Peso (kg): ");
        pet.setPeso(sc.nextDouble());

        // Valores iniciais de status
        pet.setEnergia(50);
        pet.setFome(50);
        pet.setFelicidade(50);
        
        //limpa o buffer do Scanner
        sc.nextLine();

        //MENU PRINCIPAL
        int opcao;
        do {
            System.out.println("\n========= PET SHOP JAVA =========");
            System.out.println("1 - Mostrar ficha");
            System.out.println("2 - Alimentar");
            System.out.println("3 - Brincar");
            System.out.println("4 - Dormir");
            System.out.println("5 - Verificar estado");
            System.out.println("6 - Calcular banho");
            System.out.println("7 - Verificar saude");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    pet.mostrarFicha();
                    break;
                case 2:
                    pet.alimentar();
                    break;
                case 3:
                    pet.brincar();
                    break;
                case 4:
                    pet.dormir();
                    break;
                case 5:
                    pet.verificarEstado();
                    break;
                case 6:
                    pet.calcularBanho();
                    break;
                case 7:
                    pet.verificarSaude();
                    break;
                case 8:
                    System.out.println("Saindo do sistema... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 8);

        sc.close();
    }
}   
