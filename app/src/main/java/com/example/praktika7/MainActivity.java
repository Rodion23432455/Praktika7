package com.example.praktika7;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.praktika7.R;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout myConstraintLayout;
    private TextView myTextView;
    private TextView timerTextView;

    private Button redButton;
    private Button yellowButton;
    private Button greenButton;
    private Button autoButton;

    private CountDownTimer countDownTimer;
    private boolean isAutoRunning = false;
    private int currentColorStep = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myConstraintLayout = findViewById(R.id.root_layout);
        myTextView = findViewById(R.id.textView);
        timerTextView = findViewById(R.id.textView_timer);

        redButton = findViewById(R.id.button_red);
        yellowButton = findViewById(R.id.button_yellow);
        greenButton = findViewById(R.id.button_green);
        autoButton = findViewById(R.id.button_auto);


        yellowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myTextView.setText(R.string.yellow);
                myConstraintLayout.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.yellowColor));
            }
        });


        autoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isAutoRunning) {
                    stopAutoMode();
                } else {
                    startAutoMode();
                }
            }
        });
    }


    public void onRedButtonClick(View view) {
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }

    public void onGreenButtonClick(View view) {
        myTextView.setText(R.string.green);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));
    }


    private void startAutoMode() {
        isAutoRunning = true;
        autoButton.setText(R.string.stop);

        setManualButtonsEnabled(false);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor));

        currentColorStep = 0;
        applyAutoButtonColor();
        startTimerCycle();
    }


    private void stopAutoMode() {
        isAutoRunning = false;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        autoButton.setText(R.string.auto);
        timerTextView.setText(R.string.timer_default);


        setManualButtonsEnabled(true);
        resetButtonsColor();


        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }

    private void startTimerCycle() {
        countDownTimer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondsLeft = millisUntilFinished / 1000;
                timerTextView.setText(String.format(Locale.getDefault(), "00:%02d", secondsLeft));
            }

            @Override
            public void onFinish() {
                currentColorStep = (currentColorStep + 1) % 3;
                applyAutoButtonColor();
                if (isAutoRunning) {
                    startTimerCycle();
                }
            }
        }.start();
    }


    private void applyAutoButtonColor() {
        resetButtonsColor();
        if (currentColorStep == 0) {
            myTextView.setText(R.string.red);
            redButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.redColor)));
        } else if (currentColorStep == 1) {
            myTextView.setText(R.string.yellow);
            yellowButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.yellowColor)));
        } else if (currentColorStep == 2) {
            myTextView.setText(R.string.green);
            greenButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.greenColor)));
        }
    }


    private void resetButtonsColor() {
        ColorStateList defaultColor = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.purple_500));
        redButton.setBackgroundTintList(defaultColor);
        yellowButton.setBackgroundTintList(defaultColor);
        greenButton.setBackgroundTintList(defaultColor);
    }


    private void setManualButtonsEnabled(boolean enabled) {
        redButton.setEnabled(enabled);
        yellowButton.setEnabled(enabled);
        greenButton.setEnabled(enabled);
    }
}
