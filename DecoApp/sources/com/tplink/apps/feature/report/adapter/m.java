package com.tplink.apps.feature.report.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.report.model.WebsiteBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m8.g;
import m8.h;
import pb.b;
import sb.d;

public class m extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f38799a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f38800b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f38801c;

    /* renamed from: d  reason: collision with root package name */
    private List<WebsiteBean> f38802d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f38803e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f38804f;

    public static class a extends RecyclerView.a0 {
        g I;

        a(@NonNull View view) {
            super(view);
            this.I = g.a(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f38805a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f38806b = 1;
    }

    public static class c extends RecyclerView.a0 {
        h I;

        c(View view) {
            super(view);
            this.I = h.a(view);
        }
    }

    public m(Context context, List<WebsiteBean> list, boolean z10, boolean z11) {
        this.f38799a = context;
        this.f38800b = z10;
        this.f38801c = z11;
        n(list);
    }

    private String h(int i10) {
        return i10 == 0 ? "--" : String.valueOf(i10);
    }

    private SpannableString i(int i10, String str, int i11) {
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context context = this.f38799a;
        return H.n(context, i10, str, "sans-serif", (int) (context.getResources().getConfiguration().fontScale * 14.0f), i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(c cVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f38804f == null) {
            this.f38804f = new sb.c();
        }
        if (!this.f38804f.b(d.b("com/tplink/apps/feature/report/adapter/OwnerInsightWebsiteAdapter", "lambda$onBindWebsiteViewHolder$0", new Object[]{view})) && (onClickListener = this.f38803e) != null && this.f38801c) {
            onClickListener.onClick(cVar.I.f48714d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        View.OnClickListener onClickListener;
        if (this.f38804f == null) {
            this.f38804f = new sb.c();
        }
        if (!this.f38804f.b(d.b("com/tplink/apps/feature/report/adapter/OwnerInsightWebsiteAdapter", "lambda$onBindWebsiteViewHolder$1", new Object[]{view})) && (onClickListener = this.f38803e) != null) {
            onClickListener.onClick(view);
        }
    }

    private void m(@NonNull c cVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        String str;
        cVar.I.f48717g.setText(String.valueOf(i10 + 1));
        WebsiteBean websiteBean = this.f38802d.get(i10);
        cVar.I.f48718h.setText(websiteBean.getUrl());
        cVar.I.f48716f.setText(String.valueOf(websiteBean.getCount()));
        int i11 = 8;
        cVar.I.f48712b.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
        ImageView imageView = cVar.I.f48714d;
        if (this.f38801c) {
            i11 = 0;
        }
        imageView.setVisibility(i11);
        cVar.I.f48714d.setTag(websiteBean.getUrl());
        if (com.tplink.design.util.accessibility.g.q(this.f38799a)) {
            view = cVar.I.getRoot();
            onClickListener = new j(this, cVar);
        } else {
            view = cVar.I.f48714d;
            onClickListener = new k(this);
        }
        view.setOnClickListener(onClickListener);
        if (this.f38800b) {
            cVar.I.f48716f.setText(i(websiteBean.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, h(websiteBean.getCount()), c.C0338c.color_report_avira_purple));
            cVar.I.f48716f.append("   ");
            cVar.I.f48716f.append(i(websiteBean.getSpendTime() == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, h(websiteBean.getSpendTime()), e7.c.c(cVar.I.getRoot().getContext(), b.c.colorPrimary)));
            cVar.I.f48716f.append("   ");
            str = com.tplink.design.util.accessibility.g.s(websiteBean.getCount() == 1 ? cVar.I.getRoot().getContext().getString(c.k.home_care_time_num, new Object[]{String.valueOf(websiteBean.getCount())}) : cVar.I.getRoot().getContext().getString(c.k.home_care_times_num, new Object[]{String.valueOf(websiteBean.getCount())}), websiteBean.getCount() == 1 ? cVar.I.getRoot().getContext().getString(c.k.eco_mode_minute, new Object[]{String.valueOf(websiteBean.getSpendTime())}) : cVar.I.getRoot().getContext().getString(c.k.family_care_min_plural, new Object[]{String.valueOf(websiteBean.getSpendTime())}));
        } else {
            cVar.I.f48716f.setText(i(websiteBean.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, h(websiteBean.getCount()), e7.c.c(cVar.I.getRoot().getContext(), b.c.colorError)));
            str = websiteBean.getCount() == 1 ? cVar.I.getRoot().getContext().getString(c.k.home_care_time_num, new Object[]{String.valueOf(websiteBean.getCount())}) : cVar.I.getRoot().getContext().getString(c.k.home_care_times_num, new Object[]{String.valueOf(websiteBean.getCount())});
        }
        com.tplink.design.util.accessibility.g.g(cVar.I.getRoot()).r(new l(cVar, i10, str)).g();
    }

    public int getItemCount() {
        return Math.min(5, Math.max(this.f38802d.size(), 1));
    }

    public int getItemViewType(int i10) {
        return this.f38802d.isEmpty() ^ true ? 1 : 0;
    }

    public void n(List<WebsiteBean> list) {
        if (list != null) {
            Collections.sort(list);
            this.f38802d = list;
        } else {
            this.f38802d.clear();
        }
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f38803e = onClickListener;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 1) {
            m((c) a0Var, i10);
        } else {
            ((a) a0Var).I.f48710b.setBlankImage(c.j.mp_ill_list_empty_small);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_family_care_insight_website, viewGroup, false)) : new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_family_care_empty_view, viewGroup, false));
    }

    public void p(boolean z10) {
        this.f38801c = z10;
        notifyDataSetChanged();
    }
}
