package com.tplink.tpm5.component.more.datasetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.a2;
import java.util.ArrayList;
import java.util.List;
import tg.d;

public class DataSettingPercentageActivity extends BaseActivity {
    public static final String X = "percentage";
    private final List<String> Q = new ArrayList();
    private String S;
    private a2 W;

    private void o2() {
        for (int i10 = 10; i10 > 0; i10--) {
            this.Q.add(getString(R.string.common_percent_format, new Object[]{Integer.valueOf(i10 * 10)}));
        }
        if (getIntent() != null) {
            this.S = getIntent().getStringExtra(X);
        }
    }

    private void p2() {
        l2(R.string.advanced_data_setting_usage_alert_data_percentage);
        d dVar = new d(this, this.Q);
        this.W.f80413b.setAdapter(dVar);
        dVar.j(this.S);
        dVar.k(new z(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        this.S = (String) view.getTag();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(X, this.S);
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        a2 c10 = a2.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        o2();
        p2();
    }
}
