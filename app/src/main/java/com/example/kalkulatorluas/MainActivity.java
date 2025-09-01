package com.example.kalkulatorluas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editTextLength;
    private EditText editTextWidth;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLength = findViewById(R.id.editTextLength);
        editTextWidth = findViewById(R.id.editTextWidth);
        Button buttonCalculate = findViewById(R.id.buttonCalculate);
        textViewResult = findViewById(R.id.textViewResult);

        buttonCalculate.setOnClickListener(v -> calculateArea());
    }
    private void calculateArea() {
        String lengthString = editTextLength.getText().toString();
        String widthString = editTextWidth.getText().toString();

        if (lengthString.isEmpty() || widthString.isEmpty()) {
            textViewResult.setText(R.string.input_error_message);
            return;
        }

        double length = Double.parseDouble(lengthString);
        double width = Double.parseDouble(widthString);
        double area = length * width;

        textViewResult.setText(getString(R.string.hasil, String.valueOf(area)));
    }
}
