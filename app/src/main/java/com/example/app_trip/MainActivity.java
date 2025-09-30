package com.example.app_trip;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_LOCATION_PERMISSION = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.textView);
        Intent intent = getIntent();
        String WhereName = intent.getStringExtra("WhereName");
        if (WhereName != null) {
            textView.setText(WhereName);
        }


        if (hasLocationPermission()) {
            startLocationService();
        } else {
            requestLocationPermission();
        }
    }

    private boolean hasLocationPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestLocationPermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                REQUEST_LOCATION_PERMISSION);
    }

    private void startLocationService() {
        Intent serviceIntent = new Intent(this, LocationForegroundService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_LOCATION_PERMISSION) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationService();
            } else {
                // 권한 거부됨: 안내 메시지 출력하거나 기능 제한
            }
        }
    }

    public void onclick(View view) {
        if (view.getId() == R.id.btn_trip) {
            Intent intent = new Intent(MainActivity.this, TripActivity.class);
            startActivity(intent);
        }

        if (view.getId() == R.id.btn_achievement) {
            TextView textView = findViewById(R.id.textView);
            String whereName = textView.getText().toString();

            Intent intent_achievement = new Intent(MainActivity.this, Achievement.class);
            intent_achievement.putExtra("WhereName", whereName);
            startActivity(intent_achievement);
        }

        if (view.getId() == R.id.btn_quiz) {
            TextView textView = findViewById(R.id.textView);
            String QuizID = textView.getText().toString();

            Intent intent_quiz= new Intent(MainActivity.this, QuizActivity.class);
            intent_quiz.putExtra("QuizID", QuizID);
            startActivity(intent_quiz);
        }
        if (view.getId() == R.id.btn_quit){
            finish();
        }
    }
}
