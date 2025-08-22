package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ff;

public class k extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f73241a = true;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f73242b;

    static class a extends RecyclerView.a0 {
        ff I;

        a(ff ffVar) {
            super(ffVar.getRoot());
            this.I = ffVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.f13134a.setOnClickListener(this.f73242b);
        ExtensionsKt.g0(aVar, this.f73241a);
        RecyclerView.m mVar = (RecyclerView.m) aVar.f13134a.getLayoutParams();
        int dimensionPixelOffset = aVar.f13134a.getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
        mVar.setMargins(dimensionPixelOffset, this.f73241a ? dimensionPixelOffset : 0, dimensionPixelOffset, 0);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(ff.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(boolean z10) {
        this.f73241a = z10;
        notifyItemChanged(0);
    }

    public int getItemCount() {
        return 1;
    }

    public void h(View.OnClickListener onClickListener) {
        this.f73242b = onClickListener;
    }
}
