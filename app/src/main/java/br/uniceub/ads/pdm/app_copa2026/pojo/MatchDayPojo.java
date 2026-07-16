package br.uniceub.ads.pdm.app_copa2026.pojo;

public class MatchDayPojo {
    private String status; // LIVE, FINISHED, UPCOMING
    private String homeTeam, awayTeam;
    private String homeFlag, awayFlag;
    private String score;
    private String timeOrStatus; // 65', Full Time, NS
    private String kickOff;
    private String stadium;
    private boolean isFavorite;

    public MatchDayPojo(String status, String homeTeam, String awayTeam, String homeFlag, String awayFlag, 
                        String score, String timeOrStatus, String kickOff, String stadium, boolean isFavorite) {
        this.status = status;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeFlag = homeFlag;
        this.awayFlag = awayFlag;
        this.score = score;
        this.timeOrStatus = timeOrStatus;
        this.kickOff = kickOff;
        this.stadium = stadium;
        this.isFavorite = isFavorite;
    }

    public String getStatus() { return status; }
    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getHomeFlag() { return homeFlag; }
    public String getAwayFlag() { return awayFlag; }
    public String getScore() { return score; }
    public String getTimeOrStatus() { return timeOrStatus; }
    public String getKickOff() { return kickOff; }
    public String getStadium() { return stadium; }
    public boolean isFavorite() { return isFavorite; }
}