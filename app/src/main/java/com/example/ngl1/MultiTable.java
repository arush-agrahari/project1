package com.example.ngl1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MultiTable extends AppCompatActivity {
    EditText editText;
    Button btn0;
    TextView textView;
    String result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multi_table);

        editText=(EditText)findViewById(R.id.ed1);
        btn0=(Button)findViewById(R.id.bt1);
        textView=(TextView)findViewById(R.id.tv2);

                btn0.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String number=editText.getText().toString();
                        int n=Integer.parseInt(number);
                        result="";
                        for(int i=1;i<=10;i++)
                        {
                            result+=n+" "+"*"+i+" "+"="+" "+n*i+"\n";
                            textView.setText(result);
                        }
                    }
                });

        Button btn1;
        btn1= findViewById(R.id.bt2);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iNext=new Intent(MultiTable.this,Calc.class);
                startActivity(iNext);
            }
        });
    }
}