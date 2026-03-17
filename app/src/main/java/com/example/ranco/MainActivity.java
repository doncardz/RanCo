package com.example.ranco;

import static android.widget.TextView.*;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    LinearLayout layout;
    Button btn;
    TextView question;
    Random random = new Random();

    int[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};

    String[] questions = {"Nakakahiya mong moment?", "Kailan ka huling umiyak?", "Pinaka kinaiinisan mong ugali?", "Ano ang tipo mo?"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

            layout = findViewById(R.id.box);
            question = findViewById(R.id.txt);
            btn = findViewById(R.id.btn);

            btn.setOnClickListener(v -> {

                int index = random.nextInt(colors.length);
                int questionsIndex = random.nextInt(questions.length);
                layout.setBackgroundColor(colors[index]);
                question.setText(questions[questionsIndex]);

            });

        };
    }