public class Barco extends Viatura {

    private boolean temPiscina;

    public Barco() {
        super("Barco", 0, 0);
    }

    public boolean isTemPiscina() {
        return temPiscina;
    }

    public void setTemPiscina(boolean temPiscina) {
        this.temPiscina = temPiscina;
    }

    public void mostraInfo() {
        System.out.println("Informações do Carro: ");
        System.out.println("\nNumero de rodas: " + getNumRodas());
        System.out.println("Tipo de carro: " + getTipoCarro());
        System.out.println("Velocidade Maxima: " + getVelMaxima());
        if (temPiscina) {
            System.out.println("Tem niggers :-) ");
        } else { 
            System.out.println("NAO tem niggers :-( ");
        }
    }

}