package com.tplink.tpm5.component.more.wan.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import java.util.List;
import java.util.Objects;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private EnumWanConnectType f70339a;

    /* renamed from: b  reason: collision with root package name */
    private final List<EnumWanConnectType> f70340b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f70341c;

    public b(List<EnumWanConnectType> list, EnumWanConnectType enumWanConnectType) {
        this.f70340b = list;
        this.f70339a = enumWanConnectType;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        EnumWanConnectType enumWanConnectType = this.f70340b.get(i10);
        cVar.T().setTag(enumWanConnectType);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setOnClickListener(this.f70341c);
        int e10 = com.tplink.tpm5.component.more.wan.b.e(enumWanConnectType);
        if (e10 != -1) {
            cVar.T().getTitle().setText(e10);
        }
        cVar.T().setActionChecked(Objects.equals(enumWanConnectType, this.f70339a));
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
        this.f70341c = onClickListener;
    }

    public int getItemCount() {
        List<EnumWanConnectType> list = this.f70340b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(EnumWanConnectType enumWanConnectType) {
        this.f70339a = enumWanConnectType;
        notifyDataSetChanged();
    }
}
