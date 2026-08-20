import java.util.List;

public class Caminhao {

    private int id;
    private String placa;
    private String modelo;
    private double capacidadeKg;
    private double pesoAtualKg;
    private List<Integer> cargaIds;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getCapacidadeKg() { return capacidadeKg; }
    public void setCapacidadeKg(double capacidadeKg) { this.capacidadeKg = capacidadeKg; }

    public double getPesoAtualKg() { return pesoAtualKg; }
    public void setPesoAtualKg(double pesoAtualKg) { this.pesoAtualKg = pesoAtualKg; }

    public List<Integer> getCargaIds() { return cargaIds; }
    public void setCargaIds(List<Integer> cargaIds) { this.cargaIds = cargaIds; }
    
    public boolean suportaCarga(double pesoKg) {
        return (this.pesoAtualKg + pesoKg) <= this.capacidadeKg;
    }

    public void adicionarCarga(int cargaId, double pesoKg) {
        this.cargaIds.add(cargaId);
        this.pesoAtualKg += pesoKg;
    }
}
