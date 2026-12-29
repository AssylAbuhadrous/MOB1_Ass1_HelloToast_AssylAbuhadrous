package com.example.hellotoast;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.res.ColorStateList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hellotoast.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    private ActivityMainBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Hello Constraint");
        }


        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });


        if (savedInstanceState != null) {

            count = savedInstanceState.getInt("count", 0);

        }

        updateUI();

    }


    // Toast Button

    public void showToast(View view) {

        Toast.makeText(
                this,
                "Hello Toast",
                Toast.LENGTH_SHORT
        ).show();

    }


    // Count Button

    public void showCount(View view) {

        count++;

        updateUI();

    }


    // Zero Button

    public void showZero(View view) {

        count = 0;

        updateUI();

    }


    // Update Number and Colors

    private void updateUI() {

        binding.textDisplayCount.setText(String.valueOf(count));


        // Count Button Color

        if (count % 2 != 0) {

            binding.buttonCount.setBackgroundTintList(
                    ColorStateList.valueOf(
                            ContextCompat.getColor(
                                    this, R.color.count_green
                            )
                    )
            );

        } else {

            binding.buttonCount.setBackgroundTintList(
                    ColorStateList.valueOf(
                            ContextCompat.getColor(
                                    this, R.color.count_blue
                            )
                    )
            );

        }


        // Zero Button Color

        if (count == 0) {

            binding.buttonZero.setBackgroundTintList(
                    ColorStateList.valueOf(
                            ContextCompat.getColor(
                                    this, R.color.zero_gray
                            )
                    )
            );

        } else {

            binding.buttonZero.setBackgroundTintList(
                    ColorStateList.valueOf(
                            ContextCompat.getColor(
                                    this, R.color.zero_orange
                            )
                    )
            );

        }

    }


    // Save Count When Rotating Screen

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        super.onSaveInstanceState(outState);

        outState.putInt("count", count);

    }

}