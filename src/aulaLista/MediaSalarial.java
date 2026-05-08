package aulaLista;

import java.util.Scanner;

public class MediaSalarial {

    //atributos
    private float[] salarios; //lista
    private Scanner input; //Scanner

    //construtor
    public MediaSalarial(int tamanho) {
        salarios = new float[tamanho]; //instanciando o array
        input = new Scanner(System.in); //criando o Scanner
    }

    //métodos operacionais (lógica)
    public void preencherLista() {
        System.out.println("*-- Preenchendo a Lista de Salários --*");
        for(int i=0; i < salarios.length; i++) {
            System.out.println(i+1 + "°. salário: R$ ");
            salarios[i] = input.nextFloat();
        }
    }

    public void imprimirSalarios() {
        System.out.println("*-- Imprimindo os salários --*");
        System.out.println("Lista: " + salarios);

        for(int i=0; i<salarios.length; i++) {
            System.out.printf("Salário: R$ %.2f \n", salarios[i]);
        }
    }

    public float calcularMediaSalarial() {
        System.out.println("*-- Calculando a média salarial -*");
        float media, soma = 0;
        for(int i=0; i<salarios.length; i++) {
            soma += salarios[i];
        }
        media = soma / salarios.length;
        return media;
    }

    //método para imprimir os salários abaixo da média
    public void imprimirSalariosAbaixoMedia(float media) {
        System.out.println("*-- Salários Abaixo da Média --*");

        for(int i=0; i<salarios.length; i++) {
            if(salarios[i] < media) {
                System.out.println("Salário: R$ " + salarios[i]);
            }
        }
    }

    // método para imprimir a quantidade de salário abaixo da média

    public int quantidadeAbaixoMedia(float media) {
        System.out.println("*-- Quantidade Abaixo da Média --*");

        int contador = 0;
        for(int i=0; i<salarios.length; i++) {
            if (salarios[i] < media) {
                contador++;
            }
        }
        return contador;
    }














    //TESTE
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Quantidade de salários: ");
        int quantidade = input.nextInt();

        MediaSalarial ms = new MediaSalarial(quantidade);

        ms.preencherLista();
        System.out.println("================================");
        ms.imprimirSalarios();
        System.out.println("================================");
        float media = ms.calcularMediaSalarial();
        System.out.printf("Média salarial: R$ %.2f\n", media);
        System.out.println("Quantidade: " + ms.quantidadeAbaixoMedia(media));
        ms.imprimirSalariosAbaixoMedia(media);
    }






}
