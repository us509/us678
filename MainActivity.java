package com.us.testapp;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.parseColor("#0F172A"));
        root.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("U S Cloud Test App");
        title.setTextColor(Color.parseColor("#38BDF8"));
        title.setTextSize(26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Build Successful!\nDevice: " + Build.MANUFACTURER + " " + Build.MODEL
                + "\nAndroid: " + Build.VERSION.RELEASE);
        subtitle.setTextColor(Color.parseColor("#CBD5E1"));
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 24, 0, 36);
        root.addView(subtitle);

        final TextView tvCounter = new TextView(this);
        tvCounter.setText("Clicks: 0");
        tvCounter.setTextColor(Color.parseColor("#4ADE80"));
        tvCounter.setTextSize(20);
        tvCounter.setTypeface(Typeface.DEFAULT_BOLD);
        tvCounter.setGravity(Gravity.CENTER);
        tvCounter.setPadding(0, 0, 0, 28);
        root.addView(tvCounter);

        Button btnTest = new Button(this);
        btnTest.setText("Tap to Test");
        btnTest.setAllCaps(false);
        btnTest.setTextColor(Color.WHITE);
        btnTest.setTextSize(16);
        btnTest.setTypeface(Typeface.DEFAULT_BOLD);
        btnTest.setPadding(60, 28, 60, 28);

        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor("#0284C7"));
        gd.setCornerRadius(24);
        btnTest.setBackground(gd);

        btnTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clickCount++;
                tvCounter.setText("Clicks: " + clickCount);
                Toast.makeText(MainActivity.this, "Working Perfect! Count: " + clickCount, Toast.LENGTH_SHORT).show();
            }
        });

        root.addView(btnTest, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(root);
    }
}
