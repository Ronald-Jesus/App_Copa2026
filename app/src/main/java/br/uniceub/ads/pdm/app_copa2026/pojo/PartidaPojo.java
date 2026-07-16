package br.uniceub.ads.pdm.app_copa2026.pojo;

public class PartidaPojo {
    private int id;
    private int idGrupo;
    private String nomeSelecao1;
    private String nomeSelecao2;
    private String escudoSelecao1;
    private String escudoSelecao2;
    private int golsSelecao1;
    private int golsSelecao2;
    private String dataHora;
    private String nomeEstadio;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdGrupo() { return idGrupo; }
    public void setIdGrupo(int idGrupo) { this.idGrupo = idGrupo; }
    public String getNomeSelecao1() { return nomeSelecao1; }
    public void setNomeSelecao1(String nomeSelecao1) { this.nomeSelecao1 = nomeSelecao1; }
    public String getNomeSelecao2() { return nomeSelecao2; }
    public void setNomeSelecao2(String nomeSelecao2) { this.nomeSelecao2 = nomeSelecao2; }
    public String getEscudoSelecao1() { return escudoSelecao1; }
    public void setEscudoSelecao1(String escudoSelecao1) { this.escudoSelecao1 = escudoSelecao1; }
    public String getEscudoSelecao2() { return escudoSelecao2; }
    public void setEscudoSelecao2(String escudoSelecao2) { this.escudoSelecao2 = escudoSelecao2; }
    public int getGolsSelecao1() { return golsSelecao1; }
    public void setGolsSelecao1(int golsSelecao1) { this.golsSelecao1 = golsSelecao1; }
    public int getGolsSelecao2() { return golsSelecao2; }
    public void setGolsSelecao2(int golsSelecao2) { this.golsSelecao2 = golsSelecao2; }
    public String getDataHora() { return dataHora; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }
    public String getNomeEstadio() { return nomeEstadio; }
    public void setNomeEstadio(String nomeEstadio) { this.nomeEstadio = nomeEstadio; }
}