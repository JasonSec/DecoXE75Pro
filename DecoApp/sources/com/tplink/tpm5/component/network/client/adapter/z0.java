package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.af;
import ik.b;
import java.util.Collections;
import java.util.List;
import kj.f;

public class z0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<f> f72436a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f72437b;

    /* renamed from: c  reason: collision with root package name */
    private Context f72438c;

    static class a extends RecyclerView.a0 {
        af I;

        public a(@NonNull View view) {
            super(view);
            this.I = af.a(view);
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        f fVar = this.f72436a.get(i10);
        aVar.I.f80539d.setCardBackgroundColor(b.c(this.f72438c, fVar.a()));
        aVar.I.f80538c.setTextColor(b.c(this.f72438c, fVar.d()));
        aVar.I.f80538c.setText(fVar.f());
        aVar.I.f80537b.setText(fVar.b());
        aVar.I.f80540e.setImageResource(fVar.e());
        aVar.I.f80540e.setImageTintList(b.d(this.f72438c, fVar.d()));
        aVar.f13134a.setTag(fVar);
        aVar.f13134a.setOnClickListener(this.f72437b);
        b7.a.o(aVar, 0, 1, 0);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f72438c = viewGroup.getContext();
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_client_network_card, viewGroup, false));
    }

    public void g(View.OnClickListener onClickListener) {
        this.f72437b = onClickListener;
    }

    public int getItemCount() {
        List<f> list = this.f72436a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(List<f> list) {
        this.f72436a = list;
        notifyDataSetChanged();
    }
}
