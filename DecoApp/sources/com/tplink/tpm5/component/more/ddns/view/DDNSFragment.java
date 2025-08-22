package com.tplink.tpm5.component.more.ddns.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.viewmodel.v;
import com.tplink.tpm5.component.network.device.view.DeviceDetailActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.c9;
import gk.ej;
import gk.fj;
import gk.gj;
import nk.b;
import sb.c;

public class DDNSFragment extends BaseFragment<c9> {

    /* renamed from: l  reason: collision with root package name */
    private v f62414l = null;

    /* renamed from: m  reason: collision with root package name */
    private boolean f62415m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f62416n = true;

    /* renamed from: o  reason: collision with root package name */
    private boolean f62417o = false;

    /* renamed from: p  reason: collision with root package name */
    private ej f62418p;

    /* renamed from: q  reason: collision with root package name */
    private gj f62419q;

    /* renamed from: r  reason: collision with root package name */
    private fj f62420r;

    /* renamed from: s  reason: collision with root package name */
    private c f62421s;

    private SpannableString C1() {
        return d.H().p(requireActivity(), R.string.ddns_enable_tips_v2, getString(R.string.ddns_enable_learn_more), true, b.r(requireActivity()), b.u(requireActivity()), new k(this));
    }

    private void D1() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.P2);
        Intent intent = new Intent(requireContext(), DeviceDetailActivity.class);
        intent.putExtra("device_id", this.f62414l.x());
        startActivity(intent);
    }

    private void E1() {
        ((c9) this.f21616j).f80969g.setOnInflateListener(new q(this));
        ((c9) this.f21616j).f80970h.setOnInflateListener(new r(this));
        ((c9) this.f21616j).f80964b.setOnInflateListener(new s(this));
        ((c9) this.f21616j).f80973k.setActionCheckedChangeListener(new h(this));
        ((c9) this.f21616j).f80966d.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/support/faq/3481/?app=deco");
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f62421s == null) {
            this.f62421s = new c();
        }
        if (!this.f62421s.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f62414l.z()) {
                e1(this.f62419q.getRoot());
                return;
            }
            this.f62417o = true;
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.L2);
            new DDNSEditFragment().show(getChildFragmentManager(), DDNSEditFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(ViewStub viewStub, View view) {
        gj a10 = gj.a(view);
        this.f62419q = a10;
        a10.f82183b.setBlankLabel((CharSequence) C1());
        ((TextView) this.f62419q.f82183b.findViewById(R.id.tv_label)).setMovementMethod(d.H().I());
        this.f62419q.f82183b.setBlankActionClickListener(new p(this));
        if (this.f62414l.z()) {
            this.f62419q.f82184c.f81672b.setGravity(17);
            this.f62419q.f82184c.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f62421s == null) {
            this.f62421s = new c();
        }
        if (!this.f62421s.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSFragment", "lambda$initView$3", new Object[]{view}))) {
            if (this.f62414l.z()) {
                e1(this.f62420r.getRoot());
            } else {
                D1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(ViewStub viewStub, View view) {
        fj a10 = fj.a(view);
        this.f62420r = a10;
        a10.f81900b.setBlankActionClickListener(new j(this));
        if (this.f62414l.z()) {
            this.f62420r.f81901c.f81672b.setGravity(17);
            this.f62420r.f81901c.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f62421s == null) {
            this.f62421s = new c();
        }
        if (!this.f62421s.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSFragment", "lambda$initView$5", new Object[]{view}))) {
            if (this.f62414l.z()) {
                e1(this.f62418p.getRoot());
                return;
            }
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, a.c.M2);
            DDNSEditFragment.Q3(true).show(getChildFragmentManager(), DDNSEditFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(ViewStub viewStub, View view) {
        ej a10 = ej.a(view);
        this.f62418p = a10;
        a10.f81669b.setBlankActionClickListener(new l(this));
        if (this.f62414l.z()) {
            this.f62418p.f81670c.f81672b.setGravity(17);
            this.f62418p.f81670c.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f62414l.z()) {
                ((c9) this.f21616j).f80973k.setActionChecked(!z10);
                e1(((c9) this.f21616j).getRoot());
                return;
            }
            int i10 = 0;
            ((c9) this.f21616j).f80968f.setVisibility(z10 ? 0 : 8);
            TextView textView = ((c9) this.f21616j).f80965c;
            if (!z10) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59214t0, z10 ? a.c.N2 : a.c.O2);
        if (!this.f62415m) {
            this.f62414l.R(z10, ((c9) this.f21616j).f80967e.getContent().getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f62421s == null) {
            this.f62421s = new c();
        }
        if (!this.f62421s.b(sb.d.b("com/tplink/tpm5/component/more/ddns/view/DDNSFragment", "lambda$initView$8", new Object[]{view}))) {
            if (this.f62414l.z()) {
                e1(((c9) this.f21616j).getRoot());
            } else {
                new DDNSEditFragment().show(getChildFragmentManager(), DDNSEditFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O1() {
        return ((c9) this.f21616j).f80972j.getText().toString();
    }

    private void P1() {
        ((c9) this.f21616j).f80971i.setVisibility(0);
        ((c9) this.f21616j).f80972j.setVisibility(0);
        ((c9) this.f21616j).f80973k.setActionChecked(false);
        ((c9) this.f21616j).f80973k.setEnabled(false);
        ((c9) this.f21616j).f80968f.setVisibility(8);
        ((c9) this.f21616j).f80965c.setVisibility(8);
        fj fjVar = this.f62420r;
        if (fjVar != null) {
            fjVar.getRoot().setVisibility(8);
        }
        gj gjVar = this.f62419q;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        if (this.f62418p == null) {
            ((ViewStub) ((c9) this.f21616j).getRoot().findViewById(R.id.ddns_ap_changed)).inflate();
        }
        this.f62418p.getRoot().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void Q1(Boolean bool) {
        if (bool == null) {
            W1();
            return;
        }
        com.tplink.design.dialog.b.d();
        if (!bool.booleanValue()) {
            R1();
        }
        this.f62415m = false;
    }

    private void R1() {
        ((c9) this.f21616j).f80971i.setVisibility(8);
        ((c9) this.f21616j).f80972j.setVisibility(8);
        ((c9) this.f21616j).f80968f.setVisibility(8);
        ((c9) this.f21616j).f80965c.setVisibility(8);
        gj gjVar = this.f62419q;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        ej ejVar = this.f62418p;
        if (ejVar != null) {
            ejVar.getRoot().setVisibility(8);
        }
        if (this.f62420r == null) {
            ((ViewStub) ((c9) this.f21616j).getRoot().findViewById(R.id.ddns_list_offline)).inflate();
        }
        this.f62420r.getRoot().setVisibility(0);
    }

    private void S1(boolean z10, String str) {
        gj gjVar = this.f62419q;
        int i10 = 8;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        fj fjVar = this.f62420r;
        if (fjVar != null) {
            fjVar.getRoot().setVisibility(8);
        }
        ej ejVar = this.f62418p;
        if (ejVar != null) {
            ejVar.getRoot().setVisibility(8);
        }
        if (this.f62414l.z()) {
            ((c9) this.f21616j).f80974l.getRoot().setVisibility(0);
        }
        ((c9) this.f21616j).f80973k.setEnabled(true);
        ((c9) this.f21616j).f80971i.setVisibility(0);
        ((c9) this.f21616j).f80972j.setText(C1());
        ((c9) this.f21616j).f80972j.setMovementMethod(d.H().I());
        ((c9) this.f21616j).f80972j.setVisibility(0);
        ((c9) this.f21616j).f80967e.setContentText(str);
        ((c9) this.f21616j).f80973k.setActionChecked(z10);
        ((c9) this.f21616j).f80968f.setVisibility(z10 ? 0 : 8);
        TextView textView = ((c9) this.f21616j).f80965c;
        if (z10) {
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void T1(k<DDNSSettingBean> kVar) {
        DDNSSettingBean dDNSSettingBean = (kVar == null || kVar.c() == null) ? new DDNSSettingBean() : kVar.c();
        this.f62415m = true;
        com.tplink.design.dialog.b.d();
        if (!this.f62414l.y()) {
            R1();
        } else if (dDNSSettingBean != null) {
            if (!dDNSSettingBean.isDdnsEnable()) {
                U1();
            } else if (dDNSSettingBean.isApChanged()) {
                P1();
            } else if (dDNSSettingBean.getDDNSInfo() != null) {
                S1(dDNSSettingBean.getDDNSInfo().isDdnsStatus(), dDNSSettingBean.getDDNSInfo().getDomainName());
            } else {
                S1(false, (String) null);
            }
        }
        this.f62415m = false;
    }

    private void U1() {
        if (!this.f62417o) {
            ((c9) this.f21616j).f80971i.setVisibility(8);
            ((c9) this.f21616j).f80972j.setVisibility(8);
            ((c9) this.f21616j).f80968f.setVisibility(8);
            ((c9) this.f21616j).f80965c.setVisibility(8);
            fj fjVar = this.f62420r;
            if (fjVar != null) {
                fjVar.getRoot().setVisibility(8);
            }
            ej ejVar = this.f62418p;
            if (ejVar != null) {
                ejVar.getRoot().setVisibility(8);
            }
            if (this.f62419q == null) {
                ((ViewStub) ((c9) this.f21616j).getRoot().findViewById(R.id.ddns_list_empty)).inflate();
            }
            this.f62419q.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void V1(Boolean bool) {
        if (bool == null) {
            ((c9) this.f21616j).f80973k.getActionSwitch().setStateLoading(true);
            this.f62415m = true;
        } else {
            ((c9) this.f21616j).f80973k.getActionSwitch().setStateLoading(false);
            if (bool.booleanValue()) {
                T t10 = this.f21616j;
                ((c9) t10).f80967e.setClickable(((c9) t10).f80973k.I());
            } else {
                ((c9) this.f21616j).f80973k.getActionSwitch().toggle();
            }
            this.f62415m = false;
        }
        ((c9) this.f21616j).f80973k.getActionSwitch().setClickable(false);
    }

    private void W1() {
        this.f62415m = true;
        ((c9) this.f21616j).f80971i.setVisibility(8);
        ((c9) this.f21616j).f80972j.setVisibility(8);
        ((c9) this.f21616j).f80968f.setVisibility(8);
        ((c9) this.f21616j).f80965c.setVisibility(8);
        fj fjVar = this.f62420r;
        if (fjVar != null) {
            fjVar.getRoot().setVisibility(8);
        }
        gj gjVar = this.f62419q;
        if (gjVar != null) {
            gjVar.getRoot().setVisibility(8);
        }
        ej ejVar = this.f62418p;
        if (ejVar != null) {
            ejVar.getRoot().setVisibility(8);
        }
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    private void X1() {
        this.f62414l.u().j(getViewLifecycleOwner(), new m(this));
        this.f62414l.q().j(getViewLifecycleOwner(), new n(this));
        this.f62414l.v().j(getViewLifecycleOwner(), new o(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public c9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return c9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.I;
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f62414l = (v) new w0((a1) this, (w0.b) new i((Fragment) this)).a(v.class);
        E1();
        X1();
        g.g(((c9) this.f21616j).f80972j).r(new g(this));
    }

    public void onResume() {
        super.onResume();
        if (this.f62416n) {
            this.f62415m = true;
            this.f62414l.s();
            this.f62416n = false;
        }
    }
}
