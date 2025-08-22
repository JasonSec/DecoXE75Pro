package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f74275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.a0 f74276b;

    public /* synthetic */ b(g gVar, RecyclerView.a0 a0Var) {
        this.f74275a = gVar;
        this.f74276b = a0Var;
    }

    public final void onClick(View view) {
        this.f74275a.n(this.f74276b, view);
    }
}
