package com.example.app_trip;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Achievement extends AppCompatActivity {

    private RecyclerView achievementsRecyclerView;
    private AchievementsAdapter adapter;
    private List<Achievements_list> allAchievementsList;
    private List<Achievements_list> filteredList;

    private Handler handler = new Handler();
    private SharedPreferences prefs;

    private double currentLat = 0.0;
    private double currentLng = 0.0;

    private final BroadcastReceiver locationReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            currentLat = intent.getDoubleExtra("latitude", 0.0);
            currentLng = intent.getDoubleExtra("longitude", 0.0);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievement);

        achievementsRecyclerView = findViewById(R.id.achievementsRecyclerView);
        achievementsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        prefs = getSharedPreferences("location_timer", MODE_PRIVATE);

        Intent intent = getIntent();
        String whereName = intent.getStringExtra("WhereName");

        allAchievementsList = new ArrayList<>();

        // 대구
        allAchievementsList.add(new Achievements_list(0, "서문시장 맛보기!", "대구의 전통시장 서문시장을 방문했습니다!", "대구", 35.8665, 128.5912));
        allAchievementsList.add(new Achievements_list(0, "83타워 올라보기!", "83타워에 올라 대구 시내를 내려다봤습니다!", "대구", 35.8534, 128.5677));
        allAchievementsList.add(new Achievements_list(0, "이월드 놀이기구 탑승!", "이월드에서 짜릿한 놀이기구를 탔습니다!", "대구", 35.8530, 128.5646));
        allAchievementsList.add(new Achievements_list(0, "달성공원 방문!", "대구의 달성공원에 도착했습니다!", "대구", 35.8579, 128.5668));
        allAchievementsList.add(new Achievements_list(0, "수성못 산책!", "대구의 수성못에 머물렀습니다!", "대구", 35.8294, 128.6282));
        allAchievementsList.add(new Achievements_list(0, "집으로 퇴근!", "집이다!", "대구", 35.893310, 128.852275));

        // 서울
        allAchievementsList.add(new Achievements_list(0, "경복궁 탐방!", "서울의 중심 경복궁을 방문했습니다!", "서울", 37.5796, 126.9770));
        allAchievementsList.add(new Achievements_list(0, "남산타워 정복!", "남산타워에 올라 서울을 내려다보았습니다!", "서울", 37.5512, 126.9882));
        allAchievementsList.add(new Achievements_list(0, "홍대 거리 산책!", "홍대 앞 예술의 거리를 걸었습니다!", "서울", 37.5563, 126.9220));
        allAchievementsList.add(new Achievements_list(0, "서울 광화문!", "서울의 중심 광화문 방문", "서울", 37.5759, 126.9768));

        // 부산
        allAchievementsList.add(new Achievements_list(0, "해운대 해변 도착!", "부산의 대표 해변 해운대에 왔습니다!", "부산", 35.1587, 129.1604));
        allAchievementsList.add(new Achievements_list(0, "광안대교 감상!", "광안대교의 야경을 감상했습니다!", "부산", 35.1534, 129.1186));
        allAchievementsList.add(new Achievements_list(0, "감천문화마을 탐험!", "감천문화마을의 예술 골목을 구경했습니다!", "부산", 35.0972, 129.0107));

        // 인천
        allAchievementsList.add(new Achievements_list(0, "차이나타운 걷기!", "인천 차이나타운을 방문했습니다!", "인천", 37.4746, 126.6169));
        allAchievementsList.add(new Achievements_list(0, "송도 센트럴파크 산책!", "송도에서 도심 속 자연을 만끽했습니다!", "인천", 37.3909, 126.6394));
        allAchievementsList.add(new Achievements_list(0, "월미도 야경 보기!", "월미도에서 바다 야경을 감상했습니다!", "인천", 37.4702, 126.6074));

        // 광주
        allAchievementsList.add(new Achievements_list(0, "무등산 등반 성공!", "광주의 상징 무등산을 올랐습니다!", "광주", 35.1461, 126.9992));
        allAchievementsList.add(new Achievements_list(0, "양림동 역사마을 투어!", "광주의 양림동에서 근대사를 느꼈습니다!", "광주", 35.1442, 126.9234));
        allAchievementsList.add(new Achievements_list(0, "광주 비엔날레 관람!", "예술 축제 광주 비엔날레를 경험했습니다!", "광주", 35.1747, 126.8938));

        // 대전
        allAchievementsList.add(new Achievements_list(0, "엑스포과학공원 체험!", "대전 엑스포과학공원을 체험했습니다!", "대전", 36.3764, 127.3861));
        allAchievementsList.add(new Achievements_list(0, "한밭수목원 힐링!", "한밭수목원에서 자연을 느꼈습니다!", "대전", 36.3690, 127.3866));
        allAchievementsList.add(new Achievements_list(0, "성심당 빵 맛보기!", "대전의 명물 성심당 빵을 먹었습니다!", "대전", 36.3287, 127.4236));

        // 울산
        allAchievementsList.add(new Achievements_list(0, "대왕암공원 탐방!", "울산의 절경 대왕암공원을 다녀왔습니다!", "울산", 35.5377, 129.4412));
        allAchievementsList.add(new Achievements_list(0, "태화강 국가정원 산책!", "울산의 태화강 정원에서 산책했습니다!", "울산", 35.5512, 129.3072));
        // 수원
        allAchievementsList.add(new Achievements_list(0, "수원 화성 산책!", "수원의 자랑 화성에 다녀왔습니다!", "수원", 37.2911, 127.0089));
        allAchievementsList.add(new Achievements_list(0, "팔달문 야경 감상!", "팔달문에서 아름다운 야경을 보았습니다!", "수원", 37.2819, 127.0165));
        allAchievementsList.add(new Achievements_list(0, "수원 박물관 탐방!", "수원박물관에서 지역 역사를 배웠습니다!", "수원", 37.2695, 127.0006));

        // 창원
        allAchievementsList.add(new Achievements_list(0, "용지공원 산책!", "창원의 중심, 용지공원을 거닐었습니다!", "창원", 35.2285, 128.6811));
        allAchievementsList.add(new Achievements_list(0, "마산 어시장 방문!", "마산의 전통시장인 어시장을 구경했습니다!", "창원", 35.1984, 128.5704));
        allAchievementsList.add(new Achievements_list(0, "창원NC파크 관람!", "NC 다이노스의 홈구장을 방문했습니다!", "창원", 35.2197, 128.5821));

        // 성남
        allAchievementsList.add(new Achievements_list(0, "분당 중앙공원 나들이!", "자연과 함께하는 분당 중앙공원 산책!", "성남", 37.3856, 127.1210));
        allAchievementsList.add(new Achievements_list(0, "율동공원에서 힐링!", "율동공원에서 여유를 즐겼습니다!", "성남", 37.3781, 127.1460));
        allAchievementsList.add(new Achievements_list(0, "성남 아트센터 관람!", "문화예술의 중심 아트센터를 방문했습니다!", "성남", 37.4106, 127.1239));

        // 고양
        allAchievementsList.add(new Achievements_list(0, "고양 호수공원 산책!", "도심 속의 휴식처, 호수공원에 왔습니다!", "고양", 37.6569, 126.7843));
        allAchievementsList.add(new Achievements_list(0, "킨텍스 행사 참여!", "고양 킨텍스에서 열린 박람회에 참여했습니다!", "고양", 37.6689, 126.7452));
        allAchievementsList.add(new Achievements_list(0, "일산 벚꽃길 걷기!", "봄의 정취를 느끼며 벚꽃길을 걸었습니다!", "고양", 37.6762, 126.7886));

        // 용인
        allAchievementsList.add(new Achievements_list(0, "에버랜드 놀이기구 정복!", "에버랜드에서 하루종일 놀았습니다!", "용인", 37.2973, 127.1245));
        allAchievementsList.add(new Achievements_list(0, "한국민속촌 방문!", "용인의 한국민속촌에서 전통문화를 체험!", "용인", 37.2594, 127.1140));
        allAchievementsList.add(new Achievements_list(0, "경안천 산책!", "경안천에서 맑은 공기를 마셨습니다!", "용인", 37.2333, 127.2133));

        // 청주
        allAchievementsList.add(new Achievements_list(0, "상당산성 등반!", "청주의 역사가 살아 숨쉬는 상당산성 등반!", "청주", 36.6368, 127.4800));
        allAchievementsList.add(new Achievements_list(0, "청주 고인쇄박물관 관람!", "세계 최고 금속활자에 대해 배웠습니다!", "청주", 36.6424, 127.4899));
        allAchievementsList.add(new Achievements_list(0, "청주 예술의전당 체험!", "예술과 문화를 만끽했습니다!", "청주", 36.6377, 127.4267));

        // 전주
        allAchievementsList.add(new Achievements_list(0, "한옥마을 산책!", "전통이 살아있는 한옥마을을 거닐었습니다!", "전주", 35.8219, 127.1489));
        allAchievementsList.add(new Achievements_list(0, "전주비빔밥 먹방!", "전주의 명물 비빔밥을 맛봤습니다!", "전주", 35.8214, 127.1465));
        allAchievementsList.add(new Achievements_list(0, "경기전 탐방!", "조선 왕실의 역사를 배웠습니다!", "전주", 35.8150, 127.1528));

        // 제주
        allAchievementsList.add(new Achievements_list(0, "용두암 감상!", "제주의 용머리 바위, 용두암에서 자연을 느꼈습니다!", "제주", 33.4996, 126.5312));
        allAchievementsList.add(new Achievements_list(0, "한라산 등반!", "제주의 상징 한라산을 올랐습니다!", "제주", 33.3617, 126.5335));
        allAchievementsList.add(new Achievements_list(0, "성산일출봉 일출 보기!", "장엄한 일출을 눈에 담았습니다!", "제주", 33.4588, 126.9425));

        // 포항
        allAchievementsList.add(new Achievements_list(0, "호미곶 해맞이!", "대한민국에서 가장 먼저 해가 뜨는 곳!", "포항", 36.0722, 129.5667));
        allAchievementsList.add(new Achievements_list(0, "영일대해수욕장 산책!", "바닷가 산책로를 따라 걷는 여유!", "포항", 36.0673, 129.3839));
        allAchievementsList.add(new Achievements_list(0, "포스코 야경 감상!", "철강 도시의 야경을 감상했습니다!", "포항", 36.0406, 129.3714));

        // 진주
        allAchievementsList.add(new Achievements_list(0, "진주성 탐방!", "임진왜란의 격전지, 진주성을 다녀왔습니다!", "진주", 35.1883, 128.0825));
        allAchievementsList.add(new Achievements_list(0, "남강유등축제 즐기기!", "진주의 빛 축제를 만끽했습니다!", "진주", 35.1798, 128.1110));
        allAchievementsList.add(new Achievements_list(0, "촉석루 감상!", "역사 깊은 누각 촉석루를 방문했습니다!", "진주", 35.1892, 128.0818));

        // 안산
        allAchievementsList.add(new Achievements_list(0, "대부도 여행!", "안산의 명소 대부도에서 바닷바람을 느꼈습니다!", "안산", 37.3271, 126.4720));
        allAchievementsList.add(new Achievements_list(0, "갈대습지 산책!", "갈대숲 속을 거닐며 자연을 즐겼습니다!", "안산", 37.2992, 126.8146));
        allAchievementsList.add(new Achievements_list(0, "안산문화예술의전당 공연 관람!", "문화공연을 즐겼습니다!", "안산", 37.3179, 126.8386));

        // 남양주
        allAchievementsList.add(new Achievements_list(0, "다산생태공원 산책!", "조용한 자연 속에서 힐링했습니다!", "남양주", 37.6522, 127.2401));
        allAchievementsList.add(new Achievements_list(0, "수종사 방문!", "조망이 뛰어난 수종사에서 차를 마셨습니다!", "남양주", 37.5580, 127.3107));
        allAchievementsList.add(new Achievements_list(0, "운길산 등반!", "운길산 정상에서 멋진 풍경을 보았습니다!", "남양주", 37.5651, 127.3127));



        filteredList = new ArrayList<>();
        for (Achievements_list item : allAchievementsList) {
            if (item.getID().equals(whereName)) {
                filteredList.add(item);
            }
        }

        adapter = new AchievementsAdapter(filteredList);
        achievementsRecyclerView.setAdapter(adapter);

        handler.post(updateRunnable);
    }

    private final Runnable updateRunnable = new Runnable() {
        @Override
        public void run() {
            for (Achievements_list achievement : filteredList) {
                // 🔧 여기서 키 포맷 수정
                String key = "accumulated_" + achievement.getID() + "_" +
                        achievement.getLatitude() + "_" + achievement.getLongitude();
                long accumulated = prefs.getLong(key, 0L);
                achievement.setTriggerTimeMillis(accumulated);
            }

            adapter.notifyDataSetChanged();  // ✅ UI 반영
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter filter = new IntentFilter("com.example.app_trip.LOCATION_UPDATE");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(locationReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(locationReceiver, filter);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(locationReceiver);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateRunnable);
    }
}
