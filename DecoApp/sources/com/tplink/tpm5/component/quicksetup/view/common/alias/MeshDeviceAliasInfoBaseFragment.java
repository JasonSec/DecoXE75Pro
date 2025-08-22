package com.tplink.tpm5.component.quicksetup.view.common.alias;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.adapter.v;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.kb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sb.c;
import x2.b;

public abstract class MeshDeviceAliasInfoBaseFragment<V extends a> extends MeshOnboardingBaseFragment<kb, V> {

    /* renamed from: x  reason: collision with root package name */
    private static final float f77841x = 1.0f;

    /* renamed from: y  reason: collision with root package name */
    private static final float f77842y = 0.4f;

    /* renamed from: z  reason: collision with root package name */
    private static c f77843z;

    /* renamed from: r  reason: collision with root package name */
    protected int f77844r;

    /* renamed from: s  reason: collision with root package name */
    protected QsNickNameBean f77845s;

    /* renamed from: t  reason: collision with root package name */
    protected List<DiscoveredDeviceAliasBean> f77846t;

    /* renamed from: u  reason: collision with root package name */
    protected h0 f77847u;

    /* renamed from: v  reason: collision with root package name */
    protected v f77848v;

    /* renamed from: w  reason: collision with root package name */
    private c f77849w;

    private boolean b2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (discoveredDeviceAliasBean.getNickname() == null) {
            return true;
        }
        return "custom".equals(discoveredDeviceAliasBean.getNickname().getNickname()) && d.b(discoveredDeviceAliasBean.getBrandType(), discoveredDeviceAliasBean.getMac()).equals(discoveredDeviceAliasBean.getNickname().getCustomNickname());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean;
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initMultiDeviceView$6", new Object[]{view})) && (discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) view.getTag()) != null) {
            z2(discoveredDeviceAliasBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean e2(View view) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) view.getTag();
        if (discoveredDeviceAliasBean == null) {
            return true;
        }
        B2(view, discoveredDeviceAliasBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        com.tplink.tpm5.component.quicksetup.bean.d dVar;
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initSingleDeviceView$3", new Object[]{view})) && (dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag()) != null) {
            D2(dVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        com.tplink.tpm5.component.quicksetup.bean.d dVar;
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initSingleDeviceView$4", new Object[]{view})) && (dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag()) != null) {
            w2(dVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(View view) {
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initView$0", new Object[]{view}))) {
            V1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initView$1", new Object[]{view}))) {
            V1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f77849w == null) {
            this.f77849w = new c();
        }
        if (!this.f77849w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$initView$2", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(String str) {
        this.f77845s.setNickname("custom");
        this.f77845s.setCustomNickname(str);
        E2(true);
        this.f77847u.p(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f77843z == null) {
            f77843z = new c();
        }
        if (!f77843z.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasInfoBaseFragment", "lambda$showIdentifyDeviceFragment$15", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        U1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, QsNickNameBean qsNickNameBean) {
        u2(qsNickNameBean, discoveredDeviceAliasBean);
        this.f77848v.p();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        v2(discoveredDeviceAliasBean);
        this.f77848v.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean s2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, MenuItem menuItem) {
        if (this.f77848v.getItemCount() == 1) {
            C2();
        } else {
            A2(discoveredDeviceAliasBean);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void A2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        String str;
        if (discoveredDeviceAliasBean.getNickname() == null || discoveredDeviceAliasBean.getNickname().getNickname() == null) {
            str = d.b(discoveredDeviceAliasBean.getBrandType(), discoveredDeviceAliasBean.getMac());
        } else {
            QsNickNameBean nickname = discoveredDeviceAliasBean.getNickname();
            str = "custom".equals(discoveredDeviceAliasBean.getNickname().getNickname()) ? nickname.getCustomNickname() : vj.a.a(getContext(), nickname.getNickname());
        }
        new b(requireContext(), 2132017853).K(getString(R.string.quick_setup_remove_device_title, str)).n(getString(R.string.quick_setup_remove_device_message, str)).B(R.string.common_remove, new q(this, discoveredDeviceAliasBean)).r(R.string.common_cancel, new r()).O();
    }

    /* access modifiers changed from: protected */
    public void B2(View view, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        new TPPopupMenu(requireContext(), view, R.menu.mp_menu_remove).i(d0.f9815c).l(new k(this, discoveredDeviceAliasBean)).o();
    }

    /* access modifiers changed from: protected */
    public void C2() {
        new b(requireContext()).J(R.string.quick_setup_remove_last_device_tip).B(R.string.common_ok, new p()).O();
    }

    /* access modifiers changed from: protected */
    public void D2(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        if (dVar.a() != R.string.location_custom) {
            this.f77845s.setNickname(dVar.b());
            this.f77845s.setCustomNickname((String) null);
            E2(true);
        } else if (dVar.b() == null || dVar.b().isEmpty()) {
            w2(dVar);
        } else {
            E2(true);
            this.f77845s.setNickname("custom");
            this.f77845s.setCustomNickname(dVar.b());
        }
    }

    /* access modifiers changed from: protected */
    public void E2(boolean z10) {
        ((kb) this.f21616j).f83189l.setEnabled(z10);
        ((kb) this.f21616j).f83189l.setAlpha(z10 ? 1.0f : 0.4f);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: T1 */
    public kb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public abstract void U1();

    /* access modifiers changed from: protected */
    public void V1() {
        if (W1()) {
            y2();
        } else {
            U1();
        }
    }

    /* access modifiers changed from: protected */
    public boolean W1() {
        if (this.f77844r <= 1) {
            return false;
        }
        for (DiscoveredDeviceAliasBean b22 : this.f77846t) {
            if (b2(b22)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void X1() {
        g.g(((kb) this.f21616j).f83184g).g();
        g.x(((kb) this.f28066b).f83194q.f22378b, ((kb) this.f21616j).f83191n);
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        ((kb) this.f21616j).f83191n.setText(R.string.quick_setup_specify_each_device_location);
        ((kb) this.f21616j).f83190m.setText(R.string.quick_setup_location_used_as_device_name);
        ((kb) this.f21616j).f83184g.setVisibility(0);
        ((kb) this.f21616j).f83185h.setVisibility(8);
        ((kb) this.f21616j).f83181d.setVisibility(0);
        v vVar = new v(requireContext(), this.f77846t);
        this.f77848v = vVar;
        vVar.n(new i(this));
        this.f77848v.o(new j(this));
        this.f77848v.setHasStableIds(true);
        ((kb) this.f21616j).f83182e.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83182e.setAdapter(this.f77848v);
        ((kb) this.f21616j).f83189l.setVisibility(8);
        ((kb) this.f21616j).f83187j.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        ((kb) this.f21616j).f83191n.setText(R.string.quicksetup_device_place);
        ((kb) this.f21616j).f83190m.setText(R.string.quicksetup_location_will_be_used);
        ((kb) this.f21616j).f83184g.setVisibility(8);
        ((kb) this.f21616j).f83185h.setVisibility(0);
        h0 h0Var = new h0(vj.a.b(requireContext(), OnboardingDeviceModel.fromModelOrDefault(this.f77846t.get(0).getDeviceModel()).isOutdoor(), true, c2()));
        this.f77847u = h0Var;
        h0Var.n(new n(this));
        this.f77847u.m(new o(this));
        this.f77847u.setHasStableIds(true);
        ((kb) this.f21616j).f83186i.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83186i.setAdapter(this.f77847u);
        ((kb) this.f21616j).f83181d.setVisibility(8);
        ((kb) this.f21616j).f83193p.setVisibility(8);
        ((kb) this.f21616j).f83189l.setVisibility(0);
        ((kb) this.f21616j).f83187j.setVisibility(8);
        E2(false);
    }

    /* access modifiers changed from: protected */
    public void a2() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
    }

    /* access modifiers changed from: protected */
    public abstract boolean c2();

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77845s = new QsNickNameBean();
        this.f77846t = new ArrayList();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        a2();
        int size = this.f77846t.size();
        this.f77844r = size;
        if (size == 1) {
            Z1();
        } else {
            Y1();
        }
        ((kb) this.f21616j).f83189l.setOnClickListener(new s(this));
        ((kb) this.f21616j).f83187j.setOnClickListener(new d(this));
        ((kb) this.f21616j).f83184g.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: protected */
    public void u2(QsNickNameBean qsNickNameBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        for (DiscoveredDeviceAliasBean next : this.f77846t) {
            if (next.getMac().equals(discoveredDeviceAliasBean.getMac())) {
                next.setNickname(qsNickNameBean);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void v2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        Iterator<DiscoveredDeviceAliasBean> it2 = this.f77846t.iterator();
        while (it2.hasNext()) {
            if (it2.next().getMac().equals(discoveredDeviceAliasBean.getMac())) {
                it2.remove();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void w2(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new f(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void x2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_identify_each_deco).g(new l()).L(getChildFragmentManager(), "showIdentifyDeviceFragment");
    }

    /* access modifiers changed from: protected */
    public void y2() {
        new b(requireContext()).J(R.string.quick_setup_continue_apply_setting_title).m(R.string.quick_setup_continue_apply_setting_message).B(R.string.quick_setup_continue_anyway, new g(this)).r(R.string.common_cancel, new h()).O();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }

    /* access modifiers changed from: protected */
    public void z2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        MeshReOnboardingAliasSelectFragment E3 = MeshReOnboardingAliasSelectFragment.E3(discoveredDeviceAliasBean.getNickname(), false, c2());
        E3.G3(new c(this, discoveredDeviceAliasBean));
        E3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }
}
