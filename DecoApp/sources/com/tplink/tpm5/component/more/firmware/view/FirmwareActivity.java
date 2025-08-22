package com.tplink.tpm5.component.more.firmware.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firmware.viewmodel.e0;
import dagger.hilt.android.AndroidEntryPoint;
import gk.b3;
import org.jetbrains.annotations.Nullable;
import td.a;

@AndroidEntryPoint
public class FirmwareActivity extends r0 {
    private e0 X;
    private b3 Y;

    private void s2() {
        FragmentManager B0 = B0();
        f0 u10 = B0.u();
        Class<FirmwareFragment> cls = FirmwareFragment.class;
        u10.D(R.id.firmware_content, B0.G0().a(getClassLoader(), cls.getName()), cls.getName());
        u10.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(Boolean bool) {
        u2(bool != null && bool.booleanValue());
    }

    private void u2(boolean z10) {
        a.g("isShown", String.valueOf(z10));
        if (z10) {
            this.Y.f80650c.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
        } else {
            this.Y.f80650c.f22378b.setNavigationIcon((Drawable) null);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.A;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        e0 e0Var = (e0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e0.class);
        this.X = e0Var;
        e0Var.Q().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        b3 c10 = b3.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.firmware_title);
        s2();
    }
}
