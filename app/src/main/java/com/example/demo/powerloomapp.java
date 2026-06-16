package com.example.demo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class powerloomapp extends AppCompatActivity {

    EditText etWorkerId, etWorkerName,
            etDailyWage, etDaysWorked;

    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.powerloomapp_xml);

        etWorkerId = findViewById(R.id.etWorkerId);
        etWorkerName = findViewById(R.id.etWorkerName);
        etDailyWage = findViewById(R.id.etDailyWage);
        etDaysWorked = findViewById(R.id.etDaysWorked);

        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {

            String id =
                    etWorkerId.getText().toString();

            String name =
                    etWorkerName.getText().toString();

            if (etDailyWage.getText().toString().isEmpty() ||
                    etDaysWorked.getText().toString().isEmpty()) {

                tvResult.setText("Please enter all fields");
                return;
            }

            int dailyWage =
                    Integer.parseInt(
                            etDailyWage.getText().toString());

            int daysWorked =
                    Integer.parseInt(
                            etDaysWorked.getText().toString());

            int salary =
                    dailyWage * daysWorked;

            tvResult.setText(
                    "Worker ID: " + id +
                            "\nWorker Name: " + name +
                            "\nSalary: ₹" + salary
            );
        });
    }
}