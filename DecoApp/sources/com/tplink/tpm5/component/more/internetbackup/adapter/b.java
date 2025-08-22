package com.tplink.tpm5.component.more.internetbackup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import ih.a;
import java.util.ArrayList;
import java.util.List;

public class b extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f63173a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f63174b;

    /* access modifiers changed from: private */
    public /* synthetic */ boolean g(View view) {
        View.OnClickListener onClickListener = this.f63174b;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(view);
        return true;
    }

    public List<String> f() {
        ArrayList arrayList = new ArrayList();
        for (a h10 : this.f63173a) {
            arrayList.add(h10.h());
        }
        return arrayList;
    }

    public int getItemCount() {
        return this.f63173a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        a aVar = this.f63173a.get(i10);
        if (aVar.e() != null) {
            ExtensionsKt.h0(aVar.e(), aVar.c(), eVar.T());
            ExtensionsKt.i0(aVar.e(), eVar);
            if (!aVar.l() || !ExtensionsKt.C(eVar.T().getContext(), aVar.h(), aVar.g())) {
                eVar.T().setLabelText((String) null);
            } else {
                eVar.T().setLabelText((int) R.string.common_me);
            }
        } else {
            eVar.T().setStartIcon(aVar.c());
        }
        if (aVar.k()) {
            tPTwoLineItemView = eVar.T();
            str = aVar.getName();
        } else {
            tPTwoLineItemView = eVar.T();
            str = com.tplink.tpm5.util.extensions.b.n(new ClientBean(aVar.getName(), aVar.j()), eVar.T().getContext());
        }
        tPTwoLineItemView.setTitleText(str);
        eVar.T().setContentText(aVar.h());
        eVar.T().setTag(aVar);
        eVar.T().setOnLongClickListener(new a(this));
    }

    @NonNull
    /* renamed from: i */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void j(a aVar) {
        notifyItemRemoved(this.f63173a.indexOf(aVar));
        this.f63173a.remove(aVar);
        notifyItemChanged(0);
        notifyItemChanged(this.f63173a.size() - 1);
    }

    public void k(View.OnClickListener onClickListener) {
        this.f63174b = onClickListener;
    }

    public void l(List<a> list) {
        if (list != null) {
            this.f63173a.clear();
            this.f63173a.addAll(list);
            notifyDataSetChanged();
        }
    }
}
