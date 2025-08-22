package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.base.BaseFragment;
import gk.ee;
import sb.c;
import sb.d;

public class WifiScheduleFragment extends BaseFragment<ee> {

    /* renamed from: l  reason: collision with root package name */
    private c f73529l;

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(View view) {
        if (this.f73529l == null) {
            this.f73529l = new c();
        }
        if (!this.f73529l.b(d.b("com/tplink/tpm5/component/network/device/view/WifiScheduleFragment", "lambda$bindView$0", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/more/ecomode/general");
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public ee q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ee d10 = ee.d(layoutInflater, viewGroup, false);
        d10.f81650b.setOnClickListener(new q6(this));
        return d10;
    }
}
