package com.tplink.apps.feature.security.homeshield.adapter;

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

public class v extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f39215a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f39216b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f39217c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f39218d;

    /* access modifiers changed from: private */
    public /* synthetic */ void k(c cVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f39218d == null) {
            this.f39218d = new sb.c();
        }
        if (!this.f39218d.b(d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusWebsiteListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f39216b) != null) {
            onClickListener.onClick(cVar.T().getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        View.OnClickListener onClickListener;
        if (this.f39218d == null) {
            this.f39218d = new sb.c();
        }
        if (!this.f39218d.b(d.b("com/tplink/apps/feature/security/homeshield/adapter/AntivirusWebsiteListAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f39216b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m(View view) {
        View.OnClickListener onClickListener = this.f39216b;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean n(View view) {
        this.f39217c.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        List<String> list = this.f39215a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void i(String str) {
        if (this.f39215a == null) {
            this.f39215a = new ArrayList();
        }
        this.f39215a.add(0, str);
        notifyDataSetChanged();
    }

    public List<String> j() {
        return this.f39215a;
    }

    /* renamed from: o */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        String str = this.f39215a.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().getTitle().setMaxLines(2);
        cVar.T().getTitle().setEllipsize(TextUtils.TruncateAt.END);
        boolean z10 = false;
        cVar.T().getEndIcon().setVisibility(0);
        cVar.T().getEndIcon().setImageResource(c.f.mp_svg_nav_more_secondary);
        cVar.T().getEndIcon().setTag(str);
        if (g.q(cVar.T().getContext())) {
            view = cVar.T();
            onClickListener = new r(this, cVar);
        } else {
            view = cVar.T().getEndIcon();
            onClickListener = new s(this);
        }
        view.setOnClickListener(onClickListener);
        cVar.T().setOnLongClickListener(new t(this));
        cVar.T().setTag(str);
        if (this.f39217c != null) {
            cVar.T().setOnLongClickListener(new u(this));
        }
        TPListItemViewHelper itemViewHelper = cVar.T().getItemViewHelper();
        if (i10 != this.f39215a.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
    }

    @NotNull
    @NonNull
    /* renamed from: p */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void q(View.OnClickListener onClickListener) {
        this.f39216b = onClickListener;
    }

    public void r(View.OnLongClickListener onLongClickListener) {
        this.f39217c = onLongClickListener;
    }

    public void s(List<String> list) {
        this.f39215a = list;
        notifyDataSetChanged();
    }
}
