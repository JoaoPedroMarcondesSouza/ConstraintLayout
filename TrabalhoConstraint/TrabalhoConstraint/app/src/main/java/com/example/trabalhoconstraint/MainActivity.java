package com.example.trabalhoconstraint;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnBlog, btnSerie, btnConcurso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBlog = findViewById(R.id.btnBlog);
        btnSerie = findViewById(R.id.btnSerie);
        btnConcurso = findViewById(R.id.btnConcurso);

        btnBlog.setOnClickListener(v -> {
            startActivity(new Intent(this, BlogPostActivity.class));
        });

        btnSerie.setOnClickListener(v -> {
            startActivity(new Intent(this, SerieActivity.class));
        });

        btnConcurso.setOnClickListener(v -> {
            startActivity(new Intent(this, ConcursoTextosActivity.class));
        });
    }
}