package com.vuzix.subscriptiontest;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vuzix.licensing.Licensing;
import com.vuzix.licensing.ValidateResult;

public class MainActivity extends AppCompatActivity {
    // Your Secret Key is obtained from the Vuzix App Store listing for your app.
    // From the app store choose developer account > Your App > App Details to view the Secret Key.
    // Paste the key here:
    private final static String APP_STORE_SECRET = "Paste your key here";
    private final static String TAG = "LicenseSample";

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

        Licensing license_checker = new Licensing(this, APP_STORE_SECRET);
        TextView status = findViewById(R.id.status);
        Button button = findViewById(R.id.button);
        button.setOnClickListener(v -> license_checker.validateSubscription(new Licensing.Callback() {
            @Override
            public void onResult(ValidateResult validateResult) {
                Log.i(TAG, "License result: " + validateResult);
                status.setText(validateResult.isValid() ? R.string.valid : R.string.invalid);
            }

            @Override
            public void onError(int i) {
                Log.e(TAG, "Error validating license. error=" + i);
                status.setText(R.string.license_err);
            }
        }));
    }
}
