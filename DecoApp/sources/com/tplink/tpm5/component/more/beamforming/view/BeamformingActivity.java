package com.tplink.tpm5.component.more.beamforming.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean;
import com.tplink.tpm5.component.more.beamforming.viewmodel.c;
import gk.n;
import org.jetbrains.annotations.Nullable;
import x2.b;

public class BeamformingActivity extends BaseActivity<n> {
    private c Q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f61399a;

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
                f61399a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f61399a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.beamforming.view.BeamformingActivity.a.<clinit>():void");
        }
    }

    private void A2() {
        new b(this).d(false).J(R.string.ofdma_disable_title).m(R.string.ofdma_disable_message).B(R.string.advanced_notify_disable, new a(this)).r(R.string.common_cancel, new b()).O();
    }

    private void B2() {
        this.Q.h().j(this, new c(this));
        this.Q.i().j(this, new d(this));
    }

    private void C2(boolean z10) {
        ((n) this.J).f83820c.getActionSwitch().setLoadingEnable(z10);
        ((n) this.J).f83820c.getActionSwitch().setClickable(false);
    }

    private void D2(boolean z10) {
        ((n) this.J).f83820c.getActionSwitch().setStateLoading(z10);
        ((n) this.J).f83820c.getActionSwitch().setClickable(false);
    }

    private void t2() {
        if (this.Q.k()) {
            A2();
            ((n) this.J).f83820c.setActionChecked(true);
            return;
        }
        this.Q.f(false);
    }

    private void u2() {
        l2(R.string.advanced_beamforming_title);
        if (this.Q.j()) {
            ((n) this.J).f83821d.getRoot().setVisibility(0);
        }
        ((n) this.J).f83820c.setActionCheckedChangeListener(new e(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            C2(false);
            if (this.Q.j()) {
                onPageReadOnly(((n) this.J).getRoot());
                ((n) this.J).f83820c.setActionChecked(!z10);
            } else if (z10) {
                this.Q.f(true);
            } else {
                t2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        this.Q.f(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(k kVar) {
        if (kVar == null) {
            ((n) this.J).f83820c.setActionChecked(false);
            return;
        }
        C2(true);
        ((n) this.J).f83820c.setActionChecked(kVar.c() != null && ((BeamformingBean) kVar.c()).isEnable());
        if (a.f61399a[kVar.e().ordinal()] != 1) {
            D2(false);
        } else {
            D2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(Void voidR) {
        nk.b.D(getString(R.string.common_save_failed), ((n) this.J).getRoot());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        u2();
        B2();
        this.Q.g();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: s2 */
    public n t1(@androidx.annotation.Nullable Bundle bundle) {
        return n.c(getLayoutInflater());
    }
}
