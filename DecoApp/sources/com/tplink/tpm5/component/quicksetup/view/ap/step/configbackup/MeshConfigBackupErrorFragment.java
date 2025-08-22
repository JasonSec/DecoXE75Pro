package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import gk.sa;
import sb.c;
import sb.d;

public class MeshConfigBackupErrorFragment extends MeshOnboardingBaseFragment<sa, a> {

    /* renamed from: t  reason: collision with root package name */
    public static final String f76651t = "error_type";

    /* renamed from: u  reason: collision with root package name */
    public static final String f76652u = "error_type_config_apply";

    /* renamed from: v  reason: collision with root package name */
    public static final String f76653v = "error_type_config_analysis";

    /* renamed from: r  reason: collision with root package name */
    private String f76654r = f76653v;

    /* renamed from: s  reason: collision with root package name */
    private c f76655s;

    private void F1() {
        T t10 = this.f21616j;
        g.x(((sa) t10).f85252h.f22378b, ((sa) t10).f85250f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f76655s == null) {
            this.f76655s = new c();
        }
        if (!this.f76655s.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupErrorFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f77875o.F2(t0.G6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f76655s == null) {
            this.f76655s = new c();
        }
        if (!this.f76655s.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupErrorFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f77875o.F2(t0.P7);
        }
    }

    @NonNull
    public static MeshConfigBackupErrorFragment I1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f76651t, str);
        MeshConfigBackupErrorFragment meshConfigBackupErrorFragment = new MeshConfigBackupErrorFragment();
        meshConfigBackupErrorFragment.setArguments(bundle);
        return meshConfigBackupErrorFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public sa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return sa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((sa) this.f21616j).f85252h.f22378b);
        if (S0()) {
            F1();
        }
        super.g1();
    }

    public boolean m() {
        if (!f76653v.equals(this.f76654r)) {
            return super.m();
        }
        p1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f76654r = getArguments().getString(f76651t, f76653v);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((sa) this.f21616j).f85252h.f22378b.setNavigationIcon(f76653v.equals(this.f76654r) ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross);
        ((sa) this.f21616j).f85252h.f22378b.setNavigationContentDescription(f76653v.equals(this.f76654r) ? R.string.talkback_back : R.string.talkback_close);
        ((sa) this.f21616j).f85251g.setOnClickListener(new h(this));
        ((sa) this.f21616j).f85246b.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
