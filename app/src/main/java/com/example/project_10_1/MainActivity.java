package com.example.project_10_1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_main); xml화면(activity_main)을 쓰지 않고 MyGraphicView 클래스를 화면에서 구현한다
        setContentView(new MyGraphicView(this));
    }
    class MyGraphicView extends View {

        public MyGraphicView(Context context) {
            super(context);
        }

        @Override
        protected void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            Paint paint = new Paint(); // 그림판 도구

            paint.setAntiAlias(true);
            paint.setColor(Color.GREEN); // 초록색 선
            canvas.drawLine(20, 20, 600, 20, paint);

            paint.setColor(Color.BLUE); // 파란색 선
            canvas.drawLine(20, 60, 600, 60, paint);

            paint.setColor(Color.RED);
            paint.setStrokeWidth(0);
            paint.setStyle(Paint.Style.FILL);
            Rect rect1 = new Rect(20, 100, 20 + 200, 100 + 200);
            canvas.drawRect(rect1, paint); // 테두리 없고 안에 색상을 채운 빨간 상자

            paint.setStyle(Paint.Style.STROKE);
            Rect rect2 = new Rect(260, 100, 260 + 200, 100 + 200);
            canvas.drawRect(rect2, paint); // 빨간 테두리 상자

            RectF rect3 = new RectF(500, 100, 500 + 200, 100 + 200);
            canvas.drawRoundRect(rect3, 40, 40, paint); // 빨간 테두리 상자 라운드

            canvas.drawCircle(120, 440, 100, paint); // 좌표값 이용하여 paint속성으로 원 그리기

            paint.setStrokeWidth(10); // 선 굵기
            Path path1 = new Path(); // 경로를 통해 그리기 (지그재그 모양)
            path1.moveTo(20, 580);
            path1.lineTo(20 + 100, 580 + 100);
            path1.lineTo(20 + 200, 580);
            path1.lineTo(20 + 300, 580 + 100);
            path1.lineTo(20 + 400, 580);
            canvas.drawPath(path1, paint);

            paint.setStrokeWidth(0);
            paint.setTextSize(60);
            canvas.drawText("안드로이드", 20, 780, paint); // 글자 그리기
        }
    }
}