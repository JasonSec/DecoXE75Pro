package com.tplink.tpm5.component.quicksetup.view.common.error;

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
import com.tplink.tpble.c0;
import com.tplink.tpm5.R;
import gk.hm;
import sb.c;
import sb.d;

public class MeshBleOffModalFragment extends BaseMvvmModalSheet<hm> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f77951b2;

    public interface a {
        void a();

        void b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(g gVar, View view) {
        if (this.f77951b2 == null) {
            this.f77951b2 = new c();
        }
        if (!this.f77951b2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshBleOffModalFragment", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            if (c0.c(getContext())) {
                w3();
            } else {
                gVar.b(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
            }
        }
    }

    private void w3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.b();
        }
        dismiss();
    }

    private void x3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(TPModalBottomSheet tPModalBottomSheet) {
        x3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            w3();
        }
    }

    public void B3(a aVar) {
        this.V1 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        setCancelable(false);
        a2(false);
        R1(false);
        S1(Integer.valueOf(R.layout.sheet_ble_off));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_wireless_wifi));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        V1(new d(this));
    }

    public void onStart() {
        if (c0.c(getContext())) {
            w3();
        }
        super.onStart();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((hm) this.Y).f82478e.setOnClickListener(new f(this, registerForActivityResult(new b.n(), new e(this))));
        com.tplink.design.util.accessibility.g.x(W0(), ((hm) this.Y).f82477d);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public hm G2(@NonNull View view, @Nullable Bundle bundle) {
        return hm.a(view);
    }
}
