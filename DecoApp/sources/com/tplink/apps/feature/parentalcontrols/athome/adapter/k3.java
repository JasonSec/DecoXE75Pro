package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class k3 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f35898a = false;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f35899b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35900c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f35901d;

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f35901d == null) {
            this.f35901d = new sb.c();
        }
        if (!this.f35901d.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlWebsiteListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f35900c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        View.OnClickListener onClickListener;
        if (this.f35901d == null) {
            this.f35901d = new sb.c();
        }
        if (!this.f35901d.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlWebsiteListAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f35900c) != null) {
            onClickListener.onClick(view);
        }
    }

    public void g(String str) {
        if (this.f35899b == null) {
            this.f35899b = new ArrayList();
        }
        this.f35899b.add(0, str);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<String> list = this.f35899b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<String> h() {
        return this.f35899b;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        View view;
        String str = this.f35899b.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().getTitle().setMaxLines(2);
        cVar.T().getTitle().setEllipsize(TextUtils.TruncateAt.END);
        boolean z10 = false;
        cVar.T().getEndIcon().setVisibility(0);
        cVar.T().getEndIcon().setImageResource(c.f.mp_svg_nav_more_secondary);
        TPListItemViewHelper itemViewHelper = cVar.T().getItemViewHelper();
        if (i10 != this.f35899b.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        if (g.q(cVar.T().getContext())) {
            cVar.T().setTag(str);
            cVar.T().setOnClickListener(new i3(this));
            view = cVar.T();
        } else {
            cVar.T().getEndIcon().setTag(str);
            cVar.T().getEndIcon().setOnClickListener(new j3(this));
            view = cVar.T().getEndIcon();
        }
        view.setClickable(!this.f35898a);
    }

    @NotNull
    @NonNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void m(boolean z10) {
        this.f35898a = z10;
        notifyDataSetChanged();
    }

    public void n(View.OnClickListener onClickListener) {
        this.f35900c = onClickListener;
    }

    public void o(List<String> list) {
        this.f35899b = list;
        notifyDataSetChanged();
    }
}
