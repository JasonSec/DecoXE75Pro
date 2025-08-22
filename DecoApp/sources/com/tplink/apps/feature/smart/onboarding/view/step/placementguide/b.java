package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import java.util.List;
import y8.c1;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f41438a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f41439b;

    static class a extends RecyclerView.a0 {
        c1 I;

        public a(@NonNull View view) {
            super(view);
            this.I = c1.a(view);
        }
    }

    public b(List<Integer> list, List<Integer> list2) {
        this.f41438a = list;
        this.f41439b = list2;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f52771b.setImageResource(this.f41438a.get(i10).intValue());
        aVar.I.f52772c.setText(this.f41439b.get(i10).intValue());
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_iot_placement_guide, viewGroup, false));
    }

    public int getItemCount() {
        List<Integer> list = this.f41438a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
