package com.anderson.avarege_grades;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtGrade1, edtGrade2, edtGrade3, edtGrade4, edtAbsence;
    Button btnCalculate;

   TextView txtResult;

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

        edtGrade1 = findViewById(R.id.edtGrade1);
        edtGrade2 = findViewById(R.id.edtGrade2);
        edtGrade3 = findViewById(R.id.edtGrade3);
        edtGrade4 = findViewById(R.id.edtGrade4);
        edtAbsence = findViewById(R.id.edtAbsence);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);

        btnCalculate.setOnClickListener(v -> calculateGrade());

    }

    public void calculateGrade(){
        double grade1 = Double.parseDouble(edtGrade1.getText().toString());
        double grade2 = Double.parseDouble(edtGrade2.getText().toString());
        double grade3 = Double.parseDouble(edtGrade3.getText().toString());
        double grade4 = Double.parseDouble(edtGrade4.getText().toString());
        double numAbsence = Double.parseDouble(edtAbsence.getText().toString());

        int totalClasses = 100;
        double percentAbsence = numAbsence * 100 / totalClasses;
        double resultGrade = (grade1 + grade2 + grade3 + grade4) / 4;

        if (resultGrade >= 7 && percentAbsence <= 25) {
            txtResult.setText("Student approved!");
        }else {
            txtResult.setText("REPORVED!");
        }



    }
}