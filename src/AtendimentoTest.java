public class AtendimentoTest {

    private static int passou = 0;
    private static int falhou = 0;

    public static void main(String[] args) {
        deveIniciarAtendimentoAgendado();
        deveCancelarAtendimentoAgendado();
        deveFinalizarAtendimentoEmAndamento();
        naoDeveFinalizarAtendimentoAgendado();
        naoDeveCancelarAtendimentoEmAndamento();
        naoDeveCancelarAtendimentoFinalizado();
        naoDeveIniciarAtendimentoJaFinalizado();
        deveAplicarDescontoAnimalAdotado();
        naoDeveAplicarDescontoAnimalNaoAdotado();

        System.out.println("\nResultado: " + passou + " passou(aram), " + falhou + " falhou(aram).");
    }

    // Mudanças válidas

    static void deveIniciarAtendimentoAgendado() {
        Atendimento a = novo();
        a.iniciar();
        assertEquals("deveIniciarAtendimentoAgendado", "EmAtendimento", a.getSituacao().getNome());
    }

    static void deveCancelarAtendimentoAgendado() {
        Atendimento a = novo();
        a.cancelar();
        assertEquals("deveCancelarAtendimentoAgendado", "Cancelado", a.getSituacao().getNome());
    }

    static void deveFinalizarAtendimentoEmAndamento() {
        Atendimento a = novo();
        a.iniciar();
        a.finalizar();
        assertEquals("deveFinalizarAtendimentoEmAndamento", "Finalizado", a.getSituacao().getNome());
    }

    // Mudanças inválidas

    static void naoDeveFinalizarAtendimentoAgendado() {
        Atendimento a = novo();
        assertThrows("naoDeveFinalizarAtendimentoAgendado", () -> a.finalizar());
    }

    static void naoDeveCancelarAtendimentoEmAndamento() {
        Atendimento a = novo();
        a.iniciar();
        assertThrows("naoDeveCancelarAtendimentoEmAndamento", () -> a.cancelar());
    }

    static void naoDeveCancelarAtendimentoFinalizado() {
        Atendimento a = novo();
        a.iniciar();
        a.finalizar();
        assertThrows("naoDeveCancelarAtendimentoFinalizado", () -> a.cancelar());
    }

    static void naoDeveIniciarAtendimentoJaFinalizado() {
        Atendimento a = novo();
        a.iniciar();
        a.finalizar();
        assertThrows("naoDeveIniciarAtendimentoJaFinalizado", () -> a.iniciar());
    }

    static void deveAplicarDescontoAnimalAdotado() {
        Tutor tutor = new Tutor("Maria Silva", "11999990000", "maria@email.com");
        Animal animal = new Animal("Rex", "Cachorro", "Labrador", tutor, true);
        Veterinario vet = new Veterinario("Dr. Carlos", "CRMV-12345");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento a = new Atendimento(animal, servico);
        assertEquals("deveAplicarDescontoAnimalAdotado", "135.0", String.valueOf(a.calcularValorFinal()));
    }

    static void naoDeveAplicarDescontoAnimalNaoAdotado() {
        Atendimento a = novo();
        assertEquals("naoDeveAplicarDescontoAnimalNaoAdotado", "150.0", String.valueOf(a.calcularValorFinal()));
    }

    static Atendimento novo() {
        Tutor tutor = new Tutor("Maria Silva", "11999990000", "maria@email.com");
        Animal animal = new Animal("Rex", "Cachorro", "Labrador", tutor, false);
        Veterinario vet = new Veterinario("Dr. Carlos", "CRMV-12345");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        return new Atendimento(animal, servico);
    }

    static void assertEquals(String teste, String esperado, String atual) {
        if (esperado.equals(atual)) {
            System.out.println("[PASSOU] " + teste);
            passou++;
        } else {
            System.out.println("[FALHOU] " + teste + " → esperado: " + esperado + ", obtido: " + atual);
            falhou++;
        }
    }

    static void assertThrows(String teste, Runnable acao) {
        try {
            acao.run();
            System.out.println("[FALHOU] " + teste + " → esperava IllegalStateException, mas não lançou.");
            falhou++;
        } catch (IllegalStateException e) {
            System.out.println("[PASSOU] " + teste + " → " + e.getMessage());
            passou++;
        }
    }
}
