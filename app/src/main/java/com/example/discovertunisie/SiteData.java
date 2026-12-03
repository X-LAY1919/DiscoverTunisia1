package com.example.discovertunisie;

import java.util.ArrayList;
import java.util.List;

public class SiteData {

    public static List<Site> getSites() {
        List<Site> l = new ArrayList<>();
        Site s1 = new Site(1, "Médina de Tunis", "Centre historique de Tunis, classé à l'UNESCO, avec ses souks et sa mosquée Zitouna.", "Tunis", "Patrimoine", 36.7992, 10.1707);
        s1.setGallery(new int[]{R.drawable.site_1_a, R.drawable.site_1_b, R.drawable.site_1_c});
        l.add(s1);
        l.add(new Site(2, "Site archéologique de Carthage", "Vestiges de la cité punique et romaine : thermes d'Antonin, port punique, tophet.", "Tunis", "Patrimoine", 36.8528, 10.3233));
        l.add(new Site(3, "Sidi Bou Saïd", "Village blanc et bleu perché sur une falaise face au golfe de Tunis.", "Tunis", "Culture", 36.8700, 10.3411));
        l.add(new Site(4, "Amphithéâtre d'El Jem", "L'un des plus grands amphithéâtres romains conservés au monde.", "Mahdia", "Patrimoine", 35.2964, 10.7068));
        l.add(new Site(5, "Grande Mosquée de Kairouan", "Plus ancienne mosquée du Maghreb, quatrième ville sainte de l'islam.", "Kairouan", "Patrimoine", 35.6806, 10.1034));
        l.add(new Site(6, "Plage de Hammamet", "Station balnéaire réputée pour ses plages de sable fin et sa médina.", "Nabeul", "Plage", 36.4000, 10.6167));
        l.add(new Site(7, "Houmt Souk (Djerba)", "Principale ville de l'île de Djerba, avec son marché et son fort.", "Médenine", "Plage", 33.8760, 10.8575));
        l.add(new Site(8, "Dougga", "Ville romaine exceptionnellement conservée, classée à l'UNESCO.", "Béja", "Patrimoine", 36.4225, 9.2203));
        return l;
    }
}