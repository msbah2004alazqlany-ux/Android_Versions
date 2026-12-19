package com.student.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AndroidVersionAdapter
        extends RecyclerView.Adapter<AndroidVersionAdapter.VersionHolder> {

    private final List<AndroidVersion> originalOrder;
    private final List<AndroidVersion> shown;

    public AndroidVersionAdapter(List<AndroidVersion> versions) {
        originalOrder = new ArrayList<>(versions);
        shown = new ArrayList<>(versions);
    }

    @NonNull
    @Override
    public VersionHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new VersionHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionHolder holder, int position) {
        AndroidVersion item = shown.get(position);
        Context context = holder.itemView.getContext();

        holder.logo.setImageResource(item.imageResId);
        holder.name.setText(item.codeName);
        holder.version.setText(item.version);

        int colorRes = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        holder.card.setCardBackgroundColor(context.getColor(colorRes));

        holder.itemView.setOnClickListener(v -> {
            String message = context.getString(
                    R.string.selected_message, item.codeName, item.version);
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return shown.size();
    }

    // Collator ignores accents at the first level, so "Éclair" sorts with the E's.
    public void sortByCodeName() {
        Collator collator = Collator.getInstance(Locale.ENGLISH);
        shown.sort((a, b) -> collator.compare(a.codeName, b.codeName));
        notifyDataSetChanged();
    }

    public void restoreOriginalOrder() {
        shown.clear();
        shown.addAll(originalOrder);
        notifyDataSetChanged();
    }

    static class VersionHolder extends RecyclerView.ViewHolder {
        final CardView card;
        final ImageView logo;
        final TextView name;
        final TextView version;

        VersionHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.versionCard);
            logo = itemView.findViewById(R.id.versionLogo);
            name = itemView.findViewById(R.id.codeName);
            version = itemView.findViewById(R.id.versionNumber);
        }
    }
}
