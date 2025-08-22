package com.tplink.tpm5.component.more.avs.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import eg.b;
import java.util.List;
import java.util.Locale;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<b> f61229a;

    /* renamed from: b  reason: collision with root package name */
    private String f61230b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f61231c;

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        cVar.T().K(i10 != this.f61229a.size() - 1);
        b bVar = this.f61229a.get(i10);
        String[] split = bVar.a().split("_");
        if (split.length >= 2) {
            cVar.T().getTitle().setText(new Locale(split[0], split[1]).getDisplayName());
        }
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getActionRadio().setChecked(bVar.a().equals(this.f61230b));
        cVar.f13134a.setTag(bVar);
        cVar.f13134a.setOnClickListener(this.f61231c);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void g(List<b> list) {
        this.f61229a = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<b> list = this.f61229a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(View.OnClickListener onClickListener) {
        this.f61231c = onClickListener;
    }

    public void i(String str) {
        this.f61230b = str;
        notifyDataSetChanged();
    }
}
