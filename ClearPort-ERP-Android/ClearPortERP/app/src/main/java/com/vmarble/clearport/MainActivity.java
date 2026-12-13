package com.vmarble.clearport;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;

/**
 * Mở ClearPort ERP (web app Apps Script) trong Chrome Custom Tab.
 * Không dùng WebView vì Google chặn đăng nhập tài khoản Google bên trong WebView.
 * Custom Tab dùng chung đăng nhập và quyền máy ảnh của Chrome.
 */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri url = Uri.parse(getString(R.string.app_url));
        CustomTabColorSchemeParams colors = new CustomTabColorSchemeParams.Builder()
                .setToolbarColor(Color.parseColor("#102D49"))
                .setNavigationBarColor(Color.parseColor("#102D49"))
                .build();
        CustomTabsIntent tab = new CustomTabsIntent.Builder()
                .setDefaultColorSchemeParams(colors)
                .setShowTitle(true)
                .setUrlBarHidingEnabled(true)
                .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
                .build();
        String pkg = CustomTabsClient.getPackageName(this, null);
        if (pkg != null) tab.intent.setPackage(pkg);
        try {
            tab.launchUrl(this, url);
        } catch (ActivityNotFoundException e) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, url));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "Hãy cài Google Chrome để dùng ClearPort ERP", Toast.LENGTH_LONG).show();
            }
        }
        finish();
    }
}
