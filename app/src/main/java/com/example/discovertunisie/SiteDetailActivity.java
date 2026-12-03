package com.example.discovertunisie;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class SiteDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

        int position = getIntent().getIntExtra("position", 0);
        Site site = SiteData.getSites().get(position);

        TextView tvName = findViewById(R.id.tvName);
        tvName.setText(site.getNom());

        TextView tvInfo = findViewById(R.id.tvInfo);
        tvInfo.setText(site.getGouvernorat() + " • " + site.getCategorie());

        TextView tvDescription = findViewById(R.id.tvDescription);
        tvDescription.setText(site.getDescription());

        findViewById(R.id.btnMap).setOnClickListener(v -> {
            android.net.Uri uri = android.net.Uri.parse(
                    "geo:" + site.getLatitude() + "," + site.getLongitude()
                            + "?q=" + site.getLatitude() + "," + site.getLongitude()
                            + "(" + android.net.Uri.encode(site.getNom()) + ")");
            android.content.Intent intent = new android.content.Intent(
                    android.content.Intent.ACTION_VIEW, uri);
            startActivity(intent);

            android.widget.ImageButton btnFav = findViewById(R.id.btnFav);
            btnFav.setOnClickListener(view -> {
                boolean added = FavoritesManager.toggle(this, site.getId());
                updateFavButton(btnFav, added);
            });
        });

        String[] suffixes = {"a", "b", "c"};
        List<Integer> list = new ArrayList<>();
        for (String s : suffixes) {
            int resId = getResources().getIdentifier(
                    "site_" + site.getId() + "_" + s, "drawable", getPackageName());
            if (resId != 0) list.add(resId);
        }

        if (list.isEmpty()) {
            int mainId = getResources().getIdentifier(
                    "site_" + site.getId(), "drawable", getPackageName());
            if (mainId != 0) list.add(mainId);
        }

        int[] images = new int[list.size()];
        for (int i = 0; i < images.length; i++) images[i] = list.get(i);

        ViewPager2 pager = findViewById(R.id.pager);
        pager.setAdapter(new GalleryAdapter(images));

    }  // نهاية onCreate

    private void updateFavButton(android.widget.ImageButton b, boolean fav) {
        b.setImageResource(fav ? R.drawable.ic_heart_filled : R.drawable.ic_heart_outline);
    }

}  // نهاية الكلاس



