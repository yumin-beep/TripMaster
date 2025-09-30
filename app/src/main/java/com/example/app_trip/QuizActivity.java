package com.example.app_trip;

// QuizActivity.java

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Map;

public class QuizActivity extends AppCompatActivity {

    private TextView questionText;
    private Button[] buttons = new Button[4];
    private List<QuizList.Quiz> quizList;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        buttons[0] = findViewById(R.id.button3);
        buttons[1] = findViewById(R.id.button4);
        buttons[2] = findViewById(R.id.button5);
        buttons[3] = findViewById(R.id.button6);

        // MainActivity에서 전달된 QuizID 받기
        Intent intent = getIntent();
        String quizId = intent.getStringExtra("QuizID");

        Map<String, List<QuizList.Quiz>> groupedQuizzes = QuizList.getGroupedQuizMap();
        quizList = groupedQuizzes.get(quizId);

        if (quizList != null && !quizList.isEmpty()) {
            showQuiz(quizList.get(currentIndex));
        } else {
            questionText.setText("해당 퀴즈 ID에 맞는 문제가 없습니다.");
        }
    }

    private void showQuiz(QuizList.Quiz quiz) {
        questionText.setText(quiz.question);
        for (int i = 0; i < 4; i++) {
            buttons[i].setText(quiz.choices[i]);
            final int selected = i;
            buttons[i].setOnClickListener(v -> checkAnswer(selected));
        }
    }

    private void checkAnswer(int selectedIndex) {
        QuizList.Quiz quiz = quizList.get(currentIndex);
        if (selectedIndex == quiz.correctIndex) {
            Toast.makeText(this, "정답입니다!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "오답입니다!", Toast.LENGTH_SHORT).show();
        }

        currentIndex++;
        if (currentIndex < quizList.size()) {
            showQuiz(quizList.get(currentIndex));
        } else {
            questionText.setText("모든 문제를 풀었습니다! 5초후 메인화면으로 돌아갑니다.");
            for (Button btn : buttons) {
                btn.setEnabled(false);
                btn.setText("");
            }

            // 5초 후에 액티비티 종료(뒤로 가기)
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    finish(); // 현재 액티비티 종료
                }
            }, 5000); // 5000ms = 5초
        }

    }}