public class Main {

    public static void main(String[] args) {
        SistemaLogistica sistema = new SistemaLogistica();

        sistema.cadastrarCaminhao("ABC-1234", "Volvo FH 460", 15000);
        sistema.cadastrarCaminhao("DEF-5678", "Scania R450", 18000);

        sistema.cadastrarCarga("Eletronicos", 800, "Sao Paulo", "Belo Horizonte");
        sistema.cadastrarCarga("Alimentos frigorificados", 3000, "Campinas", "Rio de Janeiro");
        sistema.cadastrarCarga("Pecas automotivas", 1200, "Sao Paulo", "Curitiba");

        sistema.atribuirCarga(1, 1);
        sistema.atribuirCarga(1, 3);
        sistema.atribuirCarga(2, 2);

        // BUG demonstrado: aceita qualquer String como status
        sistema.atualizarStatusCarga(1, "QUALQUER_ESTADO");
        sistema.atualizarStatusCarga(1, "ENTREGUE");

        System.out.println("\nRota otima caminhao 1: " + sistema.calcularRotaOtima(1));
        System.out.println("Rota otima caminhao 2: " + sistema.calcularRotaOtima(2));

        // Testando cancelamento com remocao de carga corrigida
        System.out.println("\nCargas antes do cancelamento: " + sistema.buscarCaminhao(1).getCargaIds().size());
        sistema.cancelarEntrega(1, 3);
        System.out.println("Cargas apos cancelamento (agora e 1): "
                + sistema.buscarCaminhao(1).getCargaIds().size());

        sistema.gerarEstatisticas();
        sistema.salvarEmArquivo("logistica_dados.txt");

        // Instanciando Entrega com o construtor refatorado
        Entrega e = new Entrega(1, "ABC-1234", 1, "2024-06-15");
        System.out.println("\nEntrega " + e.getId() + " | Caminhao " + e.getCaminhaoPlaca()
                + " | Carga " + e.getCargaId() + " | Data: " + e.getDataInicio());
    }
}