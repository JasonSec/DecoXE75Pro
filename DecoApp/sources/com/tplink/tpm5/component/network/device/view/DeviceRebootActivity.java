package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.base.BaseActivity;
import gk.i2;

public class DeviceRebootActivity extends BaseActivity {
    private static final int S = 100;
    private static final String W = "reboot_time";
    private i2 Q;

    private void o2() {
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra(W, 0);
            if (intExtra > 5) {
                intExtra -= 5;
            }
            this.Q.f82550c.getProgressView().setProgressAnimatorDuration(intExtra * 1000);
            this.Q.f82550c.getProgressView().setMaxProgress(100);
            this.Q.f82550c.getProgressView().setProgress(100.0f);
            this.Q.f82550c.setOnProgressListener(new z3(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(float f10) {
        if (f10 == ((float) this.Q.f82550c.getProgressView().getMaxProgress())) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        i2 c10 = i2.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
