package com.example.rv_5a;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class LearningCardView extends AppCompatActivity {

    RecyclerView rvCategories;
    ItemsAdapter adapter;

    ArrayList<Category> categories;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_learning_card_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        categories = new ArrayList<>();
        categories.add(new Category(1, true, ""));
        categories.add(new Category(2, false, ""));
        categories.add(new Category(3, false, ""));
        categories.add(new Category(4, true, ""));
        categories.add(new Category(5, true, ""));
        rvCategories = findViewById(R.id.rvCards);
        rvCategories.setHasFixedSize(true);
        rvCategories.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ItemsAdapter(this, categories);
        rvCategories.setAdapter(adapter);

    }
}