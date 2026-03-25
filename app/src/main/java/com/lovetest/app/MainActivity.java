package com.lovetest.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private int currentQuestion = 0;
    private int correctCount = 0;
    
    // ========== 在这里修改你的问题 ==========
    String[] questions = {
        "最喜欢的歌？",
        "喜欢晴天还是雨天？",
        "最不喜欢星期几？"
    };
    
    // ========== 在这里修改正确答案 ==========
    String[] correctAnswers = {
        "唯一",
        "晴天",
        "星期五"
    };
    
    private TextView questionText;
    private EditText answerInput;
    private Button submitButton;
    private TextView progressText;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        questionText = findViewById(R.id.questionText);
        answerInput = findViewById(R.id.answerInput);
        submitButton = findViewById(R.id.submitButton);
        progressText = findViewById(R.id.progressText);
        
        updateQuestion();
        
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });
    }
    
    private void updateQuestion() {
        if (currentQuestion < questions.length) {
            questionText.setText("问题 " + (currentQuestion + 1) + "/3\n\n" + questions[currentQuestion]);
            progressText.setText("进度：" + (currentQuestion + 1) + "/3");
            answerInput.setText("");
            answerInput.requestFocus();
        }
    }
    
    private void checkAnswer() {
        String userAnswer = answerInput.getText().toString().trim();
        
        if (userAnswer.isEmpty()) {
            Toast.makeText(this, "请输入答案", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 判断答案是否正确（忽略大小写和空格）
        if (userAnswer.equalsIgnoreCase(correctAnswers[currentQuestion])) {
            correctCount++;
            Toast.makeText(this, "✓ 回答正确！", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "✗ 回答错误，答案是：" + correctAnswers[currentQuestion], Toast.LENGTH_LONG).show();
        }
        
        currentQuestion++;
        
        if (currentQuestion >= questions.length) {
            // 所有问题回答完毕
            if (correctCount == 3) {
                // 全部答对，显示信件
                Intent intent = new Intent(MainActivity.this, LetterActivity.class);
                startActivity(intent);
                finish();
            } else {
                // 有答错的，退出
                Toast.makeText(this, "很遗憾，默契度不够哦~", Toast.LENGTH_LONG).show();
                finish();
            }
        } else {
            updateQuestion();
        }
    }
}
