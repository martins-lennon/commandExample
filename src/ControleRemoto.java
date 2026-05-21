public class ControleRemoto {
    private Comando comando;

    public void setComando(Comando comando) {
        this.comando = comando;
    }

    public void pressionarBotao() {
        if (comando == null) {
            System.out.println("Nenhum comando configurado.");
            return;
        }

        comando.executar();
    }
}
