public class MainFilme {
    public static void main(String[] args) {
        Filme filme = new Filme("Planeta dos macacos", "Stiven Spilberg", 180);
        Filme filme2 = new Filme("Dracula");

        filme.mostrarInfo();

        System.out.println();

        filme2.mostrarInfo();
    }
}
