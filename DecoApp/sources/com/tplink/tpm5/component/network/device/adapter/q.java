package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.jf;
import java.util.ArrayList;
import java.util.List;
import lj.d;

public class q extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f73257a;

    static class a extends RecyclerView.a0 {
        jf I;

        public a(jf jfVar) {
            super(jfVar.getRoot());
            this.I = jfVar;
        }
    }

    public q(List<d> list) {
        ArrayList arrayList = new ArrayList();
        this.f73257a = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        d dVar = this.f73257a.get(i10);
        aVar.I.getRoot().setTitleText(dVar.b());
        aVar.I.getRoot().setContentText(dVar.a().isEmpty() ? aVar.f13134a.getContext().getString(R.string.common_no_info) : dVar.a());
        TPTwoLineItemView b10 = aVar.I.getRoot();
        boolean z10 = true;
        if (i10 == this.f73257a.size() - 1) {
            z10 = false;
        }
        b10.K(z10);
        ExtensionsKt.U(aVar, i10, getItemCount(), 0);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(jf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return this.f73257a.size();
    }
}
