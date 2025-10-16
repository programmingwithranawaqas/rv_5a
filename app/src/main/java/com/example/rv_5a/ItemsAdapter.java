package com.example.rv_5a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ItemsAdapter extends RecyclerView.Adapter<ItemsAdapter.ViewHolder> {

    Context c;
    ArrayList<Category> list;
    public ItemsAdapter(Context context, ArrayList<Category> list)
    {
        c = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(c).inflate(R.layout.single_item_design, parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (list.get(position).isFav())
        {
            holder.ivFav.setImageResource(R.drawable.icon_fav_selected);
        }
        else
        {
            holder.ivFav.setImageResource(R.drawable.icon_fav);
        }

        holder.ivFav.setOnClickListener((v)->{
            list.get(position).flip();
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        ImageView ivFav;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFav = itemView.findViewById(R.id.ivFav);
        }
    }
}
