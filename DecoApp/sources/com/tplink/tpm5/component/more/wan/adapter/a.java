package com.tplink.tpm5.component.more.wan.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import java.util.Objects;

public class a extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private int f70335a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f70336b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f70337c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f70338d;

    public a(Context context, List<Integer> list, int i10) {
        this.f70337c = list;
        this.f70336b = context;
        this.f70335a = i10;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        int intValue = this.f70337c.get(i10).intValue();
        cVar.T().setTag(Integer.valueOf(intValue));
        cVar.T().setOnClickListener(this.f70338d);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(this.f70336b.getString(intValue));
        cVar.T().setActionChecked(Objects.equals(Integer.valueOf(intValue), Integer.valueOf(this.f70335a)));
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void g(View.OnClickListener onClickListener) {
        this.f70338d = onClickListener;
    }

    public int getItemCount() {
        List<Integer> list = this.f70337c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(int i10) {
        this.f70335a = i10;
        notifyDataSetChanged();
    }
}
