package org.coolstyles.lifecycledemo;

import android.os.Bundle;
import android.util.Log; // Cần import thư viện Log

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Ghi log cho onCreate()
        Log.d(TAG, "onCreate() được gọi");
    }

    // 2. Override onStart()
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() được gọi");
    }

    // 3. Override onResume()
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() được gọi");
    }

    // 4. Override onPause()
    @Override
    protected void onPause() {
        Log.d(TAG, "onPause() được gọi");
        super.onPause();
    }

    // 5. Override onStop()
    @Override
    protected void onStop() {
        Log.d(TAG, "onStop() được gọi");
        super.onStop();
    }

    // 6. Override onRestart()
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart() được gọi");
    }

    // 7. Override onDestroy()
    @Override
    protected void onDestroy() {
        Log.d(TAG, "onDestroy() được gọi");
        super.onDestroy();
    }
}