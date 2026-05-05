package com.example.prototype;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private FeedAdapter adapter;
    private List<FeedItem> allFeeds = new ArrayList<>(); // 0번 요청: 120개 전체 데이터 저장소
    private List<FeedItem> displayedFeeds = new ArrayList<>(); // 실제 화면에 보여줄 리스트
    private int currentPage = 0;
    private final int pageSize = 30; // 2번 요청: 30개씩 로드 기준

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 0번 & 1번 요청: 다양한 형식이 섞인 120개 임시 데이터 생성
        generateDummyData();

        setupRecyclerView();

        // 초기 데이터 30개 로드
        loadNextPage();
    }

    private void generateDummyData() {
        String[] games = {"오버워치 2", "발로란트", "로스트아크", "리그 오브 레전드", "던전앤파이터"};
        String[] tags = {"공지", "업데이트", "점검", "패치", "이벤트"};
        String[] contents = {
                "신규 챔피언 출시 및 밸런스 조정 패치 진행",
                "특별 보상 이벤트 기간 연장 안내",
                "대규모 밸런스 패치 예정, 메타 변화 기대",
                "신규 스킨 라인 출시, 한정 판매 진행",
                "긴급 점검으로 인한 서버 일시 중단 안내",
                "정기 서버 점검 일정 및 보상 안내",
                "랭크 시즌 종료 및 보상 지급 일정 공지",
                "커뮤니티 이벤트 당첨자 발표 및 경품 지급",
                "주요 버그 수정 및 게임 안정성 개선 업데이트",
                "시즌 업데이트와 함께 새로운 랭크 시스템 도입",
                "인벤 연구부 웹 이벤트: 에피소드 5종 열람하고 보상 겟!"
        };
        String[] sources = {"라운지", "공식홈페이지", "유튜브"};

        Random random = new Random();

        // 120개의 고유한 피드 생성 (섞어서 나오도록 random 사용)
        for (int i = 1; i <= 120; i++) {
            // MainActivity의 generateDummyData 내부 반복문 안의 내용
            allFeeds.add(new FeedItem(
                    i,
                    games[random.nextInt(games.length)],           // gameName
                    random.nextInt(7) + 1 + "일 전",                // timeAgo
                    contents[random.nextInt(contents.length)] + " (No." + i + ")", // title
                    random.nextInt(900) + 100,                     // likeCount
                    sources[random.nextInt(sources.length)],       // source
                    tags[random.nextInt(tags.length)]              // category
            ));
        }
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        adapter = new FeedAdapter(displayedFeeds);
        recyclerView.setAdapter(adapter);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // 2번 요청: 무한 스크롤 로직 (단순 반복이 아닌 실제 리스트에서 가져오기)
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                int lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();

                // 리스트 끝에 도달했고, 아직 전체 데이터(120개)를 다 안 불러왔을 때
                if (lastVisibleItemPosition >= displayedFeeds.size() - 5
                        && displayedFeeds.size() < allFeeds.size()) {
                    loadNextPage();
                }
            }
        });
    }

    private void loadNextPage() {
        // 수정된 부분: 전체 리스트(allFeeds)에서 다음 30개 구간을 계산해서 가져옴
        int start = currentPage * pageSize;
        int end = Math.min(start + pageSize, allFeeds.size());

        if (start < end) {
            // subList를 사용하여 실제 30개 데이터를 추출
            List<FeedItem> nextPageData = allFeeds.subList(start, end);
            displayedFeeds.addAll(nextPageData);

            // 어댑터 갱신 (전체 갱신이 아닌 추가된 부분만 갱신하여 효율적)
            adapter.notifyItemRangeInserted(start, nextPageData.size());
            currentPage++; // 페이지 번호 증가
        }
    }
}