import java.util.ArrayList;
import java.util.Scanner;

public class projeto2 {
    
    public static void main(String[] args){

        try (Scanner sc = new Scanner(System.in)){

            ArrayList<String> nome_alunos = new ArrayList<>();
            ArrayList<Integer> matriculas = new ArrayList<>();
            ArrayList<Double> notas = new ArrayList<>();
            ArrayList<Double> medias = new ArrayList<>();

            System.out.print("\n===== SISTEMA DE NOTAS =====\n");

            System.out.print("\nDeseja cadastrar a nota de quantos alunos?\n");
            System.out.print("-> Resposta: ");
            int qt_alunos = sc.nextInt();

            for(int i = 0; i < qt_alunos; i++ ) {

                System.out.print("\nDigite o nome do " + (i + 1) + "º aluno: ");
                String nome_aluno = sc.next();

                System.out.print("\nDigite o sobrenome do aluno: ");
                String snome_aluno = sc.next();

                System.out.print("\nDigite a matrícula do aluno: ");
                int matricula_aluno = sc.nextInt();

                String nome_completo = nome_aluno + " " + snome_aluno;
                nome_alunos.add(nome_completo);
                matriculas.add(matricula_aluno);
                medias.add(.0);
            }

            System.out.print("\n===== LANÇAMENTO DE NOTAS =====\n");

            for (int i =0; i < nome_alunos.size(); i++) {

                System.out.print("\n[" + (i + 1) +"]- " + nome_alunos.get(i));
            }

            System.out.print("\nDigite o índice do aluno que deseja lançar as notas: ");
            int indice = sc.nextInt();

            int indice_aluno = indice - 1;

            if (indice_aluno >= 0 && indice_aluno < nome_alunos.size()) {

                System.out.print("\nLançando notas para: " + nome_alunos.get(indice_aluno));
                double soma_notas = 0;

                for (int n = 1; n <= 4; n++){

                    System.out.print ("\nDigite a " + n + "ª nota: ");
                    double nota = sc.nextDouble();
                    soma_notas += nota;
                }

                double media_final = soma_notas/4;
                medias.set(indice_aluno, media_final);

                System.out.print("\nNotas cadastradas com sucesso!\n");
                System.out.printf("Média de %s: %.1f\n", nome_alunos.get(indice_aluno), media_final);

                if (media_final >= 6){

                    System.out.printf("%s foi aprovada!", nome_alunos.get(indice_aluno));
                }
                else {

                    System.out.printf("%s foi reprovada!", nome_alunos.get(indice_aluno));
                }
             }
             else {

                System.out.print("\nNão foi possível cadastrar as notas ");
            }
        }
    }
}


