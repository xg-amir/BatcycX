package com.amir.cyclecount;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private TextView countView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        countView = new TextView(this);
        countView.setGravity(Gravity.CENTER);
        countView.setTextColor(Color.WHITE);
        countView.setTextSize(54);
        countView.setIncludeFontPadding(false);
        countView.setTypeface(android.graphics.Typeface.create("sans-serif", 0));
        countView.setBackgroundColor(Color.BLACK);
        countView.setContentDescription("Battery cycle count");
        setContentView(countView);
        updateCount();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (countView != null) updateCount();
    }

    @SuppressWarnings("deprecation")
    private void updateCount() {
        Intent battery = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        int cycles = -1;
        if (Build.VERSION.SDK_INT >= 34 && battery != null) {
            cycles = battery.getIntExtra("android.os.extra.CYCLE_COUNT", -1);
        }
        countView.setText(cycles >= 0 ? String.valueOf(cycles) : "—");
    }
}
