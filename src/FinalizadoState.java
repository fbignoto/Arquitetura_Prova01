public class FinalizadoState implements SituacaoAtendimento {

    @Override
    public void iniciar(Atendimento a) {
        throw new IllegalStateException("Atendimento já finalizado.");
    }

    @Override
    public void finalizar(Atendimento a) {
        throw new IllegalStateException("Atendimento já finalizado.");
    }

    @Override
    public void cancelar(Atendimento a) {
        throw new IllegalStateException("Não é possível cancelar um atendimento finalizado.");
    }

    @Override
    public String getNome() { return "Finalizado"; }
}
