package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import bj.b;
import bj.h;
import cj.u;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import gk.e7;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class TelephonyDeviceActivity extends BaseActivity {
    private String Q;
    private h S;
    private b W;
    private e7 X;
    private u Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.Y.L()) {
                onPageReadOnly(this.X.getRoot());
                this.X.f81561d.setActionChecked(!z10);
                return;
            }
            this.Y.g0(z10);
        }
        I2(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.Y.L()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                M2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.Y.L()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                L2((String) view.getTag(), TelephonyDeviceFragment.M4);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D2(View view) {
        if (this.Y.L()) {
            onPageReadOnly(this.X.getRoot());
            return true;
        }
        N2(view, (String) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.Y.L()) {
                onPageReadOnly(this.X.getRoot());
            } else if (this.Y.I()) {
                nk.b.D(String.format(getString(R.string.advanced_port_forwarding_list_capacity_limited_tip), new Object[]{Integer.valueOf(this.Y.A())}), this.X.getRoot());
            } else {
                J2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(DialogInterface dialogInterface, int i10) {
        this.Y.j0(this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(AdapterView adapterView, View view, int i10, long j10) {
        K2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (bool.booleanValue()) {
            com.tplink.design.dialog.b.u(this, Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(R.string.common_failed), this.X.getRoot());
        }
    }

    private void I2(boolean z10) {
        int i10 = 8;
        if (this.Y.J()) {
            int i11 = z10 ? 0 : 8;
            this.X.f81568k.setVisibility(i11);
            this.X.f81560c.setVisibility(i11);
            this.X.f81559b.setVisibility(i11);
            TextView textView = this.X.f81562e;
            if (!z10) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            return;
        }
        this.X.f81564g.setVisibility(8);
        this.X.f81561d.setVisibility(8);
        this.X.f81562e.setVisibility(8);
    }

    private void J2() {
        new AddDectFragment().show(B0(), AddDectFragment.class.getName());
    }

    private void K2() {
        if (this.Q != null) {
            new x2.b(this).m(R.string.voip_delete_dect).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_delete, new r(this)).d(false).O();
        }
    }

    private void L2(String str, String str2) {
        TelephonyDeviceFragment.k4(false, str, str2).show(B0(), TelephonyDeviceFragment.class.getName());
    }

    private void M2() {
        new PinFragment().show(B0(), PinFragment.class.getName());
    }

    private void N2(View view, String str) {
        this.Q = str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new s(this)).s();
    }

    private void O2() {
        this.Y.D().j(this, new n(this));
        this.Y.y().j(this, new p(this));
        this.Y.G().j(this, new q(this));
    }

    /* access modifiers changed from: private */
    public void P2(k<DectDeviceResult> kVar) {
        DectDeviceResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.W.k(c10.getDectList());
            this.X.f81561d.getActionSwitch().setChecked(c10.getEnable() != null && c10.getEnable().booleanValue());
            this.X.f81567j.setContentText(c10.getPin());
        }
    }

    /* access modifiers changed from: private */
    public void Q2(k<PhoneDeviceResult> kVar) {
        PhoneDeviceResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.S.j(c10.getPhoneList());
        }
    }

    private void y2() {
        TPListSectionView tPListSectionView;
        l2(R.string.voip_telephony_devices);
        int i10 = 0;
        if (this.Y.L()) {
            this.X.f81563f.getRoot().setVisibility(0);
        }
        h hVar = new h(new ArrayList());
        this.S = hVar;
        hVar.i(new t(this));
        this.X.f81565h.setAdapter(this.S);
        if (this.Y.J()) {
            tPListSectionView = this.X.f81564g;
        } else {
            tPListSectionView = this.X.f81564g;
            i10 = 8;
        }
        tPListSectionView.setVisibility(i10);
        this.X.f81561d.setVisibility(i10);
        this.X.f81562e.setVisibility(i10);
        this.X.f81561d.getActionSwitch().setOnUserCheckedChangeListener(new u(this));
        this.X.f81567j.setOnClickListener(new v(this));
        b bVar = new b(new ArrayList());
        this.W = bVar;
        bVar.i(new w(this));
        this.W.j(new x(this));
        this.X.f81560c.setAdapter(this.W);
        this.X.f81559b.setOnClickListener(new o(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/TelephonyDeviceActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Y.L()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                L2((String) view.getTag(), TelephonyDeviceFragment.E4);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Y = (u) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(u.class);
        y2();
        O2();
        this.Y.l0();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        e7 c10 = e7.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
    }
}
