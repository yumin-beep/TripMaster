package com.example.app_trip;

import java.util.*;

public class QuizList {

    public static Map<String, List<Quiz>> getGroupedQuizMap() {
        Map<String, List<Quiz>> quizMap = new HashMap<>();

        quizMap.put("대구", Arrays.asList(
                new Quiz("대구대는 대한민국 대학중 몇번째로 큰가요?", new String[]{"2", "1", "3", "4"}, 0),
                new Quiz("대구광역시의 대표적인 전통시장은 어디인가요?", new String[]{"서문시장", "남대문시장", "광장시장", "부산국제시장"}, 0),
                new Quiz("다음 중 대구에 있는 관광 명소는 무엇인가요?", new String[]{"팔공산", "북한산", "설악산", "한라산"}, 0)
        ));

        quizMap.put("서울", Arrays.asList(
                new Quiz("서울은 어디나라의 수도?", new String[]{"대한민국", "베트남", "유럽", "중국"}, 0),
                new Quiz("서울은 대한민국을 중심으로 어디에 위치해 있는가?", new String[]{"북", "서", "남", "동"}, 0)
        ));
        quizMap.put("부산", Arrays.asList(
                new Quiz("부산의 대표 해수욕장은 어디인가?", new String[]{"광안리", "해운대", "송정", "다대포"}, 1),
                new Quiz("부산을 가로지르는 대표적인 강은?", new String[]{"한강", "금강", "낙동강", "영산강"}, 2)
        ));



        quizMap.put("인천", Arrays.asList(
                new Quiz("인천에 있는 중국풍 관광지는?", new String[]{"송도", "차이나타운", "월미도", "강화도"}, 1),
                new Quiz("인천국제공항은 어떤 섬에 위치해 있나요?", new String[]{"강화도", "영흥도", "영종도", "무의도"}, 2)
        ));

        quizMap.put("광주", Arrays.asList(
                new Quiz("광주의 상징적인 산은?", new String[]{"계룡산", "무등산", "한라산", "북한산"}, 1),
                new Quiz("광주에서 열리는 현대미술 축제는?", new String[]{"비엔날레", "트리엔날레", "아트페어", "바이엔날레"}, 0)
        ));

        quizMap.put("대전", Arrays.asList(
                new Quiz("대전의 과학 테마파크는?", new String[]{"국립과학관", "엑스포과학공원", "로보파크", "사이언스월드"}, 1),
                new Quiz("대전의 유명한 빵집은?", new String[]{"성심당", "태극당", "리치몬드", "페스츄리하우스"}, 0)
        ));

        quizMap.put("울산", Arrays.asList(
                new Quiz("울산의 해안 절경 공원은?", new String[]{"이기대", "태종대", "대왕암공원", "해운대"}, 2),
                new Quiz("울산을 흐르는 대표적인 강은?", new String[]{"한강", "낙동강", "태화강", "섬강"}, 2)
        ));

        quizMap.put("수원", Arrays.asList(
                new Quiz("수원의 유네스코 세계문화유산은?", new String[]{"경복궁", "수원 화성", "창덕궁", "팔달궁"}, 1),
                new Quiz("수원은 어떤 빵으로 유명한가요?", new String[]{"통닭", "소금빵", "화성빵", "팥빵"}, 0) // 통닭이 유명합니다!
        ));

        quizMap.put("창원", Arrays.asList(
                new Quiz("창원에 있는 프로야구팀은?", new String[]{"LG 트윈스", "NC 다이노스", "롯데 자이언츠", "한화 이글스"}, 1),
                new Quiz("창원의 대표적인 공원은?", new String[]{"중앙공원", "용지공원", "경상공원", "창원공원"}, 1)
        ));

        quizMap.put("성남", Arrays.asList(
                new Quiz("성남의 대표 신도시는?", new String[]{"일산", "분당", "판교", "위례"}, 1),
                new Quiz("성남에 있는 대형 공연장은?", new String[]{"세종문화회관", "예술의전당", "성남아트센터", "KBS홀"}, 2)
        ));

        quizMap.put("고양", Arrays.asList(
                new Quiz("고양시에서 열리는 대형 전시회장은?", new String[]{"EXCO", "킨텍스", "BEXCO", "COEX"}, 1),
                new Quiz("고양시의 대표 공원은?", new String[]{"월드컵공원", "올림픽공원", "고양호수공원", "해바라기공원"}, 2)
        ));

        quizMap.put("용인", Arrays.asList(
                new Quiz("용인에 있는 대형 놀이공원은?", new String[]{"롯데월드", "서울랜드", "에버랜드", "월미랜드"}, 2),
                new Quiz("용인에 위치한 전통문화 체험지는?", new String[]{"한국민속촌", "전주한옥마을", "남산골한옥마을", "안동하회마을"}, 0)
        ));

        quizMap.put("청주", Arrays.asList(
                new Quiz("청주에서 볼 수 있는 유네스코 기록유산은?", new String[]{"직지심체요절", "팔만대장경", "훈민정음", "용비어천가"}, 0),
                new Quiz("청주에서 유명한 산은?", new String[]{"상당산성", "청계산", "북한산", "도봉산"}, 0)
        ));

        quizMap.put("전주", Arrays.asList(
                new Quiz("전주의 대표 관광지는?", new String[]{"한옥마을", "남이섬", "청계천", "경주월드"}, 0),
                new Quiz("전주의 대표적인 음식은?", new String[]{"김치찌개", "불고기", "전주비빔밥", "된장국"}, 2)
        ));

        quizMap.put("제주", Arrays.asList(
                new Quiz("제주도의 중심 산은?", new String[]{"설악산", "한라산", "지리산", "두륜산"}, 1),
                new Quiz("제주의 유명한 바위 지형은?", new String[]{"성산일출봉", "해운대", "경포대", "낙산사"}, 0)
        ));

        quizMap.put("포항", Arrays.asList(
                new Quiz("포항의 대표적인 해맞이 명소는?", new String[]{"성산일출봉", "간절곶", "호미곶", "정동진"}, 2),
                new Quiz("포항에 위치한 대기업은?", new String[]{"현대", "포스코", "LG", "한화"}, 1)
        ));

        quizMap.put("진주", Arrays.asList(
                new Quiz("진주성은 어느 전쟁과 관련이 있는가?", new String[]{"6.25전쟁", "청일전쟁", "임진왜란", "러일전쟁"}, 2),
                new Quiz("진주에서 열리는 빛 축제는?", new String[]{"불꽃축제", "남강유등축제", "한지축제", "전통등축제"}, 1)
        ));

        quizMap.put("안산", Arrays.asList(
                new Quiz("안산에서 가장 유명한 섬은?", new String[]{"영종도", "강화도", "대부도", "남이섬"}, 2),
                new Quiz("안산 갈대습지는 어떤 지역에 있는가?", new String[]{"화성", "시흥", "안산", "파주"}, 2)
        ));

        quizMap.put("남양주", Arrays.asList(
                new Quiz("남양주에 위치한 조선 실학자의 이름은?", new String[]{"이순신", "정약용", "세종대왕", "김정호"}, 1),
                new Quiz("남양주에서 유명한 산은?", new String[]{"운길산", "북한산", "지리산", "관악산"}, 0)
        ));


        return quizMap;
    }

    public static class Quiz {
        public String question;
        public String[] choices;
        public int correctIndex;

        public Quiz(String question, String[] choices, int correctIndex) {
            this.question = question;
            this.choices = choices;
            this.correctIndex = correctIndex;
        }
    }
}