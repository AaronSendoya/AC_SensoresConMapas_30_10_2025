package com.example.app_sensor_api;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements AccelerometerFragment.MotionListener {

    private MotionMapFragment mapFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            AccelerometerFragment accel = new AccelerometerFragment();
            mapFragment = new MotionMapFragment();

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.accel_container, accel)
                    .replace(R.id.map_container, mapFragment)
                    .commit();
        } else {
            mapFragment = (MotionMapFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.map_container);
        }
    }

    @Override
    public void onMotionChanged(boolean moving) {
        if (mapFragment != null) {
            mapFragment.setMoving(moving);
        }
    }
}
