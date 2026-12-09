package edu.com.example.baith2_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtSoA, edtSoB, edtKetQua;
    private Button btnTinhTong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSoA = findViewById(R.id.edtSoA);
        edtSoB = findViewById(R.id.edtSoB);
        edtKetQua = findViewById(R.id.edtKetQua);
        btnTinhTong = findViewById(R.id.btnTinhTong);

        btnTinhTong.setOnClickListener(v -> {
            String strA = edtSoA.getText().toString().trim();
            String strB = edtSoB.getText().toString().trim();

            if (strA.isEmpty() || strB.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ 2 số", Toast.LENGTH_SHORT).show();
                return;
            }

            double a = Double.parseDouble(strA);
            double b = Double.parseDouble(strB);
            double tong = a + b;

            if (tong == (long) tong) {
                edtKetQua.setText(String.valueOf((long) tong));
            } else {
                edtKetQua.setText(String.valueOf(tong));
            }
        });
    }
}