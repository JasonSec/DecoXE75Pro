package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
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
import com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import com.tplink.tpm5.component.more.wan.viewmodel.b;
import com.tplink.tpm5.component.more.wan.viewmodel.m0;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import gk.s8;
import java.util.ArrayList;

public class CellularHomeFragment extends BaseMvvmFragment<s8> {

    /* renamed from: p  reason: collision with root package name */
    public static final String f70503p = "wan_type";

    /* renamed from: q  reason: collision with root package name */
    public static final String f70504q = "wan_type_ethernet";

    /* renamed from: r  reason: collision with root package name */
    public static final String f70505r = "wan_type_cellular";

    /* renamed from: j  reason: collision with root package name */
    private d f70506j;

    /* renamed from: k  reason: collision with root package name */
    private b f70507k;

    /* renamed from: l  reason: collision with root package name */
    private v f70508l;

    /* renamed from: m  reason: collision with root package name */
    private m0 f70509m;

    /* renamed from: n  reason: collision with root package name */
    private g<Intent> f70510n;

    /* renamed from: o  reason: collision with root package name */
    private String f70511o = f70504q;

    /* access modifiers changed from: private */
    public static /* synthetic */ void A1(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? R.string.advanced_ipv4 : R.string.advanced_ipv6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(Boolean bool) {
        v1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(Boolean bool) {
        w1();
    }

    public static CellularHomeFragment D1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f70503p, str);
        CellularHomeFragment cellularHomeFragment = new CellularHomeFragment();
        cellularHomeFragment.setArguments(bundle);
        return cellularHomeFragment;
    }

    private void E1(CellularWanResult cellularWanResult) {
        TabLayout tabLayout;
        int i10;
        if (cellularWanResult != null) {
            String wanStatus = cellularWanResult.getWanStatus();
            ((s8) this.f28066b).f85229c.setTitleText(this.f70507k.J(wanStatus));
            ((s8) this.f28066b).f85229c.setStartIcon(this.f70507k.I(wanStatus));
            if (CellularWanResult.CellularWanStatus.DISABLED.equals(wanStatus)) {
                tabLayout = ((s8) this.f28066b).f85230d;
                i10 = 8;
            } else {
                tabLayout = ((s8) this.f28066b).f85230d;
                i10 = 0;
            }
            tabLayout.setVisibility(i10);
            ((s8) this.f28066b).f85232f.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public void F1(CellularWanBean cellularWanBean) {
        if (cellularWanBean != null) {
            E1(f70504q.equals(this.f70511o) ? cellularWanBean.getEthernetWan() : cellularWanBean.getCellularWan());
        }
    }

    private g<Intent> u1() {
        return registerForActivityResult(new b.n(), new b(this));
    }

    private void v1() {
        Intent intent = new Intent(requireActivity(), InternetConnectionSettingActivity.class);
        intent.putExtra(InternetConnectionActivity.X, 1);
        this.f70510n.b(intent);
    }

    private void w1() {
        Intent intent = new Intent(requireActivity(), InternetConnectionSettingActivity.class);
        intent.putExtra(InternetConnectionActivity.X, 2);
        this.f70510n.b(intent);
    }

    private void x1() {
        if (getArguments() != null && getArguments().containsKey(f70503p)) {
            this.f70511o = getArguments().getString(f70503p);
        }
    }

    private void y1() {
        this.f70510n = u1();
        this.f70506j = new d(this, this.f70511o);
        ArrayList arrayList = new ArrayList();
        arrayList.add(1L);
        arrayList.add(2L);
        this.f70506j.y(arrayList);
        ((s8) this.f28066b).f85231e.setAdapter(this.f70506j);
        T t10 = this.f28066b;
        new com.google.android.material.tabs.d(((s8) t10).f85230d, ((s8) t10).f85231e, new a()).a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == 8193 && b10 != null) {
            ((s8) this.f28066b).f85231e.setCurrentItem(0);
            this.f70508l.H0((IPv4WanBean) b10.getSerializableExtra(InternetConnectionSettingFragment.f70608s));
        }
        if (c10 == 8194 && b10 != null) {
            if (this.f70506j.getItemCount() > 1) {
                ((s8) this.f28066b).f85231e.setCurrentItem(1);
            }
            this.f70509m.E0((IPv6InfoBean) b10.getSerializableExtra(InternetConnectionSettingFragment.f70609t));
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f70507k = (com.tplink.tpm5.component.more.wan.viewmodel.b) new w0((a1) this, (w0.b) new i((Fragment) this)).a(com.tplink.tpm5.component.more.wan.viewmodel.b.class);
        this.f70508l = (v) new w0((a1) this, (w0.b) new i((Fragment) this)).a(v.class);
        this.f70509m = (m0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(m0.class);
        y1();
        this.f70507k.j().j(getViewLifecycleOwner(), new c(this));
        this.f70508l.g0().j(getViewLifecycleOwner(), new d(this));
        this.f70509m.e0().j(getViewLifecycleOwner(), new e(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: t1 */
    public s8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        s8 d10 = s8.d(layoutInflater, viewGroup, false);
        x1();
        return d10;
    }
}
