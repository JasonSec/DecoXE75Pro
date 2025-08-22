package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import dagger.hilt.android.AndroidEntryPoint;
import gk.g0;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
public class BandwidthSwitchCountDownActivity extends q4 {
    public static final String Z = "time";

    /* renamed from: b1  reason: collision with root package name */
    public static final int f71063b1 = 10;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f71064i1 = 11;
    private g0 X;
    private q Y;

    private void u2() {
        boolean z10;
        String str;
        String str2;
        Intent intent = getIntent();
        int i10 = 60;
        if (intent != null) {
            i10 = intent.getIntExtra("time", 60);
            z10 = intent.getBooleanExtra(BandwidthSwitchSettingActivity.f71068v1, false);
        } else {
            z10 = false;
        }
        if (this.Y.H()) {
            str2 = getString(R.string.wireless_channel_width_switch_count_down_title);
            str = getString(R.string.wireless_channel_width_switch_count_down_content);
            TextViewCompat.E(this.X.f81990e, 2132018652);
        } else {
            String string = getString(z10 ? R.string.channel_width_switch_apply_title : R.string.channel_width_count_down_title);
            str = z10 ? getString(R.string.channel_width_switch_reduce_tip) : getString(R.string.channel_width_count_down_tips, new Object[]{Integer.valueOf(i10)});
            TextViewCompat.E(this.X.f81990e, 2132018642);
            str2 = string;
        }
        this.X.f81990e.setText(str2);
        this.X.f81989d.setText(str);
        g0 g0Var = this.X;
        g0Var.f81987b.e(this, g0Var.f81988c, i10 + 8);
        this.X.f81987b.setCountDownCallBack(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2() {
        this.Y.j0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2() {
        setResult(10);
        finish();
    }

    private void x2() {
        this.Y.v().j(this, new c(this));
    }

    /* access modifiers changed from: private */
    public void y2(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 0) {
                this.X.f81988c.setText(getString(R.string.common_percent_format, new Object[]{100}));
                if (this.Y.H()) {
                    b.t(this, Integer.valueOf(R.string.billing_success));
                }
                this.M.postDelayed(new b(this), 500);
            } else if (intValue == 1) {
                setResult(11);
                finish();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Y = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        u2();
        x2();
    }

    public void onBackPressed() {
        if (!this.Y.H()) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        g0 c10 = g0.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
    }
}
