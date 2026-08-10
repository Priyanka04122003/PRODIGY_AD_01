package com.example.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;

    String currentNumber = "";
    double firstNumber = 0;
    String operator = "";
    boolean isNewNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9
        };

        for (int id : numberButtons) {
            Button button = findViewById(id);

            button.setOnClickListener(v -> {
                Button clickedButton = (Button) v;
                String number = clickedButton.getText().toString();

                if (isNewNumber) {
                    currentNumber = "";
                    isNewNumber = false;
                }

                currentNumber += number;
                tvDisplay.setText(currentNumber);
            });
        }

        // Decimal button
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (isNewNumber) {
                currentNumber = "0";
                isNewNumber = false;
            }

            if (!currentNumber.contains(".")) {
                currentNumber += ".";
                tvDisplay.setText(currentNumber);
            }
        });

        // Operators
        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("/"));

        // Equals
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculate());

        // Clear
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentNumber = "";
            firstNumber = 0;
            operator = "";
            isNewNumber = true;
            tvDisplay.setText("0");
        });

        // Backspace
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                currentNumber =
                        currentNumber.substring(0, currentNumber.length() - 1);

                if (currentNumber.isEmpty()) {
                    tvDisplay.setText("0");
                } else {
                    tvDisplay.setText(currentNumber);
                }
            }
        });
    }

    private void setOperator(String op) {

        if (!currentNumber.isEmpty()) {
            firstNumber = Double.parseDouble(currentNumber);
        }

        operator = op;
        isNewNumber = true;
    }

    private void calculate() {

        if (operator.isEmpty() || currentNumber.isEmpty()) {
            return;
        }

        double secondNumber = Double.parseDouble(currentNumber);
        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber == 0) {
                    tvDisplay.setText("Error");
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        if (result == (long) result) {
            tvDisplay.setText(String.valueOf((long) result));
            currentNumber = String.valueOf((long) result);
        } else {
            tvDisplay.setText(String.valueOf(result));
            currentNumber = String.valueOf(result);
        }

        operator = "";
        isNewNumber = true;
    }
}