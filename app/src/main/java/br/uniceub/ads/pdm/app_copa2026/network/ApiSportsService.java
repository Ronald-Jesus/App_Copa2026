package br.uniceub.ads.pdm.app_copa2026.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;
import br.uniceub.ads.pdm.app_copa2026.network.models.FixtureResponse;

public interface ApiSportsService {
    @Headers({
        "x-apisports-key: 69f4089b90cea81624a3313de4c0fe22",
        "x-apisports-host: v3.football.api-sports.io"
    })
    @GET("fixtures")
    Call<FixtureResponse> getMatches(
        @Query("league") int league, 
        @Query("season") int season
    );

    @Headers({
        "x-apisports-key: 69f4089b90cea81624a3313de4c0fe22",
        "x-apisports-host: v3.football.api-sports.io"
    })
    @GET("fixtures")
    Call<FixtureResponse> getMatchesByDate(
        @Query("league") int league, 
        @Query("season") int season,
        @Query("date") String date
    );
}
