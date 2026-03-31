package com.example.wifimonitor;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("APK creato correttamente 👍");
        tv.setTextSize(24);

        setContentView(tv);
    }
}
