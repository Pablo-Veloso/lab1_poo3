import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Gerenciador central do sistema de logística e roteamento.
 * Responsável por: cadastro de caminhoes e cargas, calculo de rota,
 * atribuicao de entregas, estatisticas e persistencia.
 */
public class SistemaLogistica {

    private List<Caminhao> caminhoes;
    private List<Carga> cargas;
    private List<Entrega> entregas;

    public SistemaLogistica() {
        this.caminhoes = new ArrayList<>();
        this.cargas = new ArrayList<>();
        this.entregas = new ArrayList<>();
    }

    public void cadastrarCaminhao(String placa, String modelo, double capacidadeKg) {
        Caminhao c = new Caminhao();
        c.setId(caminhoes.size() + 1);
        c.setPlaca(placa);
        c.setModelo(modelo);
        c.setCapacidadeKg(capacidadeKg);
        c.setPesoAtualKg(0);
        c.setCargaIds(new ArrayList<>());
        caminhoes.add(c);
        System.out.println("Caminhao cadastrado: " + placa + " | " + modelo);
    }

    public void cadastrarCarga(String descricao, double pesoKg, String origem, String destino) {
        Carga c = new Carga();
        c.setId(cargas.size() + 1);
        c.setDescricao(descricao);
        c.setPesoKg(pesoKg);
        c.setOrigem(origem);
        c.setDestino(destino);
        c.setStatus("AGUARDANDO");
        cargas.add(c);
        System.out.println("Carga cadastrada: " + descricao + " (" + pesoKg + " kg)");
    }

    public void atribuirCarga(int caminhaoId, int cargaId) {
        Caminhao caminhao = buscarCaminhao(caminhaoId);
        Carga carga = buscarCarga(cargaId);
        if (caminhao == null || carga == null) {
            System.out.println("Caminhao ou carga nao encontrado.");
            return;
        }
        if (caminhao.getPesoAtualKg() + carga.getPesoKg() > caminhao.getCapacidadeKg()) {
            System.out.println("Capacidade excedida para caminhao " + caminhao.getPlaca());
            return;
        }
        // BUG: armazena apenas o ID inteiro da carga
        caminhao.getCargaIds().add(cargaId);
        caminhao.setPesoAtualKg(caminhao.getPesoAtualKg() + carga.getPesoKg());
        carga.setStatus("EM_TRANSITO");
        System.out.println("Carga " + cargaId + " atribuida ao caminhao " + caminhao.getPlaca());
    }

    /**
     * Calcula rota otima baseada em peso e destino.
     * BUG (Feature Envy): este metodo acessa diretamente os campos internos
     * de Caminhao e Carga para montar a logica de roteirizacao,
     * em vez de delegar o comportamento para os proprios objetos.
     * Todo o conhecimento sobre "quanto cabe" e "qual destino" fica aqui,
     * tornando esta classe dependente dos detalhes de outras.
     */
    public String calcularRotaOtima(int caminhaoId) {
        Caminhao caminhao = buscarCaminhao(caminhaoId);
        if (caminhao == null) return "Caminhao nao encontrado";

        double pesoTotal = 0;
        List<String> destinos = new ArrayList<>();

        for (int cargaId : caminhao.getCargaIds()) {
            Carga c = buscarCarga(cargaId);
            if (c != null) {
                pesoTotal += c.getPesoKg();
                if (!destinos.contains(c.getDestino())) {
                    destinos.add(c.getDestino());
                }
            }
        }

        if (destinos.isEmpty()) return "Sem cargas — sem rota";

        // Logica simplificada: ordena destinos por nome (nao por distancia real)
        String rota = String.join(" -> ", destinos);
        return caminhao.getPlaca() + " | Peso: " + pesoTotal + " kg | Rota: " + rota;
    }

    /**
     * Cancela uma entrega e libera o peso no caminhao.
     * BUG: nao remove a cargaId da lista do caminhao.
     *      O peso eh decrementado mas o ID permanece na lista,
     *      causando inconsistencia entre getCargaIds().size() e pesoAtualKg.
     */
    public void cancelarEntrega(int caminhaoId, int cargaId) {
        Caminhao caminhao = buscarCaminhao(caminhaoId);
        Carga carga = buscarCarga(cargaId);
        if (caminhao == null || carga == null) {
            System.out.println("Caminhao ou carga nao encontrado.");
            return;
        }
        // BUG: nao chama caminhao.getCargaIds().remove(...)
        caminhao.setPesoAtualKg(caminhao.getPesoAtualKg() - carga.getPesoKg());
        carga.setStatus("CANCELADA");
        System.out.println("Entrega cancelada: carga " + cargaId);
    }

    /**
     * Atualiza o status de uma carga.
     * BUG: aceita qualquer String — sem validacao de transicoes.
     */
    public void atualizarStatusCarga(int cargaId, String novoStatus) {
        Carga carga = buscarCarga(cargaId);
        if (carga == null) {
            System.out.println("Carga nao encontrada.");
            return;
        }
        carga.setStatus(novoStatus);
        System.out.println("Status da carga " + cargaId + " -> " + novoStatus);
    }

    public void gerarEstatisticas() {
        System.out.println("\n=== Estatisticas de Logistica ===");
        for (Caminhao c : caminhoes) {
            System.out.printf("Caminhao: %-10s | Cargas: %2d | Peso: %,.1f / %,.1f kg%n",
                    c.getPlaca(), c.getCargaIds().size(),
                    c.getPesoAtualKg(), c.getCapacidadeKg());
        }
    }

    public void salvarEmArquivo(String caminho) {
        try (FileWriter fw = new FileWriter(caminho)) {
            for (Caminhao c : caminhoes) {
                fw.write(c.getPlaca() + " | " + c.getPesoAtualKg() + " kg\n");
            }
            System.out.println("Dados salvos em: " + caminho);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public Caminhao buscarCaminhao(int id) {
        for (Caminhao c : caminhoes) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public Carga buscarCarga(int id) {
        for (Carga c : cargas) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public List<Caminhao> getCaminhoes() { return caminhoes; }
    public List<Carga> getCargas() { return cargas; }
    public List<Entrega> getEntregas() { return entregas; }
}
