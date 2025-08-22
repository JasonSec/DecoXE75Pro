package com.tplink.tpm5.component.quicksetup.view.common.tips;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.ap;
import sb.c;
import sb.d;

public class FoundNearbyDeviceFragment extends BaseMvvmModalSheet<ap> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f78000b2;

    public interface a {
        void a();

        void onDismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.f78000b2 == null) {
            this.f78000b2 = new c();
        }
        if (!this.f78000b2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/tips/FoundNearbyDeviceFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            a aVar = this.V1;
            if (aVar != null) {
                aVar.a();
            }
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.onboarding_optimize_found_nearby_deco_tip));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_setup_deco));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_found_nearby_device));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.V1;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((ap) this.Y).f80577b.setOnClickListener(new a(this));
        g.x(W0(), ((ap) this.Y).f80580e);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public ap G2(@NonNull View view, @Nullable Bundle bundle) {
        return ap.a(view);
    }

    public void v3(a aVar) {
        this.V1 = aVar;
    }
}
