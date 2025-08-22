package com.tplink.tpm5.component.more.speedtest.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.adapter.g;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.speedtest.viewmodel.b;
import gk.vd;
import sb.c;
import sb.d;

public class SpeedTestServerListFragment extends BaseFragment<vd> {

    /* renamed from: l  reason: collision with root package name */
    private b f65301l;

    /* renamed from: m  reason: collision with root package name */
    private c f65302m;

    private void q1() {
        this.f65301l.h();
        g gVar = new g(this.f65301l.e(), this.f65301l.g());
        gVar.setHasStableIds(true);
        ((vd) this.f21616j).f85956b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((vd) this.f21616j).f85956b.setAdapter(gVar);
        gVar.l(new r0(this, gVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(g gVar, View view) {
        if (this.f65302m == null) {
            this.f65302m = new c();
        }
        if (!this.f65302m.b(d.b("com/tplink/tpm5/component/more/speedtest/view/SpeedTestServerListFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f65301l.j((SpeedTestServerResult) view.getTag());
            gVar.m(this.f65301l.e());
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65301l = (b) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(b.class);
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public vd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return vd.d(layoutInflater, viewGroup, false);
    }
}
