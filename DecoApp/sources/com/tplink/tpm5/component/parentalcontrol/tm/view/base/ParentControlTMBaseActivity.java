package com.tplink.tpm5.component.parentalcontrol.tm.view.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import g8.b;
import org.jetbrains.annotations.Nullable;

public abstract class ParentControlTMBaseActivity extends BaseActivity {
    protected b Q;
    protected f0 S;
    /* access modifiers changed from: protected */
    public OwnerBean W;

    private void s2() {
        this.Q.f47143b.setOnInflateListener(new a(this));
        ViewStub viewStub = (ViewStub) this.Q.getRoot().findViewById(R.id.parent_control_view_stub);
        if (p2() > 0) {
            viewStub.setLayoutResource(p2());
        }
        viewStub.inflate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(ViewStub viewStub, View view) {
        o2(view);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (f0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f0.class);
        v2();
        q2();
        t2();
    }

    /* access modifiers changed from: protected */
    public abstract void o2(View view);

    /* access modifiers changed from: protected */
    public abstract int p2();

    /* access modifiers changed from: protected */
    public void q2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.W = (OwnerBean) extras.getSerializable(ParentControlTMProfileSettingFragment.M4);
        }
    }

    /* access modifiers changed from: protected */
    public abstract int r2();

    /* access modifiers changed from: protected */
    public abstract void t2();

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        if (r2() > 0) {
            l2(r2());
        }
        i2(R.drawable.mp_svg_nav_arrow_start);
        k2(R.string.talkback_close);
        s2();
    }

    /* access modifiers changed from: protected */
    public abstract void v2();
}
