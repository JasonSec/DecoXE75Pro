package com.tplink.tpm5.component.more.comboport.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.base.BaseActivity;
import gk.p1;

public class ComboPortRebootActivity extends BaseActivity {
    private static final int S = 100;
    private static final String W = "reboot_time";
    private p1 Q;

    private void o2() {
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra(W, 0);
            if (intExtra > 5) {
                intExtra -= 5;
            }
            int i10 = intExtra * 1000;
            this.Q.f84325c.getProgressView().setProgressAnimatorDuration(i10);
            this.Q.f84325c.getProgressView().setContentDescription(Integer.toString(i10));
            this.Q.f84325c.getProgressView().setMaxProgress(100);
            this.Q.f84325c.getProgressView().setProgress(100.0f);
            this.Q.f84325c.setOnProgressListener(new d(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(float f10) {
        if (f10 == ((float) this.Q.f84325c.getProgressView().getMaxProgress())) {
            setResult(-1);
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p1 c10 = p1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
