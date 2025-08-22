package com.tplink.tpm5.component.dashboard.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import gk.fg;

public class g extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f60700a;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final fg I;

        public a(fg fgVar) {
            super(fgVar.getRoot());
            this.I = fgVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f81894b.setOnClickListener(this.f60700a);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(fg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(View.OnClickListener onClickListener) {
        this.f60700a = onClickListener;
    }

    public int getItemCount() {
        return 1;
    }
}
