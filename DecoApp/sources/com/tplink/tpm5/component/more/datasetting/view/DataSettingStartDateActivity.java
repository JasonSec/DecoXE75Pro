package com.tplink.tpm5.component.more.datasetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.a2;
import java.util.ArrayList;
import tg.d;

public class DataSettingStartDateActivity extends BaseActivity {
    public static final String W = "DATE";
    private String Q;
    private a2 S;

    private void o2() {
        if (getIntent() != null) {
            this.Q = getIntent().getStringExtra(W);
        }
    }

    private void p2() {
        l2(R.string.advanced_data_setting_start_date);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 32; i10++) {
            arrayList.add(String.valueOf(i10));
        }
        d dVar = new d(this, arrayList);
        this.S.f80413b.setAdapter(dVar);
        dVar.j(this.Q);
        dVar.k(new a0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        this.Q = (String) view.getTag();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(W, this.Q);
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        a2 c10 = a2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        o2();
        p2();
    }
}
