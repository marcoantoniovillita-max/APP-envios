package com.example.spinner_app_2; // IMPORTANTE: Pon tu nuevo paquete aquí

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spinner;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        tvResultado = findViewById(R.id.tvResultado);
        Button btnRecuperar = findViewById(R.id.btnRecuperar);

        // Preparamos los datos con tus imágenes
        ArrayList<clase> listaItems = new ArrayList<>();
        // CAMBIAMOS LOS TEXTOS DE EJEMPLO
        listaItems.add(new clase("ROJO", R.drawable.img));
        listaItems.add(new clase("AZUL", R.drawable.img_1));
        listaItems.add(new clase("AMARILLO", R.drawable.img_2));

        // Conectamos los datos al Spinner
        CustomAdapter adapter = new CustomAdapter(this, listaItems);
        spinner.setAdapter(adapter);

        // Acción del botón
        btnRecuperar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtenemos el objeto de tipo "clase"
                clase itemSeleccionado = (clase) spinner.getSelectedItem();
                // CAMBIAMOS EL MENSAJE DE RESULTADO
                tvResultado.setText("Elegiste: " + itemSeleccionado.getNombre());
            }
        });
    }

    // --- CLASE DEL ADAPTADOR ---
    class CustomAdapter extends ArrayAdapter<clase> {
        public CustomAdapter(MainActivity context, ArrayList<clase> items) {
            super(context, 0, items);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            return crearFila(position, convertView, parent);
        }

        @Override
        public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            return crearFila(position, convertView, parent);
        }

        private View crearFila(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_custom, parent, false);
            }
            ImageView imagen = convertView.findViewById(R.id.imageView);
            TextView texto = convertView.findViewById(R.id.textView);

            clase itemActual = getItem(position);

            if (itemActual != null) {
                imagen.setImageResource(itemActual.getImagenId());
                texto.setText(itemActual.getNombre());
            }
            return convertView;
        }
    }
}