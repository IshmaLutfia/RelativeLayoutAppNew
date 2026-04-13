package com.example.relativelayoutapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Ambil View Artis
        setupArtis(R.id.btnPop, "Raisa");
        setupArtis(R.id.btnJazz, "Tulus");
        setupArtis(R.id.btnRock, "Hindia");
        setupArtis(R.id.txtBlues, "Pamungkas");
        setupArtis(R.id.txtCountry, "Nadin Amizah");
        setupArtis(R.id.txtMetal, "Isyana Sarasvati");
        setupArtis(R.id.txtEDM, "Kunto Aji");
        setupArtis(R.id.txtFolk, "Fiersa Besari");
        setupArtis(R.id.txtPunk, "Coldiac");
        setupArtis(R.id.txtReggae, ".Feast");
        setupArtis(R.id.txtSoul, "Reality Club");
        setupArtis(R.id.txtTechno, "Juicy Luicy");
    }

    private void setupArtis(int id, String namaArtis) {
        TextView view = findViewById(id);
        if (view != null) {
            view.setOnClickListener(v -> 
                Toast.makeText(this, "Menampilkan jadwal: " + namaArtis, Toast.LENGTH_SHORT).show()
            );
        }
    }
}
