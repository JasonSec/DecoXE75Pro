package com.tplink.tpm5.component.quicksetup.view.tss.step.location;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.FapDeviceLocationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LocationAnalysisBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.adapter.t0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.h;
import gk.hp;
import gk.kb;
import java.util.ArrayList;
import java.util.List;
import sb.c;

public class MeshTssLocationFragment extends MeshOnboardingBaseFragment<kb, h> {

    /* renamed from: w  reason: collision with root package name */
    private static final float f78474w = 1.0f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f78475x = 0.4f;

    /* renamed from: y  reason: collision with root package name */
    private static c f78476y;

    /* renamed from: r  reason: collision with root package name */
    private int f78477r;

    /* renamed from: s  reason: collision with root package name */
    private QsNickNameBean f78478s;

    /* renamed from: t  reason: collision with root package name */
    private h0 f78479t;

    /* renamed from: u  reason: collision with root package name */
    private t0 f78480u;

    /* renamed from: v  reason: collision with root package name */
    private c f78481v;

    private void O1() {
        if (this.f78477r > 1) {
            ArrayList arrayList = new ArrayList(this.f78480u.f());
            this.f78478s = ((DiscoveredDeviceAliasBean) arrayList.remove(0)).getNickname();
            this.f77876p.b().setTssReDeviceList(arrayList);
        }
        this.f77876p.b().setNickNameBean(this.f78478s);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
        j2(this.f78478s.getNickname(), this.f78478s.getCustomNickname());
    }

    private void P1() {
        ((kb) this.f21616j).f83191n.setText(R.string.quick_setup_specify_each_device_location);
        ((kb) this.f21616j).f83190m.setText(R.string.quick_setup_location_used_as_device_name);
        ((kb) this.f21616j).f83184g.setVisibility(0);
        ((kb) this.f21616j).f83185h.setVisibility(8);
        ((kb) this.f21616j).f83193p.setVisibility(8);
        t0 t0Var = new t0(this.f77876p.b().getTssApDevice().getDeviceId());
        this.f78480u = t0Var;
        t0Var.l(new c(this));
        this.f78480u.setHasStableIds(true);
        ((kb) this.f21616j).f83182e.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83182e.setAdapter(this.f78480u);
    }

    private void Q1() {
        ((kb) this.f21616j).f83191n.setText(R.string.quicksetup_device_place);
        ((kb) this.f21616j).f83190m.setText(R.string.quicksetup_location_will_be_used);
        ((kb) this.f21616j).f83184g.setVisibility(8);
        ((kb) this.f21616j).f83181d.setVisibility(8);
        ((kb) this.f21616j).f83193p.setVisibility(8);
        h0 h0Var = new h0(new ArrayList(), this.f78478s);
        this.f78479t = h0Var;
        h0Var.n(new e(this));
        this.f78479t.m(new f(this));
        this.f78479t.setHasStableIds(true);
        ((kb) this.f21616j).f83186i.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83186i.setAdapter(this.f78479t);
        i2(false);
    }

    private boolean R1() {
        return this.f77875o.A0() != null && this.f77875o.A0().isLocationCustomSupport();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean;
        if (this.f78481v == null) {
            this.f78481v = new c();
        }
        if (!this.f78481v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$initMultiDeviceView$7", new Object[]{view})) && (discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) view.getTag()) != null) {
            g2(discoveredDeviceAliasBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        com.tplink.tpm5.component.quicksetup.bean.d dVar;
        if (this.f78481v == null) {
            this.f78481v = new c();
        }
        if (!this.f78481v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$initSingleDeviceView$4", new Object[]{view})) && (dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag()) != null) {
            h2(dVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        com.tplink.tpm5.component.quicksetup.bean.d dVar;
        if (this.f78481v == null) {
            this.f78481v = new c();
        }
        if (!this.f78481v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$initSingleDeviceView$5", new Object[]{view})) && (dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag()) != null) {
            e2(dVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f78481v == null) {
            this.f78481v = new c();
        }
        if (!this.f78481v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$initView$2", new Object[]{view}))) {
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        if (this.f78481v == null) {
            this.f78481v = new c();
        }
        if (!this.f78481v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$initView$3", new Object[]{view}))) {
            f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view, List list) {
        this.f78479t.q(list, this.f78478s);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).post(new h(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view, List list) {
        this.f78480u.m(list);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).post(new h(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(String str) {
        this.f78479t.p(str);
        this.f78478s.setNickname("custom");
        this.f78478s.setCustomNickname(str);
        i2(true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a2(TPModalBottomSheet tPModalBottomSheet, View view) {
        hp a10 = hp.a(view);
        a10.f82495b.setOnClickListener(new i(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f82498e);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78476y == null) {
            f78476y = new c();
        }
        if (!f78476y.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/location/MeshTssLocationFragment", "lambda$showIdentifyDeviceFragment$9", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, QsNickNameBean qsNickNameBean) {
        if (qsNickNameBean != null) {
            this.f78480u.i(qsNickNameBean, discoveredDeviceAliasBean);
        }
    }

    @NonNull
    public static MeshTssLocationFragment d2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssLocationFragment meshTssLocationFragment = new MeshTssLocationFragment();
        meshTssLocationFragment.setArguments(bundle);
        return meshTssLocationFragment;
    }

    private void e2(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new l(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void f2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_identify_each_deco).g(new g()).L(getChildFragmentManager(), "showIdentifyDeviceFragment");
    }

    private void g2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        MeshReOnboardingAliasSelectFragment E3 = MeshReOnboardingAliasSelectFragment.E3(discoveredDeviceAliasBean.getNickname(), false, R1());
        E3.G3(new b(this, discoveredDeviceAliasBean));
        E3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void h2(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        if (dVar.a() != R.string.location_custom) {
            this.f78478s.setNickname(dVar.b());
            this.f78478s.setCustomNickname((String) null);
            i2(true);
        } else if (dVar.b() == null || dVar.b().isEmpty()) {
            e2(dVar);
        } else {
            i2(true);
            this.f78478s.setNickname("custom");
            this.f78478s.setCustomNickname(dVar.b());
        }
    }

    private void i2(boolean z10) {
        ((kb) this.f21616j).f83189l.setEnabled(z10);
        ((kb) this.f21616j).f83189l.setAlpha(z10 ? 1.0f : 0.4f);
    }

    private void j2(String str, String str2) {
        sk.c.k().v(a.b.f59268c, "ActionSetNickname", rd.b.a().z(new FapDeviceLocationAnalysisBean(new LocationAnalysisBean(this.f77873m.getModel(), this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getHardwareVer(), new LocationAnalysisBean.NicknameBean(str, str2)))));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: N1 */
    public kb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kb.d(layoutInflater, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        postponeEnterTransition();
        this.f77875o.o0().j(getViewLifecycleOwner(), new a(this, view));
        ((h) this.f77872l).e().j(getViewLifecycleOwner(), new d(this, view));
    }

    /* access modifiers changed from: protected */
    public Class<h> r1() {
        return h.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f78478s = new QsNickNameBean();
        int size = this.f77876p.b().getTssDeviceList().size();
        this.f78477r = size;
        if (size == 1) {
            this.f77875o.f1(this.f77873m.isOutdoor(), R1());
        } else {
            ((h) this.f77872l).f(this.f77876p.b().getTssApDevice(), this.f77876p.b().getTssDeviceList());
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f78477r == 1) {
            Q1();
        } else {
            P1();
        }
        ((kb) this.f21616j).f83189l.setOnClickListener(new j(this));
        ((kb) this.f21616j).f83184g.setOnClickListener(new k(this));
        g.g(((kb) this.f21616j).f83184g).g();
        T t10 = this.f21616j;
        g.x(((kb) t10).f83194q.f22378b, ((kb) t10).f83184g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
