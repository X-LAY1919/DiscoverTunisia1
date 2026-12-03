package com.example.discovertunisie;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        ActionBarDrawerToggle boutonMenu = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.menu_ouvrir, R.string.menu_fermer);
        drawerLayout.addDrawerListener(boutonMenu);
        boutonMenu.syncState();

        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(element -> ouvrirElement(element));

        if (savedInstanceState == null) {
            afficherFragment(new SitesFragment());
            navigationView.setCheckedItem(R.id.nav_sites);
        }
    }

    private boolean ouvrirElement(MenuItem element) {
        int id = element.getItemId();
        if (id == R.id.nav_sites) {
            afficherFragment(new SitesFragment());
        } else if (id == R.id.nav_favoris) {
            afficherFragment(new FavorisFragment());
        } else if (id == R.id.nav_itineraires) {
            afficherFragment(new ItinerairesFragment());
        } else if (id == R.id.nav_carte) {
            afficherFragment(new CarteFragment());
        }
        drawerLayout.closeDrawers();
        return true;
    }

    private void afficherFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.conteneurFragment, fragment)
                .commit();
    }
}