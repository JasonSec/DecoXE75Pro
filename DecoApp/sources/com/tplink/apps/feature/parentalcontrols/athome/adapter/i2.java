package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import g8.l0;
import g8.r0;
import g8.t0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;

public class i2 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ProfileInsightWebsite> f35858a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35859b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f35860c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private n<Boolean, Boolean> f35861d = new n<>(Boolean.TRUE, Boolean.FALSE);

    /* renamed from: e  reason: collision with root package name */
    private SpannableString f35862e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f35863f;

    static class a extends RecyclerView.a0 {
        t0 I;

        public a(@NotNull @NonNull View view) {
            super(view);
            this.I = t0.a(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f35864a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f35865b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f35866c = 2;
    }

    static class c extends RecyclerView.a0 {
        r0 I;

        public c(@NonNull View view) {
            super(view);
            this.I = r0.a(view);
        }
    }

    static class d extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l0 I;

        public d(@NotNull @NonNull View view) {
            super(view);
            this.I = l0.a(view);
        }
    }

    private String i(int i10) {
        return i10 == 0 ? "--" : String.valueOf(i10);
    }

    private SpannableString j(Context context, int i10, String str, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, i10, str, "sans-serif", e7.c.d(context, 12), i11);
    }

    private void k(a aVar) {
        Context context = aVar.I.f47625b.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_blank_view_label_padding);
        ((TextView) aVar.I.f47625b.findViewById(b.h.tv_label)).setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_30));
    }

    private void l(c cVar) {
        Context context = cVar.I.f47557b.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.I.f47557b.getLayoutParams();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_card_view_tip_spacing);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_4);
        marginLayoutParams.setMargins(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, 0);
        cVar.I.f47557b.setLayoutParams(marginLayoutParams);
        cVar.I.f47557b.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(d dVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f35863f == null) {
            this.f35863f = new sb.c();
        }
        if (!this.f35863f.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlInsightUrlAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f35859b) != null) {
            onClickListener.onClick(dVar.I.f47392d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f35863f == null) {
            this.f35863f = new sb.c();
        }
        if (!this.f35863f.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlInsightUrlAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f35859b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String p(d dVar, Context context) {
        return dVar.I.f47392d.getVisibility() == 0 ? context.getString(c.h.mp_hs_parent_control_activate_to_edit) : "";
    }

    private void q(@NotNull @NonNull d dVar, int i10) {
        Context context = dVar.I.getRoot().getContext();
        ProfileInsightWebsite profileInsightWebsite = this.f35858a.get(i10);
        dVar.I.f47395g.setText(profileInsightWebsite.getUrl());
        dVar.I.f47390b.setText(j(context, profileInsightWebsite.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, i(profileInsightWebsite.getCount()), c.b.parent_control_websites_count));
        if (((Boolean) this.f35861d.f9452a).booleanValue()) {
            dVar.I.f47390b.append("   ");
            dVar.I.f47390b.append(j(context, profileInsightWebsite.getSpendTime() == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, i(profileInsightWebsite.getSpendTime()), c.b.parent_control_websites_time));
        }
        int i11 = 8;
        if (!((Boolean) this.f35861d.f9453b).booleanValue() || this.f35860c.isEmpty() || !this.f35860c.contains(profileInsightWebsite.getUrl())) {
            dVar.I.f47394f.setVisibility(8);
        } else {
            dVar.I.f47394f.setVisibility(0);
            TextViewCompat.E(dVar.I.f47394f, b.p.Widget_TPDesign_TextView_Secondary_Body1);
            dVar.I.f47394f.setBackgroundResource(c.f.mp_shape_rect_bg_label);
            dVar.I.f47394f.setText(c.h.family_care_owner_blocked);
        }
        dVar.I.f47392d.setVisibility(((Boolean) this.f35861d.f9453b).booleanValue() ? 0 : 8);
        MaterialDivider materialDivider = dVar.I.f47391c;
        if (i10 != getItemCount() - 1) {
            i11 = 0;
        }
        materialDivider.setVisibility(i11);
        dVar.I.f47393e.setVisibility(0);
        dVar.I.f47393e.setText(String.valueOf(i10 + 1));
        dVar.I.f47392d.setTag(profileInsightWebsite.getUrl());
        if (!g.q(context) || dVar.I.f47392d.getVisibility() != 0) {
            dVar.I.f47392d.setOnClickListener(new f2(this));
            dVar.I.f47392d.setClickable(true);
        } else {
            dVar.I.getRoot().setOnClickListener(new e2(this, dVar));
            dVar.I.f47392d.setClickable(false);
        }
        if (((Boolean) this.f35861d.f9453b).booleanValue()) {
            b7.a.o(dVar, i10, getItemCount(), 0);
        }
        g.g(dVar.f13134a).r(new g2(context, i10, dVar)).h(new h2(dVar, context));
    }

    public int getItemCount() {
        if (this.f35858a.isEmpty()) {
            return 1;
        }
        return Math.min(5, this.f35858a.size()) + (((Boolean) this.f35861d.f9453b).booleanValue() ? 1 : 0);
    }

    public int getItemViewType(int i10) {
        if (this.f35858a.isEmpty()) {
            return 0;
        }
        return (!((Boolean) this.f35861d.f9453b).booleanValue() || i10 != getItemCount() - 1) ? 1 : 2;
    }

    public void onBindViewHolder(@NotNull @NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 1) {
            q((d) a0Var, i10);
        } else if (a0Var.o() == 2) {
            c cVar = (c) a0Var;
            if (((Boolean) this.f35861d.f9453b).booleanValue()) {
                cVar.I.f47557b.setText(this.f35862e);
            }
        }
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.layout_family_care_empty, viewGroup, false));
            k(aVar);
            return aVar;
        } else if (i10 != 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_websites, viewGroup, false));
        } else {
            c cVar = new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_text_tips, viewGroup, false));
            l(cVar);
            return cVar;
        }
    }

    public void r(List<String> list) {
        this.f35860c.clear();
        if (list != null) {
            this.f35860c.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void s(View.OnClickListener onClickListener) {
        this.f35859b = onClickListener;
    }

    public void t(SpannableString spannableString) {
        this.f35862e = spannableString;
    }

    public void u(List<ProfileInsightWebsite> list, n<Boolean, Boolean> nVar) {
        this.f35858a.clear();
        this.f35861d = nVar;
        if (list != null) {
            this.f35858a.addAll(list);
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.y(this.f35858a);
        }
        notifyDataSetChanged();
    }
}
