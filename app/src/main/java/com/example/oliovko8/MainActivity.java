package com.example.oliovko8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText EuroInput;
    private Button USDButton;
    private Button GDPButton;
    private TextView ResultText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EuroInput = findViewById(R.id.EuroInput);
        USDButton = findViewById(R.id.USDButton);
        GDPButton = findViewById(R.id.GDPButton);
        ResultText = findViewById(R.id.ResultText);

    }


    public void convertUSD (View view){
        String euroString = EuroInput.getText().toString();

        if (euroString.isEmpty()) {
            ResultText.setText("Please enter a value");
        } else {
            double euros = Double.parseDouble(euroString);
            double dollars = euros * 1.05;
            ResultText.setText(String.format("$%.2f", dollars));
        }
    }
    public void convertGDP (View view){
        String euroString = EuroInput.getText().toString();
        if (euroString.isEmpty()) {
            ResultText.setText("Please enter a value");
        } else {
            double euros = Double.parseDouble(euroString);
            double pounds = euros * 0.83;
            ResultText.setText(String.format("£%.2f", pounds));
        }
    }
}