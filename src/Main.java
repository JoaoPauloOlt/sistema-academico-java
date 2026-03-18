import model.*;
import enums.Sexo;
import service.AlunoService;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        AlunoService service = new AlunoService();

        Aluno a1 = new Aluno("Cláudio", 16, Sexo.MASCULINO, 1010, "Informática");
        System.out.println(a1.pagarMensal());
        service.matricular(a1);

        Bolsista b1 = new Bolsista("Mario", 20, Sexo.MASCULINO, 2020, "Engenharia", 50);
        System.out.println(b1.pagarMensal());

        Professor p1 = new Professor("Mariana", 38, Sexo.FEMININO, "Dados", new BigDecimal("3000"));
        p1.receberAumento(new BigDecimal("500"));
        System.out.println(p1);

        Tecnico t1 = new Tecnico("Fabio", 23, Sexo.MASCULINO, 3030, "TI", 999);
        t1.praticar();

        Visitante v1 = new Visitante("Pedro", 18, Sexo.MASCULINO);
        System.out.println(v1);

    }
}