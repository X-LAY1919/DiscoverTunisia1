package com.example.discovertunisie;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

    private final List<Site> sites;

    public SiteAdapter(List<Site> sites) {
        this.sites = sites;
    }

    @NonNull
    @Override
    public SiteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_site, parent, false);
        return new SiteViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SiteViewHolder holder, int position) {
        Site s = sites.get(position);
        holder.textNom.setText(s.getNom());
        holder.textLieu.setText(s.getGouvernorat() + " • " + s.getCategorie());

        // Cherche la photo "site_<id>" dans res/drawable
        Context ctx = holder.itemView.getContext();
        int imageId = ctx.getResources().getIdentifier(
                "site_" + s.getId(), "drawable", ctx.getPackageName());
        if (imageId != 0) {
            holder.imageSite.setImageResource(imageId);
        } else {
            holder.imageSite.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(v.getContext(), s.getNom(), Toast.LENGTH_SHORT).show());
        holder.itemView.setOnClickListener(v -> {
            android.content.Intent i = new android.content.Intent(v.getContext(), SiteDetailActivity.class);
            i.putExtra("position", position);
            v.getContext().startActivity(i);
        });
    }


    @Override
    public int getItemCount() {
        return sites.size();
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {
        TextView textNom, textLieu;
        ImageView imageSite;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);
            textNom = itemView.findViewById(R.id.textNom);
            textLieu = itemView.findViewById(R.id.textLieu);
            imageSite = itemView.findViewById(R.id.imageSite);
        }
    }
}