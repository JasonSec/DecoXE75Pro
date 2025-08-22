package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import gk.hc;

public class MeshSignalPlcSecondFragment extends BaseFragment<hc> {
    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        ((hc) this.f21616j).f82403b.setText(R.string.quicksetup_signal_connect_aria_plc);
        g.g(((hc) this.f21616j).f82403b).t();
        g.b(((hc) this.f21616j).f82403b);
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public hc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hc.d(layoutInflater, viewGroup, false);
    }
}
