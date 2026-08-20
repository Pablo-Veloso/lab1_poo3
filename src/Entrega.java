public class Entrega {

    private int id;
    private int caminhaoId;
    private int cargaId;
    private String dataEntrega;
    private String observacoes;

    public Entrega(int id, int caminhaoId, int cargaId, String dataEntrega, String observacoes) {
        this.id = id;
        this.caminhaoId = caminhaoId;
        this.cargaId = cargaId;
        this.dataEntrega = dataEntrega;
        this.observacoes = observacoes;
    }

    public int getId() { return id; }
    public int getCaminhaoId() { return caminhaoId; }
    public int getCargaId() { return cargaId; }
    public String getDataEntrega() { return dataEntrega; }
    public String getObservacoes() { return observacoes; }
}
