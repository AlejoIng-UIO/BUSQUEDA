public class Paquete {
    private int numTrack;
    private float peso;
    private String origen;
    private String destino;
    private String destinatario;
    private String estado;

    public Paquete(int numTrack, float peso, String origen, String destino, String destinatario) {
        this.numTrack = numTrack;
        this.peso = peso;
        this.origen = origen;
        this.destino = destino;
        this.destinatario = destinatario;
        estado="Registrado";
    }

    public int getNumTrack() {
        return numTrack;
    }

    @Override
    public String toString() {
        return "Paquete " +
                "numTrack=" + numTrack +
                ", peso=" + peso +
                ", origen= " + origen +
                ", destino= " + destino +
                ", destinatario= " + destinatario +
                ", estado= " + estado + "\n" ;
    }
}
