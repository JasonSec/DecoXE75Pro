package com.tplink.tpm5.component.more.avs.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.pe;
import java.util.List;

public class g extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f61228a;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final pe I;

        public a(@NonNull View view) {
            super(view);
            this.I = pe.a(view);
        }
    }

    public g(List<String> list) {
        this.f61228a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f84443b.setText(this.f61228a.get(i10));
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_avs_example_content, viewGroup, false));
    }

    public int getItemCount() {
        List<String> list = this.f61228a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
