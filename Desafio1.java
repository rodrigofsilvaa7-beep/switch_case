
import java.util.Scanner;

public class Desafio1 {
    public static void main(String[] args) {

        System.out.println("======= Tipos de golpes do Sistema Fincaneiro listados pelo Banco do Brasil ======");
        System.out.println("1. Atuação do Banco Central na prevenção de golpes e fraudes");
        System.out.println("2. Dicas gerais para evitar golpes");
        System.out.println("3. Vítima fez um Pix e caiu em um golpe");
        System.out.println("4. Vítima do golpe do \"presente\"");
        System.out.println("5. Vítima fez uma TED e caiu em um golpe");
        System.out.println("6. Vítima fez compra com cartão e caiu em golpe");
        System.out.println("7. Vítima pagou um boleto e caiu em um golpe");
        System.out.println("8. Banco do golpista detecta que não há dinheiro na conta dele");
        System.out.println("9. Vítima não reconhece uma compra com seu cartão");
        System.out.println("10. Vítima não reconhece uma compra em maquininha de cartão");
        System.out.println("11. Vítima caiu no golpe do falso entregador/motoboy");
        System.out.println("12. Cuidado com ligações de falsas centrais de atendimento");
        System.out.println("13. Golpes envolvendo Valores a Receber");
        System.out.println("14. Medidas para evitar golpes envolvendo empréstimo");
        System.out.println("15. Golpes envolvendo o nome do Banco Central");
        System.out.println("16. Golpes envolvendo mensagem Swift ou títulos do Tesouro");
        System.out.println("17. Golpes contra prefeituras");
        System.out.println("18. Golpes envolvendo o Meu BC");
        System.out.println("====== Escolha uma opcao ======");

        java.util.Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um Numero: ");

        int menu = entrada.nextInt();

        switch (menu) {
            case 1:
                System.out.println("Você escolheu opcao 1. Atuação do Banco Central na prevenção de golpes e fraudes");

                System.out.println("O Banco Central atua criando regras e fiscalizando instituições para prevenir fraudes.");


                break;
            case 2:
                System.out.println("Você escolheu o 2. Dicas gerais para evitar golpes");

                System.out.println("Dicas: desconfie de links, não passe senhas e sempre confirme contatos oficiais.");

                break;


            case 3:
                System.out.println("Você escolheu o 3. Vítima fez um Pix e caiu em um golpe");

                System.out.println("Golpe do Pix: golpistas se passam por conhecidos ou empresas pedindo transferências rápidas.");


                break;

            case 4:
                System.out.println("Você escolheu o 4. Vítima do golpe do \"presente\"");

                System.out.println("Golpe do presente: vítima paga taxas ou impostos para receber algo que nunca chega.");


                break;

            case 5:
                System.out.println("Você escolheu o 5. Vítima fez uma TED e caiu em um golpe\"");

                System.out.println("TED fraudulenta: falsificação de comprovantes para enganar vítimas.");


                break;

            case 6:
                System.out.println("Você escolheu o 6. Vítima fez compra com cartão e caiu em golpe");

                System.out.println("Golpe no cartão: clonagem ou uso indevido em compras online ou físicas.");


                break;

            case 7:
                System.out.println("Você escolheu o 7. Vítima pagou um boleto e caiu em um golpe");

                        System.out.println("Golpe do boleto: boletos falsos enviados por e-mail ou WhatsApp.");


                break;

            case 8:
                System.out.println("Você escolheu o 8. Banco do golpista detecta que não há dinheiro na conta dele");

                System.out.println("Conta fantasma: depósito em contas sem saldo do golpista.");


                break;

            case 9:
                System.out.println("Você escolheu o 9. Vítima não reconhece uma compra com seu cartão");

                System.out.println("Compras não reconhecidas no cartão: uso fraudulento dos dados.");


                break;

            case 10:
                System.out.println("Você escolheu o 10. Vítima não reconhece uma compra em maquininha de cartão");

                System.out.println("Clonagem de máquinas de cartão em estabelecimentos.");


                break;

            case 11:
                System.out.println("Você escolheu o 11. Vítima caiu no golpe do falso entregador/motoboy");

                System.out.println("Golpe do motoboy: falsos entregadores recolhem cartões das vítimas.");


                break;

            case 12:
                System.out.println("Você escolheu o 12. Cuidado com ligações de falsas centrais de atendimento");

                System.out.println("Ligações falsas de centrais: pedem dados pessoais ou senhas.");


                break;

            case 13:
                System.out.println("Você escolheu o 13. Golpes envolvendo Valores a Receber");

                System.out.println("Golpe dos Valores a Receber: páginas falsas prometendo liberar valores.");


                break;
            case 14:
                System.out.println("Você escolheu o 14. Medidas para evitar golpes envolvendo empréstimo");

                System.out.println("Empréstimos falsos: pedem adiantamento para liberar valores.");


                break;
            case 15:
                System.out.println("Você escolheu o 15. Golpes envolvendo o nome do Banco Central");

                System.out.println("Uso indevido do nome do Banco Central para aplicar fraudes.");


                break;
            case 16:
                System.out.println("Você escolheu o 16. Golpes envolvendo mensagem Swift ou títulos do Tesouro");

                System.out.println("Mensagens falsas sobre títulos do Tesouro ou Swift internacional.");


                break;
            case 17:
                System.out.println("Você escolheu o 17. Golpes contra prefeituras");

                System.out.println("Golpes que atingem prefeituras com falsas propostas de convênios.");


                break;
            case 18:
                System.out.println("Você escolheu o 18. Golpes envolvendo o Meu BC");

                System.out.println("Fraudes envolvendo o aplicativo Meu BC.a");


                break;


            default:
                System.out.println("Item de menu invalido");
        }

        entrada.close();
    }


}
