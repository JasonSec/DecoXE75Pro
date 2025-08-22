package com.tplink.tpm5.component.more.firmware.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.dialog.b;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.firmware.viewmodel.i;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import gk.xd;
import sb.c;
import sb.d;

public class SwitchApFragment extends BaseFragment<xd> {

    /* renamed from: l  reason: collision with root package name */
    private i f62926l;

    /* renamed from: m  reason: collision with root package name */
    private c f62927m;

    /* access modifiers changed from: private */
    public void s1(WorkingModeResult workingModeResult) {
        if (workingModeResult == null) {
            b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        int rebootTime = workingModeResult.getRebootTime();
        if (rebootTime != -1) {
            if (rebootTime != 0) {
                Intent intent = new Intent(requireContext(), MainActivity.class);
                intent.putExtra("is_working_mode_reboot", true);
                intent.putExtra("is_reboot_to_ap", true);
                intent.putExtra("working_mode_reboot_time", workingModeResult.getRebootTime());
                intent.putExtra("working_mode_reboot_set_wan", workingModeResult.isNeedSetWan());
                intent.addFlags(67108864);
                startActivity(intent);
            } else {
                b.u(requireContext(), Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
            }
            this.f62926l.A(true);
            return;
        }
        this.f62926l.A(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(DialogInterface dialogInterface, int i10) {
        this.f62926l.B(EnumOperationMode.MODE_AP);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        if (this.f62927m == null) {
            this.f62927m = new c();
        }
        if (!this.f62927m.b(d.b("com/tplink/tpm5/component/more/firmware/view/SwitchApFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            v1();
        }
    }

    private void v1() {
        new x2.b(requireContext()).m(R.string.delta_device_switching_mode_message).B(R.string.common_reboot, new v0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        i iVar = (i) new w0((a1) requireParentFragment(), (w0.b) new com.tplink.tpm5.component.core.i(requireParentFragment())).a(i.class);
        this.f62926l = iVar;
        iVar.n().j(getViewLifecycleOwner(), new t0(this));
        ((xd) this.f21616j).f86419b.setOnClickListener(new u0(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public xd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return xd.d(layoutInflater, viewGroup, false);
    }
}
