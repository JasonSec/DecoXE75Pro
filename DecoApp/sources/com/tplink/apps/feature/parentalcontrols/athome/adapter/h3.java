package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileInsightWebsitesBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import g8.l0;
import g8.t0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.d;

public class h3 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ProfileInsightWebsitesBean> f35841a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private boolean f35842b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f35843c = true;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f35844d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f35845e;

    static class a extends RecyclerView.a0 {
        t0 I;

        public a(@NotNull @NonNull View view) {
            super(view);
            this.I = t0.a(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f35846a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f35847b = 1;
    }

    static class c extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l0 I;

        public c(@NotNull @NonNull View view) {
            super(view);
            this.I = l0.a(view);
        }
    }

    private String g(int i10) {
        return i10 == 0 ? "--" : String.valueOf(i10);
    }

    private SpannableString h(Context context, String str) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, c.k.common_placeholder_format, str, "sans-serif", e7.c.d(context, 14), b.e.tpds_color_text_color_secondary);
    }

    private SpannableString i(Context context, int i10, String str, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, i10, str, "sans-serif", e7.c.d(context, 12), i11);
    }

    private void j(a aVar) {
        Context context = aVar.I.f47625b.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_blank_view_label_padding);
        ((TextView) aVar.I.f47625b.findViewById(b.h.tv_label)).setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_30));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        View.OnClickListener onClickListener;
        if (this.f35845e == null) {
            this.f35845e = new sb.c();
        }
        if (!this.f35845e.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlVisitWebsiteAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f35844d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(ProfileInsightWebsitesBean profileInsightWebsitesBean, Context context, int i10, c cVar) {
        String str;
        if (profileInsightWebsitesBean.getWebsites().size() == 1) {
            str = context.getString(c.h.mp_hs_parent_control_insights_website_subsite_label, new Object[]{String.valueOf(profileInsightWebsitesBean.getWebsites().size())});
        } else {
            str = context.getString(c.h.mp_hs_parent_control_insights_website_subsites_label, new Object[]{String.valueOf(profileInsightWebsitesBean.getWebsites().size())});
        }
        return g.s(context.getString(c.h.mp_hs_parent_control_insights_ranked_number, new Object[]{String.valueOf(i10 + 1)}), profileInsightWebsitesBean.getUrl(), str, context.getString(c.h.mp_hs_parent_control_insights_website_visited_label), cVar.I.f47390b.getText().toString());
    }

    private void m(@NotNull @NonNull c cVar, int i10) {
        Context context = cVar.I.getRoot().getContext();
        ProfileInsightWebsitesBean profileInsightWebsitesBean = this.f35841a.get(i10);
        cVar.I.f47395g.setText(profileInsightWebsitesBean.getUrl());
        cVar.I.f47395g.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        cVar.I.f47395g.append(h(context, context.getString(c.h.common_str_with_parenthesis, new Object[]{String.valueOf(profileInsightWebsitesBean.getWebsites().size())})));
        cVar.I.f47390b.setText(i(context, profileInsightWebsitesBean.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, g(profileInsightWebsitesBean.getCount()), c.b.parent_control_websites_count));
        cVar.I.f47392d.setVisibility(8);
        cVar.I.f47391c.setVisibility(i10 == getItemCount() - 1 ? 8 : 0);
        if (this.f35842b) {
            if (this.f35843c && !profileInsightWebsitesBean.isRootUrl()) {
                cVar.I.f47390b.append("   ");
                cVar.I.f47390b.append(i(context, profileInsightWebsitesBean.getSpendTime() == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, g(profileInsightWebsitesBean.getSpendTime()), c.b.parent_control_websites_time));
            }
            cVar.I.f47393e.setVisibility(0);
            cVar.I.f47393e.setText(String.valueOf(i10 + 1));
        } else {
            cVar.I.f47393e.setVisibility(8);
        }
        cVar.I.f47392d.setTag(profileInsightWebsitesBean.getUrl());
        cVar.I.f47392d.setOnClickListener(new f3(this));
        g.g(cVar.f13134a).r(new g3(profileInsightWebsitesBean, context, i10, cVar));
    }

    public int getItemCount() {
        return Math.min(5, Math.max(this.f35841a.size(), 1));
    }

    public int getItemViewType(int i10) {
        return this.f35841a.size() == 0 ? 0 : 1;
    }

    public void n(View.OnClickListener onClickListener) {
        this.f35844d = onClickListener;
    }

    public void o(List<ProfileInsightWebsitesBean> list, boolean z10, boolean z11) {
        this.f35841a.clear();
        if (list != null) {
            this.f35841a.addAll(list);
        }
        this.f35843c = z11;
        this.f35842b = z10;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull @NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 1) {
            m((c) a0Var, i10);
        }
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        if (i10 != 0) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_websites, viewGroup, false));
        }
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.layout_family_care_empty, viewGroup, false));
        j(aVar);
        return aVar;
    }
}
