package com.tplink.tpm5.component.more.location.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.xf;
import java.util.List;

public class a extends RecyclerView.Adapter<C0480a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f63709a;

    /* renamed from: com.tplink.tpm5.component.more.location.adapter.a$a  reason: collision with other inner class name */
    static class C0480a extends RecyclerView.a0 {
        xf I;

        public C0480a(@NonNull View view) {
            super(view);
            this.I = xf.a(view);
        }
    }

    public a(List<Integer> list) {
        this.f63709a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull C0480a aVar, int i10) {
        aVar.I.f86431b.setImageResource(this.f63709a.get(i10).intValue());
    }

    @NonNull
    /* renamed from: f */
    public C0480a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0480a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_location_guide, viewGroup, false));
    }

    public int getItemCount() {
        List<Integer> list = this.f63709a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
