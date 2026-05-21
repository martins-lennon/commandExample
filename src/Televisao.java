public class Televisao {
    private boolean ligada;
    private int volume = 10;

    public void ligar() {
        ligada = true;
        System.out.println("Televisão ligada.");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Televisão desligada.");
    }

    public void aumentarVolume() {
        if (!ligada) {
            System.out.println("Não é possível aumentar o volume. A televisão está desligada.");
            return;
        }

        volume++;
        System.out.println("Volume aumentado para: " + volume);
    }
}
