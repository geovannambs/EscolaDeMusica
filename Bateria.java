package ucb.estudo.escolademusica;

public class Bateria extends InstrumentoMusical
{
    private int numeroDePecas;

    public Bateria(String nome, String material, int numeroDePecas) 
    {
        super(nome, material);
        this.numeroDePecas = numeroDePecas;
    }

    @Override
    public void tocar() 
    {
        System.out.println("Tocando um ritmo animado na " + getNome() + " com " + numeroDePecas + " peças.");
        System.out.println("Batidas fortes e vibrantes da bateria.");
    }
    
    @Override
    public void afinar() 
    {
        super.afinar();
        System.out.println("Ajustando a tensão das peles da bateria com " + numeroDePecas + " peças.");
    }

    @Override
    public void mostrarInfo()
    {
        System.out.println("Informações da Bateria");
        super.mostrarInfo();
        System.out.println("Número de peças: " + numeroDePecas);
    }

    public int getNumeroDePecas() 
    {
        return numeroDePecas;
    }
}
