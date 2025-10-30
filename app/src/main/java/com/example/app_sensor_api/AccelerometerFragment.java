package com.example.app_sensor_api;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AccelerometerFragment extends Fragment implements SensorEventListener {
    public interface MotionListener {
        void onMotionChanged(boolean moving);
    }

    private SensorManager sensorManager;
    private Sensor accel;
    private TextView tvX, tvY, tvZ, tvState;
    private MotionListener motionListener;

    private static final float THRESHOLD = 1.5f;
    private static final float ALPHA = 0.8f;
    private float[] gravity = new float[3];
    private boolean lastMoving = false;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof MotionListener) {
            motionListener = (MotionListener) context;
        } else {
            throw new IllegalStateException("Activity must implement MotionListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_accelerometer, container, false);
        tvX = v.findViewById(R.id.tvX);
        tvY = v.findViewById(R.id.tvY);
        tvZ = v.findViewById(R.id.tvZ);
        tvState = v.findViewById(R.id.tvState);
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        sensorManager = (SensorManager) requireContext().getSystemService(Context.SENSOR_SERVICE);
        accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (accel != null) {
            sensorManager.registerListener(this, accel, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        gravity[0] = ALPHA * gravity[0] + (1 - ALPHA) * event.values[0];
        gravity[1] = ALPHA * gravity[1] + (1 - ALPHA) * event.values[1];
        gravity[2] = ALPHA * gravity[2] + (1 - ALPHA) * event.values[2];

        float x = event.values[0] - gravity[0];
        float y = event.values[1] - gravity[1];
        float z = event.values[2] - gravity[2];

        tvX.setText(String.format("X: %.2f", x));
        tvY.setText(String.format("Y: %.2f", y));
        tvZ.setText(String.format("Z: %.2f", z));

        double magnitude = Math.sqrt(x*x + y*y + z*z);
        boolean moving = magnitude > THRESHOLD;

        if (moving != lastMoving) {
            lastMoving = moving;
            tvState.setText(moving ? "Estado: En movimiento" : "Estado: Quieto");
            if (motionListener != null) motionListener.onMotionChanged(moving);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) { /* no-op */ }
}
