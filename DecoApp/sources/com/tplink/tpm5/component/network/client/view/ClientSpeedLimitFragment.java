package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.ClientSpeedLimitAdapter;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.viewmodel.b4;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import gk.jn;
import java.util.List;
import nk.b;

public class ClientSpeedLimitFragment extends BaseMvvmModalSheet<jn> {
    /* access modifiers changed from: private */
    public b4 V1;

    /* renamed from: b2  reason: collision with root package name */
    private ClientSpeedLimitAdapter f72632b2;

    class a implements ClientSpeedLimitAdapter.c {
        a() {
        }

        public void a(NetworkDeviceBean networkDeviceBean) {
            ClientSpeedLimitFragment.this.V1.F(networkDeviceBean, new SpeedLimitInfoBean(false));
        }

        public void b() {
            ((jn) ClientSpeedLimitFragment.this.Y).f83015d.setVisibility(8);
            ((jn) ClientSpeedLimitFragment.this.Y).f83014c.setVisibility(0);
            ((jn) ClientSpeedLimitFragment.this.Y).f83013b.setVisibility(0);
        }
    }

    private void A3() {
        ClientSpeedLimitAdapter clientSpeedLimitAdapter = new ClientSpeedLimitAdapter();
        this.f72632b2 = clientSpeedLimitAdapter;
        clientSpeedLimitAdapter.m(new a());
        ((jn) this.Y).f83015d.setAdapter(this.f72632b2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(List list) {
        this.f72632b2.n(list, this.V1.p());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            b.B(requireDialog(), getString(R.string.common_save_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    private void D3() {
        this.V1.r().j(getViewLifecycleOwner(), new i7(this));
        this.V1.t().j(getViewLifecycleOwner(), new j7(this));
    }

    private void z3() {
        C2(Integer.valueOf(R.string.client_speed_limit_devices));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_client_speed_limit));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        z3();
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.V1.H(this.f72632b2.g());
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (b4) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(b4.class);
        A3();
        D3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public jn G2(@NonNull View view, @Nullable Bundle bundle) {
        return jn.a(view);
    }
}
