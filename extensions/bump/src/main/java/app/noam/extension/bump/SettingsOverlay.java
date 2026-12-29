package app.noam.extension.bump;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/**
 * A small always-visible "パッチ設定" button pinned to the bottom-left of every Bump screen.
 * The settings-list row (SettingsItem) does not render on some builds and fails silently
 * (its invoke is never called, so not even the error toast appears), so this overlay is the
 * reliable way into the patch settings. It lives in the activity's decor view, so it needs
 * no Compose/LazyList cooperation at all.
 */
final class SettingsOverlay {
    private static final String TAG = "noam-patches-settings-button";

    private SettingsOverlay() {
    }

    static void attach(Activity activity) {
        if (activity == null || activity instanceof NoamSettingsActivity) return;
        // Post so the decor view exists and Bump has laid out its own content first.
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            try {
                if (activity.isFinishing() || activity.isDestroyed()) return;
                ViewGroup decor = (ViewGroup) activity.getWindow().getDecorView();
                if (decor.findViewWithTag(TAG) != null) return;

                TextView button = new TextView(activity);
                button.setTag(TAG);
                button.setText("⚙ パッチ設定");
                button.setTextSize(14);
                button.setTextColor(0xFF3A2E12);
                button.setGravity(Gravity.CENTER);
                int padH = Ui.dp(activity, 14);
                int padV = Ui.dp(activity, 9);
                button.setPadding(padH, padV, padH, padV);
                GradientDrawable bg = new GradientDrawable();
                bg.setColor(0xF2FCFBFA);
                bg.setCornerRadius(Ui.dp(activity, 999));
                bg.setStroke(Ui.dp(activity, 1.5f), SettingsItem.GOLD);
                button.setBackground(bg);
                button.setElevation(Ui.dp(activity, 6));
                button.setOnClickListener(view -> new SettingsEntry().invoke());

                FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                params.gravity = Gravity.BOTTOM | Gravity.START;
                params.leftMargin = Ui.dp(activity, 16);
                // Sit above Bump's bottom bar / the system gesture area.
                params.bottomMargin = Ui.dp(activity, 110);
                decor.addView(button, params);
                button.bringToFront();
            } catch (Throwable error) {
                Log.e("NoamPatches", "パッチ設定ボタンの表示に失敗", error);
            }
        }, 400);
    }
}
