public class Animal {
    private String nome;
    private String especie;
    private String raca;
    private Tutor tutor;
    private boolean adotado;

    public Animal(String nome, String especie, String raca, Tutor tutor, boolean adotado) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.tutor = tutor;
        this.adotado = adotado;
    }

    public Tutor getTutor()    { return tutor; }
    public String getNome()    { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca()    { return raca; }
    public boolean isAdotado() { return adotado; }
}
