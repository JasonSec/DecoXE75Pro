package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.utils.a;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class b1 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<g.a> f72203a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f72204b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f72205c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f72206d;

    /* access modifiers changed from: private */
    public /* synthetic */ void g(c cVar, g.a aVar, View view) {
        if (this.f72206d == null) {
            this.f72206d = new sb.c();
        }
        if (!this.f72206d.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientOwnerProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            l(cVar.T().I() ? "" : aVar.d());
            View.OnClickListener onClickListener = this.f72204b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void j(c cVar, g.a aVar) {
        Context context = cVar.f13134a.getContext();
        if (aVar != null) {
            ((k) ((k) (aVar.c() != null ? com.bumptech.glide.c.E(context).f(new File(aVar.c())) : aVar.a() != null ? com.bumptech.glide.c.E(context).p(Integer.valueOf(a.i(aVar.a()))) : com.bumptech.glide.c.E(context).p(Integer.valueOf(a.i("default")))).z0(com.tplink.libtputility.platform.a.b(context, 50.0f))).k()).u1(cVar.T().getStartIcon());
        }
    }

    public String f() {
        return this.f72205c;
    }

    public int getItemCount() {
        return this.f72203a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        g.a aVar = this.f72203a.get(i10);
        if (aVar != null) {
            cVar.T().setTitleText(aVar.e());
            boolean z10 = false;
            cVar.T().getStartIcon().setVisibility(0);
            j(cVar, aVar);
            cVar.T().setActionChecked(aVar.d().equals(this.f72205c));
            cVar.T().getActionRadio().setClickable(false);
            cVar.T().setTag(aVar.d());
            cVar.T().setOnClickListener(new a1(this, cVar, aVar));
            TPListItemViewHelper itemViewHelper = cVar.T().getItemViewHelper();
            if (i10 != this.f72203a.size() - 1) {
                z10 = true;
            }
            itemViewHelper.R(z10);
        }
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f72204b = onClickListener;
    }

    public void l(String str) {
        this.f72205c = str;
        notifyDataSetChanged();
    }

    public void m(List<g.a> list) {
        this.f72203a.clear();
        this.f72203a.addAll(list);
        notifyDataSetChanged();
    }
}
