package br.uniceub.ads.pdm.app_copa2026.pojo;

public class PlayerPojo {
    private int number;
    private String name;
    private String club;
    private String position; // GK, DF, MF, FW
    private String photo;

    public PlayerPojo(int number, String name, String club, String position, String photo) {
        this.number = number;
        this.name = name;
        this.club = club;
        this.position = position;
        this.photo = photo;
    }

    public int getNumber() { return number; }
    public String getName() { return name; }
    public String getClub() { return club; }
    public String getPosition() { return position; }
    public String getPhoto() { return photo; }
}
