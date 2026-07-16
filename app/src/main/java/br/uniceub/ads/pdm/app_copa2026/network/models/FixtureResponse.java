package br.uniceub.ads.pdm.app_copa2026.network.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class FixtureResponse {
    @SerializedName("response")
    public List<ResponseItem> response;

    public static class ResponseItem {
        @SerializedName("fixture") public FixtureData fixture;
        @SerializedName("teams") public TeamsData teams;
        @SerializedName("goals") public GoalsData goals;
        @SerializedName("score") public ScoreData score;
    }

    public static class FixtureData {
        @SerializedName("id") public int id;
        @SerializedName("status") public Status status;
    }

    public static class Status {
        @SerializedName("short") public String shortStatus; // FT, LIVE, NS
    }

    public static class TeamsData {
        @SerializedName("home") public TeamInfo home;
        @SerializedName("away") public TeamInfo away;
    }

    public static class TeamInfo {
        @SerializedName("name") public String name;
        @SerializedName("logo") public String logo;
    }

    public static class GoalsData {
        @SerializedName("home") public Integer home;
        @SerializedName("away") public Integer away;
    }

    public static class ScoreData {
        @SerializedName("penalty") public PenaltyData penalty;
    }

    public static class PenaltyData {
        @SerializedName("home") public Integer home;
        @SerializedName("away") public Integer away;
    }
}
