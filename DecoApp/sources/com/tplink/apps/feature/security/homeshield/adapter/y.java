package com.tplink.apps.feature.security.homeshield.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;

public class y extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f39224a;

    public y(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.f39224a = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        cVar.T().getStartIcon().setVisibility(0);
        cVar.T().getStartIcon().setImageResource(c.f.mp_shape_circle_color_error);
        cVar.T().getStartIcon().setImportantForAccessibility(2);
        cVar.T().setTitleText(this.f39224a.get(i10));
        cVar.T().K(false);
    }

    @NonNull
    /* renamed from: f */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public int getItemCount() {
        return this.f39224a.size();
    }
}
