public class ClassificadorAluno {

    public String classificar(double notaFinal, double frequencia) {

        //Validando a nota
        if (notaFinal < 0 || notaFinal > 10) {
            throw new IllegalArgumentException("Nota inválida");
        }

        //Validando a frequência
        if (frequencia < 0 || frequencia > 100) {
            throw new IllegalArgumentException("Frequência inválida");
        }

        //Regras de classificação
        if (frequencia < 75) {
            return "Reprovado por frequência";
        }

        if (notaFinal >= 7) {
            return "Aprovado";
        }

        if (notaFinal >= 5) {
            return "Recuperação";
        }

        return "Reprovado por nota";
    }
}