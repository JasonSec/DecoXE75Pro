package com.tplink.tpm5.component.quicksetup.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class d1 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f76337a;

    /* renamed from: b  reason: collision with root package name */
    private int f76338b = 0;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f76339c;

    public d1(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.f76337a = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(int i10, View view) {
        if (this.f76339c == null) {
            this.f76339c = new sb.c();
        }
        if (!this.f76339c.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshVlanModeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f76338b = i10;
            notifyDataSetChanged();
        }
    }

    public int f() {
        return this.f76338b;
    }

    public int getItemCount() {
        return this.f76337a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        cVar.T().setTitleText(this.f76337a.get(i10));
        boolean z10 = true;
        cVar.T().setActionChecked(this.f76338b == i10);
        cVar.T().getActionRadio().setClickable(false);
        TPSingleLineItemView T = cVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setOnClickListener(new c1(this, i10));
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (int i10 = 0; i10 < this.f76337a.size(); i10++) {
                if (this.f76337a.get(i10).equals(str)) {
                    this.f76338b = i10;
                }
            }
            notifyDataSetChanged();
        }
    }
}
