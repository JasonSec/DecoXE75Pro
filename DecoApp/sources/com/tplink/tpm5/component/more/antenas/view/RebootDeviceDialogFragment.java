package com.tplink.tpm5.component.more.antenas.view;

import ai.d;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import gk.zr;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import x2.b;
import zh.c;

public class RebootDeviceDialogFragment extends BaseMvvmModalSheet<zr> {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f61181x2 = "deviceIdList";
    private List<String> V1;

    /* renamed from: b2  reason: collision with root package name */
    private d f61182b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f61183i2;

    /* renamed from: v2  reason: collision with root package name */
    private a f61184v2;

    /* renamed from: w2  reason: collision with root package name */
    private sb.c f61185w2;

    public interface a {
        void a(List<String> list, boolean z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(DialogInterface dialogInterface, int i10) {
        a aVar = this.f61184v2;
        if (aVar != null) {
            aVar.a(this.f61183i2.h(), this.f61183i2.k());
        }
        dialogInterface.dismiss();
        dismiss();
    }

    @NonNull
    public static RebootDeviceDialogFragment C3(List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f61181x2, (Serializable) list);
        RebootDeviceDialogFragment rebootDeviceDialogFragment = new RebootDeviceDialogFragment();
        rebootDeviceDialogFragment.setArguments(bundle);
        return rebootDeviceDialogFragment;
    }

    private void E3() {
        new b(requireContext(), 2132017853).J(R.string.reboot_selected_devices_title).m(R.string.reboot_selected_devices_message).r(R.string.common_cancel, new l()).B(R.string.common_reboot, new m(this)).O();
    }

    private void x3() {
        c cVar = new c(this.f61182b2.f(), this.V1);
        this.f61183i2 = cVar;
        cVar.s(new n(this));
        ((zr) this.Y).f86953e.setAdapter(this.f61183i2);
        ((zr) this.Y).f86950b.setText(getString(R.string.reboot_deco_count, Integer.valueOf(this.f61183i2.i())));
        ((zr) this.Y).f86950b.setOnClickListener(new o(this));
        g.x(W0(), ((zr) this.Y).f86951c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3() {
        ((zr) this.Y).f86950b.setEnabled(this.f61183i2.i() != 0);
        ((zr) this.Y).f86950b.setText(getString(R.string.reboot_deco_count, Integer.valueOf(this.f61183i2.i())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f61185w2 == null) {
            this.f61185w2 = new sb.c();
        }
        if (!this.f61185w2.b(sb.d.b("com/tplink/tpm5/component/more/antenas/view/RebootDeviceDialogFragment", "lambda$initView$1", new Object[]{view}))) {
            E3();
        }
    }

    public void D3(a aVar) {
        this.f61184v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.reboot_deco));
        u2(Integer.valueOf(R.drawable.mp_svg_warning_ring_error));
        z2(true);
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_reboot_device));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f61182b2 = (d) new w0((a1) this, (w0.b) new i((Fragment) this)).a(d.class);
        if (getArguments() != null) {
            this.V1 = (ArrayList) getArguments().getSerializable(f61181x2);
        }
        List<String> list = this.V1;
        if (list == null || list.isEmpty()) {
            dismiss();
        } else {
            x3();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public zr G2(@NonNull View view, @Nullable Bundle bundle) {
        return zr.a(view);
    }
}
