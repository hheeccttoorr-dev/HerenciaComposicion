// Composición: una Bicicleta tiene dos ruedas
public class Bicicleta {

    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, double diametroDelantera, double diametroTrasera) {
        this.marca = marca;
        this.delantera = new Rueda(diametroDelantera);
        this.trasera = new Rueda(diametroTrasera);
    }

    public void mostrarInformacion() {
        System.out.println("Bicicleta " + marca + ", rueda delantera: " + delantera.getDiametro()
                + ", rueda trasera: " + trasera.getDiametro());
    }
}
