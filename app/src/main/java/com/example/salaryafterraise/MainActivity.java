package com.example.salaryafterraise;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSalary, editTextIncrement;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSalary = findViewById(R.id.editTextSalary);
        editTextIncrement = findViewById(R.id.editTextIncrement);
        btnCalculate = findViewById(R.id.btnCalculateSalaryRaise);
        btnCopy = findViewById(R.id.btnCopySalaryRaise);
        btnShare = findViewById(R.id.btnShareSalaryRaise);
        btnReset = findViewById(R.id.btnResetSalaryRaise);
        resultCard = findViewById(R.id.resultCardSalaryAfterRaise);
        textResult = findViewById(R.id.textSalaryRaiseResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateSalaryRaise());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSalaryRaise() {
        String salaryStr = editTextSalary.getText().toString().trim();
        String incStr = editTextIncrement.getText().toString().trim();

        if (salaryStr.isEmpty() || incStr.isEmpty()) {
            Toast.makeText(this, "Enter salary and increment percentage.", Toast.LENGTH_SHORT).show();
            return;
        }

        double salary, increment;
        try {
            salary = Double.parseDouble(salaryStr.replaceAll("[^0-9.\\-]", ""));
            increment = Double.parseDouble(incStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (salary < 0) {
            Toast.makeText(this, "Salary must be non-negative.", Toast.LENGTH_SHORT).show();
            return;
        }

        double newSalary = salary + (salary * increment / 100.0);
        DecimalFormat df = new DecimalFormat("#.######");

        resultText = "New salary = " + df.format(newSalary);
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SalaryAfterRaise Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSalary.setText("");
        editTextIncrement.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}