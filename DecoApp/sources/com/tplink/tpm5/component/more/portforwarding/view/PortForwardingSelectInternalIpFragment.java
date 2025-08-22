package com.tplink.tpm5.component.more.portforwarding.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import gk.nr;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import wh.s;

public class PortForwardingSelectInternalIpFragment extends BaseMvvmModalSheet<nr> {
    private static final int E3 = 0;
    private static final int M3 = 1;
    public static final String O2 = "extra_is_changed";
    public static final String V2 = "extra_internal_ip";

    /* renamed from: w3  reason: collision with root package name */
    public static final String f64296w3 = "extra_custom_mac";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f64297y2 = "extra_is_client";
    private int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private s f64298b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f64299i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public final PortForwardingDeviceFragment f64300v2 = new PortForwardingDeviceFragment();
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public final PortForwardingInternalIpFragment f64301w2 = new PortForwardingInternalIpFragment();

    /* renamed from: x2  reason: collision with root package name */
    private c f64302x2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? PortForwardingSelectInternalIpFragment.this.f64301w2 : PortForwardingSelectInternalIpFragment.this.f64300v2;
        }

        public int getItemCount() {
            return 2;
        }
    }

    public interface b {
        void a(boolean z10, boolean z11, String str, String str2);
    }

    private void A3(int i10) {
        this.V1 = i10;
        ((nr) this.Y).f83968b.setCurrentItem(i10);
        if (this.V1 != 1) {
            u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
            q2(Integer.valueOf(R.string.common_close));
            C2(Integer.valueOf(R.string.port_internal_ip_title));
            i2(Boolean.FALSE);
            this.f64301w2.U1();
            return;
        }
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.address_select_title));
        i2(Boolean.TRUE);
        this.f64300v2.u1();
    }

    private void B3() {
        if (this.V1 != 1) {
            dismiss();
        } else {
            A3(0);
        }
    }

    private void C3() {
        String str;
        String str2;
        String str3 = "";
        boolean z10 = false;
        boolean z11 = true;
        if (getArguments() != null) {
            z11 = getArguments().getBoolean("extra_is_client", true);
            z10 = getArguments().getBoolean("extra_is_changed", false);
            str2 = getArguments().getString("extra_internal_ip", str3);
            str = getArguments().getString("extra_custom_mac", str3);
        } else {
            str2 = null;
            str = null;
        }
        if (!getString(R.string.onboarding_wan_isp_profile_empty).equals(str2)) {
            str3 = str2;
        }
        this.f64298b2.n(z11);
        this.f64298b2.m(z10);
        this.f64298b2.o(str3);
        this.f64298b2.p(str);
    }

    private void D3() {
        this.f64301w2.R1(new g1(this));
        this.f64301w2.T1(new h1(this));
        this.f64301w2.Q1(new i1(this));
    }

    private void E3() {
        ((nr) this.Y).f83968b.setAdapter(new a(this));
        ((nr) this.Y).f83968b.setOffscreenPageLimit(2);
        ((nr) this.Y).f83968b.setCurrentItem(this.V1);
        ((nr) this.Y).f83968b.setUserInputEnabled(false);
    }

    private void F3() {
        E3();
        D3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(TPModalBottomSheet tPModalBottomSheet) {
        B3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        this.f64301w2.P1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f64302x2 == null) {
            this.f64302x2 = new c();
        }
        if (!this.f64302x2.b(d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingSelectInternalIpFragment", "lambda$initListener$2", new Object[]{view}))) {
            A3(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(boolean z10, boolean z11, String str, String str2) {
        this.f64299i2.a(z10, z11, str, str2);
        dismiss();
    }

    @NonNull
    public static PortForwardingSelectInternalIpFragment K3(boolean z10, boolean z11, String str, String str2) {
        PortForwardingSelectInternalIpFragment portForwardingSelectInternalIpFragment = new PortForwardingSelectInternalIpFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("extra_is_client", z10);
        bundle.putBoolean("extra_is_changed", z11);
        bundle.putString("extra_internal_ip", str);
        bundle.putString("extra_custom_mac", str2);
        portForwardingSelectInternalIpFragment.setArguments(bundle);
        return portForwardingSelectInternalIpFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_done));
        i2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.port_internal_ip_title));
        S1(Integer.valueOf(R.layout.sheet_port_forwarding_select_internal_ip));
        b2(new j1(this));
        V1(new k1(this));
    }

    public void L3(b bVar) {
        this.f64299i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        B3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f64298b2 = (s) new w0((a1) this, (w0.b) new i((Fragment) this)).a(s.class);
        C3();
        F3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public nr G2(@NonNull View view, @Nullable Bundle bundle) {
        return nr.a(view);
    }
}
