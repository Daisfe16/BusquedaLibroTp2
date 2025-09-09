package com.example.libros.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.libros.R;
import com.example.libros.model.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroViewModel extends ViewModel {

    private MutableLiveData<List<Libro>> listaLibros;

    public LibroViewModel() {
        listaLibros = new MutableLiveData<>();
        cargarLibros();
    }

    private void cargarLibros() {
        List<Libro> libros = new ArrayList<>();
        libros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", "Obra maestra del realismo mágico.",R.drawable.libro1));
        libros.add(new Libro("El Quijote", "Miguel de Cervantes", "Don Quijote de la Mancha, escrito por Miguel de Cervantes, narra las aventuras de un hidalgo que, obsesionado con las novelas de caballerías, pierde la cordura y se cree un caballero andante llamado Don Quijote", R.drawable.libro2));
        libros.add(new Libro("La Odisea", "Homero", "La odisea es un poema épico que cuenta las aventuras de Odiseo, también conocido como Ulises, en su viaje de regreso a su patria, Ítaca. La historia comienza cuando finaliza la guerra de Troya, narrada en la Ilíada, hasta el momento en que finalmente vuelve a su hogar, muchos años después..", R.drawable.libro3));
        listaLibros.setValue(libros);
    }

    public LiveData<List<Libro>> getLibros() {
        return listaLibros;
    }

    public Libro buscarLibro(String titulo) {
        if (listaLibros.getValue() != null) {
            for (Libro libro : listaLibros.getValue()) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    return libro;
                }
            }
        }
        return null;
    }
}
