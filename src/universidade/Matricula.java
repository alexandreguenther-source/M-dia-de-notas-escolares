package universidade;

public class Matricula {
    private String nome;
    private String disciplina;
    private double n1, n2, n3;

    public Matricula(String nome, String disciplina, double n1, double n2, double n3) {
        this.nome = nome;
        this.disciplina = disciplina;
        setN1(n1);
        setN2(n2);
        setN3(n3);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    public double getN3() {
        return n3;
    }

    public double mediaAritmetrica() {
        return (n1 + n2 + n3) / 3;
    }

    public double mediaPonderada(double ps1, double ps2, double ps3) {
        double somaDosPesos = ps1 + ps2 + ps3;
        return (n1 * ps1 + n2 * ps2 + n3 * ps3) / somaDosPesos;
    }

    public void setN1(double n1) {
        if (n1 < 0) {
            this.n1 = 0;
        } else if (n1 > 10) {
            this.n1 = 10;
        } else {
            this.n1 = n1;
        }

    }

    public void setN2(double n2) {
        if (n2 < 0) {
            this.n2 = 0;
        } else if (n2 > 10) {
            this.n2 = 10;
        } else {
            this.n2 = n2;
        }
    }

    public void setN3(double n3) {
        if (n3 < 0) {
            this.n3 = 0;
        } else if (n3 > 10) {
            this.n3 = 10;
        } else {
            this.n3 = n3;
        }
    }
    public String toString(){
        return String.format("Nome: %s%nDisciplina: %s%nMédia Aritmétrica: %.2f%nMédia Ponderada: %.2f%n%s ",nome,disciplina,mediaAritmetrica(),mediaPonderada(3,3,4),resultadoFinal(6.0));
    }
    public String resultadoFinal(double mediaMinima){
        double media = mediaPonderada(3,3,4);
        if(media >= mediaMinima){
            return "Situação: Aprovado";
        }else{
            return "Situação: Reprovado";
        }
    }

}

