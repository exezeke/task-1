package com.example.academicsearchengine;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TopicResultsActivity extends AppCompatActivity {

    private TextView headerTitleView;
    private TextView headerSubtitleView;
    private LinearLayout cardsHolder;

    private final String[] categoryList = {
            "Research methods",
            "Research methods",
            "Digital citizenship",
            "Digital citizenship",
            "Study notes",
            "Study notes"
    };

    private final String[] entryTitles = {
            "Software Testing & Debugging Methods",
            "Usability Evaluation in ICT Systems",
            "Data Privacy & Ethics in Coding",
            "Open-Source Licenses & Attribution",
            "Java Arrays & Loops Summary",
            "XML Layouts & UI Structure Summary"
    };

    private final String[] briefSummaries = {
            "Summary: Unit checks, log inspection, and step-by-step tracing help catch logic bugs early and verify program behavior.",
            "Summary: Task testing and user feedback reveal how clearly and smoothly users can complete actions inside an app.",
            "Summary: Responsible ICT work protects personal information, respects permissions, and avoids unsafe data handling.",
            "Summary: Checking open-source licenses shows how code, libraries, and examples can be reused and credited properly.",
            "Summary: Arrays group related values by index, while loops repeat tasks cleanly without copying and pasting code.",
            "Summary: XML structures layouts and views like LinearLayout and TextView, keeping UI design separate from Java code."
    };

    private final String[] sourceUrls = {
            "https://developer.android.com/studio/debug",
            "https://www.nngroup.com/articles/usability-testing-101/",
            "https://owasp.org/www-project-top-ten/",
            "https://opensource.org/licenses",
            "https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html",
            "https://developer.android.com/develop/ui/views/layout/declaring-layout"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.topic_results);

        headerTitleView = findViewById(R.id.tvResultsHeader);
        headerSubtitleView = findViewById(R.id.tvResultsSubheader);
        cardsHolder = findViewById(R.id.llResultsList);

        String activeLabel = getIntent().getStringExtra("SELECTED_LABEL");
        if (activeLabel == null || activeLabel.isEmpty()) {
            activeLabel = "Research methods";
        }

        headerTitleView.setText(activeLabel);
        populateEntries(activeLabel);
    }

    private void populateEntries(String activeLabel) {
        cardsHolder.removeAllViews();
        int totalMatches = 0;

        for (int idx = 0; idx < entryTitles.length; idx++) {
            if (categoryList[idx].equalsIgnoreCase(activeLabel)) {
                totalMatches++;
                buildResultCard(totalMatches, entryTitles[idx], briefSummaries[idx], sourceUrls[idx]);
            }
        }

        headerSubtitleView.setText(totalMatches + " ICT & Programming summaries • Tap a card to open link");
    }

    private void buildResultCard(int itemNumber, String headingText, String summaryText, final String linkAddress) {
        LinearLayout itemCard = new LinearLayout(this);
        itemCard.setOrientation(LinearLayout.VERTICAL);
        itemCard.setBackgroundColor(Color.WHITE);
        itemCard.setPadding(28, 24, 28, 24);
        itemCard.setClickable(true);
        itemCard.setFocusable(true);

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 18);
        itemCard.setLayoutParams(cardParams);

        TextView badgeLabel = new TextView(this);
        badgeLabel.setText("RESULT #" + itemNumber);
        badgeLabel.setTextSize(11f);
        badgeLabel.setTextColor(Color.parseColor("#6A1B9A"));
        badgeLabel.setPadding(0, 0, 0, 4);

        TextView titleLabel = new TextView(this);
        titleLabel.setText(headingText);
        titleLabel.setTextSize(16f);
        titleLabel.setTextColor(Color.parseColor("#3B0764"));

        TextView summaryLabel = new TextView(this);
        summaryLabel.setText(summaryText);
        summaryLabel.setTextSize(14f);
        summaryLabel.setTextColor(Color.parseColor("#374151"));
        summaryLabel.setPadding(0, 8, 0, 10);

        LinearLayout linkContainer = new LinearLayout(this);
        linkContainer.setOrientation(LinearLayout.VERTICAL);
        linkContainer.setBackgroundColor(Color.parseColor("#F3E8FF"));
        linkContainer.setPadding(18, 12, 18, 12);

        TextView linkCaption = new TextView(this);
        linkCaption.setText("Source Link (Tap to open)");
        linkCaption.setTextSize(11f);
        linkCaption.setTextColor(Color.parseColor("#6A1B9A"));

        TextView linkValue = new TextView(this);
        linkValue.setText(linkAddress);
        linkValue.setTextSize(12f);
        linkValue.setTextColor(Color.parseColor("#4A148C"));
        linkValue.setPadding(0, 2, 0, 0);

        linkContainer.addView(linkCaption);
        linkContainer.addView(linkValue);

        itemCard.addView(badgeLabel);
        itemCard.addView(titleLabel);
        itemCard.addView(summaryLabel);
        itemCard.addView(linkContainer);

        itemCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent openUrl = new Intent(Intent.ACTION_VIEW, Uri.parse(linkAddress));
                startActivity(openUrl);
            }
        });

        cardsHolder.addView(itemCard);
    }
          }
