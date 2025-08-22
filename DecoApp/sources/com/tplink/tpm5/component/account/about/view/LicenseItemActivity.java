package com.tplink.tpm5.component.account.about.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;

public class LicenseItemActivity extends BaseActivity {
    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        setContentView((int) R.layout.activity_license_item);
        String stringExtra = getIntent().getStringExtra("toolbar_title");
        int intExtra = getIntent().getIntExtra("content", -1);
        if (!TextUtils.isEmpty(stringExtra)) {
            m2(stringExtra);
        }
        TextView textView = (TextView) findViewById(R.id.license_item_content);
        if (intExtra != -1) {
            textView.setText(intExtra);
        }
    }
}
