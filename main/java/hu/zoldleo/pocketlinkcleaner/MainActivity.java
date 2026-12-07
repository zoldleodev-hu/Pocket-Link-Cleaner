package hu.zoldleo.pocketlinkcleaner;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button button = findViewById(R.id.button);
        button.setOnClickListener(v -> {
            var clipboard = (ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
            var text = PLCleaner.clean(((EditText)findViewById(R.id.editTextText)).getText().toString());
            var clip = ClipData.newPlainText("Cleaned link", text);
            clipboard.setPrimaryClip(clip);
            /*((ClipboardManager)getSystemService(CLIPBOARD_SERVICE))
                    .setPrimaryClip(ClipData.newPlainText("Cleaned link",
                            PLCleaner.clean(((EditText)findViewById(R.id.editTextText)).getText().toString())))*/
        });
    }
}