public class Atendimento {
    private Animal animal;
    private ServicoVeterinario servico;
    private SituacaoAtendimento situacao;

    public Atendimento(Animal animal, ServicoVeterinario servico) {
        this.animal = animal;
        this.servico = servico;
        this.situacao = new AgendadoState();
    }

    public void iniciar()   { situacao.iniciar(this); }
    public void finalizar() { situacao.finalizar(this); }
    public void cancelar()  { situacao.cancelar(this); }

    public void setSituacao(SituacaoAtendimento situacao) { this.situacao = situacao; }
    public SituacaoAtendimento getSituacao()              { return situacao; }

    public double calcularValorFinal() {
        double valor = servico.getValorBase();
        if (animal.isAdotado()) valor *= 0.90;
        return valor;
    }

    public Tutor getTutor()                { return animal.getTutor(); }
    public Animal getAnimal()              { return animal; }
    public ServicoVeterinario getServico() { return servico; }
}
