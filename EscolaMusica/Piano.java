package ucb.estudo.escolademusica;

public class Piano extends InstrumentoMusical
{
    private int numeroDeTeclas;

    public Piano(String nome, String material, int numeroDeTeclas) 
    {
        super(nome, material);
        this.numeroDeTeclas = numeroDeTeclas;
    }

    @Override
    public void tocar() 
    {
        System.out.println("Tocando uma melodia clássica no " + getNome() + " com " + numeroDeTeclas + " teclas.");
        System.out.println("Som ressonante do piano.");
    }

    @Override
    public void afinar() 
    {
        super.afinar();
        System.out.println("Ajustando as cordas internas do piano com " + numeroDeTeclas + " teclas.");
    }

    @Override
    public void mostrarInfo()
    {
        System.out.println("Informações do Piano");
        super.mostrarInfo();
        System.out.println("Número de teclas: " + numeroDeTeclas);
    }
}
