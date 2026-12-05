package model;

import java.sql.Date;
import java.sql.Time;

public class CadConsulta {
    private int id;
    private int idPaciente;
    private int idNutricionista;
    private String nomePaciente;
    private String nomeNutricionista;
    private Date dataConsulta;
    private Time horaConsulta;
    private String status;
    private String observacoes;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }
    public int getIdNutricionista() { return idNutricionista; }
    public void setIdNutricionista(int idNutricionista) { this.idNutricionista = idNutricionista; }
    public String getNomePaciente() { return nomePaciente; }
    public void setNomePaciente(String nomePaciente) { this.nomePaciente = nomePaciente; }
    public String getNomeNutricionista() { return nomeNutricionista; }
    public void setNomeNutricionista(String nomeNutricionista) { this.nomeNutricionista = nomeNutricionista; }
    public Date getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(Date dataConsulta) { this.dataConsulta = dataConsulta; }
    public Time getHoraConsulta() { return horaConsulta; }
    public void setHoraConsulta(Time horaConsulta) { this.horaConsulta = horaConsulta; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
