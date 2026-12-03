package com.example.discovertunisie;

import android.content.Context;

import java.util.HashSet;
import java.util.Set;

public class FavoritesManager {

    private static final String PREFS = "favorites_prefs";
    private static final String KEY = "fav_ids";

    public static Set<String> getIds(Context c) {
        Set<String> saved = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .getStringSet(KEY, new HashSet<>());
        return new HashSet<>(saved);
    }

    public static boolean isFavorite(Context c, int id) {
        return getIds(c).contains(String.valueOf(id));
    }

    // يرجّع true إذا تزادت للمفضلة، false إذا تشالت
    public static boolean toggle(Context c, int id) {
        Set<String> ids = getIds(c);
        String s = String.valueOf(id);
        boolean added;
        if (ids.contains(s)) {
            ids.remove(s);
            added = false;
        } else {
            ids.add(s);
            added = true;
        }
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putStringSet(KEY, ids).apply();
        return added;
    }
}
