package com.example.demo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PowerLoomActivity extends AppCompatActivity {

    EditText etProduction, etSellingPrice, etCostPrice;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etProduction = findViewById(R.id.etProduction);
        etSellingPrice = findViewById(R.id.etSellingPrice);
        etCostPrice = findViewById(R.id.etCostPrice);

        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {

            if(etProduction.getText().toString().isEmpty() ||
                    etSellingPrice.getText().toString().isEmpty() ||
                    etCostPrice.getText().toString().isEmpty()) {

                tvResult.setText("Please enter all fields");
                return;
            }

            double production =
                    Double.parseDouble(etProduction.getText().toString());

            double sellingPrice =
                    Double.parseDouble(etSellingPrice.getText().toString());

            double costPrice =
                    Double.parseDouble(etCostPrice.getText().toString());

            double revenue = production * sellingPrice;

            double cost = production * costPrice;

            double profitLoss = revenue - cost;

            String result =
                    (profitLoss >= 0) ? "PROFIT" : "LOSS";

            String output =
                    "Revenue: ₹" + revenue +
                            "\nCost: ₹" + cost +
                            "\n" + result + ": ₹" + Math.abs(profitLoss);

            tvResult.setText(output);
        });
    }
}