package com.example.personalnotes;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;

public class AboutActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        Button backButton = findViewById(R.id.aboutBackButton);
        backButton.setOnClickListener(v -> finish());
    }
}
