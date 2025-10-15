package com.example.linearouttamar;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button plus,minus;
    private int count=0;
    private TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        plus=findViewById(R.id.btnPlus);
        minus=findViewById(R.id.btnMinus);
        textView=findViewById(R.id.count);
        plus.setOnClickListener(v->{
            count++;
            textView.setText(count+"");
        });
        minus.setOnClickListener(v->{
            if(count>0){
                count--;
                textView.setText(count+"");}
        });
    }
};