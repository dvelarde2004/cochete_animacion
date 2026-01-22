package com.example.cochete_animation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView triangleYellow, triangleOrange, triangleRed;
    private AnimatorSet infiniteAnimatorSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar
        triangleYellow = findViewById(R.id.triangleYellow);
        triangleOrange = findViewById(R.id.triangleOrange);
        triangleRed = findViewById(R.id.triangleRed);

        // INICIAR AUTOMÁTICAMENTE
        startInfiniteTriangleAnimation();
    }

    private void startInfiniteTriangleAnimation() {
        infiniteAnimatorSet = new AnimatorSet();

        // Crear las 3 transiciones
        AnimatorSet toOrange = createTransition(triangleYellow, triangleOrange, 3000);
        AnimatorSet toRed = createTransition(triangleOrange, triangleRed, 3000);
        AnimatorSet toYellow = createTransition(triangleRed, triangleYellow, 3000);

        // Crear ciclo infinito
        infiniteAnimatorSet.playSequentially(toOrange, toRed, toYellow);

        // Configurar repetición infinita
        infiniteAnimatorSet.addListener(new android.animation.Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(android.animation.Animator animation) {}

            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                // Reiniciar automáticamente
                infiniteAnimatorSet.start();
            }

            @Override
            public void onAnimationCancel(android.animation.Animator animation) {}

            @Override
            public void onAnimationRepeat(android.animation.Animator animation) {}
        });

        // Iniciar
        infiniteAnimatorSet.start();
    }

    private AnimatorSet createTransition(ImageView fadeOutView, ImageView fadeInView, int duration) {
        AnimatorSet transition = new AnimatorSet();

        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(fadeOutView, "alpha", 1f, 0f);
        fadeOut.setDuration(duration);

        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(fadeInView, "alpha", 0f, 1f);
        fadeIn.setDuration(duration);

        transition.playTogether(fadeOut, fadeIn);
        return transition;
    }
}