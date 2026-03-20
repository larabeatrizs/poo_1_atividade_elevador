public class Main {
    public static void main(String[] args) {

        Elevador elevador = new Elevador(5);

        elevador.abrirPorta();
        elevador.subir(); // não pode
        elevador.fecharPorta();

        elevador.subir();
        elevador.subir();
        elevador.mostrarAndar();

        elevador.descer();
        elevador.mostrarAndar();

        elevador.mostrarPorta();
    }
}