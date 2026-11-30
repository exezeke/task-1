package com.example.academicsearchengine;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class Task1HubActivity extends AppCompatActivity {

    private LinearLayout panelResearchMethods;
    private LinearLayout panelDigitalCitizenship;
    private LinearLayout panelStudyNotes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.task_1_hub);

        panelResearchMethods = findViewById(R.id.cardResearchMethods);
        panelDigitalCitizenship = findViewById(R.id.cardDigitalCitizenship);
        panelStudyNotes = findViewById(R.id.cardStudyNotes);

        panelResearchMethods.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                launchTopicPage("Research methods");
            }
        });

        panelDigitalCitizenship.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                launchTopicPage("Digital citizenship");
            }
        });

        panelStudyNotes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                launchTopicPage("Study notes");
            }
        });
    }

    private void launchTopicPage(String chosenTopic) {
        Intent nextScreen = new Intent(Task1HubActivity.this, Task1ResultsActivity.class);
        nextScreen.putExtra("SELECTED_LABEL", chosenTopic);
        startActivity(nextScreen);
    }
}
