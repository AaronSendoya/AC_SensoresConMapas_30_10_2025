package com.example.app_sensor_api;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MotionMapFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap gmap;
    private Marker marker;
    private boolean pendingMovingState = false;
    private boolean ready = false;

    private static final LatLng SANTA_CRUZ = new LatLng(-17.78629, -63.18117);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_map, container, false);

        SupportMapFragment smf = (SupportMapFragment) getChildFragmentManager()
                .findFragmentById(R.id.supportMap);
        if (smf != null) smf.getMapAsync(this);

        return v;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        gmap = googleMap;
        ready = true;

        marker = gmap.addMarker(new MarkerOptions()
                .position(SANTA_CRUZ)
                .title("Santa Cruz (Quieto)")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));

        gmap.moveCamera(CameraUpdateFactory.newLatLngZoom(SANTA_CRUZ, 13f));

        applyMovingState(pendingMovingState);
    }

    public void setMoving(boolean moving) {
        pendingMovingState = moving;
        if (ready) applyMovingState(moving);
    }

    private void applyMovingState(boolean moving) {
        if (marker == null) return;
        marker.setTitle(moving ? "¡En movimiento!" : "Quieto");
        marker.setIcon(BitmapDescriptorFactory.defaultMarker(
                moving ? BitmapDescriptorFactory.HUE_RED : BitmapDescriptorFactory.HUE_GREEN));
        marker.showInfoWindow();
    }
}
