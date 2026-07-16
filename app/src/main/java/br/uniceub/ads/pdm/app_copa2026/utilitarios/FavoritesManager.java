package br.uniceub.ads.pdm.app_copa2026.utilitarios;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

public class FavoritesManager {
    private static final String PREF_NAME = "FavoritesPref";
    private static final String KEY_FAVORITES = "favorite_teams";
    private SharedPreferences sharedPreferences;

    public FavoritesManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void toggleFavorite(String teamName) {
        Set<String> favorites = getFavorites();
        if (favorites.contains(teamName)) {
            favorites.remove(teamName);
        } else {
            favorites.add(teamName);
        }
        sharedPreferences.edit().putStringSet(KEY_FAVORITES, favorites).apply();
    }

    public boolean isFavorite(String teamName) {
        return getFavorites().contains(teamName);
    }

    public Set<String> getFavorites() {
        return new HashSet<>(sharedPreferences.getStringSet(KEY_FAVORITES, new HashSet<>()));
    }
}