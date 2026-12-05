package model;

import java.sql.Date;

public class NutricionistaModel {
    private int idNutri;
    private String nomeNut;
    private String cpfNut;
    private String telefone1Nut;
    private String telefone2Nut;
    private String enderecoNut;
    private String bairroNut;
    private String cepNut;
    private String cidadeNut;
    private String ufNut;
    private Date nascNut;

    public int getIdNutri() { return idNutri; }
    public void setIdNutri(int idNutri) { this.idNutri = idNutri; }
    public String getNomeNut() { return nomeNut; }
    public void setNomeNut(String nomeNut) { this.nomeNut = nomeNut; }
    public String getCpfNut() { return cpfNut; }
    public void setCpfNut(String cpfNut) { this.cpfNut = cpfNut; }
    public String getTelefone1Nut() { return telefone1Nut; }
    public void setTelefone1Nut(String telefone1Nut) { this.telefone1Nut = telefone1Nut; }
    public String getTelefone2Nut() { return telefone2Nut; }
    public void setTelefone2Nut(String telefone2Nut) { this.telefone2Nut = telefone2Nut; }
    public String getEnderecoNut() { return enderecoNut; }
    public void setEnderecoNut(String enderecoNut) { this.enderecoNut = enderecoNut; }
    public String getBairroNut() { return bairroNut; }
    public void setBairroNut(String bairroNut) { this.bairroNut = bairroNut; }
    public String getCepNut() { return cepNut; }
    public void setCepNut(String cepNut) { this.cepNut = cepNut; }
    public String getCidadeNut() { return cidadeNut; }
    public void setCidadeNut(String cidadeNut) { this.cidadeNut = cidadeNut; }
    public String getUfNut() { return ufNut; }
    public void setUfNut(String ufNut) { this.ufNut = ufNut; }
    public Date getNascNut() { return nascNut; }
    public void setNascNut(Date nascNut) { this.nascNut = nascNut; }

    @Override
    public String toString() {
        return this.nomeNut; // Exibição amigável no JComboBox
    }
}
