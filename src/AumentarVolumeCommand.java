public class AumentarVolumeCommand implements Comando {
    private final Televisao televisao;

    public AumentarVolumeCommand(Televisao televisao) {
        this.televisao = televisao;
    }

    @Override
    public void executar() {
        televisao.aumentarVolume();
    }
}
