package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccelerateAdapter f38325a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.a0 f38326b;

    public /* synthetic */ b(ClientAccelerateAdapter clientAccelerateAdapter, RecyclerView.a0 a0Var) {
        this.f38325a = clientAccelerateAdapter;
        this.f38326b = a0Var;
    }

    public final void onClick(View view) {
        ClientAccelerateAdapter.m(this.f38325a, this.f38326b, view);
    }
}
