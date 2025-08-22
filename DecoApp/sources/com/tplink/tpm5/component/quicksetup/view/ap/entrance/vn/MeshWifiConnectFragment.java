package com.tplink.tpm5.component.quicksetup.view.ap.entrance.vn;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.un;
import sb.c;
import sb.d;

public class MeshWifiConnectFragment extends BaseMvvmModalSheet<un> {

    /* renamed from: w2  reason: collision with root package name */
    private static c f76609w2;
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private g<Intent> f76610b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f76611i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f76612v2;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f76612v2 == null) {
            this.f76612v2 = new c();
        }
        if (!this.f76612v2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/vn/MeshWifiConnectFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            if (this.V1) {
                a aVar = this.f76611i2;
                if (aVar != null) {
                    aVar.a();
                }
                dismiss();
                return;
            }
            try {
                this.f76610b2.b(new Intent("android.settings.WIFI_SETTINGS"));
            } catch (ActivityNotFoundException unused) {
                this.V1 = true;
                D3();
            }
        }
    }

    @NonNull
    public static MeshWifiConnectFragment B3() {
        return new MeshWifiConnectFragment();
    }

    private void D3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_system_connect_to_wifi).g(new k()).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f76609w2 == null) {
            f76609w2 = new c();
        }
        if (!f76609w2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/vn/MeshWifiConnectFragment", "lambda$showSystemConnectToWifiSheet$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(ActivityResult activityResult) {
        ((un) this.Y).f85757c.setText(R.string.quicksetup_connect_same_ssid_failed_hint_m4_button);
        a aVar = this.f76611i2;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    public void C3(a aVar) {
        this.f76611i2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        Y1(TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN);
        q2(Integer.valueOf(R.string.talkback_back));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        S1(Integer.valueOf(R.layout.sheet_connect_modified_wifi_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f76610b2 = registerForActivityResult(new b.n(), new i(this));
        ((un) this.Y).f85757c.setOnClickListener(new j(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public un G2(@NonNull View view, @Nullable Bundle bundle) {
        return un.a(view);
    }
}
