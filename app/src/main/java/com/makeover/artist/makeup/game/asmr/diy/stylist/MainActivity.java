package com.makeover.artist.makeup.game.asmr.diy.stylist;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerDifficulty;
    private AppCompatButton btnGenerateChallenge, btnCopyDoItNow, btnShareDoItNow, btnResetDoItNow;
    private CardView resultCardDoItNow;
    private TextView textDoItNowResult;
    private String doItNowResultText = "";

    private final String[] easyChallenges = {
            "Do 10 jumping jacks.",
            "Drink a glass of water right now.",
            "Compliment yourself in the mirror.",
            "Write down one thing you're grateful for.",
            "Send a positive message to a friend."
    };
    private final String[] mediumChallenges = {
            "Go for a 15-minute walk.",
            "Try a new food today.",
            "Read a chapter of a book.",
            "Do 20 push-ups.",
            "Clean up your workspace."
    };
    private final String[] hardChallenges = {
            "Run for 30 minutes.",
            "Learn and perform a new dance move.",
            "Cook a new recipe from scratch.",
            "Write a short story in 30 minutes.",
            "Do 50 squats."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerDifficulty = findViewById(R.id.spinnerDifficulty);
        btnGenerateChallenge = findViewById(R.id.btnGenerateChallenge);
        btnCopyDoItNow = findViewById(R.id.btnCopyDoItNow);
        btnShareDoItNow = findViewById(R.id.btnShareDoItNow);
        btnResetDoItNow = findViewById(R.id.btnResetDoItNow);
        resultCardDoItNow = findViewById(R.id.resultCardDoItNow);
        textDoItNowResult = findViewById(R.id.textDoItNowResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Easy", "Medium", "Hard"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDifficulty.setAdapter(adapter);

        btnGenerateChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateChallenge();
            }
        });

        btnCopyDoItNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyDoItNowResult();
            }
        });

        btnShareDoItNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareDoItNowResult();
            }
        });

        btnResetDoItNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyDoItNow.setVisibility(View.GONE);
        btnShareDoItNow.setVisibility(View.GONE);
        resultCardDoItNow.setVisibility(View.GONE);
    }

    private void generateChallenge() {
        String difficulty = spinnerDifficulty.getSelectedItem().toString();
        String challenge = "";

        Random rand = new Random();

        switch (difficulty) {
            case "Easy":
                challenge = easyChallenges[rand.nextInt(easyChallenges.length)];
                break;
            case "Medium":
                challenge = mediumChallenges[rand.nextInt(mediumChallenges.length)];
                break;
            case "Hard":
                challenge = hardChallenges[rand.nextInt(hardChallenges.length)];
                break;
            default:
                challenge = "Select a difficulty.";
        }

        doItNowResultText = challenge;
        textDoItNowResult.setText(doItNowResultText);
        resultCardDoItNow.setVisibility(View.VISIBLE);
        btnCopyDoItNow.setVisibility(View.VISIBLE);
        btnShareDoItNow.setVisibility(View.VISIBLE);
    }

    private void copyDoItNowResult() {
        if (!doItNowResultText.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("DoItNow Challenge", doItNowResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Challenge copied to clipboard");
        }
    }

    private void shareDoItNowResult() {
        if (!doItNowResultText.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, doItNowResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Challenge"));
        }
    }

    private void resetAll() {
        spinnerDifficulty.setSelection(0);
        resultCardDoItNow.setVisibility(View.GONE);
        btnCopyDoItNow.setVisibility(View.GONE);
        btnShareDoItNow.setVisibility(View.GONE);
        textDoItNowResult.setText("Challenge will appear here");
        doItNowResultText = "";
    }

    private void showToast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}