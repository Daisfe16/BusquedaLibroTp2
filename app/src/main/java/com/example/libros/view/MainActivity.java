package com.example.libros.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.libros.databinding.ActivityMainBinding;
import com.example.libros.model.Libro;
import com.example.libros.viewModel.LibroViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private LibroViewModel libroViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        libroViewModel = new ViewModelProvider(this).get(LibroViewModel.class);

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tituloIngresado = binding.editBuscar.getText().toString().trim();
                if (tituloIngresado.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Ingrese un título", Toast.LENGTH_SHORT).show();
                    return;
                }

                Libro libro = libroViewModel.buscarLibro(tituloIngresado);
                if (libro != null) {
                    Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                    intent.putExtra("titulo", libro.getTitulo());
                    intent.putExtra("autor", libro.getAutor());
                    intent.putExtra("descripcion", libro.getDescripcion());
                    intent.putExtra("imagenResId", libro.getImagenResId());
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Libro no encontrado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
