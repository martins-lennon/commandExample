public class DesligarTelevisaoCommand implements Comando {
    private final Televisao televisao;

    public DesligarTelevisaoCommand(Televisao televisao) {
        this.televisao = televisao;
    }

    @Override
    public void executar() {
        televisao.desligar();
    }
}
