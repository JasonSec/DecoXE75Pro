package com.tplink.tpm5.component.more.wan.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.adapter.c;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wan.viewmodel.a1;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import com.tplink.tpm5.component.more.wan.viewmodel.v0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import fj.a;
import gk.z9;
import java.util.List;

public class InternetConnectionSettingFragment extends BaseMvvmFragment<z9> {

    /* renamed from: s  reason: collision with root package name */
    public static final String f70608s = "ipv4_wan_info";

    /* renamed from: t  reason: collision with root package name */
    public static final String f70609t = "ipv6_info_bean";

    /* renamed from: j  reason: collision with root package name */
    private v f70610j;

    /* renamed from: k  reason: collision with root package name */
    private v0 f70611k;

    /* renamed from: l  reason: collision with root package name */
    private a1 f70612l;

    /* renamed from: m  reason: collision with root package name */
    private c f70613m;

    /* renamed from: n  reason: collision with root package name */
    private long f70614n = 1;

    /* renamed from: o  reason: collision with root package name */
    private boolean f70615o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70616p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f70617q = false;

    /* renamed from: r  reason: collision with root package name */
    private MenuItem f70618r;

    private boolean C1() {
        if (this.f70614n != 1) {
            return H1(this.f70612l.U());
        }
        v0 v0Var = this.f70611k;
        return v0Var.t0(v0Var.d0());
    }

    private void D1() {
        this.f70610j.f().j(getViewLifecycleOwner(), new y2(this));
        this.f70611k.Y().j(getViewLifecycleOwner(), new z2(this));
        this.f70612l.N().j(getViewLifecycleOwner(), new a3(this));
        this.f70611k.b0().j(getViewLifecycleOwner(), new b3(this));
        this.f70612l.S().j(this, new c3(this));
    }

    /* access modifiers changed from: private */
    public void E1(a aVar) {
        int i10;
        b.d();
        if (aVar == null || aVar.b() == null) {
            nk.b.D(getString(R.string.advanced_setting_failed), ((z9) this.f28066b).getRoot());
            return;
        }
        InternetStatusBean b10 = aVar.b();
        if (-2101 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_invalid_user_pwd;
        } else if (-2102 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_isp_error;
        } else if (-2103 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_timeout;
        } else if (-2104 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_unknow_error;
        } else if (b10.getErrorCode() != 0 || aVar.a() == null) {
            i10 = R.string.advanced_ipv4_unknow_error;
        } else {
            ExtensionsKt.Z(this.f70618r, false);
            this.f70615o = false;
            R1(false);
        }
        nk.b.D(getString(i10), ((z9) this.f28066b).getRoot());
        R1(false);
    }

    private void F1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70614n = arguments.getLong(InternetConnectionActivity.X, 1);
        }
    }

    private void G1() {
        c cVar = new c(this);
        this.f70613m = cVar;
        ((z9) this.f28066b).f86864b.setAdapter(cVar);
        ((z9) this.f28066b).f86864b.setUserInputEnabled(false);
        ((z9) this.f28066b).f86867e.setVisibility(8);
        ((z9) this.f28066b).f86865c.setVisibility(0);
        T t10 = this.f28066b;
        new d(((z9) t10).f86865c, ((z9) t10).f86864b, new t2(this)).a();
    }

    private boolean H1(IPv6InfoBean iPv6InfoBean) {
        if (iPv6InfoBean == null) {
            return false;
        }
        if (iPv6InfoBean.isEnable()) {
            return this.f70612l.a0(iPv6InfoBean);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(TabLayout.g gVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f70616p = false;
        ExtensionsKt.Z(this.f70618r, false);
        this.f70615o = false;
        this.f70611k.C0();
        gVar.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean J1(TabLayout.g gVar, View view, MotionEvent motionEvent) {
        if (this.f70617q) {
            return true;
        }
        if (this.f70614n != 1 || !this.f70615o) {
            gVar.r();
        } else {
            S1(new w2(this, gVar));
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(TabLayout.g gVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f70616p = false;
        ExtensionsKt.Z(this.f70618r, false);
        this.f70615o = false;
        this.f70612l.f0();
        gVar.r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L1(TabLayout.g gVar, View view, MotionEvent motionEvent) {
        if (this.f70617q) {
            return true;
        }
        if (this.f70614n != 2 || !this.f70615o) {
            gVar.r();
        } else {
            S1(new x2(this, gVar));
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(TabLayout.g gVar, int i10) {
        TabLayout.TabView tabView;
        View.OnTouchListener r2Var;
        if (i10 != 1) {
            gVar.C(R.string.advanced_ipv4);
            tabView = gVar.f25122i;
            r2Var = new s2(this, gVar);
        } else {
            gVar.C(R.string.advanced_ipv6);
            tabView = gVar.f25122i;
            r2Var = new r2(this, gVar);
        }
        tabView.setOnTouchListener(r2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f70616p = false;
        requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f70616p = false;
        if (!C1()) {
            TPSnackBar.u(getString(R.string.internet_connection_config_invalid_toast), ((z9) this.f28066b).getRoot());
        } else {
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(DialogInterface dialogInterface) {
        this.f70616p = false;
    }

    private void Q1() {
        if (this.f70614n == 1) {
            v0 v0Var = this.f70611k;
            if (!v0Var.t0(v0Var.d0())) {
                ExtensionsKt.Z(this.f70618r, false);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra(f70608s, this.f70611k.d0());
            requireActivity().setResult(com.tplink.tpm5.component.more.wan.a.f70333c, intent);
            v0 v0Var2 = this.f70611k;
            v0Var2.I0(v0Var2.d0());
        } else if (!H1(this.f70612l.U())) {
            ExtensionsKt.Z(this.f70618r, false);
            return;
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra(f70609t, this.f70612l.U());
            requireActivity().setResult(8194, intent2);
            a1 a1Var = this.f70612l;
            a1Var.l0(a1Var.U());
        }
        R1(true);
    }

    private void R1(boolean z10) {
        ExtensionsKt.a0(this.f70618r, z10);
        this.f70617q = z10;
        this.f70611k.F0(Boolean.valueOf(z10));
        this.f70612l.i0(Boolean.valueOf(z10));
    }

    private void S1(DialogInterface.OnClickListener onClickListener) {
        x2.b bVar = new x2.b(requireActivity(), 2132017852);
        Object[] objArr = new Object[1];
        objArr[0] = getString(this.f70614n == 1 ? R.string.advanced_ipv4 : R.string.advanced_ipv6);
        x2.b m02 = bVar.n(getString(R.string.internet_connection_save_changes, objArr)).B(R.string.common_save, new u2(this)).x(new v2(this)).r(R.string.parent_control_discard, onClickListener);
        if (!this.f70616p) {
            this.f70616p = true;
            m02.O();
        }
    }

    /* access modifiers changed from: private */
    public void T1(fj.b bVar) {
        int i10;
        b.d();
        if (bVar == null || bVar.b() == null) {
            nk.b.D(getString(R.string.advanced_setting_failed), ((z9) this.f28066b).getRoot());
            return;
        }
        InternetStatusBean b10 = bVar.b();
        if (-2001 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv6_pppoe_username_empty;
        } else if (-2002 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_invalid_user_pwd;
        } else if (-2003 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_isp_error;
        } else if (-2004 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_timeout;
        } else if (-2005 == b10.getErrorCode()) {
            i10 = R.string.advanced_ipv4_pppoe_unknow_error;
        } else if (b10.getErrorCode() != 0 || bVar.a() == null) {
            i10 = R.string.advanced_ipv4_unknow_error;
        } else {
            ExtensionsKt.Z(this.f70618r, false);
            this.f70615o = false;
            R1(false);
        }
        nk.b.D(getString(i10), ((z9) this.f28066b).getRoot());
        R1(false);
    }

    /* access modifiers changed from: private */
    public void U1(List<Long> list) {
        this.f70613m.y(list);
        if (list != null) {
            ((z9) this.f28066b).f86865c.setVisibility(list.size() < 2 ? 8 : 0);
            if (this.f70614n == 1) {
                ((z9) this.f28066b).f86864b.setCurrentItem(0);
            } else if (this.f70613m.getItemCount() > 1) {
                ((z9) this.f28066b).f86864b.setCurrentItem(1);
            }
        }
    }

    /* access modifiers changed from: private */
    public void V1(Boolean bool) {
        if (bool != null) {
            ExtensionsKt.Z(this.f70618r, bool.booleanValue());
            this.f70615o = bool.booleanValue();
            this.f70614n = 1;
        }
    }

    /* access modifiers changed from: private */
    public void W1(Boolean bool) {
        if (bool != null) {
            ExtensionsKt.Z(this.f70618r, bool.booleanValue());
            this.f70615o = bool.booleanValue();
            this.f70614n = 2;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: B1 */
    public z9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return z9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return this.f70615o && !this.f70617q;
    }

    /* access modifiers changed from: protected */
    public void c1() {
        S1(new q2(this));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        w0 w0Var = new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity()));
        this.f70610j = (v) w0Var.a(v.class);
        this.f70611k = (v0) w0Var.a(v0.class);
        this.f70612l = (a1) w0Var.a(a1.class);
        F1();
        G1();
        D1();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f70618r = findItem;
        ExtensionsKt.Z(findItem, this.f70615o);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        Q1();
        return true;
    }
}
