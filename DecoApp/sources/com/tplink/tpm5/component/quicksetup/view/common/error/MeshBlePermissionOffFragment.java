package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.bb;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;
import x2.b;

public class MeshBlePermissionOffFragment extends MeshOnboardingBaseFragment<bb, a> {

    /* renamed from: r  reason: collision with root package name */
    private g<String[]> f77952r;

    /* renamed from: s  reason: collision with root package name */
    private c f77953s;

    private void H1(List<String> list, String str) {
        if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
            list.add(str);
        }
    }

    @RequiresApi(api = 31)
    private boolean J1() {
        return ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(Map map) {
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if ("android.permission.BLUETOOTH_SCAN".equals(entry.getKey())) {
                if (Boolean.FALSE.equals(entry.getValue())) {
                    z10 = false;
                }
            } else if ("android.permission.BLUETOOTH_CONNECT".equals(entry.getKey()) && Boolean.FALSE.equals(entry.getValue())) {
                z11 = false;
            }
        }
        if (!z10 || !z11) {
            P1();
        } else {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f77953s == null) {
            this.f77953s = new c();
        }
        if (!this.f77953s.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshBlePermissionOffFragment", "lambda$initView$1", new Object[]{view}))) {
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77953s == null) {
            this.f77953s = new c();
        }
        if (!this.f77953s.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshBlePermissionOffFragment", "lambda$initView$2", new Object[]{view}))) {
            ArrayList arrayList = new ArrayList();
            H1(arrayList, "android.permission.BLUETOOTH_SCAN");
            H1(arrayList, "android.permission.BLUETOOTH_CONNECT");
            this.f77952r.b((String[]) arrayList.toArray(new String[0]));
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
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76505b2), (Intent) null);
        }
        dialogInterface.dismiss();
    }

    private void P1() {
        new b(requireContext()).d(false).m(R.string.mesh_onboarding_nearby_devices_permission_allow_content).B(R.string.common_go_to_settings, new i(this)).r(R.string.common_cancel, new j(this)).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public bb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (Build.VERSION.SDK_INT >= 31 && J1()) {
            h();
        }
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77952r = registerForActivityResult(new b.l(), new k(this));
    }

    /* access modifiers changed from: protected */
    @RequiresApi(api = 31)
    public void u1() {
        j1(((bb) this.f21616j).F.f22378b);
        ((bb) this.f21616j).F.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((bb) this.f21616j).F.f22378b.setContentDescription(getString(R.string.talkback_close));
        ((bb) this.f21616j).F.f22378b.setNavigationOnClickListener(new g(this));
        ((bb) this.f21616j).C.setText(R.string.mesh_onboarding_grand_nearby_devices_find_deco);
        ((bb) this.f21616j).f80727m.setText(R.string.mesh_onboarding_nearby_devices_permission_tip);
        ((bb) this.f21616j).f80728n.setVisibility(8);
        ((bb) this.f21616j).f80729o.setVisibility(8);
        ((bb) this.f21616j).f80730p.setVisibility(8);
        ((bb) this.f21616j).f80731q.setVisibility(8);
        ((bb) this.f21616j).f80732r.setVisibility(8);
        ((bb) this.f21616j).f80733s.setVisibility(8);
        ((bb) this.f21616j).f80734t.setVisibility(8);
        ((bb) this.f21616j).f80735u.setVisibility(8);
        ((bb) this.f21616j).f80736v.setVisibility(8);
        ((bb) this.f21616j).f80737w.setVisibility(8);
        ((bb) this.f21616j).f80738x.setVisibility(8);
        ((bb) this.f21616j).f80739y.setVisibility(8);
        ((bb) this.f21616j).f80740z.setVisibility(8);
        ((bb) this.f21616j).f80725k.setVisibility(8);
        ((bb) this.f21616j).f80722h.setVisibility(8);
        ((bb) this.f21616j).f80723i.setVisibility(8);
        ((bb) this.f21616j).f80724j.setImageResource(R.mipmap.ill_onboarding_turn_on_ble_permission);
        ((bb) this.f21616j).D.setText(R.string.mesh_onboarding_nearby_devices_permission_allow);
        ((bb) this.f21616j).D.setOnClickListener(new h(this));
        ((bb) this.f21616j).E.setVisibility(8);
        com.tplink.design.util.accessibility.g.x(((bb) this.f28066b).F.f22378b, ((bb) this.f21616j).C);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
