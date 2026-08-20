public class Entrega {

    private int id;
    private String caminhaoPlaca;
    private int cargaId;
    private String dataInicio;
    private String status;

    // Construtor simplificado (Long Parameter List corrigido)
    public Entrega(int id, String caminhaoPlaca, int cargaId, String dataInicio) {
        this.id = id;
        this.caminhaoPlaca = caminhaoPlaca;
        this.cargaId = cargaId;
        this.dataInicio = dataInicio;
        this.status = "PENDENTE"; // Inicialização padrão
    }

    public int getId() { return id; }
    public String getCaminhaoPlaca() { return caminhaoPlaca; }
    public int getCargaId() { return cargaId; }
    public String getDataInicio() { return dataInicio; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}