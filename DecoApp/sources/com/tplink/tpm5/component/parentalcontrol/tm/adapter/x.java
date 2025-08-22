package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.WebsiteOnlineTime;
import g8.l0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class x extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<WebsiteOnlineTime> f75756a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f75757b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f75758c = false;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f75759d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private boolean f75760e = false;

    /* renamed from: f  reason: collision with root package name */
    private c f75761f;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l0 I;

        public a(@NotNull @NonNull View view) {
            super(view);
            this.I = l0.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f75761f == null) {
            this.f75761f = new c();
        }
        if (!this.f75761f.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlTMInsightsWebsiteAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f75757b) != null) {
            onClickListener.onClick(aVar.I.f47392d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f75761f == null) {
            this.f75761f = new c();
        }
        if (!this.f75761f.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlTMInsightsWebsiteAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f75757b) != null) {
            onClickListener.onClick(view);
        }
    }

    private void k(@NotNull @NonNull a aVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        Context context = aVar.I.getRoot().getContext();
        WebsiteOnlineTime websiteOnlineTime = this.f75756a.get(i10);
        aVar.I.f47393e.setVisibility(this.f75758c ? 8 : 0);
        aVar.I.f47393e.setText(String.valueOf(i10 + 1));
        aVar.I.f47392d.setVisibility(this.f75758c ? 8 : 0);
        aVar.I.f47395g.setText(websiteOnlineTime.getWebsite());
        aVar.I.f47391c.setVisibility(i10 == this.f75756a.size() + -1 ? 8 : 0);
        aVar.I.f47390b.setText(jk.a.a0(context, websiteOnlineTime.getOnlineTime()));
        if (this.f75758c || !this.f75760e || !this.f75759d.contains(websiteOnlineTime.getWebsite())) {
            aVar.I.f47394f.setVisibility(8);
        } else {
            aVar.I.f47394f.setVisibility(0);
            aVar.I.f47394f.setText(R.string.family_care_owner_blocked);
        }
        aVar.I.f47392d.setTag(websiteOnlineTime.getWebsite());
        if (g.q(context)) {
            view = aVar.I.getRoot();
            onClickListener = new u(this, aVar);
        } else {
            view = aVar.I.f47392d;
            onClickListener = new v(this);
        }
        view.setOnClickListener(onClickListener);
        g.g(aVar.I.getRoot()).g().r(new w(context, i10, websiteOnlineTime, aVar));
    }

    public int getItemCount() {
        return Math.min(10, this.f75756a.size());
    }

    public void l(List<String> list) {
        this.f75760e = true;
        this.f75759d.clear();
        this.f75759d.addAll(list);
        notifyDataSetChanged();
    }

    public void m(View.OnClickListener onClickListener) {
        this.f75757b = onClickListener;
    }

    public void n(List<WebsiteOnlineTime> list, boolean z10) {
        if (list != null) {
            this.f75756a.clear();
            this.f75756a.addAll(list);
        } else {
            this.f75756a = new ArrayList();
        }
        this.f75758c = z10;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull @NonNull RecyclerView.a0 a0Var, int i10) {
        k((a) a0Var, i10);
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parent_control_websites, viewGroup, false));
    }
}
