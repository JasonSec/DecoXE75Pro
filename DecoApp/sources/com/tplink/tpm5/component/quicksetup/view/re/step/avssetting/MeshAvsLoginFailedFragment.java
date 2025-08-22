package com.tplink.tpm5.component.quicksetup.view.re.step.avssetting;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.iq;
import sb.c;
import sb.d;

public class MeshAvsLoginFailedFragment extends BaseMvvmModalSheet<iq> {
    private String V1 = "";

    /* renamed from: b2  reason: collision with root package name */
    private a f78262b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f78263i2;

    public interface a {
        void a();

        void b();
    }

    private void v3() {
        if (getArguments() != null && getArguments().containsKey(SmartBulb.KEY_SSID)) {
            this.V1 = getArguments().getString(SmartBulb.KEY_SSID);
        }
    }

    private void w3() {
        ((iq) this.Y).f82750h.setOnClickListener(new a(this));
        ((iq) this.Y).f82748f.setOnClickListener(new b(this));
        ((iq) this.Y).f82745c.setText(getString(R.string.avs_login_failed_note_3, this.V1));
        g.x(W0(), ((iq) this.Y).f82747e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        a aVar;
        if (this.f78263i2 == null) {
            this.f78263i2 = new c();
        }
        if (!this.f78263i2.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/avssetting/MeshAvsLoginFailedFragment", "lambda$initView$0", new Object[]{view})) && (aVar = this.f78262b2) != null) {
            aVar.b();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f78263i2 == null) {
            this.f78263i2 = new c();
        }
        if (!this.f78263i2.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/avssetting/MeshAvsLoginFailedFragment", "lambda$initView$1", new Object[]{view}))) {
            a aVar = this.f78262b2;
            if (aVar != null) {
                aVar.a();
            }
            dismiss();
        }
    }

    @NonNull
    public static MeshAvsLoginFailedFragment z3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartBulb.KEY_SSID, str);
        MeshAvsLoginFailedFragment meshAvsLoginFailedFragment = new MeshAvsLoginFailedFragment();
        meshAvsLoginFailedFragment.setArguments(bundle);
        return meshAvsLoginFailedFragment;
    }

    public void A3(a aVar) {
        this.f78262b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        S1(Integer.valueOf(R.layout.sheet_mesh_onboarding_avs_login_fail));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v3();
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public iq G2(@NonNull View view, @Nullable Bundle bundle) {
        return iq.a(view);
    }
}
