package com.tplink.tpm5.component.more.sip.view;

import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sip.repository.bo.SipAlgBean;
import com.tplink.tpm5.component.more.sip.viewmodel.c;
import gk.t;
import nk.b;
import org.jetbrains.annotations.Nullable;

public class SipAlgSettingActivity extends BaseActivity<t> {
    private t Q;
    private c S;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f64901a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f64901a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f64901a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.sip.view.SipAlgSettingActivity.a.<clinit>():void");
        }
    }

    private void r2() {
        l2(R.string.advanced_sip_alg_title);
        this.Q.f85391c.setActionCheckedChangeListener(new c(this));
        if (this.S.j()) {
            this.Q.f85390b.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            w2(false);
            if (this.S.j()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f85391c.setActionChecked(!z10);
                return;
            }
            this.S.f(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(k kVar) {
        if (kVar == null) {
            this.Q.f85391c.setActionChecked(false);
            return;
        }
        w2(true);
        this.Q.f85391c.setActionChecked(kVar.c() != null && ((SipAlgBean) kVar.c()).isEnable());
        if (a.f64901a[kVar.e().ordinal()] != 1) {
            x2(false);
        } else {
            x2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Void voidR) {
        b.D(getString(R.string.common_save_failed), this.Q.getRoot());
    }

    private void v2() {
        this.S.i().j(this, new a(this));
        this.S.g().j(this, new b(this));
    }

    private void w2(boolean z10) {
        this.Q.f85391c.getActionSwitch().setLoadingEnable(z10);
        this.Q.f85391c.getActionSwitch().setClickable(false);
    }

    private void x2(boolean z10) {
        this.Q.f85391c.getActionSwitch().setStateLoading(z10);
        this.Q.f85391c.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        r2();
        v2();
        this.S.h();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: q2 */
    public t t1(@androidx.annotation.Nullable Bundle bundle) {
        t c10 = t.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
