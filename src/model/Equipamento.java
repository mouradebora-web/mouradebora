package model;

public class Equipamento {

    private int id;
    private String patrimonio;
    private String descricao;
    private String fabricante;
    private Laboratorio laboratorio;

    public Equipamento() {
    }

    public Equipamento(String patrimonio, String descricao, String fabricante, Laboratorio laboratorio) {
        this.patrimonio = patrimonio;
        this.descricao = descricao;
        this.fabricante = fabricante;
        this.laboratorio = laboratorio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }
}
