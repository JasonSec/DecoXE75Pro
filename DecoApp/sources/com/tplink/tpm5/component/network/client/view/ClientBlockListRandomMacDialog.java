package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.adapter.t;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import gk.wi;
import java.util.List;
import sb.c;
import sb.d;

public class ClientBlockListRandomMacDialog extends ClientRandomMacDialog<SelectClientBean, t, wi> {

    /* renamed from: h  reason: collision with root package name */
    private c f72562h;

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(View view) {
        if (this.f72562h == null) {
            this.f72562h = new c();
        }
        if (!this.f72562h.b(d.b("com/tplink/tpm5/component/network/client/view/ClientBlockListRandomMacDialog", "lambda$getGuideRvAdapter$1", new Object[]{view}))) {
            SelectClientBean selectClientBean = (SelectClientBean) view.getTag();
            if (!selectClientBean.isSelected()) {
                this.f36512c.a(selectClientBean);
                ((t) this.f36514e).notifyDataSetChanged();
                dismiss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(View view) {
        if (this.f72562h == null) {
            this.f72562h = new c();
        }
        if (!this.f72562h.b(d.b("com/tplink/tpm5/component/network/client/view/ClientBlockListRandomMacDialog", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    public static ClientBlockListRandomMacDialog P0(SelectClientBean selectClientBean, ClientRandomMacDialog.a<SelectClientBean, t> aVar) {
        ClientBlockListRandomMacDialog clientBlockListRandomMacDialog = new ClientBlockListRandomMacDialog();
        clientBlockListRandomMacDialog.E0(aVar);
        clientBlockListRandomMacDialog.F0(selectClientBean);
        return clientBlockListRandomMacDialog;
    }

    /* access modifiers changed from: protected */
    public void H0(int i10) {
        float f10 = (float) i10;
        ((wi) this.f36483a).f86183c.setTranslationY(f10);
        ((wi) this.f36483a).f86186f.setTranslationY(f10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: K0 */
    public wi o0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return wi.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    /* renamed from: L0 */
    public t w0(List<SelectClientBean> list) {
        AD tVar = new t(requireContext(), list);
        this.f36514e = tVar;
        tVar.m(new q1(this));
        return (t) this.f36514e;
    }

    /* access modifiers changed from: protected */
    /* renamed from: M0 */
    public String B0(SelectClientBean selectClientBean) {
        return selectClientBean.getMac();
    }

    public void q0() {
        ((wi) this.f36483a).f86182b.setOnClickListener(new r1(this));
        D0(((wi) this.f36483a).f86185e);
    }

    /* access modifiers changed from: protected */
    public int u0(int i10, int i11) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_30);
        ConstraintLayout constraintLayout = ((wi) this.f36483a).f86186f;
        constraintLayout.measure(i10, i11);
        return dimensionPixelSize + constraintLayout.getMeasuredHeight();
    }

    /* access modifiers changed from: protected */
    public List<SelectClientBean> y0() {
        return ((t) this.f36512c.f()).g();
    }
}
