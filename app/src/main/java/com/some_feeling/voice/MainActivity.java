package com.some_feeling.voice;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button button;
    EditText editText;
    TextToSpeech ts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        editText = findViewById(R.id.edtext);

        ts = new TextToSpeech(MainActivity.this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int i) {



            }
        });


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ts.speak(""+editText.getText().toString(), TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });

        // একটি ব্যাক প্রেস কলব্যাক তৈরি করা
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // এখানে আপনার ডায়ালগ বক্সের কোড থাকবে
                showExitDialog();
            }
        };

// এই কলব্যাকটিকে ডিসপ্যাচারের সাথে যুক্ত করা
        getOnBackPressedDispatcher().addCallback(this, callback);



    } //one creat ses


    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("সতর্কবার্তা")
                .setMessage("আপনি কি অ্যাপটি বন্ধ করতে চান?")
                .setCancelable(false) // বাইরে ক্লিক করলে যেন বন্ধ না হয়
                .setPositiveButton("হ্যাঁ", (dialog, which) -> {
                    finish(); // অ্যাপটি বন্ধ হয়ে যাবে
                })
                .setNegativeButton("না", (dialog, which) -> {
                    dialog.dismiss(); // ডায়ালগটি চলে যাবে
                })
                .show();
    }




}