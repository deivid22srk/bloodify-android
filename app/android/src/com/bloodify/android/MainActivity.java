package com.bloodify.android;

import android.app.Activity;
import android.os.Bundle;
import org.bloodlang.ui.BloodView;

public final class MainActivity extends Activity {
    static {
        System.loadLibrary("app");
    }

    private BloodView view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        view = new BloodView(this);
        view.setId(R.id.blood);
        view.setDarkStatusBarIcons(false);
        setContentView(view);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
