package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import g8.q0;
import sb.c;
import sb.d;

public class k2 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f35896a;

    /* renamed from: b  reason: collision with root package name */
    private c f35897b;

    static class a extends RecyclerView.a0 {
        q0 I;

        public a(q0 q0Var) {
            super(q0Var.getRoot());
            this.I = q0Var;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f35897b == null) {
            this.f35897b = new c();
        }
        if (!this.f35897b.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlRandomGuideTipAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f35896a) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f47516c.setOnClickListener(new j2(this));
    }

    public int getItemCount() {
        return 1;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        q0 d10 = q0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.f47516c.getTitle().setMaxLines(Integer.MAX_VALUE);
        return new a(d10);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f35896a = onClickListener;
    }
}
