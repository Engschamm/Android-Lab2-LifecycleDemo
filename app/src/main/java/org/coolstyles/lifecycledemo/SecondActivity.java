package org.coolstyles.lifecycledemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
// Các import khác nếu cần

public class SecondActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";

    /**
     * 1. onCreate(): Khởi tạo Activity lần đầu
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_second); // Nếu bạn tạo layout

        Log.d(TAG, "SecondActivity: onCreate() được gọi");

        // Nhận dữ liệu từ Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String data = extras.getString("data_key");
            Log.i(TAG, "SecondActivity: Nhận được dữ liệu: " + data);
        }
    }

    /**
     * 2. onStart(): Activity sắp hiển thị cho người dùng
     */
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "SecondActivity: onStart() được gọi");
    }

    /**
     * 3. onResume(): Activity sẵn sàng tương tác với người dùng
     */
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "SecondActivity: onResume() được gọi");
    }

    /**
     * 4. onPause(): Activity bị tạm dừng (có Activity khác đè lên, nhưng vẫn thấy)
     */
    @Override
    protected void onPause() {
        Log.d(TAG, "SecondActivity: onPause() được gọi");
        super.onPause();
    }

    /**
     * 5. onStop(): Activity không còn hiển thị cho người dùng
     */
    @Override
    protected void onStop() {
        Log.d(TAG, "SecondActivity: onStop() được gọi");
        super.onStop();
    }

    /**
     * 6. onDestroy(): Activity bị hủy hoàn toàn
     */
    @Override
    protected void onDestroy() {
        Log.d(TAG, "SecondActivity: onDestroy() được gọi");
        super.onDestroy();
    }

    /**
     * 7. onRestart(): Activity quay trở lại sau khi bị Stop
     */
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "SecondActivity: onRestart() được gọi");
    }
}