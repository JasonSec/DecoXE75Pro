package com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.R;
import com.tplink.tpm5.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import gk.gb;
import sb.c;

public class MeshManuallyGuideFragment extends MeshOnboardingNetBaseFragment<gb, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: x  reason: collision with root package name */
    private static final String f76707x = "EXTRA_LAST_PAGE";

    /* renamed from: t  reason: collision with root package name */
    private String f76708t;

    /* renamed from: u  reason: collision with root package name */
    private a f76709u;

    /* renamed from: v  reason: collision with root package name */
    private g<Intent> f76710v;

    /* renamed from: w  reason: collision with root package name */
    private c f76711w;

    public interface a {
        void a();
    }

    private void U2() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    private void V2() {
        if (MeshOcrGuideFragment.class.getSimpleName().equals(this.f76708t)) {
            p1();
            return;
        }
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76506i1), (Intent) null);
        }
    }

    private void W2() {
        a aVar = this.f76709u;
        if (aVar != null) {
            aVar.a();
        } else {
            U2();
        }
    }

    private void X2() {
        com.tplink.design.util.accessibility.g.g(((gb) this.f21616j).f82087d).g();
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((gb) t10).f82090g.f22378b, ((gb) t10).f82089f);
    }

    private boolean Y2() {
        String t10 = l.s().t();
        String str = "";
        if (t10 != null) {
            str = t10.replace("\"", str);
        }
        return !TextUtils.isEmpty(str) && str.matches(b.f21612w);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f76711w == null) {
            this.f76711w = new c();
        }
        if (!this.f76711w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshManuallyGuideFragment", "lambda$initData$0", new Object[]{view}))) {
            W2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(ActivityResult activityResult) {
        ((gb) this.f21616j).f82085b.setText(R.string.quicksetup_connect_same_ssid_failed_hint_m4_button);
        ((gb) this.f21616j).f82085b.setOnClickListener(new e(this));
        if (Y2()) {
            W2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f76711w == null) {
            this.f76711w = new c();
        }
        if (!this.f76711w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshManuallyGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            if (h3()) {
                V2();
            } else {
                p();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f76711w == null) {
            this.f76711w = new c();
        }
        if (!this.f76711w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshManuallyGuideFragment", "lambda$initView$3", new Object[]{view})) && this.f77877q != null) {
            this.f77877q.g(new ManuallyConnectGuideTipFragment(), ManuallyConnectGuideTipFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f76711w == null) {
            this.f76711w = new c();
        }
        if (!this.f76711w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshManuallyGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            b2(this.f76710v);
        }
    }

    @NonNull
    public static MeshManuallyGuideFragment e3(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshManuallyGuideFragment meshManuallyGuideFragment = new MeshManuallyGuideFragment();
        meshManuallyGuideFragment.setArguments(bundle);
        return meshManuallyGuideFragment;
    }

    @NonNull
    public static MeshManuallyGuideFragment f3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f76707x, str);
        MeshManuallyGuideFragment meshManuallyGuideFragment = new MeshManuallyGuideFragment();
        meshManuallyGuideFragment.setArguments(bundle);
        return meshManuallyGuideFragment;
    }

    private boolean h3() {
        return !TextUtils.isEmpty(this.f76708t);
    }

    /* access modifiers changed from: protected */
    /* renamed from: T2 */
    public gb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return gb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((gb) this.f21616j).f82090g.f22378b);
        if (S0()) {
            X2();
        }
        super.g1();
    }

    public void g3(a aVar) {
        this.f76709u = aVar;
    }

    public boolean m() {
        if (!h3()) {
            return super.m();
        }
        V2();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f76708t = getArguments().getString(f76707x);
        }
        this.f76710v = registerForActivityResult(new b.n(), new f(this));
        this.f77875o.L2("manual");
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((gb) this.f21616j).f82090g.f22378b.setNavigationIcon(h3() ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross);
        ((gb) this.f21616j).f82090g.f22378b.setNavigationContentDescription(h3() ? R.string.talkback_back : R.string.talkback_close);
        ((gb) this.f21616j).f82090g.f22378b.setNavigationOnClickListener(new b(this));
        ((gb) this.f21616j).f82087d.setOnClickListener(new c(this));
        ((gb) this.f21616j).f82085b.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
