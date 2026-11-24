package com.anderson.avarege_grades;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtGrade1, edtGrade2, edtGrade3, edtGrade4, edtAbsence;
    Button btnCalculate;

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

        btnCalculate.setOnClickListener(v -> calculateGrade());

    }

    public void calculateGrade(){
        int grade1 = edtGrade1.getInputType();
        int grade2 = edtGrade2.getInputType();
        int grade3 = edtGrade3.getInputType();
        int grade4 = edtGrade4.getInputType();
        int numAbsence = edtAbsence.getInputType();




        int resultGrade = grade1 + grade2 + grade3 + grade4 / 4;


        if (resultGrade >= 7 ) {
            System.out.println("Student approved!");
        }else {
            System.out.println("REPPROVED!");
        }



    }
}