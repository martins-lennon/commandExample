public class LigarTelevisaoCommand implements Comando{

    private final Televisao televisao;

    public LigarTelevisaoCommand(Televisao televisao) {
        this.televisao = televisao;
    }

    @Override
    public void executar() {
        televisao.ligar();
    }
}
