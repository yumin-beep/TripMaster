package com.example.app_trip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AchievementsAdapter extends RecyclerView.Adapter<AchievementsAdapter.ViewHolder> {

    private List<Achievements_list> achievements;

    public AchievementsAdapter(List<Achievements_list> achievements) {
        this.achievements = achievements;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_achievement, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Achievements_list achievement = achievements.get(position);

        holder.titleTextView.setText(achievement.getTitle());
        holder.messageTextView.setText(achievement.getMessage());

        // 누적 시간 (밀리초)
        long accumulatedTime = achievement.getTriggerTimeMillis();
        long requiredTime = 600_000; // 10분

        // 백분율로 변환
        int percent = (int) ((accumulatedTime * 100) / requiredTime);
        if (percent > 100) percent = 100;

        int minutes = (int) (accumulatedTime / 1000 / 60);
        int seconds = (int) ((accumulatedTime / 1000) % 60);

        String progressText = "진행 시간: " + minutes + "분 " + seconds + "초 (" + percent + "%)";
        holder.progressText.setText(progressText);
        holder.progressBar.setProgress(percent);

        // 업적 달성 여부에 따라 아이콘 설정
        if (accumulatedTime >= requiredTime) {
            holder.statusImageView.setImageResource(R.drawable.achieved_icon);
            holder.statusImageView.setVisibility(View.VISIBLE); // 아이콘 보이기
        } else {
            holder.statusImageView.setVisibility(View.GONE); // 아이콘 숨기기
        }
    }

    @Override
    public int getItemCount() {
        return achievements.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView, messageTextView, progressText;
        ProgressBar progressBar;
        ImageView statusImageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.title);
            messageTextView = itemView.findViewById(R.id.message);
            progressText = itemView.findViewById(R.id.progressText);
            progressBar = itemView.findViewById(R.id.progressBar);
            statusImageView = itemView.findViewById(R.id.status_icon);
        }
    }
}
