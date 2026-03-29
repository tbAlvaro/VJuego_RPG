package componentes;

public class componente {

    // Aquí declaro las variables
    protected String nombre;
    protected int consumoEnergia;
    protected String peso;
    protected int nivelMejora;

    public componente(String nombre, int consumoEnergia , String peso, int nivelMejora)
    {
        this.nombre = nombre;
        this.consumoEnergia = consumoEnergia;
        this.peso = peso;
        this.nivelMejora = 0;
    }

    public abstract void activar(Nave nave);

    public void activar()
    {
        if (nivelMejora < 3)
        {
            nivelMejora++;
        }
    }
}
