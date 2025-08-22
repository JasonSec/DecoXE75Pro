package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.ag;
import java.util.List;

public class p0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f76416a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f76417b;

    public static class a extends RecyclerView.a0 {
        ag I;

        public a(@NonNull View view) {
            super(view);
            this.I = ag.a(view);
        }
    }

    public p0(List<Integer> list, List<Integer> list2) {
        this.f76416a = list;
        this.f76417b = list2;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        aVar.I.f80544d.setText(this.f76417b.get(i10).intValue());
        aVar.I.f80543c.setImageResource(this.f76416a.get(i10).intValue());
        if (i10 == 0) {
            aVar.I.f80547g.setVisibility(0);
            textView = aVar.I.f80545e;
        } else {
            if (i10 == 3) {
                textView = aVar.I.f80546f;
            }
            View view = aVar.f13134a;
            view.setContentDescription(view.getContext().getString(this.f76417b.get(i10).intValue()));
        }
        textView.setVisibility(0);
        View view2 = aVar.f13134a;
        view2.setContentDescription(view2.getContext().getString(this.f76417b.get(i10).intValue()));
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_mesh_set_fap_guide, viewGroup, false));
    }

    public int getItemCount() {
        List<Integer> list = this.f76416a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
