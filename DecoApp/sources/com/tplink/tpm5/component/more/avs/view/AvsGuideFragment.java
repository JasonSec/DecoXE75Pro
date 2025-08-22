package com.tplink.tpm5.component.more.avs.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.em;
import sb.c;
import sb.d;

public class AvsGuideFragment extends BaseMvvmModalSheet<em> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f61243b2;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3() {
        this.V1.a();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f61243b2 == null) {
            this.f61243b2 = new c();
        }
        if (!this.f61243b2.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsGuideFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.V1.a();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f61243b2 == null) {
            this.f61243b2 = new c();
        }
        if (!this.f61243b2.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsGuideFragment", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            startActivity(new Intent(getContext(), AvsActivity.class));
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        m2(new t(this));
        S1(Integer.valueOf(R.layout.sheet_avs_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ((em) this.Y).f81684e.setOnClickListener(new u(this));
        ((em) this.Y).f81681b.setOnClickListener(new v(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public em G2(@NonNull View view, @Nullable Bundle bundle) {
        return em.a(view);
    }

    public void z3(a aVar) {
        this.V1 = aVar;
    }
}
