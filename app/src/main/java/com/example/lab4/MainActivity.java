package com.example.lab4;


public class MainActivity extends androidx.appcompat.app.AppCompatActivity {

    android.widget.RadioGroup options1, options2, options3, options4, options5;
    android.widget.Button submitButton;
    android.widget.TextView scoreText;

    @Override
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        options1 = findViewById(R.id.options1);
        options2 = findViewById(R.id.options2);
        options3 = findViewById(R.id.options3);
        options4 = findViewById(R.id.options4);
        options5 = findViewById(R.id.options5);
        submitButton = findViewById(R.id.submit);
        scoreText = findViewById(R.id.scoreText);

        submitButton.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                int score = 0;

                if (options1.getCheckedRadioButtonId() == R.id.q1_option1) score++;
                if (options2.getCheckedRadioButtonId() == R.id.q2_option3) score++;
                if (options3.getCheckedRadioButtonId() == R.id.q3_option3) score++;
                if (options4.getCheckedRadioButtonId() == R.id.q4_option2) score++;
                if (options5.getCheckedRadioButtonId() == R.id.q5_option3) score++;

                scoreText.setText("Your Score: " + score + " / 5");
                android.widget.Toast.makeText(MainActivity.this, "You scored " + score + " out of 5", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }
}
