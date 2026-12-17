
import java.util.Scanner;

public class StudentInfo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("What is your name?");
        String nome = sc.nextLine();

        System.out.println("Idade?");
        int idade = sc.nextInt();
        sc.nextLine();

        System.out.println("Curso?");
        String curso = sc.nextLine();

        System.out.println("Ano academico:");
        int anoAcademico = sc.nextInt();

        System.out.println("\n--- DADOS DO ESTUDANTE ---");

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println("Ano: " + anoAcademico);

        sc.close();
    }
}
