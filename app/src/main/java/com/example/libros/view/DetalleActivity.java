package com.example.libros.view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.libros.databinding.ActivityDetalleBinding;

public class DetalleActivity extends AppCompatActivity {

    private ActivityDetalleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String titulo = getIntent().getStringExtra("titulo");
        String autor = getIntent().getStringExtra("autor");
        String descripcion = getIntent().getStringExtra("descripcion");
        int imagenResId = getIntent().getIntExtra("imagenResId", 0);

        binding.txtTitulo.setText(titulo);
        binding.txtAutor.setText(autor);
        binding.txtDescripcion.setText(descripcion);
        binding.imgPortadaLibro.setImageResource(imagenResId);

       
    }
}
