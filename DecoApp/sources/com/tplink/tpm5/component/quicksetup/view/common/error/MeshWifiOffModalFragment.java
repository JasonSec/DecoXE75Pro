package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.content.ActivityNotFoundException;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.R;
import gk.au;
import gk.ts;
import sb.c;
import sb.d;

public class MeshWifiOffModalFragment extends BaseMvvmModalSheet<au> {

    /* renamed from: i2  reason: collision with root package name */
    private static c f77968i2;
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f77969b2;

    public interface a {
        void a();

        void b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(TPModalBottomSheet tPModalBottomSheet) {
        y3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void B3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f77968i2 == null) {
            f77968i2 = new c();
        }
        if (!f77968i2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshWifiOffModalFragment", "lambda$gotoSystemWiFiSetting$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet, View view) {
        ts a10 = ts.a(view);
        a10.f85559b.setOnClickListener(new c0(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f85560c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f77969b2 == null) {
            this.f77969b2 = new c();
        }
        if (!this.f77969b2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshWifiOffModalFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            if (l.s().B()) {
                z3();
            } else {
                x3();
            }
        }
    }

    private void y3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    private void z3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.b();
        }
        dismiss();
    }

    public void E3(a aVar) {
        this.V1 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        setCancelable(false);
        a2(false);
        R1(false);
        S1(Integer.valueOf(R.layout.sheet_wifi_off));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_wireless_wifi));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        V1(new d0(this));
    }

    public void onStart() {
        if (l.s().B()) {
            z3();
        }
        super.onStart();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((au) this.Y).f80605e.setOnClickListener(new a0(this));
        g.x(W0(), ((au) this.Y).f80604d);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public au G2(@NonNull View view, @Nullable Bundle bundle) {
        return au.a(view);
    }

    /* access modifiers changed from: protected */
    public void x3() {
        try {
            l.s().w(getActivity());
        } catch (ActivityNotFoundException unused) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_system_connect_to_wifi).g(new b0()).L(getChildFragmentManager(), "SystemConnectToWifiModalSheet");
        }
    }
}
