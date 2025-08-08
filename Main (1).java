public class Main {

    // Classe Turista com atributos nome e visitas
    static class Turista {
        String nome;
        int visitas;

        Turista(String nome, int visitas) {
            this.nome = nome;
            this.visitas = visitas;
        }
    }

    public static void main(String[] args) {
        // Criando um array com 5 objetos Turista
        Turista[] turistas = new Turista[5];
        turistas[0] = new Turista("Patricia", 2);
        turistas[1] = new Turista("Sarah", 5);
        turistas[2] = new Turista("Frazao", 1);
        turistas[3] = new Turista("Daniel", 4);
        turistas[4] = new Turista("Eduarda", 6);

        int somaVisitas = 0;

        System.out.println("Turistas com mais de 3 visitas:");
        for (int i = 0; i < turistas.length; i++) {
            somaVisitas += turistas[i].visitas;

            if (turistas[i].visitas > 3) {
                System.out.println(turistas[i].nome + " - " + turistas[i].visitas + " visitas");
            }
        }

        double mediaVisitas = (double) somaVisitas / turistas.length;
        System.out.printf("Média de visitas: %.2f\n", mediaVisitas);
    }
}