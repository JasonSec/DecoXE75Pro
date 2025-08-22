package com.tplink.tpm5.component.account.about.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import gf.b;
import gk.w3;

public class LicensesActivity extends BaseActivity {
    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59594s;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        w3 c10 = w3.c(getLayoutInflater());
        setContentView((View) c10.getRoot());
        l2(R.string.about_item_title_license);
        c10.f86094b.setAdapter(new b(this));
    }
}
