package br.uniceub.ads.pdm.app_copa2026.pojo;

public class Match {
    public int matchId;
    public int nextMatchId;     // ID do jogo seguinte
    public int nextMatchSlot;   // 0 para Home (Cima), 1 para Away (Baixo)
    public String homeTeam, awayTeam, homeFlag, awayFlag, status;
    public int homeGoals, awayGoals;
    public int homePenalties, awayPenalties;

    public Match(int id, int nextId, int slot, String home, String hFlag, String away, String aFlag, String status, 
                 int hGoals, int aGoals, int hPen, int aPen) {
        this.matchId = id;
        this.nextMatchId = nextId;
        this.nextMatchSlot = slot;
        this.homeTeam = home;
        this.homeFlag = hFlag;
        this.awayTeam = away;
        this.awayFlag = aFlag;
        this.status = status;
        this.homeGoals = hGoals;
        this.awayGoals = aGoals;
        this.homePenalties = hPen;
        this.awayPenalties = aPen;
    }
}