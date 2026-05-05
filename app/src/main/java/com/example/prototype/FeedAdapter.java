package com.example.prototype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FeedAdapter extends RecyclerView.Adapter<FeedAdapter.FeedViewHolder> {

    private List<FeedItem> feedList;

    /**
     * 어댑터 생성자
     * @param feedList 표시할 피드 아이템 리스트
     */
    public FeedAdapter(List<FeedItem> feedList) {
        this.feedList = feedList;
    }

    /**
     * 각 아이템의 레이아웃(XML)을 인플레이트하여 뷰홀더를 생성하는 함수
     */
    @NonNull
    @Override
    public FeedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_feed_card, parent, false);
        return new FeedViewHolder(view);
    }

    /**
     * 생성된 뷰홀더에 실제 데이터를 결합(Binding)하는 함수
     */
    @Override
    public void onBindViewHolder(@NonNull FeedViewHolder holder, int position) {
        FeedItem item = feedList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvGameName.setText(item.getGameName());
        holder.tvTime.setText(item.getTimeAgo());
        holder.tvCategory.setText(item.getCategory());
        holder.tvSource.setText(item.getSource());
    }

    @Override
    public int getItemCount() {
        return feedList.size();
    }

    /**
     * 무한 스크롤 시 새로운 데이터를 리스트에 추가하는 함수
     * @param newItems 추가될 새로운 피드 리스트
     */
    public void addItems(List<FeedItem> newItems) {
        int startPos = feedList.size();
        feedList.addAll(newItems);
        notifyItemRangeInserted(startPos, newItems.size());
    }

    /**
     * 개별 카드 뷰의 컴포넌트를 정의하는 내부 클래스
     */
    static class FeedViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvGameName, tvTime, tvCategory, tvSource;

        public FeedViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvGameName = itemView.findViewById(R.id.tvGameName);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvSource = itemView.findViewById(R.id.tvSource);
        }
    }
}
