package com.tplink.tpm5.component.more.report.tm.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.repository.bo.AppWebsiteBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ForbiddenAppWebsiteBean;
import gk.xg;
import java.util.List;
import sb.d;

public class h extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f64475a;

    /* renamed from: b  reason: collision with root package name */
    private List<AppWebsiteBean> f64476b;

    /* renamed from: c  reason: collision with root package name */
    private List<ForbiddenAppWebsiteBean> f64477c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f64478d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f64479e;

    static class a extends RecyclerView.a0 {
        a(@NonNull View view) {
            super(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f64480a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f64481b = 2;
    }

    static class c extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final xg I;

        public c(@NonNull View view) {
            super(view);
            this.I = xg.a(view);
        }
    }

    public h(boolean z10) {
        this.f64475a = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(c cVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f64479e == null) {
            this.f64479e = new sb.c();
        }
        if (!this.f64479e.b(d.b("com/tplink/tpm5/component/more/report/tm/adapter/ParentalControlWebAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f64478d) != null) {
            onClickListener.onClick(cVar.I.f86433b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f64479e == null) {
            this.f64479e = new sb.c();
        }
        if (!this.f64479e.b(d.b("com/tplink/tpm5/component/more/report/tm/adapter/ParentalControlWebAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f64478d) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        if (this.f64475a) {
            List<ForbiddenAppWebsiteBean> list = this.f64477c;
            if (list == null || list.isEmpty()) {
                return 1;
            }
            return this.f64477c.size();
        }
        List<AppWebsiteBean> list2 = this.f64476b;
        if (list2 == null || list2.isEmpty()) {
            return 1;
        }
        return this.f64476b.size();
    }

    public int getItemViewType(int i10) {
        if (this.f64475a) {
            List<ForbiddenAppWebsiteBean> list = this.f64477c;
            return (list == null || list.isEmpty()) ? 2 : 1;
        }
        List<AppWebsiteBean> list2 = this.f64476b;
        return (list2 == null || list2.isEmpty()) ? 2 : 1;
    }

    public void k(List<AppWebsiteBean> list, List<ForbiddenAppWebsiteBean> list2) {
        this.f64476b = list;
        this.f64477c = list2;
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f64478d = onClickListener;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        Object obj;
        ImageView imageView;
        View.OnClickListener onClickListener;
        View view;
        if (a0Var.o() == 1) {
            c cVar = (c) a0Var;
            cVar.I.f86434c.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
            if (!this.f64475a) {
                cVar.I.f86435d.setText(String.valueOf(i10 + 1));
                cVar.I.f86436e.setText(this.f64476b.get(i10).getUrl());
                imageView = cVar.I.f86433b;
                obj = this.f64476b.get(i10);
            } else {
                cVar.I.f86435d.setText(String.valueOf(i10 + 1));
                cVar.I.f86436e.setText(this.f64477c.get(i10).getUrl());
                imageView = cVar.I.f86433b;
                obj = this.f64477c.get(i10).getUrl();
            }
            imageView.setTag(obj);
            if (g.q(cVar.I.getRoot().getContext())) {
                view = cVar.I.getRoot();
                onClickListener = new e(this, cVar);
            } else {
                view = cVar.I.f86433b;
                onClickListener = new f(this);
            }
            view.setOnClickListener(onClickListener);
            g.g(cVar.I.getRoot()).r(new g(cVar, i10)).g();
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_report_tm_parental_control_web, viewGroup, false)) : new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_family_care_empty_view, viewGroup, false));
    }
}
