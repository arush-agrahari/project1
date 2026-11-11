package com.example.ngl1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Fun extends AppCompatActivity {
 //android:background="@drawable/fun"
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fun);

        TextView btn0,btn1,btn2,btn3,btn4;
        btn0= findViewById(R.id.btn0);
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v1) {
                Intent iNext = new Intent(Fun.this,MatQuiz.class);
                startActivity(iNext);
            }
        });

        btn1= findViewById(R.id.btn1);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v1) {
                Intent iNext = new Intent(Fun.this,MultiTable.class);
                startActivity(iNext);
            }
        });

        btn2= findViewById(R.id.btn2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v1) {
                Intent iNext = new Intent(Fun.this, BottleSpinnerActivity.class);
                startActivity(iNext);
            }
        });
        btn3= findViewById(R.id.btn3);
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v1) {
                Intent iNext = new Intent(Fun.this,TicttActivity.class);
                startActivity(iNext);
            }
        });

        btn4= findViewById(R.id.btn4);
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v1) {
                Intent iNext = new Intent(Fun.this,Calc.class);
                startActivity(iNext);
            }
        });




    }
}

