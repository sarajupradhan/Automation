package com.example.automationtraining;

import android.app.Activity;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = findViewById(R.id.name_input);
        EditText email = findViewById(R.id.email_input);
        TextView result = findViewById(R.id.result_text);

        findViewById(R.id.submit_button).setOnClickListener(view -> {
            if (name.getText().toString().trim().isEmpty()) {
                result.setText(R.string.name_required);
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email.getText().toString().trim()).matches()) {
                result.setText(R.string.email_invalid);
            } else {
                result.setText(R.string.submit_success);
            }
        });

        findViewById(R.id.reset_button).setOnClickListener(view -> {
            name.setText("");
            email.setText("");
            result.setText(R.string.initial_result);
        });
    }
}
