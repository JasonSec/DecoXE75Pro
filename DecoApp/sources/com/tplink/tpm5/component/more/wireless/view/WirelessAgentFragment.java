package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.more.wireless.adapter.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import com.tplink.tpm5.component.network.scaffold.view.ShareQRCFragment;
import gk.fe;

public class WirelessAgentFragment extends BaseFragment<fe> {

    /* renamed from: l  reason: collision with root package name */
    private a3 f71137l;

    class a implements i.a {
        a() {
        }

        public void a(WirelessBandCardBean wirelessBandCardBean) {
            WirelessAgentFragment.this.s1(wirelessBandCardBean);
        }

        public void b(WirelessBandCardBean wirelessBandCardBean) {
            WirelessAgentFragment.this.u1(wirelessBandCardBean);
        }
    }

    /* access modifiers changed from: private */
    public void s1(WirelessBandCardBean wirelessBandCardBean) {
        Intent intent = new Intent(requireContext(), WirelessSettingActivity.class);
        intent.putExtra("bandBean", wirelessBandCardBean);
        startActivity(intent);
    }

    private void t1() {
        if (this.f71137l.U()) {
            ((fe) this.f28066b).f81889b.getRoot().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void u1(WirelessBandCardBean wirelessBandCardBean) {
        ShareQRCFragment.H3(wirelessBandCardBean.getHostBean().getSsid(), wirelessBandCardBean.getHostBean().getPassword(), getString(R.string.wireless_share_main_network), wirelessBandCardBean.getHostBean().getEncryptionMode()).show(getParentFragmentManager(), ShareQRCFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void v1(WirelessInfoBean wirelessInfoBean) {
        if (wirelessInfoBean != null) {
            i iVar = new i(this.f71137l.T0(wirelessInfoBean));
            iVar.s(new a());
            ((fe) this.f21616j).f81890c.setAdapter(iVar);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        a3 a3Var = (a3) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.i(requireActivity())).a(a3.class);
        this.f71137l = a3Var;
        a3Var.D().j(getViewLifecycleOwner(), new h6(this));
        t1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r1 */
    public fe q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fe.d(layoutInflater, viewGroup, false);
    }
}
