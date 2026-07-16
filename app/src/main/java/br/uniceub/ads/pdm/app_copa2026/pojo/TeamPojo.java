package br.uniceub.ads.pdm.app_copa2026.pojo;

import java.util.List;

public class TeamPojo {
    private String name;
    private String nickname;
    private String federation;
    private String flag;
    private String coachName;
    private String coachPhoto;
    private String captainName;
    private String captainPhoto;
    private String rank;
    private String bestResult;
    private int appearances;
    private List<PlayerPojo> squad;

    public TeamPojo(String name, String nickname, String federation, String flag, String coachName, String coachPhoto, String captainName, String captainPhoto, String rank, String bestResult, int appearances, List<PlayerPojo> squad) {
        this.name = name;
        this.nickname = nickname;
        this.federation = federation;
        this.flag = flag;
        this.coachName = coachName;
        this.coachPhoto = coachPhoto;
        this.captainName = captainName;
        this.captainPhoto = captainPhoto;
        this.rank = rank;
        this.bestResult = bestResult;
        this.appearances = appearances;
        this.squad = squad;
    }

    public String getName() { return name; }
    public String getNickname() { return nickname; }
    public String getFederation() { return federation; }
    public String getFlag() { return flag; }
    public String getCoachName() { return coachName; }
    public String getCoachPhoto() { return coachPhoto; }
    public String getCaptainName() { return captainName; }
    public String getCaptainPhoto() { return captainPhoto; }
    public String getRank() { return rank; }
    public String getBestResult() { return bestResult; }
    public int getAppearances() { return appearances; }
    public List<PlayerPojo> getSquad() { return squad; }
}
