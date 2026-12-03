package com.example.discovertunisie;

import java.util.ArrayList;
import java.util.List;

public class SiteData {
    public static List<Site> getSites() {
        List<Site> l = new ArrayList<>();
        l.add(new Site(1, "Médina de Tunis", "Centre historique de Tunis, classé à l'UNESCO, avec ses souks et sa mosquée Zitouna.", "Tunis", "Patrimoine", 36.7992, 10.1707));
        l.add(new Site(2, "Site archéologique de Carthage", "Vestiges de la cité punique et romaine : thermes d'Antonin, port punique, tophet.", "Tunis", "Patrimoine", 36.8528, 10.3233));
        l.add(new Site(3, "Sidi Bou Saïd", "Village blanc et bleu perché sur une falaise face au golfe de Tunis.", "Tunis", "Culture", 36.8700, 10.3411));
        l.add(new Site(4, "Amphithéâtre d'El Jem", "L'un des plus grands amphithéâtres romains conservés au monde.", "Mahdia", "Patrimoine", 35.2964, 10.7068));
        l.add(new Site(5, "Grande Mosquée de Kairouan", "Plus ancienne mosquée du Maghreb, quatrième ville sainte de l'islam.", "Kairouan", "Patrimoine", 35.6806, 10.1034));
        l.add(new Site(6, "Plage de Hammamet", "Station balnéaire réputée pour ses plages de sable fin et sa médina.", "Nabeul", "Plage", 36.4000, 10.6167));
        l.add(new Site(7, "Houmt Souk (Djerba)", "Principale ville de l'île de Djerba, avec son marché et son fort.", "Médenine", "Plage", 33.8760, 10.8575));
        l.add(new Site(8, "Dougga", "Ville romaine exceptionnellement conservée, classée à l'UNESCO.", "Béja", "Patrimoine", 36.4225, 9.2203));
        l.add(new Site(9, "Tozeur", "Oasis aux portes du Sahara, célèbre pour ses palmeraies et son architecture en briques.", "Tozeur", "Nature", 33.9197, 8.1335));
        l.add(new Site(10, "Matmata", "Village berbère aux habitations troglodytes creusées dans le sol.", "Gabès", "Culture", 33.5436, 9.9686));
        l.add(new Site(11, "Parc national d'Ichkeul", "Lac et zone humide classés, refuge de milliers d'oiseaux migrateurs.", "Bizerte", "Nature", 37.1667, 9.6667));
        l.add(new Site(12, "Tabarka", "Station côtière avec plages, fort génois et forêts de chênes-lièges.", "Jendouba", "Plage", 36.9544, 8.7580));
        l.add(new Site(13, "Médina de Sousse", "Médina fortifiée classée à l'UNESCO, avec son ribat et sa grande mosquée.", "Sousse", "Patrimoine", 35.8256, 10.6411));
        return l;
    }
}