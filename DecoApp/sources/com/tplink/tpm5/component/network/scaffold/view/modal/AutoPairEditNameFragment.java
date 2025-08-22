package com.tplink.tpm5.component.network.scaffold.view.modal;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.view.DeviceLocationFragment;
import com.tplink.tpm5.component.network.device.viewmodel.x2;
import com.tplink.tpm5.component.network.scaffold.adapter.a;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.dm;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import ld.b;
import sb.c;
import sb.d;

public class AutoPairEditNameFragment extends BaseMvvmModalSheet<dm> {

    /* renamed from: y2  reason: collision with root package name */
    private static final String f74936y2 = "AUTO_PAIR_RESULT";
    private x2 V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f74937b2;

    /* renamed from: i2  reason: collision with root package name */
    private Set<String> f74938i2;

    /* renamed from: v2  reason: collision with root package name */
    private final List<GenericDevice> f74939v2 = new ArrayList();

    /* renamed from: w2  reason: collision with root package name */
    private DialogInterface.OnDismissListener f74940w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f74941x2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        List<GenericDevice> list;
        if (this.f74941x2 == null) {
            this.f74941x2 = new c();
        }
        if (!this.f74941x2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/modal/AutoPairEditNameFragment", "lambda$initView$1", new Object[]{view})) && (list = this.f74939v2) != null && !list.isEmpty()) {
            E3(this.f74939v2.get(0).getDeviceId());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f74941x2 == null) {
            this.f74941x2 = new c();
        }
        if (!this.f74941x2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/modal/AutoPairEditNameFragment", "lambda$initView$2", new Object[]{view}))) {
            E3(((GenericDevice) view.getTag()).getDeviceId());
        }
    }

    public static AutoPairEditNameFragment C3(Set<String> set) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f74936y2, (Serializable) set);
        AutoPairEditNameFragment autoPairEditNameFragment = new AutoPairEditNameFragment();
        autoPairEditNameFragment.setArguments(bundle);
        return autoPairEditNameFragment;
    }

    private void E3(String str) {
        DeviceLocationFragment f32 = DeviceLocationFragment.f3(str);
        f32.setCancelable(false);
        f32.show(getChildFragmentManager(), DeviceLocationFragment.class.getName());
    }

    private void F3() {
        this.V1.i0().j(getViewLifecycleOwner(), new a(this));
    }

    private void G3() {
        if (this.f74939v2.size() == 1) {
            GenericDevice genericDevice = this.f74939v2.get(0);
            ((dm) this.Y).f81378c.setText(getString(R.string.device_joined_network_single_title, genericDevice.getDeviceModel()));
            ((dm) this.Y).f81377b.setText(R.string.device_joined_network_single_tip);
            ((dm) this.Y).f81386k.setVisibility(0);
            ((dm) this.Y).f81384i.setVisibility(8);
            ((dm) this.Y).f81379d.setImageResource(OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).getCategoryImageResource(b.d(genericDevice)));
            ((dm) this.Y).f81381f.setText(genericDevice.getDeviceNickname());
            ((dm) this.Y).f81380e.setText(genericDevice.getDeviceMac());
            return;
        }
        ((dm) this.Y).f81378c.setText(R.string.device_joined_network_multi_title);
        ((dm) this.Y).f81377b.setText(R.string.device_joined_network_multi_tip);
        ((dm) this.Y).f81386k.setVisibility(8);
        ((dm) this.Y).f81384i.setVisibility(0);
        this.f74937b2.h(this.f74939v2);
    }

    /* access modifiers changed from: private */
    public void H3(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            this.f74939v2.clear();
            for (GenericDevice next : genericNetwork.F()) {
                if (this.f74938i2.contains(next.getDeviceMac())) {
                    this.f74939v2.add(next);
                }
            }
            G3();
        }
    }

    private void x3() {
        if (getArguments() != null && getArguments().containsKey(f74936y2)) {
            this.f74938i2 = (Set) getArguments().getSerializable(f74936y2);
        }
    }

    private void y3() {
        a aVar = new a();
        this.f74937b2 = aVar;
        ((dm) this.Y).f81385j.setAdapter(aVar);
        ((dm) this.Y).f81383h.setOnClickListener(new b(this));
        ((dm) this.Y).f81382g.setOnClickListener(new c(this));
        this.f74937b2.g(new d(this));
        G3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f74941x2 == null) {
            this.f74941x2 = new c();
        }
        if (!this.f74941x2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/modal/AutoPairEditNameFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    public void D3(DialogInterface.OnDismissListener onDismissListener) {
        this.f74940w2 = onDismissListener;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.device_new_deco_added));
        u2(Integer.valueOf(R.drawable.svg_new_device_added));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_auto_pair_edit_name));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f74940w2;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (x2) new w0((a1) this, (w0.b) new i((Fragment) this)).a(x2.class);
        x3();
        y3();
        F3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public dm G2(@NonNull View view, @Nullable Bundle bundle) {
        return dm.a(view);
    }
}
