package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.b;
import androidx.core.content.ContextCompat;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.bp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;

public class MeshLocationPermissionOffFragment extends MeshOnboardingBaseFragment<bp, a> {

    /* renamed from: r  reason: collision with root package name */
    private g<String[]> f77956r;

    /* renamed from: s  reason: collision with root package name */
    private c f77957s;

    private void H1(List<String> list, String str) {
        if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
            list.add(str);
        }
    }

    private boolean J1() {
        return ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(Map map) {
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if ("android.permission.ACCESS_COARSE_LOCATION".equals(entry.getKey())) {
                if (Boolean.FALSE.equals(entry.getValue())) {
                    z10 = false;
                }
            } else if ("android.permission.ACCESS_FINE_LOCATION".equals(entry.getKey()) && Boolean.FALSE.equals(entry.getValue())) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            Q1();
        } else {
            h();
        }
        this.f77875o.Z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f77957s == null) {
            this.f77957s = new c();
        }
        if (!this.f77957s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshLocationPermissionOffFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77957s == null) {
            this.f77957s = new c();
        }
        if (!this.f77957s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshLocationPermissionOffFragment", "lambda$initView$2", new Object[]{view}))) {
            if (J1()) {
                h();
            } else if (this.f77875o.x1() || P1()) {
                ArrayList arrayList = new ArrayList();
                H1(arrayList, "android.permission.ACCESS_COARSE_LOCATION");
                H1(arrayList, "android.permission.ACCESS_FINE_LOCATION");
                this.f77956r.b((String[]) arrayList.toArray(new String[0]));
            } else {
                Q1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getActivity().getPackageName())));
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(DialogInterface dialogInterface, int i10) {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76505b2), (Intent) null);
        }
        dialogInterface.dismiss();
    }

    private boolean P1() {
        return b.r(requireActivity(), "android.permission.ACCESS_COARSE_LOCATION") && b.r(requireActivity(), "android.permission.ACCESS_FINE_LOCATION");
    }

    private void Q1() {
        new x2.b(requireContext()).d(false).L(R.layout.layout_top_image_dlg).B(R.string.common_go_to_settings, new p(this)).r(R.string.common_cancel, new q(this)).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public bp q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bp.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (J1()) {
            h();
        }
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77956r = registerForActivityResult(new b.l(), new r(this));
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((bp) this.f21616j).f80812b.setVisibility(0);
        ((bp) this.f21616j).f80812b.setOnClickListener(new s(this));
        ((bp) this.f21616j).f80814d.setOnClickListener(new t(this));
        this.f77875o.U3(a.d.K1);
        com.tplink.design.util.accessibility.g.g(((bp) this.f21616j).f80812b).g();
        com.tplink.design.util.accessibility.g.g(((bp) this.f21616j).f80818h).t();
        com.tplink.design.util.accessibility.g.x(((bp) this.f28066b).f80812b, ((bp) this.f21616j).f80818h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
