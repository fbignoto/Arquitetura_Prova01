public class Animal {
    private String nome;
    private String especie;
    private String raca;
    private Tutor tutor;
    // private Boolean adotado; (extra)

    public Animal(String nome, String especie, String raca,  Tutor tutor) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.tutor = tutor;
    }

    public Tutor getTutor() {return tutor;}
    public String getNome()    { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca()    { return raca; }
}
