package com.example.starsgallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.starsgallery.R;

/**
 * Écran d'accueil avec une séquence d'animations.
 */
public class SplashActivity extends AppCompatActivity {

    private ImageView mainLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        mainLogo = findViewById(R.id.app_logo_view);

        // Enchaînement d'animations personnalisées
        mainLogo.animate()
                .rotationBy(720f)
                .scaleX(0.7f)
                .scaleY(0.7f)
                .alpha(0.3f)
                .setDuration(2500)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .withEndAction(() -> {
                    // Transition vers l'activité principale
                    navigateToGallery();
                }).start();
    }

    private void navigateToGallery() {
        Intent intent = new Intent(SplashActivity.this, ListActivity.class);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}
