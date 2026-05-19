public class CanceladoState implements SituacaoAtendimento {

    @Override
    public void iniciar(Atendimento a) {
        throw new IllegalStateException("Atendimento cancelado não pode ser reiniciado.");
    }

    @Override
    public void finalizar(Atendimento a) {
        throw new IllegalStateException("Atendimento cancelado não pode ser finalizado.");
    }

    @Override
    public void cancelar(Atendimento a) {
        throw new IllegalStateException("Atendimento já está cancelado.");
    }

    @Override
    public String getNome() { return "Cancelado"; }
}
