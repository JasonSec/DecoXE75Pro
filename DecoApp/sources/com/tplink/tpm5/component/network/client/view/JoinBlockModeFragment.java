package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.adapter.a;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import gk.kp;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class JoinBlockModeFragment extends BaseMvvmModalSheet<kp> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f72661w2 = "device_list";
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private s1 f72662b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<String> f72663i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private c f72664v2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f72664v2 == null) {
            this.f72664v2 = new c();
        }
        if (!this.f72664v2.b(d.b("com/tplink/tpm5/component/network/client/view/JoinBlockModeFragment", "lambda$initView$2", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(String str) {
        List<GenericDevice> M = this.f72662b2.S0().M();
        List<String> list = this.f72663i2;
        if (list != null && !list.isEmpty() && !M.isEmpty()) {
            this.V1.g(w3(M));
        }
    }

    public static JoinBlockModeFragment D3(List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(f72661w2, (ArrayList) list);
        JoinBlockModeFragment joinBlockModeFragment = new JoinBlockModeFragment();
        joinBlockModeFragment.setArguments(bundle);
        return joinBlockModeFragment;
    }

    private void E3() {
        this.f72662b2.U0().j(getViewLifecycleOwner(), new v8(this));
    }

    private List<GenericDevice> w3(List<GenericDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : list) {
            for (String equals : this.f72663i2) {
                if (Objects.equals(equals, next.getDeviceId())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private void x3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        D2(getString(R.string.already_switched_to_block_list_mode_title));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        f2(getString(R.string.common_close));
        U1(Boolean.FALSE);
        V1(new w8(this));
        S1(Integer.valueOf(R.layout.sheet_join_block_mode));
    }

    private void y3() {
        if (getArguments() != null) {
            this.f72663i2 = getArguments().getStringArrayList(f72661w2);
        }
    }

    private void z3() {
        a aVar = new a(new ArrayList());
        this.V1 = aVar;
        ((kp) this.Y).f83274b.setAdapter(aVar);
        ((kp) this.Y).f83275c.setOnClickListener(new u8(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        x3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f72662b2 = (s1) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(s1.class);
        y3();
        z3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public kp G2(@NonNull View view, @Nullable Bundle bundle) {
        return kp.a(view);
    }
}
