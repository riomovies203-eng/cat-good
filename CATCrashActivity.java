import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class CATCrashActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(7, 19, 19));

        TextView title = new TextView(this);
        title.setText("CAT GOOD");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(70, 240, 210));
        title.setGravity(Gravity.CENTER);

        TextView error = new TextView(this);
        error.setText(
            "\nSYSTEM ERROR\n\n" +
            "CAT-0001\n\n" +
            "A CAT GOOD error occurred.\n" +
            "Your device is safe."
        );
        error.setTextSize(18);
        error.setTextColor(Color.WHITE);
        error.setGravity(Gravity.CENTER);

        Button restart = new Button(this);
        restart.setText("EXIT SIMULATION");
        restart.setOnClickListener(v -> finish());

        layout.addView(title);
        layout.addView(error);
        layout.addView(restart);

        setContentView(layout);
    }
}
