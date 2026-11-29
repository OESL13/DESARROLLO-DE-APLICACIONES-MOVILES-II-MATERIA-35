package com.example.actividad1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ShareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share);

        ImageButton btnFace = findViewById(R.id.face);
        ImageButton btnWhp = findViewById(R.id.whp);
        ImageButton btnTwit = findViewById(R.id.twit);
        ImageButton btnInsta = findViewById(R.id.insta);
        ImageButton btnBack = findViewById(R.id.back);

        btnFace.setOnClickListener(v -> compartirEn("com.facebook.katana", "Facebook"));
        btnWhp.setOnClickListener(v -> compartirEn("com.whatsapp", "WhatsApp"));
        btnTwit.setOnClickListener(v -> compartirEn("com.twitter.android", "X"));
        btnInsta.setOnClickListener(v -> compartirEn("com.instagram.android", "Instagram"));

        btnBack.setOnClickListener(v -> finish());
    }

    private void compartirEn(String paquete, String nombreApp) {
        try {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Te comparto Audio Coppel");
            intent.setPackage(paquete);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No tienes instalado " + nombreApp, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Te comparto Audio Coppel");
            startActivity(Intent.createChooser(intent, "Compartir en..."));
        }
    }
}
