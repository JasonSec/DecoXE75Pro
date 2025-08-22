package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import g8.a0;
import g8.r0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.d;

public class t1 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ProfileInsightWebsite> f36033a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f36034b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f36035c;

    /* renamed from: d  reason: collision with root package name */
    private SpannableString f36036d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f36037e;

    static class a extends RecyclerView.a0 {
        a0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = a0.a(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f36038a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f36039b = 1;
    }

    static class c extends RecyclerView.a0 {
        r0 I;

        public c(@NonNull View view) {
            super(view);
            this.I = r0.a(view);
        }
    }

    private String h(int i10) {
        return i10 == 0 ? "--" : String.valueOf(i10);
    }

    private SpannableString i(Context context, int i10, String str, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, i10, str, "sans-serif", e7.c.d(context, 12), i11);
    }

    private void j(c cVar) {
        Context context = cVar.I.f47557b.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.I.f47557b.getLayoutParams();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_card_view_tip_spacing);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_4);
        marginLayoutParams.setMargins(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, 0);
        cVar.I.f47557b.setLayoutParams(marginLayoutParams);
        cVar.I.f47557b.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
    }

    private boolean k() {
        return this.f36036d != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        View.OnClickListener onClickListener;
        if (this.f36037e == null) {
            this.f36037e = new sb.c();
        }
        if (!this.f36037e.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlHistoryBlockWebsiteAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f36035c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f36037e == null) {
            this.f36037e = new sb.c();
        }
        if (!this.f36037e.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlHistoryBlockWebsiteAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (onClickListener = this.f36035c) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        if (this.f36033a.isEmpty()) {
            return 0;
        }
        return k() ? this.f36033a.size() + 1 : this.f36033a.size();
    }

    public int getItemViewType(int i10) {
        return (!k() || i10 != this.f36033a.size()) ? 0 : 1;
    }

    public void o(List<String> list) {
        this.f36034b.clear();
        if (list != null) {
            this.f36034b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 0) {
            ProfileInsightWebsite profileInsightWebsite = this.f36033a.get(i10);
            TPTwoLineItemView b10 = ((a) a0Var).I.getRoot();
            Context context = b10.getContext();
            b10.setTitleText(profileInsightWebsite.getUrl());
            b10.getEndIcon().setVisibility(0);
            b10.getEndIcon().setImageResource(c.f.mp_svg_nav_more_secondary);
            b10.K(i10 != this.f36033a.size() - 1);
            b10.setContentText((CharSequence) i(context, profileInsightWebsite.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, h(profileInsightWebsite.getCount()), c.b.parent_control_websites_count));
            if (this.f36034b.isEmpty() || !this.f36034b.contains(profileInsightWebsite.getUrl())) {
                b10.getLabel().setVisibility(8);
            } else {
                b10.getLabel().setVisibility(0);
                TextViewCompat.E(b10.getLabel(), b.p.Widget_TPDesign_TextView_Secondary_Body1);
                b10.getLabel().setBackgroundResource(c.f.mp_shape_rect_bg_label);
                b10.setLabelText(c.k.common_unblocked);
            }
            b10.getEndIcon().setTag(profileInsightWebsite.getUrl());
            if (g.q(context)) {
                b10.setOnClickListener(new q1(this));
                g.g(b10).h(new r1(context));
                b10.getEndIcon().setClickable(false);
            } else {
                b10.getEndIcon().setOnClickListener(new s1(this));
                b10.getEndIcon().setClickable(true);
            }
            b7.a.o(a0Var, i10, k() ? getItemCount() - 1 : getItemCount(), 0);
        } else if (a0Var.o() == 1) {
            c cVar = (c) a0Var;
            if (k()) {
                cVar.I.f47557b.setText(this.f36036d);
            }
        }
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        if (i10 != 1) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_dpi_category, viewGroup, false));
        }
        c cVar = new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_text_tips, viewGroup, false));
        j(cVar);
        return cVar;
    }

    public void p(View.OnClickListener onClickListener) {
        this.f36035c = onClickListener;
    }

    public void q(SpannableString spannableString) {
        this.f36036d = spannableString;
        notifyDataSetChanged();
    }

    public void r(List<ProfileInsightWebsite> list) {
        List<ProfileInsightWebsite> list2;
        this.f36033a.clear();
        if (list != null) {
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.y(list);
            if (k()) {
                list2 = this.f36033a;
                list = list.subList(0, Math.min(5, list.size()));
            } else {
                list2 = this.f36033a;
            }
            list2.addAll(list);
        }
    }
}
