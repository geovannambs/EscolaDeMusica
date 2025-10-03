package ucb.estudo.escolademusica;

public class EscolaMusica 
{
    public static void main(String[] args) 
    {
        InstrumentoMusical[] banda = new InstrumentoMusical[4];

        banda[0] = new Violao("Violão", "Madeira", 6);
        banda[1] = new Piano("Piano", "Madeira", 88);
        banda[2] = new Bateria("Bateria", "Metal", 5);
        banda[3] = new Saxofone("Saxofone", "Metal", "Acústico");

        EscolaMusica orquestra = new EscolaMusica();
        orquestra.apresentarBanda(banda);
    }

    public void apresentarBanda(InstrumentoMusical[] banda)
    {
        System.out.println("A banda vai começar a tocar");

        System.out.println("Afinando instrumentos");
        for(InstrumentoMusical instrumento : banda)
        {
            instrumento.afinar();
        }

        System.out.println("\nMostrando informações dos instrumentos:");

        for(InstrumentoMusical instrumento : banda)
        {
            instrumento.mostrarInfo();
            System.out.println();
        }

        System.out.println("Tocando instrumentos:");
        for(InstrumentoMusical instrumento : banda) 
        {
            instrumento.tocar();
            System.out.println();
        }
    }
}
