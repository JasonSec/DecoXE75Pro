package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import bj.f;
import cj.u;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import gk.xq;
import java.util.ArrayList;
import sb.c;
import sb.d;

public class OutgoingCallsFragment extends BaseMvvmModalSheet<xq> {
    private static final String O2 = "dect_device";
    private static final String V2 = "outgoingNumberId";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f69077w3 = "device_name";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f69078y2 = "phone_device";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f69079b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f69080i2;

    /* renamed from: v2  reason: collision with root package name */
    private f f69081v2;

    /* renamed from: w2  reason: collision with root package name */
    private u f69082w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f69083x2;

    public interface a {
        void a(DeviceNumberBean deviceNumberBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(k kVar) {
        PhoneDeviceResult phoneDeviceResult = kVar != null ? (PhoneDeviceResult) kVar.c() : null;
        if (phoneDeviceResult == null || phoneDeviceResult.getOutgoingList().isEmpty()) {
            ((xq) this.Y).f86492f.setVisibility(8);
            ((xq) this.Y).f86488b.setVisibility(0);
            return;
        }
        ((xq) this.Y).f86492f.setVisibility(0);
        ((xq) this.Y).f86488b.setVisibility(8);
        this.f69081v2.k(phoneDeviceResult.getOutgoingList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(k kVar) {
        DectDeviceResult dectDeviceResult = kVar != null ? (DectDeviceResult) kVar.c() : null;
        if (dectDeviceResult == null || dectDeviceResult.getOutgoingList().isEmpty()) {
            ((xq) this.Y).f86492f.setVisibility(8);
            ((xq) this.Y).f86488b.setVisibility(0);
            return;
        }
        ((xq) this.Y).f86492f.setVisibility(0);
        ((xq) this.Y).f86488b.setVisibility(8);
        this.f69081v2.k(dectDeviceResult.getOutgoingList());
    }

    public static OutgoingCallsFragment C3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        bundle.putString(f69077w3, str2);
        OutgoingCallsFragment outgoingCallsFragment = new OutgoingCallsFragment();
        outgoingCallsFragment.setArguments(bundle);
        return outgoingCallsFragment;
    }

    private void D3() {
        if (this.f69079b2.equals("phone_device")) {
            this.f69082w2.D().j(getViewLifecycleOwner(), new g(this));
        }
        if (this.f69079b2.equals("dect_device")) {
            this.f69082w2.y().j(getViewLifecycleOwner(), new h(this));
        }
    }

    private void x3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getString(V2);
            this.f69079b2 = getArguments().getString(f69077w3);
        }
    }

    private void y3() {
        x3();
        f fVar = new f(new ArrayList(), this.V1);
        this.f69081v2 = fVar;
        fVar.setHasStableIds(true);
        this.f69081v2.i(new f(this));
        ((xq) this.Y).f86489c.setAdapter(this.f69081v2);
        ((xq) this.Y).f86489c.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f69083x2 == null) {
            this.f69083x2 = new c();
        }
        if (!this.f69083x2.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/view/OutgoingCallsFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f69080i2.a((DeviceNumberBean) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_outgoing_calls));
        S1(Integer.valueOf(R.layout.sheet_number_for_calls));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f69082w2 = (u) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(u.class);
        y3();
        D3();
        this.f69082w2.l0();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public xq G2(@NonNull View view, @Nullable Bundle bundle) {
        return xq.a(view);
    }

    public void w3(a aVar) {
        this.f69080i2 = aVar;
    }
}
