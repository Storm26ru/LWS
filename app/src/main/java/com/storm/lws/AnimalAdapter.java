package com.storm.lws;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {
    interface OnAnimalClickListener{
        void onAnimalClick(Animal animal,int position);
    }
    private final List<Animal> animals;
    private final Context context;
    private final OnAnimalClickListener onClickListener;
    public AnimalAdapter(Context context, List<Animal>animals,OnAnimalClickListener onClickListener){
        this.onClickListener = onClickListener;
        this.animals = animals;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context)
                .inflate(R.layout.animal_list_item,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = animals.get(position);
        holder.imageResId.setImageResource(animal.getImageResId());
        holder.name.setText(animal.getName());
        holder.type.setText(animal.getType());
        holder.age.setText(animal.getAge());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onClickListener.onAnimalClick(animal,position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return animals.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        final TextView name,type,age;
        final ImageView imageResId;
        public ViewHolder(@NonNull View view) {
            super(view);
            name =view.findViewById(R.id.txtName);
            type = view.findViewById(R.id.txtType);
            age = view.findViewById(R.id.txtAge);
            imageResId = view.findViewById(R.id.imgView);

        }
    }
}

