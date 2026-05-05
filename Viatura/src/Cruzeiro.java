public class Cruzeiro extends Barco {
    private int NumQuartos;
    private int NumPisos;
    private String NomeBarco;

    public Cruzeiro() {
    }

    public Cruzeiro(int numQuartos, int numPisos, String nomeBarco) {
        this.NumQuartos = numQuartos;
        this.NumPisos = numPisos;
        this.NomeBarco = nomeBarco;
    }

    public int getNumQuartos() {
        return NumQuartos;
    }

    public void setNumQuartos(int numQuartos) {
        NumQuartos = numQuartos;
    }

    public int getNumPisos() {
        return NumPisos;
    }

    public void setNumPisos(int numPisos) {
        NumPisos = numPisos;
    }

    public String getNomeBarco() {
        return NomeBarco;
    }

    public void setNomeBarco(String nomeBarco) {
        NomeBarco = nomeBarco;
    }

    public void mostraInfoCruzeiro() {
        super.mostraInfo();
        System.out.println("Informações do Cruzeiro: ");
        System.out.println("\nNumero de Quartos: " + NumQuartos);
        System.out.println("Numero de Pisos " + NumPisos);
        System.out.println("Nome do Barco " + NomeBarco);
    }

}
