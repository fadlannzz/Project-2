package com.example.project2;

import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.RadioGroup;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private String NN;
    private String NR;
    private String Type;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

         EditText A = findViewById(R.id.N1);
         EditText q = findViewById(R.id.x1);
    RadioGroup radioGroup = findViewById(R.id.A1);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.b1) {
                Type = "BNI";
            } else if (checkedId == R.id.b2) {
                Type = "BRI";
            } else if (checkedId == R.id.b3) {
                Type = "BCA";
         }
});

        Button button = findViewById(R.id.button1);
        button.setOnClickListener(v -> {
            NN = A.getText().toString();
            NR = q.getText().toString();
            Toast.makeText(
                    MainActivity.this,
                    "Menyimpan Data, Nama Nasabah: " + NN +
                            " | No. Rek: " + NR +
                            " | BANK: " + Type,
                    Toast.LENGTH_LONG
            ).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}