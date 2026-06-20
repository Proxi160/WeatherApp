package com.example.weatherapp;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;

public class LocationHelper {

    private final FusedLocationProviderClient fusedLocationProviderClient;

    public interface LocationCallback {
        void onLocationReceived(double latitude, double longitude);
    }

    public LocationHelper(Context context) {
        fusedLocationProviderClient =
                LocationServices.getFusedLocationProviderClient(context);
    }

    @SuppressLint("MissingPermission")
    public void getCurrentLocation(
            Context context,
            LocationCallback callback
    ) {

        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        fusedLocationProviderClient
                .getCurrentLocation(
                        Priority.PRIORITY_HIGH_ACCURACY,
                        null
                )
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        callback.onLocationReceived(
                                location.getLatitude(),
                                location.getLongitude()
                        );

                    }

                });

    }
}