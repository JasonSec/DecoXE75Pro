package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpble.c0;
import com.tplink.tpm5.R;
import gk.np;
import sb.c;
import sb.d;

public class MeshLocationOffModalFragment extends BaseMvvmModalSheet<np> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f77955b2;

    public interface a {
        void a();

        void b();
    }

    private void v3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    private void w3() {
        a aVar = this.V1;
        if (aVar != null) {
            aVar.b();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet) {
        v3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f77955b2 == null) {
            this.f77955b2 = new c();
        }
        if (!this.f77955b2.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshLocationOffModalFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            if (c0.d(getContext())) {
                w3();
            } else {
                c0.b(requireActivity());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        setCancelable(false);
        a2(false);
        R1(false);
        S1(Integer.valueOf(R.layout.sheet_location_off));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_wireless_wifi));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        V1(new n(this));
    }

    public void onStart() {
        if (c0.d(getContext())) {
            w3();
        }
        super.onStart();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((np) this.Y).f83960e.setOnClickListener(new o(this));
        g.x(W0(), ((np) this.Y).f83958c);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public np G2(@NonNull View view, @Nullable Bundle bundle) {
        return np.a(view);
    }

    public void z3(a aVar) {
        this.V1 = aVar;
    }
}
