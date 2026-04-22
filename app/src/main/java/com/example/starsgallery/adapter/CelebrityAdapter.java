package com.example.starsgallery.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.starsgallery.R;
import com.example.starsgallery.beans.Celebrity;
import com.example.starsgallery.service.CelebrityProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * Adaptateur pour l'affichage de la liste des célébrités.
 */
public class CelebrityAdapter extends RecyclerView.Adapter<CelebrityAdapter.CelebrityViewHolder> implements Filterable {

    private final List<Celebrity> originalList;
    private List<Celebrity> filteredList;
    private final Context uiContext;
    private final CustomSearchFilter searchFilter;

    public CelebrityAdapter(Context context, List<Celebrity> celebrities) {
        this.uiContext = context;
        this.originalList = celebrities;
        this.filteredList = new ArrayList<>(celebrities);
        this.searchFilter = new CustomSearchFilter();
    }

    @NonNull
    @Override
    public CelebrityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View layoutView = LayoutInflater.from(uiContext).inflate(R.layout.item_celebrity, parent, false);
        final CelebrityViewHolder holder = new CelebrityViewHolder(layoutView);

        holder.itemView.setOnClickListener(v -> showEditDialog(holder));

        return holder;
    }

    private void showEditDialog(CelebrityViewHolder holder) {
        View popupView = LayoutInflater.from(uiContext).inflate(R.layout.dialog_edit_score, null);
        ImageView profileImg = popupView.findViewById(R.id.edit_image);
        RatingBar ratingInput = popupView.findViewById(R.id.edit_rating_bar);
        TextView idDisplay = popupView.findViewById(R.id.edit_id_text);

        Celebrity currentItem = filteredList.get(holder.getAdapterPosition());

        // On peut récupérer l'image déjà chargée pour plus de rapidité
        if (holder.profilePic.getDrawable() instanceof BitmapDrawable) {
            Bitmap bmp = ((BitmapDrawable) holder.profilePic.getDrawable()).getBitmap();
            profileImg.setImageBitmap(bmp);
        }
        ratingInput.setRating(currentItem.getScore());
        idDisplay.setText(String.valueOf(currentItem.getIdentifier()));

        new AlertDialog.Builder(uiContext)
                .setTitle("Modifier l'évaluation")
                .setView(popupView)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    float newScore = ratingInput.getRating();
                    currentItem.setScore(newScore);
                    CelebrityProvider.get().edit(currentItem);
                    notifyItemChanged(holder.getAdapterPosition());
                })
                .setNegativeButton("Fermer", null)
                .show();
    }

    @Override
    public void onBindViewHolder(@NonNull CelebrityViewHolder holder, int position) {
        Celebrity person = filteredList.get(position);
        holder.nameDisplay.setText(person.getFullName());
        holder.scoreBar.setRating(person.getScore());
        holder.hiddenId.setText(String.valueOf(person.getIdentifier()));

        Glide.with(uiContext)
                .load(person.getPictureUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.profilePic);
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    @Override
    public Filter getFilter() {
        return searchFilter;
    }

    public static class CelebrityViewHolder extends RecyclerView.ViewHolder {
        ImageView profilePic;
        TextView nameDisplay, hiddenId;
        RatingBar scoreBar;

        public CelebrityViewHolder(@NonNull View itemView) {
            super(itemView);
            profilePic = itemView.findViewById(R.id.avatar_view);
            nameDisplay = itemView.findViewById(R.id.name_label);
            scoreBar = itemView.findViewById(R.id.score_bar);
            hiddenId = itemView.findViewById(R.id.hidden_id);
        }
    }

    private class CustomSearchFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Celebrity> resultsList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                resultsList.addAll(originalList);
            } else {
                String pattern = constraint.toString().toLowerCase().trim();
                for (Celebrity c : originalList) {
                    if (c.getFullName().toLowerCase().contains(pattern)) {
                        resultsList.add(c);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = resultsList;
            results.count = resultsList.size();
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            filteredList = (List<Celebrity>) results.values;
            notifyDataSetChanged();
        }
    }
}
