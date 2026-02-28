package com.storm.lws;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerViewActivity extends AppCompatActivity {
    RecyclerView rclView;
    ArrayList<Animal> animals = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recyclerview);
        setInitialData();
        rclView = findViewById(R.id.rclView);
        AnimalAdapter.OnAnimalClickListener animalClickListener = new AnimalAdapter.OnAnimalClickListener() {
            @Override
            public void onAnimalClick(Animal animal, int position) {
                Toast.makeText(RecyclerViewActivity.this,animal.getName(),Toast.LENGTH_SHORT).show();
            }
        };
        AnimalAdapter adapter = new AnimalAdapter(this,animals,animalClickListener);
        rclView.setAdapter(adapter);

    }
    private void setInitialData(){
        animals.add(new Animal("Медведь","дикое животное","5 лет",R.drawable.bear));
        animals.add(new Animal("Волк","дикое животное","4 года",R.drawable.wolf));
        animals.add(new Animal("Тигр","дикое животное","6 лет",R.drawable.tiger));
        animals.add(new Animal("Кот","домашнее животное","2 года",R.drawable.cat));
        animals.add(new Animal("Собака","домашнее животное","3 года",R.drawable.dog));
        animals.add(new Animal("Курица","домашнее животное","2 года",R.drawable.chicken));
    }
}