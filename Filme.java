public class Filme {
    String titulo, diretor;
    int minutos;

    public Filme(String titulo, String diretor, int minutos){
        this.titulo = titulo;
        this.diretor = diretor;
        this.minutos = minutos;
    }

    public Filme(String titulo){
        this.titulo = titulo;
        this.diretor = "Diretor Desconhecido";
        this.minutos = 120;
    }

    public void mostrarInfo(){
        System.out.println("Titulo: " + titulo + "\nDiretor: " + diretor + "\nMinutos: " + minutos);
    }
}
