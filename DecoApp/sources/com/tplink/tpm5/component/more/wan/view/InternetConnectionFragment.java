package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.adapter.d;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.viewmodel.m0;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import gk.z9;
import java.util.List;
import sb.c;

public class InternetConnectionFragment extends BaseMvvmFragment<z9> {

    /* renamed from: j  reason: collision with root package name */
    private v f70602j;

    /* renamed from: k  reason: collision with root package name */
    private m0 f70603k;

    /* renamed from: l  reason: collision with root package name */
    private d f70604l;

    /* renamed from: m  reason: collision with root package name */
    private long f70605m = 1;

    /* renamed from: n  reason: collision with root package name */
    private g<Intent> f70606n;

    /* renamed from: o  reason: collision with root package name */
    private c f70607o;

    private void A1() {
        this.f70606n = w1();
        d dVar = new d(this);
        this.f70604l = dVar;
        ((z9) this.f28066b).f86864b.setAdapter(dVar);
        ((z9) this.f28066b).f86865c.setVisibility(0);
        T t10 = this.f28066b;
        new com.google.android.material.tabs.d(((z9) t10).f86865c, ((z9) t10).f86864b, new p2(this)).a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == 8193 && b10 != null) {
            ((z9) this.f28066b).f86864b.setCurrentItem(0);
            this.f70602j.H0((IPv4WanBean) b10.getSerializableExtra(InternetConnectionSettingFragment.f70608s));
        }
        if (c10 == 8194 && b10 != null) {
            if (this.f70604l.getItemCount() > 1) {
                ((z9) this.f28066b).f86864b.setCurrentItem(1);
            }
            this.f70603k.E0((IPv6InfoBean) b10.getSerializableExtra(InternetConnectionSettingFragment.f70609t));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f70607o == null) {
            this.f70607o = new c();
        }
        if (!this.f70607o.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/InternetConnectionFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f70605m = 2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        if (this.f70607o == null) {
            this.f70607o = new c();
        }
        if (!this.f70607o.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/InternetConnectionFragment", "lambda$initView$3", new Object[]{view}))) {
            this.f70605m = 1;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(TabLayout.g gVar, int i10) {
        TabLayout.TabView tabView;
        View.OnClickListener n2Var;
        if (i10 != 1) {
            gVar.C(R.string.advanced_ipv4);
            tabView = gVar.f25122i;
            n2Var = new o2(this);
        } else {
            gVar.C(R.string.advanced_ipv6);
            tabView = gVar.f25122i;
            n2Var = new n2(this);
        }
        tabView.setOnClickListener(n2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Boolean bool) {
        x1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(Boolean bool) {
        y1();
    }

    /* access modifiers changed from: private */
    public void H1(List<Long> list) {
        this.f70604l.y(list);
        if (list != null) {
            ((z9) this.f28066b).f86865c.setVisibility(list.size() < 2 ? 8 : 0);
            if (this.f70605m == 1) {
                ((z9) this.f28066b).f86864b.setCurrentItem(0);
            } else if (this.f70604l.getItemCount() > 1) {
                ((z9) this.f28066b).f86864b.setCurrentItem(1);
            }
        }
    }

    private g<Intent> w1() {
        return registerForActivityResult(new b.n(), new j2(this));
    }

    private void x1() {
        Intent intent = new Intent(requireActivity(), InternetConnectionSettingActivity.class);
        intent.putExtra(InternetConnectionActivity.X, 1);
        this.f70606n.b(intent);
    }

    private void y1() {
        Intent intent = new Intent(requireActivity(), InternetConnectionSettingActivity.class);
        intent.putExtra(InternetConnectionActivity.X, 2);
        this.f70606n.b(intent);
    }

    private void z1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70605m = arguments.getLong(InternetConnectionActivity.X, 1);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f70602j = (v) new w0((a1) this, (w0.b) new i((Fragment) this)).a(v.class);
        this.f70603k = (m0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(m0.class);
        z1();
        A1();
        this.f70602j.f().j(getViewLifecycleOwner(), new k2(this));
        this.f70602j.g0().j(getViewLifecycleOwner(), new l2(this));
        this.f70603k.e0().j(getViewLifecycleOwner(), new m2(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: v1 */
    public z9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return z9.d(layoutInflater, viewGroup, false);
    }
}
