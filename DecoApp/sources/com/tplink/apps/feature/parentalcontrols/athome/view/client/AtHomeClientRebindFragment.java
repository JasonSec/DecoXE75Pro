package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.h1;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.p1;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeClientRebindFragment extends g0<p1> {
    private static final String E3 = "profile_bind_clients";
    private static final String M3 = "profile_name";
    private AtHomeProfileDetailViewModel O2;
    private String V2;

    /* renamed from: w3  reason: collision with root package name */
    private c f36508w3;

    /* renamed from: x2  reason: collision with root package name */
    private a f36509x2;

    /* renamed from: y2  reason: collision with root package name */
    private List<String> f36510y2;

    public interface a {
        void a();
    }

    private void A3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        r2(Boolean.FALSE);
        u2(Integer.valueOf(c.C0330c.svg_information_exit));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_client_rebind));
        V1(new b0(this));
    }

    private void B3() {
        ((p1) this.Y).f47505e.setAdapter(new h1(this.O2.K2(this.f36510y2), 2));
        ((p1) this.Y).f47503c.setOnClickListener(new c0(this));
        ((p1) this.Y).f47502b.setText(getString(c.h.parent_controls_device_rebind_content, this.V2));
        g.x(W0(), ((p1) this.Y).f47506f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        a aVar;
        if (this.f36508w3 == null) {
            this.f36508w3 = new sb.c();
        }
        if (!this.f36508w3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientRebindFragment", "lambda$initView$0", new Object[]{view})) && (aVar = this.f36509x2) != null) {
            aVar.a();
            dismiss();
        }
    }

    public static AtHomeClientRebindFragment E3(String str, List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putString("profile_name", str);
        bundle.putStringArrayList(E3, new ArrayList(list));
        AtHomeClientRebindFragment atHomeClientRebindFragment = new AtHomeClientRebindFragment();
        atHomeClientRebindFragment.setArguments(bundle);
        return atHomeClientRebindFragment;
    }

    private void z3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36510y2 = arguments.getStringArrayList(E3);
            this.V2 = arguments.getString("profile_name");
        }
        if (this.f36510y2 == null) {
            this.f36510y2 = new ArrayList();
        }
    }

    public void F3(a aVar) {
        this.f36509x2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        z3();
        A3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.O2 = (AtHomeProfileDetailViewModel) new w0(requireParentFragment()).a(AtHomeProfileDetailViewModel.class);
        B3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public p1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return p1.a(view);
    }
}
