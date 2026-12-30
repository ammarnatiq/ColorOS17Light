package dev.atar.coloros17light;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Typeface;
import android.graphics.Color;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setGravity(Gravity.CENTER);
    root.setPadding(28,28,28,28);
    TextView title = new TextView(this);
    title.setText("ColorOS 17 Light");
    title.setTextSize(24);
    title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
    title.setTextColor(Color.rgb(30,30,30));
    TextView info = new TextView(this);
    info.setText("Icon pack installed. Open your launcher’s icon pack settings and select ColorOS 17 Light.\n\nIf some icons remain unchanged, their exact app package/activity mappings still need to be added.");
    info.setTextSize(15);
    info.setTextColor(Color.DKGRAY);
    info.setGravity(Gravity.CENTER);
    info.setPadding(0,18,0,0);
    root.addView(title);
    root.addView(info);
    setContentView(root);
  }
}
