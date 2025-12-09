package org.coolstyles.lifecycledemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.content.Intent; // Cần import Intent
import android.net.Uri; // Cần import Uri

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Đảm bảo layout tồn tại

        // 1. Ghi log cho onCreate()
        Log.d(TAG, "onCreate() được gọi");

        // ===================================================
        // VÍ DỤ VỀ INTENTS (Explicit và Implicit)
        // ===================================================

        // 1. Ví dụ Explicit Intent (Chuyển sang SecondActivity)
        // Đặt trong Thread để Activity này kịp khởi động trước khi chuyển màn hình
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Đợi 2 giây
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            Intent explicitIntent = new Intent(MainActivity.this, SecondActivity.class);
            explicitIntent.putExtra("data_key", "Dữ liệu từ MainActivity");
            startActivity(explicitIntent);
            Log.d(TAG, "Explicit Intent: Đã gọi SecondActivity");

            // Nếu bạn muốn dừng MainActivity khi chuyển màn hình (không bắt buộc):
            // finish();

        }).start();


        // 2. Ví dụ Implicit Intent (Mở trình duyệt web)
        /* * Bỏ comment đoạn code này nếu bạn muốn chạy Implicit Intent,
         * nhưng hãy chạy lần lượt để dễ quan sát log.
         */
        /*
        String url = "https://www.google.com";
        Uri webpage = Uri.parse(url);
        Intent implicitIntent = new Intent(Intent.ACTION_VIEW, webpage);

        if (implicitIntent.resolveActivity(getPackageManager()) != null) {
             // startActivity(implicitIntent);
             // Log.d(TAG, "Implicit Intent: Đã gọi trình duyệt web");
        } else {
             Log.e(TAG, "Implicit Intent: Không tìm thấy ứng dụng xử lý ACTION_VIEW.");
        }
        */

        // ===================================================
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