package com.tplink.tpm5.component.quicksetup.view.ap.step.dectsetup;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import bj.b;
import cj.u;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.telephonydevice.view.AddDectFragment;
import com.tplink.tpm5.component.more.voip.telephonydevice.view.PinFragment;
import com.tplink.tpm5.component.more.voip.telephonydevice.view.TelephonyDeviceFragment;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.xa;
import java.util.ArrayList;
import sb.c;

public class MeshDectSetupFragment extends MeshOnboardingBaseFragment<xa, a> {

    /* renamed from: r  reason: collision with root package name */
    private String f76731r;

    /* renamed from: s  reason: collision with root package name */
    private u f76732s;

    /* renamed from: t  reason: collision with root package name */
    private b f76733t;

    /* renamed from: u  reason: collision with root package name */
    private c f76734u;

    private void N1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public void O1(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            com.tplink.design.dialog.b.l(requireContext());
        } else if (bool.booleanValue()) {
            com.tplink.design.dialog.b.t(requireContext(), Integer.valueOf(R.string.billing_success));
        } else {
            nk.b.D(getString(R.string.common_failed), ((xa) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f76734u == null) {
            this.f76734u = new c();
        }
        if (!this.f76734u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/dectsetup/MeshDectSetupFragment", "lambda$initView$0", new Object[]{view}))) {
            a2((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Q1(View view) {
        c2(view, (String) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f76734u == null) {
            this.f76734u = new c();
        }
        if (!this.f76734u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/dectsetup/MeshDectSetupFragment", "lambda$initView$2", new Object[]{view}))) {
            b2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f76734u == null) {
            this.f76734u = new c();
        }
        if (!this.f76734u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/dectsetup/MeshDectSetupFragment", "lambda$initView$3", new Object[]{view}))) {
            Y1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f76734u == null) {
            this.f76734u = new c();
        }
        if (!this.f76734u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/dectsetup/MeshDectSetupFragment", "lambda$initView$4", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f76734u == null) {
            this.f76734u = new c();
        }
        if (!this.f76734u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/dectsetup/MeshDectSetupFragment", "lambda$initView$5", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(DialogInterface dialogInterface, int i10) {
        this.f76732s.j0(this.f76731r);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(AdapterView adapterView, View view, int i10, long j10) {
        Z1();
    }

    @NonNull
    public static MeshDectSetupFragment X1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDectSetupFragment meshDectSetupFragment = new MeshDectSetupFragment();
        meshDectSetupFragment.setArguments(bundle);
        return meshDectSetupFragment;
    }

    private void Y1() {
        new AddDectFragment().show(getChildFragmentManager(), AddDectFragment.class.getSimpleName());
    }

    private void Z1() {
        if (this.f76731r != null) {
            new x2.b(requireContext()).m(R.string.voip_delete_dect).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_delete, new c(this)).d(false).O();
        }
    }

    private void a2(String str) {
        TelephonyDeviceFragment.k4(true, str, TelephonyDeviceFragment.M4).show(getChildFragmentManager(), TelephonyDeviceFragment.class.getName());
    }

    private void b2() {
        new PinFragment().show(getChildFragmentManager(), PinFragment.class.getSimpleName());
    }

    private void c2(View view, String str) {
        this.f76731r = str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).l(d0.f9815c).o(new d(this)).s();
    }

    /* access modifiers changed from: private */
    public void d2(k<DectDeviceResult> kVar) {
        DectDeviceResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.f76733t.k(c10.getDectList());
            ((xa) this.f21616j).f86401g.setContentText(c10.getPin());
            return;
        }
        ((xa) this.f21616j).f86401g.setContentText((String) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: M1 */
    public xa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return xa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f76732s.z();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((xa) this.f21616j).f86404j.f22378b);
        ((xa) this.f21616j).f86404j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((xa) this.f21616j).f86404j.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        b bVar = new b(new ArrayList());
        this.f76733t = bVar;
        bVar.i(new e(this));
        this.f76733t.j(new f(this));
        ((xa) this.f21616j).f86402h.setOnClickListener(new g(this));
        ((xa) this.f21616j).f86400f.setAdapter(this.f76733t);
        ((xa) this.f21616j).f86396b.setOnClickListener(new h(this));
        ((xa) this.f21616j).f86397c.setOnClickListener(new i(this));
        ((xa) this.f21616j).f86398d.setOnClickListener(new j(this));
        T t10 = this.f21616j;
        g.x(((xa) t10).f86404j.f22378b, ((xa) t10).f86403i);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        u uVar = (u) new w0((a1) this, (w0.b) new i((Fragment) this)).a(u.class);
        this.f76732s = uVar;
        uVar.y().j(getViewLifecycleOwner(), new a(this));
        this.f76732s.G().j(getViewLifecycleOwner(), new b(this));
    }
}
