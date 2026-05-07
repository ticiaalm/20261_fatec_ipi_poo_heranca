public class TesteComHeranca {
    public static void main(String[] args) {
        AlunoDeGraduacao a = new AlunoDeGraduacao();
        a.nota1 = 10;
        a.nome = "João";
        System.out.printf("%s tirou %.2f\n", a.nome, a.nota1);
    }
}