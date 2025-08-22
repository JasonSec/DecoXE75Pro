package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.h1;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import g8.u0;
import java.util.List;
import pb.b;
import sb.c;
import sb.d;

public class AtHomeClientRandomMacDialog extends ClientRandomMacDialog<ParentControlClientModel, h1, u0> {

    /* renamed from: h  reason: collision with root package name */
    private c f36507h;

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(View view) {
        if (this.f36507h == null) {
            this.f36507h = new c();
        }
        if (!this.f36507h.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientRandomMacDialog", "lambda$getGuideRvAdapter$3", new Object[]{view}))) {
            ParentControlClientModel parentControlClientModel = (ParentControlClientModel) view.getTag();
            if (!this.f36512c.e().contains(parentControlClientModel.getMac())) {
                this.f36512c.a(parentControlClientModel);
                ((h1) this.f36514e).notifyDataSetChanged();
                dismiss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(View view) {
        if (this.f36507h == null) {
            this.f36507h = new c();
        }
        if (!this.f36507h.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientRandomMacDialog", "lambda$initView$0", new Object[]{view}))) {
            startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0(View view) {
        if (this.f36507h == null) {
            this.f36507h = new c();
        }
        if (!this.f36507h.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientRandomMacDialog", "lambda$initView$1", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(View view) {
        if (this.f36507h == null) {
            this.f36507h = new c();
        }
        if (!this.f36507h.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/client/AtHomeClientRandomMacDialog", "lambda$initView$2", new Object[]{view}))) {
            dismiss();
        }
    }

    public static AtHomeClientRandomMacDialog T0(ParentControlClientModel parentControlClientModel, ClientRandomMacDialog.a<ParentControlClientModel, h1> aVar) {
        AtHomeClientRandomMacDialog atHomeClientRandomMacDialog = new AtHomeClientRandomMacDialog();
        atHomeClientRandomMacDialog.E0(aVar);
        atHomeClientRandomMacDialog.F0(parentControlClientModel);
        return atHomeClientRandomMacDialog;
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
    public h1 w0(List<ParentControlClientModel> list) {
        AD h1Var = new h1(list, 0);
        this.f36514e = h1Var;
        h1Var.A(this.f36512c.e());
        ((h1) this.f36514e).z(new a0(this));
        return (h1) this.f36514e;
    }

    /* access modifiers changed from: protected */
    /* renamed from: O0 */
    public String B0(ParentControlClientModel parentControlClientModel) {
        return parentControlClientModel.getMac();
    }

    public void q0() {
        ((u0) this.f36483a).f47646h.setOnClickListener(new x(this));
        ((u0) this.f36483a).f47644f.setOnClickListener(new y(this));
        ((u0) this.f36483a).f47640b.setOnClickListener(new z(this));
        D0(((u0) this.f36483a).f47643e);
    }

    /* access modifiers changed from: protected */
    public int u0(int i10, int i11) {
        int dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(b.f.tpds_card_view_spacing);
        NestedScrollView nestedScrollView = ((u0) this.f36483a).f47645g;
        nestedScrollView.measure(i10, i11);
        return dimensionPixelSize + nestedScrollView.getMeasuredHeight();
    }

    /* access modifiers changed from: protected */
    public List<ParentControlClientModel> y0() {
        return ((h1) this.f36512c.f()).s();
    }
}
