package com.signal999.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String URL = "https://pulse999.freed091266.workers.dev/x/ee64ec2e2a0e4793874c52744d5a4389";
    private static final String STATE_ENTERED_GAME = "entered_game";

    private WebView webView;
    private boolean hasEnteredGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.parseColor("#090815"));
        getWindow().setNavigationBarColor(Color.parseColor("#060713"));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.parseColor("#060713"));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        if (savedInstanceState != null) {
            hasEnteredGame = savedInstanceState.getBoolean(STATE_ENTERED_GAME, false);
            if (hasEnteredGame) {
                setContentView(webView);
                webView.restoreState(savedInstanceState);
                return;
            }
        }

        showWelcomeScreen();
    }

    private void showWelcomeScreen() {
        FrameLayout root = new FrameLayout(this);
        root.setBackground(createBackground());

        View glow = new View(this);
        glow.setBackground(circleDrawable(Color.parseColor("#2A2059")));
        FrameLayout.LayoutParams glowParams = new FrameLayout.LayoutParams(dp(280), dp(280));
        glowParams.gravity = Gravity.TOP | Gravity.END;
        glowParams.leftMargin = dp(120);
        glowParams.topMargin = -dp(80);
        root.addView(glow, glowParams);

        View glowSmall = new View(this);
        glowSmall.setBackground(circleDrawable(Color.parseColor("#3A1E3B")));
        FrameLayout.LayoutParams smallGlowParams = new FrameLayout.LayoutParams(dp(180), dp(180));
        smallGlowParams.gravity = Gravity.BOTTOM | Gravity.START;
        smallGlowParams.leftMargin = -dp(70);
        smallGlowParams.bottomMargin = dp(70);
        root.addView(glowSmall, smallGlowParams);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(28), dp(26), dp(28), dp(24));

        TextView eyebrow = textView("SIGNAL / 999", 12, Color.parseColor("#FFCA68"));
        eyebrow.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        eyebrow.setLetterSpacing(.22f);
        content.addView(eyebrow, wrap());

        Space spacerTop = new Space(this);
        content.addView(spacerTop, new LinearLayout.LayoutParams(1, dp(74)));

        TextView title = textView("READY\nTO PLAY?", 42, Color.WHITE);
        title.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        title.setLetterSpacing(.02f);
        content.addView(title, wrap());

        TextView subtitle = textView("A quick guess can change everything.", 17, Color.parseColor("#BEB9D5"));
        subtitle.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        LinearLayout.LayoutParams subtitleParams = wrap();
        subtitleParams.topMargin = dp(18);
        content.addView(subtitle, subtitleParams);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(18), dp(18), dp(18));
        card.setBackground(roundDrawable(Color.parseColor("#1A1730"), dp(20)));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.topMargin = dp(34);
        content.addView(card, cardParams);

        TextView cardLabel = textView("BEFORE YOU ENTER", 11, Color.parseColor("#FF7A72"));
        cardLabel.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        cardLabel.setLetterSpacing(.14f);
        card.addView(cardLabel, wrap());

        TextView disclaimer = textView(getString(R.string.disclaimer_message), 16, Color.parseColor("#F2EFFA"));
        disclaimer.setLineSpacing(0, 1.15f);
        LinearLayout.LayoutParams disclaimerParams = wrap();
        disclaimerParams.topMargin = dp(10);
        card.addView(disclaimer, disclaimerParams);

        TextView continueButton = textView("CONTINUE", 14, Color.parseColor("#100B20"));
        continueButton.setGravity(Gravity.CENTER);
        continueButton.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        continueButton.setLetterSpacing(.12f);
        continueButton.setBackground(roundDrawable(Color.parseColor("#FFCA68"), dp(16)));
        continueButton.setElevation(dp(4));
        continueButton.setOnClickListener(v -> {
            hasEnteredGame = true;
            setContentView(webView);
            webView.loadUrl(URL);
        });
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        buttonParams.topMargin = dp(24);
        card.addView(continueButton, buttonParams);

        TextView exitButton = textView(getString(R.string.disclaimer_exit), 14, Color.parseColor("#AAA4C4"));
        exitButton.setGravity(Gravity.CENTER);
        exitButton.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        exitButton.setLetterSpacing(.1f);
        exitButton.setOnClickListener(v -> finish());
        LinearLayout.LayoutParams exitParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        exitParams.topMargin = dp(8);
        card.addView(exitButton, exitParams);

        TextView footer = textView("PLAY SMART  •  STAY SHARP", 11, Color.parseColor("#77718F"));
        footer.setGravity(Gravity.CENTER);
        footer.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        footer.setLetterSpacing(.12f);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(22);
        content.addView(footer, footerParams);

        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        contentParams.gravity = Gravity.TOP;
        root.addView(content, contentParams);
        setContentView(root);
    }

    private TextView textView(String text, float size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    private LinearLayout.LayoutParams wrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private GradientDrawable createBackground() {
        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.parseColor("#0C0920"), Color.parseColor("#060713")});
        return background;
    }

    private GradientDrawable roundDrawable(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        return drawable;
    }

    private GradientDrawable circleDrawable(int color) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setShape(GradientDrawable.OVAL);
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putBoolean(STATE_ENTERED_GAME, hasEnteredGame);
        super.onSaveInstanceState(outState);
        webView.saveState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
