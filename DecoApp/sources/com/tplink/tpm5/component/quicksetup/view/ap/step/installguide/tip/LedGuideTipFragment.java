package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.k;
import gk.mp;

public class LedGuideTipFragment extends BaseMvvmModalSheet<mp> {
    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_led_guide_tip));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        k kVar = new k();
        kVar.setHasStableIds(true);
        ((mp) this.Y).f83789d.setAdapter(kVar);
        ((mp) this.Y).f83789d.setItemAnimator((RecyclerView.ItemAnimator) null);
        g.g(((mp) this.Y).f83787b).t();
        g.x(W0(), ((mp) this.Y).f83787b);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public mp G2(@NonNull View view, @Nullable Bundle bundle) {
        return mp.a(view);
    }
}
