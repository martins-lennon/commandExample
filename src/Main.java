//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Televisao televisao = new Televisao();

        LigarTelevisaoCommand ligarCommand =
                new LigarTelevisaoCommand(televisao);

        DesligarTelevisaoCommand desligarCommand =
                new DesligarTelevisaoCommand(televisao);

        AumentarVolumeCommand aumentarVolumeCommand =
                new AumentarVolumeCommand(televisao);

        ControleRemoto controleRemoto = new ControleRemoto();

        controleRemoto.setComando(ligarCommand);
        controleRemoto.pressionarBotao();

        controleRemoto.setComando(aumentarVolumeCommand);
        controleRemoto.pressionarBotao();

        controleRemoto.setComando(desligarCommand);
        controleRemoto.pressionarBotao();
    }
}