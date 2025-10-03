package ucb.estudo.escolademusica;

public class Violao extends InstrumentoMusical
{
    private int numeroCordas;

    public Violao(String nome, String material, int numeroCordas) 
    {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() 
    {
        System.out.println("Tocando notas suaves no " + getNome() + " com " + numeroCordas + " cordas");
    }

    @Override
    public void afinar() 
    {
        super.afinar();
        System.out.println("Ajustando a tensão das " + numeroCordas + " cordas.");
    }

    @Override
    public void mostrarInfo()
    {
        System.out.println("Informações do Violão");
        super.mostrarInfo();
        System.out.println("Número de cordas: " + numeroCordas);
    }

    public int getNumeroCordas() 
    {
        return numeroCordas;
    }
}
