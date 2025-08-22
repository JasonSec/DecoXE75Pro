package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import gk.m8;
import sb.c;
import sb.d;

public class BandwidthSwitchFailedCardFragment extends BaseMvvmFragment<m8> {

    /* renamed from: j  reason: collision with root package name */
    private q f71066j;

    /* renamed from: k  reason: collision with root package name */
    private c f71067k;

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(View view) {
        if (this.f71067k == null) {
            this.f71067k = new c();
        }
        if (!this.f71067k.b(d.b("com/tplink/tpm5/component/more/wireless/view/BandwidthSwitchFailedCardFragment", "lambda$subscribeViewModel$0", new Object[]{view})) && getActivity() != null) {
            Intent intent = new Intent(getActivity(), CommonWebActivity.class);
            intent.putExtra("url", e.f70985d);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        q qVar = (q) new w0((a1) this, (w0.b) new i((Fragment) this)).a(q.class);
        this.f71066j = qVar;
        n<Integer, Integer> A = qVar.A();
        if (((Integer) A.f9452a).intValue() != 80 || ((Integer) A.f9453b).intValue() <= 0) {
            ((m8) this.f28066b).f83670e.setText(getString(R.string.wireless_bandwidth_switch_ca_bandwidth_guide, ""));
        } else {
            ((m8) this.f28066b).f83670e.setText(getString(R.string.wireless_bandwidth_switch_ca_channel_guide, Integer.toString(((Integer) A.f9453b).intValue())));
        }
        ((m8) this.f28066b).f83668c.setOnClickListener(new f(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: p1 */
    public m8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return m8.d(layoutInflater, viewGroup, false);
    }
}
