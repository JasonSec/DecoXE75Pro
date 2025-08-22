package com.tplink.tpm5.component.more.bridgeport.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.bridgeport.adapter.c;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import gk.mm;
import hg.g;
import nk.b;
import sb.d;

public class BridgePortSwitchFragment extends BaseMvvmModalSheet<mm> {
    private static final String O2 = "page_state";
    public static final int V2 = 1;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f61428w3 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private static final String f61429x2 = "is_working_mode_reboot";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f61430y2 = "working_mode_reboot_time";
    private g V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f61431b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f61432i2;

    /* renamed from: v2  reason: collision with root package name */
    private int f61433v2 = -1;

    /* renamed from: w2  reason: collision with root package name */
    private sb.c f61434w2;

    private void A3() {
        c cVar = this.f61431b2;
        if (cVar != null) {
            ((mm) this.Y).f83768b.setEnabled(cVar.f() != this.f61433v2 || this.f61432i2 == 2);
        }
    }

    private String B3(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            sb2.append(getString(R.string.iptv_port_select_title, Integer.valueOf(i12)));
            if (i11 < i10 - 1) {
                sb2.append(", ");
            }
            i11 = i12;
        }
        return sb2.toString();
    }

    private void C3() {
        if (getArguments() != null) {
            this.f61432i2 = getArguments().getInt("page_state", 1);
        }
    }

    private void D3(WorkingModeResult workingModeResult) {
        Intent intent = new Intent(requireContext(), MainActivity.class);
        intent.putExtra(f61429x2, true);
        intent.putExtra(f61430y2, workingModeResult.getRebootTime());
        intent.putExtra("working_mode_reboot_set_wan", workingModeResult.isNeedSetWan());
        intent.addFlags(67108864);
        startActivity(intent);
    }

    private void E3() {
        int i10;
        TextView textView;
        if (this.f61432i2 == 2) {
            C2(Integer.valueOf(R.string.bridge_port_select_port));
            textView = ((mm) this.Y).f83774h;
            i10 = 0;
        } else {
            C2(Integer.valueOf(R.string.bridge_port_change_port));
            textView = ((mm) this.Y).f83774h;
            i10 = 8;
        }
        textView.setVisibility(i10);
        c cVar = new c(requireContext());
        this.f61431b2 = cVar;
        cVar.setHasStableIds(true);
        ((mm) this.Y).f83771e.setAdapter(this.f61431b2);
        ((mm) this.Y).f83771e.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f61431b2.l(new i(this));
        ((mm) this.Y).f83768b.setOnClickListener(new j(this));
        L3(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f61434w2 == null) {
            this.f61434w2 = new sb.c();
        }
        if (!this.f61434w2.b(d.b("com/tplink/tpm5/component/more/bridgeport/view/BridgePortSwitchFragment", "lambda$initView$0", new Object[]{view}))) {
            A3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f61434w2 == null) {
            this.f61434w2 = new sb.c();
        }
        if (!this.f61434w2.b(d.b("com/tplink/tpm5/component/more/bridgeport/view/BridgePortSwitchFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f61432i2 == 2) {
                ((mm) this.Y).f83768b.setInProgress(false);
                M3();
                return;
            }
            this.V1.v(this.f61431b2.f());
            this.f61431b2.k(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3(int i10) {
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, Integer.valueOf(i10), B3(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(DialogInterface dialogInterface, int i10) {
        this.V1.u(this.f61431b2.f());
        this.f61431b2.k(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(Boolean bool) {
        if (bool == null) {
            ((mm) this.Y).f83768b.setInProgress(true);
            return;
        }
        int i10 = 0;
        if (Boolean.TRUE.equals(bool)) {
            ((mm) this.Y).f83768b.setInProgress(false);
            dismiss();
            return;
        }
        ((mm) this.Y).f83768b.setInProgress(false);
        this.f61431b2.k(true);
        A3();
        Dialog dialog = getDialog();
        String string = getString(R.string.advanced_setting_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        b.B(dialog, string, i10);
    }

    public static BridgePortSwitchFragment K3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_state", i10);
        BridgePortSwitchFragment bridgePortSwitchFragment = new BridgePortSwitchFragment();
        bridgePortSwitchFragment.setArguments(bundle);
        return bridgePortSwitchFragment;
    }

    private void L3(int i10) {
        com.tplink.design.util.accessibility.g.g(((mm) this.Y).f83769c).r(new h(this, i10));
    }

    private void M3() {
        new x2.b(requireContext()).m(R.string.working_mode_switch_port_tip).B(R.string.common_reboot, new g(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void N3(WorkingModeResult workingModeResult) {
        if (workingModeResult == null) {
            com.tplink.design.dialog.b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        int rebootTime = workingModeResult.getRebootTime();
        if (rebootTime == -1) {
            b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        } else if (rebootTime != 0) {
            D3(workingModeResult);
        } else {
            com.tplink.design.dialog.b.u(requireContext(), Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
        }
    }

    private void O3() {
        this.V1.j().j(getViewLifecycleOwner(), new d(this));
        this.V1.k().j(getViewLifecycleOwner(), new e(this));
        this.V1.l().j(this, new f(this));
    }

    /* access modifiers changed from: private */
    public void P3(k<BridgePortBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            if (kVar.c().getPortList() != null) {
                ((mm) this.Y).f83769c.setImageResource(kVar.c().getPortList().size() > 2 ? R.drawable.svg_port_vertical_three : R.drawable.svg_port_up_and_down);
                L3(kVar.c().getPortList().size());
                this.f61431b2.j(kVar.c().getPortList(), kVar.c().getBridgePort());
            }
            if (kVar.c().getBridgePort() != null) {
                this.f61433v2 = kVar.c().getBridgePort().intValue();
                A3();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_bridge_port_switch));
        U1(Boolean.FALSE);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        C3();
        E3();
        O3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public mm G2(@NonNull View view, @Nullable Bundle bundle) {
        return mm.a(view);
    }
}
