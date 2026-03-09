package ru.mirea.fokiniv.control_lesson1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvPhone = findViewById(R.id.tvPhone);
        TextView tvBank = findViewById(R.id.tvBank);

        Button btnContinue = findViewById(R.id.btnContinue);
        CheckBox checkBox = findViewById(R.id.check_box);

        EditText etAmount = findViewById(R.id.etAmount);
        EditText etMessage = findViewById(R.id.etMessage);

        tvTitle.setText("Перевод через СБП");
        tvPhone.setText("+7 (914) 385-77-02");
        btnContinue.setText("Продолжить");
        checkBox.setChecked(true);

        btnContinue.setOnClickListener(v -> {
            String bank = tvBank.getText().toString();
            String amount = etAmount.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (amount.isEmpty()) {
                etAmount.setError("Введите сумму");
                return;
            }

            Toast.makeText(
                    MainActivity.this,
                    "Банк: " + bank + "\nСумма: " + amount + " ₽\nСообщение: " + message,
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