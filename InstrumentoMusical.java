package ucb.estudo.escolademusica;

public abstract class InstrumentoMusical  
{
    private String nome;
    private String material;

    public InstrumentoMusical(String nome, String material) 
    {
        this.nome = nome;
        this.material = material;
    }

    public String getNome() 
    {
        return nome;
    }

    public String getMaterial() 
    {
        return material;
    }

    public abstract void tocar();

    public void afinar()
    {
        System.out.println("Afinando o instrumento: " + nome);
    }

    public void mostrarInfo()
    {
        System.out.println("Nome: " + nome);
        System.out.println("Material: " + material);
    }
}
