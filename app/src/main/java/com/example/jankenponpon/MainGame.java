package com.example.jankenponpon;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainGame extends AppCompatActivity
{

    private ImageView myImageView;
    private ImageView myImageView2;
    Button chokiButton;
    Button guButton;
    Button paButton;

    Button againButton;
    int picNum;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_view);
        myImageView = findViewById(R.id.dispImage);
        myImageView2 = findViewById(R.id.dispImage2);


        chokiButton = findViewById(R.id.mainViewChokiButton);
        guButton = findViewById(R.id.mainViewGuButton);
        paButton = findViewById(R.id.mainViewPaButton);
        againButton = findViewById(R.id.mainViewAgainButton);
        showNextImage(myImageView);
        startLoop(myImageView);

        againButton.setOnClickListener(view ->{
            isRunning = true;
            startLoop(myImageView);
            deleteWinResultImage(myImageView2);
            deleteLoseResultImage(myImageView2);
            deleteAikoResultImage(myImageView2);
            showButton();
        });


        chokiButton.setOnClickListener(view ->{
            stopLoop(myImageView);
            if(picNum == 2) {
                showWinResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 0) {
                showAikoResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 1) {
                showLoseResultImage(myImageView2);
                deleteButton();
            }
        });
        guButton.setOnClickListener(view ->{
            stopLoop(myImageView);
            if(picNum == 0) {
                showWinResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 1) {
                showAikoResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 2) {
                showLoseResultImage(myImageView2);
                deleteButton();
            }
        });
        paButton.setOnClickListener(view ->{
            stopLoop(myImageView);
            if(picNum == 1) {
                showWinResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 2) {
                showAikoResultImage(myImageView2);
                deleteButton();
            }
            if(picNum == 0) {
                showLoseResultImage(myImageView2);
                deleteButton();
            }
        });
    }

        int[] imageIds = new int[]{
                R.drawable.janken_choki,
                R.drawable.janken_gu,
                R.drawable.janken_pa
        };
        int currentIndex = 0;
        boolean isRunning = true;

        public void showNextImage(ImageView imageView) {
            picNum = (currentIndex + 1) % imageIds.length;
            // 画像をImageViewに設定
            imageView.setImageResource(imageIds[picNum]);
            // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
            imageView.setVisibility(ImageView.VISIBLE);
            currentIndex++;
        }

    public void showWinResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.win);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.VISIBLE);
    }

    public void deleteButton() {
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        chokiButton.setVisibility(Button.INVISIBLE);
        guButton.setVisibility(Button.INVISIBLE);
        paButton.setVisibility(Button.INVISIBLE);
    }

    public void showButton() {
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        chokiButton.setVisibility(Button.VISIBLE);
        guButton.setVisibility(Button.VISIBLE);
        paButton.setVisibility(Button.VISIBLE);
    }
    public void deleteWinResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.win);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.INVISIBLE);
    }

    public void showLoseResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.lose);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.VISIBLE);
    }

    public void deleteLoseResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.lose);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.INVISIBLE);
    }

    public void showAikoResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.aiko);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.VISIBLE);
    }

    public void deleteAikoResultImage(ImageView imageView) {
        imageView.setImageResource(R.drawable.aiko);
        // 画像を表示する(ViSIBLE INVISIBLEが表示しない)
        imageView.setVisibility(ImageView.INVISIBLE);
    }

        public void startLoop(ImageView imageView) {
            new Thread(() -> {
                while (isRunning) {
                    imageView.post(() ->
                    {
                        showNextImage(imageView);
                    });
                    try {
                        Thread.sleep(500); // 0.5秒ごとに進めたい
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            }).start();
        }
        public void stopLoop(ImageView myImageView){
            isRunning = false;
        }
}
