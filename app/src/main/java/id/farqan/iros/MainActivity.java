package id.farqan.iros;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(24, 26, 31);
    private final int muted = Color.rgb(112, 118, 128);
    private final int blue = Color.rgb(0, 112, 243);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(247, 248, 250));
        getWindow().setNavigationBarColor(Color.rgb(247, 248, 250));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        buildScreen();
    }

    private void buildScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(18));
        root.setBackgroundColor(Color.rgb(247, 248, 250));

        TextView brand = text("iROS", 30, ink, true);
        root.addView(brand);

        TextView subtitle = text("A simple launcher for Roblox", 14, muted, false);
        LinearLayout.LayoutParams subParams = params(-2, -2);
        subParams.topMargin = dp(3);
        root.addView(subtitle, subParams);

        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(1, dp(28)));

        TextView section = text("Continue playing", 19, ink, true);
        root.addView(section);

        TextView description = text("Open the official Roblox app. Your game runs there, not inside iROS.", 13, muted, false);
        LinearLayout.LayoutParams descParams = params(-1, -2);
        descParams.topMargin = dp(7);
        root.addView(description, descParams);

        TextView launch = button("Open Roblox", true);
        LinearLayout.LayoutParams launchParams = params(-1, dp(54));
        launchParams.topMargin = dp(18);
        root.addView(launch, launchParams);
        launch.setOnClickListener(v -> openRoblox());

        View gap = new View(this);
        root.addView(gap, new LinearLayout.LayoutParams(1, dp(30)));

        root.addView(text("Quick links", 19, ink, true));
        LinearLayout grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams gridParams = params(-1, -2);
        gridParams.topMargin = dp(12);
        root.addView(grid, gridParams);

        addLink(grid, "Friends", "View your Roblox friends", "https://www.roblox.com/users/friends");
        addLink(grid, "Profile", "Open your Roblox profile", "https://www.roblox.com/my/profile");
        addLink(grid, "Avatar", "Customize your avatar", "https://www.roblox.com/my/avatar");
        addLink(grid, "Marketplace", "Browse items and experiences", "https://www.roblox.com/catalog");

        View fill = new View(this);
        root.addView(fill, new LinearLayout.LayoutParams(1, 0, 1));

        TextView note = text("iROS does not modify Roblox or manage your account. Links open official Roblox services.", 11, muted, false);
        note.setGravity(Gravity.CENTER);
        note.setPadding(dp(4), dp(12), dp(4), dp(4));
        root.addView(note);

        setContentView(root);
    }

    private void addLink(LinearLayout parent, String title, String detail, String url) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(dp(15), dp(12), dp(15), dp(12));
        item.setBackground(background(Color.WHITE, 15, Color.rgb(232, 234, 238)));
        LinearLayout.LayoutParams p = params(-1, -2);
        p.bottomMargin = dp(9);
        parent.addView(item, p);

        TextView heading = text(title, 15, ink, true);
        item.addView(heading);
        TextView sub = text(detail, 12, muted, false);
        LinearLayout.LayoutParams sp = params(-1, -2);
        sp.topMargin = dp(3);
        item.addView(sub, sp);
        item.setOnClickListener(v -> openUrl(url));
    }

    private TextView button(String label, boolean primary) {
        TextView view = text(label, 16, primary ? Color.WHITE : ink, true);
        view.setGravity(Gravity.CENTER);
        view.setBackground(background(primary ? Color.rgb(0, 112, 243) : Color.WHITE, 16, Color.TRANSPARENT));
        return view;
    }

    private void openRoblox() {
        Intent launch = getPackageManager().getLaunchIntentForPackage("com.roblox.client");
        if (launch != null) {
            try {
                startActivity(launch);
                return;
            } catch (ActivityNotFoundException ignored) { }
        }
        openUrl("https://www.roblox.com/home");
        Toast.makeText(this, "If Roblox is not installed, the official website will open.", Toast.LENGTH_SHORT).show();
    }

    private void openUrl(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No browser available to open this link.", Toast.LENGTH_SHORT).show();
        }
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private GradientDrawable background(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke != Color.TRANSPARENT) d.setStroke(dp(1), stroke);
        return d;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width < 0 ? width : dp(width), height < 0 ? height : dp(height));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
