public class ServicoVeterinario {
    private String nome;
    private double valorBase;
    private Veterinario veterinario;

    public ServicoVeterinario(String nome, double valorBase, Veterinario veterinario) {
        this.nome = nome;
        this.valorBase = valorBase;
        this.veterinario = veterinario;
    }

    public String getNome()            { return nome; }
    public double getValorBase()       { return valorBase; }
    public Veterinario getVeterinario() { return veterinario; }

}
