package com.example.performance_test;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class LoopActivity extends AppCompatActivity {
    Button m_button;
    TextView m_textView;
    boolean m_bIsStartLoop = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loop);
        m_button = findViewById(R.id.button);
        m_textView = findViewById(R.id.textView);

        m_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (m_bIsStartLoop) {
                    Intent intent = new Intent(LoopActivity.this, WebviewActivity.class);
                    startActivity(intent);
                }
                else
                {
                    Log.i("TimeLog", "Second Start");
                    for (int i=2000000000 ; i>=0 ; i--) {
                        //m_textView.setText(String.valueOf(i));
                    }
                    Log.i("TimeLog", "Second End");
                    m_textView.setText("Done");
                    m_bIsStartLoop = true;
                    m_button.setText("next");
                }
            }
        });
    }
}