package com.tplink.tpm5.component.more.roaming.view;

import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.roaming.viewmodel.c;
import gk.l;
import nk.b;
import org.jetbrains.annotations.Nullable;

public class FastRoamingActivity extends BaseActivity<l> {
    private c Q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f64608a;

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
                f64608a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f64608a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.roaming.view.FastRoamingActivity.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(k kVar) {
        if (kVar == null) {
            ((l) this.J).f83316h.setActionChecked(false);
            return;
        }
        D2(true);
        ((l) this.J).f83316h.setActionChecked(kVar.c() != null && ((Boolean) kVar.c()).booleanValue());
        if (a.f64608a[kVar.e().ordinal()] != 1) {
            E2(false);
        } else {
            E2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(Void voidR) {
        b.D(getString(R.string.common_save_failed), ((l) this.J).getRoot());
    }

    private void C2() {
        this.Q.g().j(this, new d(this));
        this.Q.h().j(this, new e(this));
    }

    private void D2(boolean z10) {
        ((l) this.J).f83316h.getActionSwitch().setLoadingEnable(z10);
        ((l) this.J).f83316h.getActionSwitch().setClickable(false);
    }

    private void E2(boolean z10) {
        ((l) this.J).f83316h.getActionSwitch().setStateLoading(z10);
        ((l) this.J).f83316h.getActionSwitch().setClickable(false);
    }

    private void u2() {
        l2(R.string.advanced_11r_title);
        int i10 = 0;
        if (this.Q.i()) {
            ((l) this.J).f83310b.getRoot().setVisibility(0);
        }
        ((l) this.J).f83316h.setActionCheckedChangeListener(new f(this));
        TPTextViewDrawable tPTextViewDrawable = ((l) this.J).f83313e;
        if (!this.Q.j()) {
            i10 = 8;
        }
        tPTextViewDrawable.setVisibility(i10);
        v2();
    }

    private void v2() {
        int i10 = this.Q.j() ? 3 : 2;
        g.g(((l) this.J).f83311c).r(new a(this, i10));
        g.g(((l) this.J).f83312d).r(new b(this, i10));
        g.g(((l) this.J).f83313e).r(new c(this, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            D2(false);
            if (this.Q.i()) {
                onPageReadOnly(((l) this.J).getRoot());
                ((l) this.J).f83316h.setActionChecked(!z10);
                return;
            }
            this.Q.m(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2(int i10) {
        return g.s(getString(R.string.camera_security_number_of_total, new Object[]{1, Integer.valueOf(i10)}), ((l) this.J).f83311c.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y2(int i10) {
        return g.s(getString(R.string.camera_security_number_of_total, new Object[]{2, Integer.valueOf(i10)}), ((l) this.J).f83312d.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z2(int i10) {
        return g.s(getString(R.string.camera_security_number_of_total, new Object[]{3, Integer.valueOf(i10)}), ((l) this.J).f83313e.getText().toString());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        u2();
        C2();
        this.Q.f();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: t2 */
    public l t1(@androidx.annotation.Nullable Bundle bundle) {
        return l.c(getLayoutInflater());
    }
}
