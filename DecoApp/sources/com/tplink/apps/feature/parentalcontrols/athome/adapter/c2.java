package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileInsightWebsitesBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import g8.a0;
import g8.r0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import pb.b;

public class c2 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ProfileInsightWebsitesBean> f35748a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f35749b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f35750c = true;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f35751d;

    /* renamed from: e  reason: collision with root package name */
    private d f35752e;

    /* renamed from: f  reason: collision with root package name */
    private SpannableString f35753f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f35754g;

    static class a extends RecyclerView.a0 {
        a0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = a0.a(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f35755a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f35756b = 1;
    }

    public static class c extends j.b {

        /* renamed from: a  reason: collision with root package name */
        private final List<ProfileInsightWebsitesBean> f35757a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ProfileInsightWebsitesBean> f35758b;

        public c(List<ProfileInsightWebsitesBean> list, List<ProfileInsightWebsitesBean> list2) {
            this.f35757a = list;
            this.f35758b = list2;
        }

        public boolean a(int i10, int i11) {
            ProfileInsightWebsitesBean profileInsightWebsitesBean = this.f35757a.get(i10);
            return (!profileInsightWebsitesBean.isRootUrl() || profileInsightWebsitesBean.isFolded() == this.f35758b.get(i11).isFolded()) && i10 == i11;
        }

        public boolean b(int i10, int i11) {
            ProfileInsightWebsitesBean profileInsightWebsitesBean = this.f35757a.get(i10);
            ProfileInsightWebsitesBean profileInsightWebsitesBean2 = this.f35758b.get(i11);
            if ((!profileInsightWebsitesBean.isRootUrl() || !profileInsightWebsitesBean2.isRootUrl()) && (profileInsightWebsitesBean.isRootUrl() || profileInsightWebsitesBean2.isRootUrl())) {
                return false;
            }
            return Objects.equals(profileInsightWebsitesBean.getUrl(), profileInsightWebsitesBean2.getUrl());
        }

        public int d() {
            return this.f35758b.size();
        }

        public int e() {
            return this.f35757a.size();
        }
    }

    public interface d {
        void a(ProfileInsightWebsitesBean profileInsightWebsitesBean);

        String b(ProfileInsightWebsitesBean profileInsightWebsitesBean);

        void c(ProfileInsightWebsitesBean profileInsightWebsitesBean);
    }

    static class e extends RecyclerView.a0 {
        r0 I;

        public e(@NonNull View view) {
            super(view);
            this.I = r0.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        View.OnClickListener onClickListener;
        if (this.f35754g == null) {
            this.f35754g = new sb.c();
        }
        if (!this.f35754g.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlHistoryVisitWebsiteAdapter", "lambda$onBindViewHolder$5", new Object[]{view})) && (onClickListener = this.f35751d) != null) {
            onClickListener.onClick(view);
        }
    }

    private void B(TPTwoLineItemView tPTwoLineItemView, int i10, int i11) {
        Context context = tPTwoLineItemView.getContext();
        RippleDrawable rippleDrawable = (RippleDrawable) e.a.b(context, (i10 == 0 && i10 == i11 + -1) ? c.f.mp_shape_card_background_both_corner : i10 == 0 ? c.f.mp_shape_card_background_top_corner : i10 == i11 + -1 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner);
        if (rippleDrawable != null) {
            rippleDrawable.setAlpha(15);
            rippleDrawable.setColorFilter(context.getResources().getColor(b.e.tpds_color_on_background), PorterDuff.Mode.SRC_IN);
            tPTwoLineItemView.setBackground(rippleDrawable);
        }
    }

    private String m(int i10) {
        return i10 == 0 ? "--" : String.valueOf(i10);
    }

    private SpannableString n(Context context, String str) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, c.k.common_placeholder_format, str, "sans-serif", e7.c.d(context, 14), b.e.tpds_color_text_color_secondary);
    }

    private SpannableString o(Context context, int i10, String str, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().n(context, i10, str, "sans-serif", e7.c.d(context, 12), i11);
    }

    private void p(int i10) {
        if (this.f35748a.get(i10).isRootUrl()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f35748a.subList(0, i10));
            boolean isFolded = this.f35748a.get(i10).isFolded();
            ProfileInsightWebsitesBean profileInsightWebsitesBean = (ProfileInsightWebsitesBean) com.tplink.libtputility.serialize.a.a(this.f35748a.get(i10));
            profileInsightWebsitesBean.setFolded(!isFolded);
            arrayList.add(profileInsightWebsitesBean);
            int i11 = i10 + 1;
            if (isFolded) {
                String rootUrl = profileInsightWebsitesBean.getRootUrl();
                for (ProfileInsightWebsite profileInsightWebsitesBean2 : profileInsightWebsitesBean.getWebsites()) {
                    arrayList.add(new ProfileInsightWebsitesBean(profileInsightWebsitesBean2, rootUrl));
                }
            } else {
                i11 += profileInsightWebsitesBean.getWebsites().size();
            }
            List<ProfileInsightWebsitesBean> list = this.f35748a;
            arrayList.addAll(list.subList(i11, list.size()));
            j.c(new c(this.f35748a, arrayList), true).e(this);
            this.f35748a.clear();
            this.f35748a.addAll(arrayList);
        }
    }

    private void q(TPTwoLineItemView tPTwoLineItemView, Context context, int i10, ProfileInsightWebsitesBean profileInsightWebsitesBean) {
        v1 v1Var;
        ImageView imageView;
        if (profileInsightWebsitesBean.isRootUrl()) {
            tPTwoLineItemView.getTitle().append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            tPTwoLineItemView.getTitle().append(n(context, context.getString(c.h.common_str_with_parenthesis, new Object[]{String.valueOf(profileInsightWebsitesBean.getWebsites().size())})));
            tPTwoLineItemView.getStartIcon().setVisibility(0);
            tPTwoLineItemView.setClickable(true);
            tPTwoLineItemView.setOnClickListener(new u1(this, i10));
        } else {
            tPTwoLineItemView.getStartIcon().setVisibility(4);
            tPTwoLineItemView.setClickable(false);
        }
        if (this.f35749b.isEmpty() || profileInsightWebsitesBean.isRootUrl() || !this.f35749b.contains(profileInsightWebsitesBean.getRootUrl())) {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(c.f.mp_svg_nav_more_secondary);
            tPTwoLineItemView.getEndIcon().setContentDescription(context.getString(c.k.m6_setting_more_title));
            tPTwoLineItemView.getEndIcon().setTag(profileInsightWebsitesBean);
            imageView = tPTwoLineItemView.getEndIcon();
            v1Var = new v1(this);
        } else {
            tPTwoLineItemView.getEndIcon().setVisibility(4);
            imageView = tPTwoLineItemView.getEndIcon();
            v1Var = null;
        }
        imageView.setOnClickListener(v1Var);
    }

    private void r(e eVar) {
        Context context = eVar.I.f47557b.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) eVar.I.f47557b.getLayoutParams();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_card_view_tip_spacing);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_4);
        marginLayoutParams.setMargins(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, 0);
        eVar.I.f47557b.setLayoutParams(marginLayoutParams);
        eVar.I.f47557b.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
    }

    private boolean s() {
        return this.f35753f != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(int i10, View view) {
        if (this.f35754g == null) {
            this.f35754g = new sb.c();
        }
        if (!this.f35754g.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlHistoryVisitWebsiteAdapter", "lambda$handleRootView$6", new Object[]{view}))) {
            p(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        View.OnClickListener onClickListener;
        if (this.f35754g == null) {
            this.f35754g = new sb.c();
        }
        if (!this.f35754g.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlHistoryVisitWebsiteAdapter", "lambda$handleRootView$7", new Object[]{view})) && (onClickListener = this.f35751d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String v(ProfileInsightWebsitesBean profileInsightWebsitesBean, Context context, TPTwoLineItemView tPTwoLineItemView, boolean z10) {
        int size = profileInsightWebsitesBean.getWebsites().size();
        String string = size <= 1 ? context.getString(c.h.mp_hs_parent_control_insights_website_subsite_label, new Object[]{String.valueOf(size)}) : context.getString(c.h.mp_hs_parent_control_insights_website_subsites_label, new Object[]{String.valueOf(size)});
        String[] strArr = new String[6];
        strArr[0] = profileInsightWebsitesBean.getRootUrl();
        strArr[1] = string;
        strArr[2] = context.getString(c.h.mp_hs_parent_control_insights_website_visited_label);
        strArr[3] = tPTwoLineItemView.getContent().getText().toString();
        strArr[4] = tPTwoLineItemView.getLabel().getText().toString();
        strArr[5] = context.getString(z10 ? c.h.mp_hs_parent_control_insights_website_collapsed_value : c.h.mp_hs_parent_control_insights_website_expanded_value);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String w(Context context, boolean z10) {
        return context.getString(z10 ? c.h.mp_hs_parent_control_insights_website_collapsed_hint : c.h.mp_hs_parent_control_insights_website_expanded_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 x(ProfileInsightWebsitesBean profileInsightWebsitesBean) {
        d dVar = this.f35752e;
        if (dVar == null) {
            return null;
        }
        dVar.a(profileInsightWebsitesBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 y(ProfileInsightWebsitesBean profileInsightWebsitesBean) {
        d dVar = this.f35752e;
        if (dVar == null) {
            return null;
        }
        dVar.c(profileInsightWebsitesBean);
        return null;
    }

    public void C(List<String> list) {
        this.f35749b.clear();
        if (list != null) {
            this.f35749b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void D(View.OnClickListener onClickListener) {
        this.f35751d = onClickListener;
    }

    public void E(SpannableString spannableString) {
        this.f35753f = spannableString;
    }

    public void F(d dVar) {
        this.f35752e = dVar;
    }

    public void G(List<ProfileInsightWebsitesBean> list, boolean z10) {
        List<ProfileInsightWebsitesBean> list2;
        this.f35748a.clear();
        if (list != null) {
            if (list.isEmpty() || !s()) {
                list2 = this.f35748a;
            } else {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.x(list);
                list2 = this.f35748a;
                list = list.subList(0, Math.min(5, list.size()));
            }
            list2.addAll(list);
        }
        this.f35750c = z10;
    }

    public int getItemCount() {
        if (this.f35748a.isEmpty()) {
            return 0;
        }
        return s() ? this.f35748a.size() + 1 : this.f35748a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return (!s() || i10 != this.f35748a.size()) ? 0 : 1;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 0) {
            ProfileInsightWebsitesBean profileInsightWebsitesBean = this.f35748a.get(i10);
            TPTwoLineItemView b10 = ((a) a0Var).I.getRoot();
            Context context = b10.getContext();
            b10.setTitleText(profileInsightWebsitesBean.getUrl());
            b10.getTitle().setMaxLines(2);
            b10.getTitle().setEllipsize(TextUtils.TruncateAt.END);
            b10.getTitle().setImportantForAccessibility(2);
            b10.setStartIcon(this.f35748a.get(i10).isFolded() ? c.f.mp_svg_arrow_end : c.f.mp_svg_arrow_down);
            b10.setActivated(!this.f35748a.get(i10).isFolded());
            if (b10.isActivated()) {
                B(b10, i10, getItemCount());
            } else {
                b7.a.o(a0Var, i10, getItemCount(), 0);
            }
            b10.getStartIcon().setClickable(false);
            q(b10, context, i10, profileInsightWebsitesBean);
            b10.K(i10 != this.f35748a.size() - 1);
            b10.setContentText((CharSequence) o(context, profileInsightWebsitesBean.getCount() == 1 ? c.k.home_care_time_num : c.k.home_care_times_num, m(profileInsightWebsitesBean.getCount()), c.b.parent_control_websites_count));
            if (this.f35750c && !profileInsightWebsitesBean.isRootUrl()) {
                b10.getContent().append("   ");
                b10.getContent().append(o(context, profileInsightWebsitesBean.getSpendTime() == 1 ? c.k.eco_mode_minute : c.k.family_care_min_plural, m(profileInsightWebsitesBean.getSpendTime()), c.b.parent_control_websites_time));
            }
            if (this.f35749b.isEmpty() || !this.f35749b.contains(profileInsightWebsitesBean.getUrl())) {
                b10.getLabel().setVisibility(8);
            } else {
                b10.getLabel().setVisibility(0);
                TextViewCompat.E(b10.getLabel(), b.p.Widget_TPDesign_TextView_Secondary_Body1);
                b10.getLabel().setBackgroundResource(c.C0330c.shape_rect_rounded_color_on_background_alpha_10);
                b10.setLabelText(c.h.family_care_owner_blocked);
            }
            b7.a.o(a0Var, i10, s() ? getItemCount() - 1 : getItemCount(), 0);
            int i11 = c.h.parent_control_insights_block_websites;
            String string = context.getString(i11);
            d dVar = this.f35752e;
            if (dVar != null) {
                string = dVar.b(profileInsightWebsitesBean);
            }
            g.g(b10).g();
            if (profileInsightWebsitesBean.isRootUrl()) {
                boolean isFolded = this.f35748a.get(i10).isFolded();
                com.tplink.design.util.accessibility.d q10 = g.g(b10).r(new w1(profileInsightWebsitesBean, context, b10, isFolded)).h(new x1(context, isFolded)).q(i11, string, new y1(this, profileInsightWebsitesBean));
                int i12 = c.h.parent_control_insights_visit;
                q10.q(i12, context.getString(i12), new z1(this, profileInsightWebsitesBean));
            } else {
                g.g(b10).r(new a2(profileInsightWebsitesBean, b10, context));
            }
            if (g.q(context)) {
                b10.getEndIcon().setClickable(false);
                b10.setClickable(true);
                b10.setTag(profileInsightWebsitesBean);
                if (!profileInsightWebsitesBean.isRootUrl()) {
                    b10.setOnClickListener(new b2(this));
                }
            }
        } else if (a0Var.o() == 1) {
            e eVar = (e) a0Var;
            if (s()) {
                eVar.I.f47557b.setText(this.f35753f);
            }
        }
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        if (i10 != 1) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_dpi_category, viewGroup, false));
        }
        e eVar = new e(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_text_tips, viewGroup, false));
        r(eVar);
        return eVar;
    }
}
