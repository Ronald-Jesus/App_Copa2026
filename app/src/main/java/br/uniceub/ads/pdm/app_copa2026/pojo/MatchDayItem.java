package br.uniceub.ads.pdm.app_copa2026.pojo;

public class MatchDayItem {
    private int idPartida;
    private String siglaTime1, bandeiraTime1;
    private String siglaTime2, bandeiraTime2;
    private int golsTime1, golsTime2;
    private String horario; 
    private String estadioNome;
    private String statusPartida;
    private int penaltisTime1, penaltisTime2;
    private boolean isFavorite;

    public MatchDayItem(int idPartida, String siglaTime1, String bandeiraTime1, String siglaTime2, String bandeiraTime2, 
                        int golsTime1, int golsTime2, String horario, String estadioNome, String statusPartida, 
                        int penaltisTime1, int penaltisTime2, boolean isFavorite) {
        this.idPartida = idPartida;
        this.siglaTime1 = siglaTime1;
        this.bandeiraTime1 = bandeiraTime1;
        this.siglaTime2 = siglaTime2;
        this.bandeiraTime2 = bandeiraTime2;
        this.golsTime1 = golsTime1;
        this.golsTime2 = golsTime2;
        this.horario = horario;
        this.estadioNome = estadioNome;
        this.statusPartida = statusPartida;
        this.penaltisTime1 = penaltisTime1;
        this.penaltisTime2 = penaltisTime2;
        this.isFavorite = isFavorite;
    }

    public int getIdPartida() { return idPartida; }
    public String getSiglaTime1() { return siglaTime1; }
    public String getBandeiraTime1() { return bandeiraTime1; }
    public String getSiglaTime2() { return siglaTime2; }
    public String getBandeiraTime2() { return bandeiraTime2; }
    public int getGolsTime1() { return golsTime1; }
    public int getGolsTime2() { return golsTime2; }
    public String getHorario() { return horario; }
    public String getEstadioNome() { return estadioNome; }
    public String getStatusPartida() { return statusPartida; }
    public int getPenaltisTime1() { return penaltisTime1; }
    public int getPenaltisTime2() { return penaltisTime2; }
    public boolean isFavorite() { return isFavorite; }
}