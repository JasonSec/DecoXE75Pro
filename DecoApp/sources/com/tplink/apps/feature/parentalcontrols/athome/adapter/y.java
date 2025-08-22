package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.f;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.e;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import g8.k0;
import g8.r0;
import g8.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;

public class y extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f36094a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<ProfileInsightDpiUsedAppCategory> f36095b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f36096c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f36097d = false;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f36098e;

    /* renamed from: f  reason: collision with root package name */
    private int f36099f = 1;

    /* renamed from: g  reason: collision with root package name */
    private SpannableString f36100g;

    static class a extends RecyclerView.a0 {
        k0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = k0.a(view);
        }
    }

    static class b extends RecyclerView.a0 {
        t0 I;

        public b(@NotNull @NonNull View view) {
            super(view);
            this.I = t0.a(view);
        }
    }

    private interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f36101a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f36102b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f36103c = 2;
    }

    static class d extends RecyclerView.a0 {
        r0 I;

        public d(@NonNull View view) {
            super(view);
            this.I = r0.a(view);
        }
    }

    private void e() {
        this.f36099f = 1;
        if (this.f36096c) {
            Iterator it2 = new ArrayList(this.f36094a).iterator();
            while (it2.hasNext()) {
                f fVar = (f) it2.next();
                if (fVar.g().getElapsedTime() > this.f36099f) {
                    this.f36099f = fVar.g().getElapsedTime();
                }
            }
            return;
        }
        Iterator it3 = new ArrayList(this.f36095b).iterator();
        while (it3.hasNext()) {
            ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory = (ProfileInsightDpiUsedAppCategory) it3.next();
            if (profileInsightDpiUsedAppCategory.getElapsedTime() > this.f36099f) {
                this.f36099f = profileInsightDpiUsedAppCategory.getElapsedTime();
            }
        }
    }

    private void f(b bVar) {
        Context context = bVar.I.f47625b.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_blank_view_label_padding);
        ((TextView) bVar.I.f47625b.findViewById(b.h.tv_label)).setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_30));
        bVar.I.f47625b.setBlankLabel(c.k.home_care_no_data);
    }

    private void g(d dVar) {
        Context context = dVar.I.f47557b.getContext();
        dVar.I.f47557b.setText(c.h.parent_control_insights_app_most_used_tips);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dVar.I.f47557b.getLayoutParams();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_card_view_tip_spacing);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_4);
        marginLayoutParams.setMargins(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, 0);
        dVar.I.f47557b.setLayoutParams(marginLayoutParams);
        dVar.I.f47557b.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
    }

    private boolean h() {
        return this.f36100g != null;
    }

    private void i(a aVar, String str, String str2) {
        l E;
        int i10;
        Context context = aVar.f13134a.getContext();
        aVar.I.f47367d.setVisibility(0);
        int i11 = c.g.ic_app_sample;
        if (DpiMostUsedFragment.M.equals(str)) {
            E = com.bumptech.glide.c.E(context);
            i10 = c.C0330c.svg_website;
        } else if (str == null || "0".equals(str)) {
            aVar.I.f47369f.setText(e.c(0));
            E = com.bumptech.glide.c.E(context);
            i10 = c.C0330c.svg_category_generic;
        } else {
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.u(context, aVar.I.f47367d, i11, str2);
            return;
        }
        ((k) ((k) E.p(Integer.valueOf(i10)).B0(i11)).z(i11)).u1(aVar.I.f47367d);
    }

    private void j(a aVar, String str) {
        Context context = aVar.f13134a.getContext();
        int b10 = e.b(str);
        int i10 = c.g.ic_app_sample;
        aVar.I.f47367d.setVisibility(0);
        ((k) ((k) com.bumptech.glide.c.E(context).p(Integer.valueOf(b10)).B0(i10)).z(i10)).u1(aVar.I.f47367d);
    }

    private void l(Context context, ImageView imageView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) imageView.getLayoutParams();
        bVar.width = com.tplink.libtputility.platform.a.b(context, 32.0f);
        bVar.height = com.tplink.libtputility.platform.a.b(context, 32.0f);
        imageView.setLayoutParams(bVar);
    }

    public int getItemCount() {
        int size = (this.f36096c ? this.f36094a : this.f36095b).size();
        return this.f36097d ? h() ? Math.min(8, size + 1) : size + 1 : Math.min(7, Math.max(size, 1));
    }

    public int getItemViewType(int i10) {
        if (this.f36096c) {
            if (this.f36094a.isEmpty()) {
                return 0;
            }
            return (!this.f36097d || i10 != getItemCount() - 1) ? 1 : 2;
        } else if (this.f36095b.isEmpty()) {
            return 0;
        } else {
            return (!this.f36097d || i10 != getItemCount() - 1) ? 1 : 2;
        }
    }

    public void k(View.OnClickListener onClickListener) {
        this.f36098e = onClickListener;
    }

    public void m(List<f> list, boolean z10, SpannableString spannableString) {
        this.f36096c = true;
        this.f36097d = z10;
        if (z10) {
            this.f36100g = spannableString;
        }
        this.f36094a.clear();
        if (list != null) {
            this.f36094a.addAll(list);
        }
        e();
        notifyDataSetChanged();
    }

    public void n(List<ProfileInsightDpiUsedAppCategory> list, boolean z10, SpannableString spannableString) {
        this.f36096c = false;
        this.f36097d = z10;
        if (z10) {
            this.f36100g = spannableString;
        }
        this.f36095b.clear();
        if (list != null) {
            this.f36095b.addAll(list);
        }
        e();
        notifyDataSetChanged();
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = r18.o()
            r5 = 1
            if (r3 != r5) goto L_0x022a
            r3 = r1
            com.tplink.apps.feature.parentalcontrols.athome.adapter.y$a r3 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.y.a) r3
            g8.k0 r6 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.getRoot()
            android.content.Context r6 = r6.getContext()
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            int r8 = pb.b.e.tpds_color_text_color_secondary
            int r8 = androidx.core.content.ContextCompat.getColor(r6, r8)
            r7.setProgressTextColor(r8)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            int r8 = com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_usage_color
            int r9 = androidx.core.content.ContextCompat.getColor(r6, r8)
            r7.setProgressStartColor(r9)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            int r8 = androidx.core.content.ContextCompat.getColor(r6, r8)
            r7.setProgressEndColor(r8)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            r8 = 1094713344(0x41400000, float:12.0)
            int r8 = com.tplink.libtputility.platform.a.b(r6, r8)
            r7.setProgressHeight(r8)
            g8.k0 r7 = r3.I
            android.widget.ImageView r7 = r7.f47366c
            boolean r8 = r0.f36097d
            r10 = 0
            if (r8 == 0) goto L_0x0057
            r8 = r10
            goto L_0x0059
        L_0x0057:
            r8 = 8
        L_0x0059:
            r7.setVisibility(r8)
            g8.k0 r7 = r3.I
            android.widget.ImageView r7 = r7.f47367d
            r0.l(r6, r7)
            boolean r7 = r0.f36096c
            java.lang.String r8 = " "
            java.lang.String r11 = ", "
            if (r7 == 0) goto L_0x011c
            java.util.List<com.tplink.apps.feature.parentalcontrols.athome.bean.f> r7 = r0.f36094a
            java.lang.Object r7 = r7.get(r2)
            com.tplink.apps.feature.parentalcontrols.athome.bean.f r7 = (com.tplink.apps.feature.parentalcontrols.athome.bean.f) r7
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp r12 = r7.g()
            java.lang.String r13 = r7.e()
            g8.k0 r14 = r3.I
            android.widget.TextView r14 = r14.f47369f
            java.lang.String r15 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r13)
            r14.setText(r15)
            g8.k0 r14 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r14 = r14.f47368e
            int r15 = r0.f36099f
            float r15 = (float) r15
            r14.setMax(r15)
            g8.k0 r14 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r15 = r14.f47368e
            androidx.constraintlayout.widget.ConstraintLayout r14 = r14.getRoot()
            android.content.Context r14 = r14.getContext()
            int r4 = r12.getElapsedTime()
            java.lang.String r4 = b7.b.b0(r14, r4)
            r15.setProgressText(r4)
            g8.k0 r4 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r4 = r4.f47368e
            int r14 = r12.getElapsedTime()
            float r14 = (float) r14
            r4.setProgress(r14)
            g8.k0 r4 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.getRoot()
            android.content.Context r4 = r4.getContext()
            int r14 = r12.getElapsedTime()
            java.lang.String r4 = b7.b.c0(r4, r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            int r15 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_insights_ranked_number
            java.lang.Object[] r9 = new java.lang.Object[r5]
            int r16 = r2 + 1
            java.lang.String r16 = java.lang.String.valueOf(r16)
            r9[r10] = r16
            java.lang.String r9 = r6.getString(r15, r9)
            r14.append(r9)
            r14.append(r11)
            java.lang.String r9 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r13)
            java.lang.String r9 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r9)
            r14.append(r9)
            r14.append(r11)
            r14.append(r4)
            r14.append(r8)
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_used
            java.lang.String r4 = r6.getString(r4)
            r14.append(r4)
            java.lang.String r4 = r14.toString()
            g8.k0 r6 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.getRoot()
            r6.setContentDescription(r4)
            android.view.View r4 = r1.f13134a
            r4.setTag(r12)
            java.lang.String r4 = r12.getAppId()
            java.lang.String r6 = r7.c()
            r0.i(r3, r4, r6)
            goto L_0x01d0
        L_0x011c:
            java.util.List<com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory> r4 = r0.f36095b
            java.lang.Object r4 = r4.get(r2)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory r4 = (com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory) r4
            g8.k0 r7 = r3.I
            android.widget.TextView r7 = r7.f47369f
            java.lang.String r9 = r4.getCategoryName()
            java.lang.String r9 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r9)
            r7.setText(r9)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            int r9 = r0.f36099f
            float r9 = (float) r9
            r7.setMax(r9)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r9 = r7.f47368e
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.getRoot()
            android.content.Context r7 = r7.getContext()
            int r12 = r4.getElapsedTime()
            java.lang.String r7 = b7.b.b0(r7, r12)
            r9.setProgressText(r7)
            g8.k0 r7 = r3.I
            com.tplink.apps.design.widget.NumberProgressView r7 = r7.f47368e
            int r9 = r4.getElapsedTime()
            float r9 = (float) r9
            r7.setProgress(r9)
            g8.k0 r7 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.getRoot()
            android.content.Context r7 = r7.getContext()
            int r9 = r4.getElapsedTime()
            java.lang.String r7 = b7.b.c0(r7, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            int r12 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_insights_ranked_number
            java.lang.Object[] r13 = new java.lang.Object[r5]
            int r14 = r2 + 1
            java.lang.String r14 = java.lang.String.valueOf(r14)
            r13[r10] = r14
            java.lang.String r12 = r6.getString(r12, r13)
            r9.append(r12)
            r9.append(r11)
            java.lang.String r12 = r4.getCategoryName()
            java.lang.String r12 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r12)
            java.lang.String r12 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(r12)
            r9.append(r12)
            r9.append(r11)
            r9.append(r7)
            r9.append(r8)
            int r7 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_used
            java.lang.String r6 = r6.getString(r7)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            g8.k0 r7 = r3.I
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.getRoot()
            r7.setContentDescription(r6)
            android.view.View r6 = r1.f13134a
            r6.setTag(r4)
            g8.k0 r6 = r3.I
            android.widget.ImageView r6 = r6.f47367d
            r7 = 8
            r6.setVisibility(r7)
            java.lang.String r4 = r4.getCategoryId()
            r0.j(r3, r4)
        L_0x01d0:
            boolean r4 = r0.f36097d
            if (r4 == 0) goto L_0x01db
            int r4 = r17.getItemCount()
            r6 = 2
            int r4 = r4 - r6
            goto L_0x01e0
        L_0x01db:
            int r4 = r17.getItemCount()
            int r4 = r4 - r5
        L_0x01e0:
            if (r2 != r4) goto L_0x01e4
            r4 = r5
            goto L_0x01e5
        L_0x01e4:
            r4 = r10
        L_0x01e5:
            if (r4 == 0) goto L_0x01f3
            g8.k0 r3 = r3.I
            com.tplink.design.divider.MaterialDivider r3 = r3.f47365b
            boolean r4 = r0.f36097d
            if (r4 == 0) goto L_0x01f1
            r4 = 4
            goto L_0x0204
        L_0x01f1:
            r4 = r10
            goto L_0x0204
        L_0x01f3:
            boolean r4 = r0.f36097d
            if (r4 == 0) goto L_0x0208
            int r4 = r17.getItemCount()
            int r4 = r4 - r5
            if (r2 != r4) goto L_0x0208
            g8.k0 r3 = r3.I
            com.tplink.design.divider.MaterialDivider r3 = r3.f47365b
            r4 = 8
        L_0x0204:
            r3.setVisibility(r4)
            goto L_0x020f
        L_0x0208:
            g8.k0 r3 = r3.I
            com.tplink.design.divider.MaterialDivider r3 = r3.f47365b
            r3.setVisibility(r10)
        L_0x020f:
            boolean r3 = r0.f36097d
            if (r3 == 0) goto L_0x0219
            int r3 = r17.getItemCount()
            int r3 = r3 - r5
            goto L_0x021d
        L_0x0219:
            int r3 = r17.getItemCount()
        L_0x021d:
            b7.a.o(r1, r2, r3, r10)
            android.view.View$OnClickListener r2 = r0.f36098e
            if (r2 == 0) goto L_0x0242
            android.view.View r1 = r1.f13134a
            r1.setOnClickListener(r2)
            goto L_0x0242
        L_0x022a:
            int r2 = r18.o()
            r3 = 2
            if (r2 != r3) goto L_0x0242
            com.tplink.apps.feature.parentalcontrols.athome.adapter.y$d r1 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.y.d) r1
            boolean r2 = r17.h()
            if (r2 == 0) goto L_0x0242
            g8.r0 r1 = r1.I
            android.widget.TextView r1 = r1.f47557b
            android.text.SpannableString r2 = r0.f36100g
            r1.setText(r2)
        L_0x0242:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.y.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            b bVar = new b(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.layout_family_care_empty, viewGroup, false));
            f(bVar);
            return bVar;
        } else if (i10 != 2) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_usage, viewGroup, false));
        } else {
            d dVar = new d(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_text_tips, viewGroup, false));
            g(dVar);
            return dVar;
        }
    }
}
