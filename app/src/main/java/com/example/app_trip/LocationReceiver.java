package com.example.app_trip;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class LocationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && intent.getAction() != null
                && intent.getAction().equals("com.example.app_trip.LOCATION_UPDATE")) {

            double lat = intent.getDoubleExtra("latitude", 0.0);
            double lng = intent.getDoubleExtra("longitude", 0.0);

            Log.d("LocationReceiver", "📍 현재 위치: 위도=" + lat + ", 경도=" + lng);

            // TODO: 이 위치 정보를 어디에 전달하거나 활용할지 여기서 결정 가능
            // 예: UI 업데이트, ViewModel로 전달, SharedPreferences 저장 등
        }
    }
}
