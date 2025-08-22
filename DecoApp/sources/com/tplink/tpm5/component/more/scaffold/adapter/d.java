package com.tplink.tpm5.component.more.scaffold.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.Collections;
import java.util.List;
import nk.b;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<MoreFunctionComponent> f64739a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f64740b;

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        MoreFunctionComponent moreFunctionComponent = this.f64739a.get(i10);
        int descriptionResource = moreFunctionComponent.getDescriptionResource();
        if (descriptionResource == -1) {
            cVar.T().getTitle().setText("");
        } else {
            cVar.T().getTitle().setText(descriptionResource);
        }
        boolean z10 = false;
        if (moreFunctionComponent.getIconResource() == -1) {
            cVar.T().getStartIcon().setVisibility(8);
        } else {
            cVar.T().getStartIcon().setVisibility(0);
            cVar.T().setStartIcon(moreFunctionComponent.getIconResource());
        }
        ExtensionsKt.U(cVar, i10, getItemCount(), 0);
        TPSingleLineItemView T = cVar.T();
        if (i10 + 1 != getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        cVar.T().setTag(moreFunctionComponent);
        cVar.T().setOnClickListener(this.f64740b);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        ExtensionsKt.n0(S.T(), Integer.valueOf(b.i(viewGroup.getContext())), (Integer) null);
        return S;
    }

    public void g(View.OnClickListener onClickListener) {
        this.f64740b = onClickListener;
    }

    public int getItemCount() {
        List<MoreFunctionComponent> list = this.f64739a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(List<MoreFunctionComponent> list) {
        this.f64739a = list;
        notifyDataSetChanged();
    }
}
