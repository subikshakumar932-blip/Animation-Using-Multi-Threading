package com.example.ex6_60;

import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b;
    ImageView im;
    MediaPlayer m;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b = findViewById(R.id.button2);
        im = findViewById(R.id.imageView);

        // Song from raw folder
        m = MediaPlayer.create(MainActivity.this, R.raw.azhagana_ratchasiye);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Thread 1 → Animation
                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        im.post(new Runnable() {
                            @Override
                            public void run() {

                                AnimationDrawable a = new AnimationDrawable();

                                a.addFrame(getResources().getDrawable(R.drawable.f1),500);
                                a.addFrame(getResources().getDrawable(R.drawable.f2),500);
                                a.addFrame(getResources().getDrawable(R.drawable.f3),500);

                                a.setOneShot(false);

                                im.setBackgroundDrawable(a);

                                a.start();
                            }
                        });

                    }
                }).start();


                // Thread 2 → Music
                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        im.post(new Runnable() {
                            @Override
                            public void run() {

                                m.start();

                            }
                        });

                    }
                }).start();

            }
        });
    }
}