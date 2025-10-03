package ucb.estudo.escolademusica;

public class Saxofone extends InstrumentoMusical 
{
    private String tipo;

    public Saxofone(String nome, String material, String tipo) 
    {
        super(nome, material);
        this.tipo = tipo;
    }

    @Override
    public void tocar() 
    {
        System.out.println("Tocando Jazz com um " + getNome() + " do tipo " + tipo);
        System.out.println("Melodia de saxofone suave.");
    }

    @Override
    public void afinar() 
    {
        super.afinar();
        System.out.println("Ajustando as chaves do saxofone de tipo: " + tipo);
    }

    @Override
    public void mostrarInfo()
    {
        System.out.println("Informações do Saxofone");
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo);
    }

    public String getTipo() 
    {
        return tipo;
    }
}
