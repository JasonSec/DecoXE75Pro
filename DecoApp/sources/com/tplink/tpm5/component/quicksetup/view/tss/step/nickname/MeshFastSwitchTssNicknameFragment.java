package com.tplink.tpm5.component.quicksetup.view.tss.step.nickname;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.b1;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.hp;
import gk.kb;
import java.util.ArrayList;
import sb.c;

public class MeshFastSwitchTssNicknameFragment extends MeshOnboardingBaseFragment<kb, v> {

    /* renamed from: t  reason: collision with root package name */
    private static c f78516t;

    /* renamed from: r  reason: collision with root package name */
    private b1 f78517r;

    /* renamed from: s  reason: collision with root package name */
    private c f78518s;

    private void J1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78518s == null) {
            this.f78518s = new c();
        }
        if (!this.f78518s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/nickname/MeshFastSwitchTssNicknameFragment", "lambda$initView$0", new Object[]{view}))) {
            S1((TssDeviceBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f78518s == null) {
            this.f78518s = new c();
        }
        if (!this.f78518s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/nickname/MeshFastSwitchTssNicknameFragment", "lambda$initView$1", new Object[]{view}))) {
            R1();
            sk.c.k().u(a.b.f59313s0, a.C0470a.Z4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f78518s == null) {
            this.f78518s = new c();
        }
        if (!this.f78518s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/nickname/MeshFastSwitchTssNicknameFragment", "lambda$initView$2", new Object[]{view}))) {
            ((v) this.f77872l).a1(this.f78517r.i());
            J1();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void N1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78516t == null) {
            f78516t = new c();
        }
        if (!f78516t.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/nickname/MeshFastSwitchTssNicknameFragment", "lambda$showIdentifyDeviceFragment$3", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void O1(TPModalBottomSheet tPModalBottomSheet, View view) {
        hp a10 = hp.a(view);
        a10.f82495b.setOnClickListener(new f(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f82498e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(TssDeviceBean tssDeviceBean, QsNickNameBean qsNickNameBean) {
        this.f78517r.q(tssDeviceBean.getDeviceId(), qsNickNameBean, getContext());
    }

    @NonNull
    public static MeshFastSwitchTssNicknameFragment Q1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssNicknameFragment meshFastSwitchTssNicknameFragment = new MeshFastSwitchTssNicknameFragment();
        meshFastSwitchTssNicknameFragment.setArguments(bundle);
        return meshFastSwitchTssNicknameFragment;
    }

    private void R1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_identify_each_deco).g(new d()).L(getChildFragmentManager(), "showIdentifyDeviceFragment");
    }

    private void S1(@NonNull TssDeviceBean tssDeviceBean) {
        MeshReOnboardingAliasSelectFragment E3 = MeshReOnboardingAliasSelectFragment.E3(this.f78517r.h(tssDeviceBean.getDeviceId()), false, true);
        E3.G3(new e(this, tssDeviceBean));
        E3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: I1 */
    public kb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (((v) this.f77872l).q1().size() <= 1) {
            J1();
        } else {
            ArrayList arrayList = new ArrayList();
            for (TssDeviceBean next : this.f77876p.b().getTssDeviceList()) {
                if (((v) this.f77872l).q1().contains(next.getDeviceId())) {
                    arrayList.add(next);
                }
            }
            b1 b1Var = new b1(arrayList, this.f77876p.b().getTssApDevice().getDeviceId(), this.f77876p.b().getNickNameBean());
            this.f78517r = b1Var;
            b1Var.p(new a(this));
            this.f78517r.setHasStableIds(true);
            ((kb) this.f21616j).f83182e.setItemAnimator((RecyclerView.ItemAnimator) null);
            ((kb) this.f21616j).f83182e.setAdapter(this.f78517r);
        }
        ((kb) this.f21616j).f83191n.setText(R.string.quick_setup_specify_each_device_location);
        ((kb) this.f21616j).f83190m.setText(R.string.quick_setup_location_used_as_device_name);
        ((kb) this.f21616j).f83184g.setVisibility(0);
        ((kb) this.f21616j).f83184g.setOnClickListener(new b(this));
        ((kb) this.f21616j).f83185h.setVisibility(8);
        ((kb) this.f21616j).f83181d.setVisibility(0);
        ((kb) this.f21616j).f83193p.setVisibility(8);
        ((kb) this.f21616j).f83189l.setVisibility(8);
        ((kb) this.f21616j).f83187j.setVisibility(0);
        ((kb) this.f21616j).f83187j.setOnClickListener(new c(this));
        g.g(((kb) this.f21616j).f83184g).g();
        T t10 = this.f21616j;
        g.x(((kb) t10).f83194q.f22378b, ((kb) t10).f83191n);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
