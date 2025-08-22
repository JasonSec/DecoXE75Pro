package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import bj.d;
import cj.u;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.PhoneDeviceResult;
import gk.xq;
import java.util.ArrayList;
import java.util.List;

public class IncomingCallsFragment extends BaseMvvmModalSheet<xq> {
    private static final String O2 = "incomingNumbers";
    private static final String V2 = "deviceName";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f69071x2 = "phone_device";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f69072y2 = "dect_device";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f69073b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<String> f69074i2;

    /* renamed from: v2  reason: collision with root package name */
    private d f69075v2;

    /* renamed from: w2  reason: collision with root package name */
    private u f69076w2;

    public interface a {
        void a(List<String> list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(k kVar) {
        PhoneDeviceResult phoneDeviceResult = kVar != null ? (PhoneDeviceResult) kVar.c() : null;
        if (phoneDeviceResult == null || phoneDeviceResult.getIncomingList().isEmpty()) {
            ((xq) this.Y).f86492f.setVisibility(8);
            ((xq) this.Y).f86488b.setVisibility(0);
            return;
        }
        ((xq) this.Y).f86492f.setVisibility(0);
        ((xq) this.Y).f86488b.setVisibility(8);
        this.f69075v2.l(phoneDeviceResult.getIncomingList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(k kVar) {
        DectDeviceResult dectDeviceResult = kVar != null ? (DectDeviceResult) kVar.c() : null;
        if (dectDeviceResult == null || dectDeviceResult.getIncomingList().isEmpty()) {
            ((xq) this.Y).f86492f.setVisibility(8);
            ((xq) this.Y).f86488b.setVisibility(0);
            return;
        }
        ((xq) this.Y).f86492f.setVisibility(0);
        ((xq) this.Y).f86488b.setVisibility(8);
        this.f69075v2.l(dectDeviceResult.getIncomingList());
    }

    public static IncomingCallsFragment C3(ArrayList<String> arrayList, String str) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(O2, arrayList);
        bundle.putString(V2, str);
        IncomingCallsFragment incomingCallsFragment = new IncomingCallsFragment();
        incomingCallsFragment.setArguments(bundle);
        return incomingCallsFragment;
    }

    private void D3() {
        if ("phone_device".equals(this.V1)) {
            this.f69076w2.D().j(getViewLifecycleOwner(), new d(this));
        }
        if ("dect_device".equals(this.V1)) {
            this.f69076w2.y().j(getViewLifecycleOwner(), new e(this));
        }
    }

    private void x3() {
        if (getArguments() != null) {
            this.f69074i2 = getArguments().getStringArrayList(O2);
            this.V1 = getArguments().getString(V2);
        }
    }

    private void y3() {
        x3();
        ((xq) this.Y).f86491e.setText(R.string.voip_incoming_text);
        d dVar = new d(new ArrayList(), this.f69074i2);
        this.f69075v2 = dVar;
        dVar.setHasStableIds(true);
        ((xq) this.Y).f86489c.setAdapter(this.f69075v2);
        ((xq) this.Y).f86489c.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3() {
        this.f69073b2.a(this.f69075v2.g());
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_incoming_calls));
        w2(new c(this));
        S1(Integer.valueOf(R.layout.sheet_number_for_calls));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        this.f69073b2.a(this.f69075v2.g());
        return super.m();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f69076w2 = (u) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(u.class);
        y3();
        D3();
        this.f69076w2.l0();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public xq G2(@NonNull View view, @Nullable Bundle bundle) {
        return xq.a(view);
    }

    public void w3(a aVar) {
        this.f69073b2 = aVar;
    }
}
