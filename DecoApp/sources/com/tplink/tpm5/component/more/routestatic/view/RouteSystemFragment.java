package com.tplink.tpm5.component.more.routestatic.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.routestatic.adapter.f;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteSystemListResult;
import ei.l;
import gk.gs;

public class RouteSystemFragment extends BaseMvvmModalSheet<gs> {
    private gs V1;

    /* renamed from: b2  reason: collision with root package name */
    private l f64675b2;

    /* renamed from: i2  reason: collision with root package name */
    private f f64676i2;

    private void u3() {
        f fVar = new f();
        this.f64676i2 = fVar;
        this.V1.f82228c.setAdapter(fVar);
    }

    /* access modifiers changed from: private */
    public void v3(k<RouteSystemListResult> kVar) {
        if (kVar == null || kVar.c() == null || kVar.c().getRouteSystemList() == null) {
            this.V1.f82228c.setVisibility(8);
            this.V1.f82227b.setVisibility(0);
            return;
        }
        this.f64676i2.j(kVar.c().getRouteSystemList());
        this.V1.f82228c.setVisibility(0);
        this.V1.f82227b.setVisibility(8);
    }

    private void w3() {
        this.f64675b2.y().j(getViewLifecycleOwner(), new s0(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.route_static_system_routes));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_route_static_system));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f64675b2 = (l) new w0((a1) this, (w0.b) new i((Fragment) this)).a(l.class);
        u3();
        w3();
        this.f64675b2.x();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public gs G2(@NonNull View view, @Nullable Bundle bundle) {
        gs a10 = gs.a(view);
        this.V1 = a10;
        return a10;
    }
}
