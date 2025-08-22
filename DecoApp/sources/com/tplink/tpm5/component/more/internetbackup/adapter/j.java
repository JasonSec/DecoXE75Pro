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
import com.tplink.tpm5.util.extensions.b;
import ih.a;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class j extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f63194a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f63195b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f63196c;

    /* renamed from: d  reason: collision with root package name */
    private c f63197d;

    /* access modifiers changed from: private */
    public /* synthetic */ void h(a aVar, int i10, View view) {
        if (this.f63197d == null) {
            this.f63197d = new c();
        }
        if (!this.f63197d.b(d.b("com/tplink/tpm5/component/more/internetbackup/adapter/SelectClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (this.f63195b.contains(aVar)) {
                this.f63195b.remove(aVar);
            } else {
                this.f63195b.add(aVar);
            }
            notifyItemChanged(i10);
            View.OnClickListener onClickListener = this.f63196c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int f() {
        return this.f63195b.size();
    }

    public List<a> g() {
        return this.f63195b;
    }

    public int getItemCount() {
        return this.f63194a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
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
        a aVar = this.f63194a.get(i10);
        eVar.T().setActionChecked(this.f63195b.contains(aVar));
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
            str = b.n(new ClientBean(aVar.getName(), aVar.j()), eVar.T().getContext());
        }
        tPTwoLineItemView.setTitleText(str);
        eVar.T().setContentText(aVar.h());
        eVar.T().setOnClickListener(new i(this, aVar, i10));
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        S.T().getActionCheckbox().setClickable(false);
        return S;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f63196c = onClickListener;
    }

    public void l(List<a> list) {
        if (list != null) {
            this.f63194a.addAll(list);
            notifyDataSetChanged();
        }
    }
}
