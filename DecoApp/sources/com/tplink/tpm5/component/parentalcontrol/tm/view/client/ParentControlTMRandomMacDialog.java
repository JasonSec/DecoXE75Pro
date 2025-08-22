package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.q;
import g8.u0;
import java.util.List;
import sb.c;
import sb.d;

public class ParentControlTMRandomMacDialog extends ClientRandomMacDialog<ClientBean, q, u0> {

    /* renamed from: h  reason: collision with root package name */
    private c f75943h;

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(View view) {
        if (this.f75943h == null) {
            this.f75943h = new c();
        }
        if (!this.f75943h.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMRandomMacDialog", "lambda$getGuideRvAdapter$3", new Object[]{view}))) {
            ClientBean clientBean = (ClientBean) view.getTag();
            if (!this.f36512c.e().contains(clientBean.getMac())) {
                this.f36512c.a(clientBean);
                ((q) this.f36514e).notifyDataSetChanged();
                dismiss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(View view) {
        if (this.f75943h == null) {
            this.f75943h = new c();
        }
        if (!this.f75943h.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMRandomMacDialog", "lambda$initView$0", new Object[]{view}))) {
            startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0(View view) {
        if (this.f75943h == null) {
            this.f75943h = new c();
        }
        if (!this.f75943h.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMRandomMacDialog", "lambda$initView$1", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(View view) {
        if (this.f75943h == null) {
            this.f75943h = new c();
        }
        if (!this.f75943h.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/client/ParentControlTMRandomMacDialog", "lambda$initView$2", new Object[]{view}))) {
            dismiss();
        }
    }

    public static ParentControlTMRandomMacDialog T0(ClientBean clientBean, ClientRandomMacDialog.a<ClientBean, q> aVar) {
        ParentControlTMRandomMacDialog parentControlTMRandomMacDialog = new ParentControlTMRandomMacDialog();
        parentControlTMRandomMacDialog.E0(aVar);
        parentControlTMRandomMacDialog.F0(clientBean);
        return parentControlTMRandomMacDialog;
    }

    /* access modifiers changed from: protected */
    public void H0(int i10) {
        float f10 = (float) i10;
        ((u0) this.f36483a).f47641c.setTranslationY(f10);
        ((u0) this.f36483a).f47645g.setTranslationY(f10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: M0 */
    public u0 o0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return u0.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    /* renamed from: N0 */
    public q w0(List<ClientBean> list) {
        AD qVar = new q(list, 0);
        this.f36514e = qVar;
        qVar.y(this.f36512c.e());
        ((q) this.f36514e).w(new y(this));
        return (q) this.f36514e;
    }

    /* access modifiers changed from: protected */
    /* renamed from: O0 */
    public String B0(ClientBean clientBean) {
        return clientBean.getMac();
    }

    public void q0() {
        ((u0) this.f36483a).f47646h.setOnClickListener(new v(this));
        ((u0) this.f36483a).f47644f.setOnClickListener(new w(this));
        ((u0) this.f36483a).f47640b.setOnClickListener(new x(this));
        D0(((u0) this.f36483a).f47643e);
    }

    /* access modifiers changed from: protected */
    public int u0(int i10, int i11) {
        int dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(R.dimen.tpds_card_view_spacing);
        NestedScrollView nestedScrollView = ((u0) this.f36483a).f47645g;
        nestedScrollView.measure(i10, i11);
        return dimensionPixelSize + nestedScrollView.getMeasuredHeight();
    }

    /* access modifiers changed from: protected */
    public List<ClientBean> y0() {
        return ((q) this.f36512c.f()).p();
    }
}
