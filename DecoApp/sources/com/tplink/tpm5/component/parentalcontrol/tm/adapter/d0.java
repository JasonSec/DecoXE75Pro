package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.util.spannable.d;
import g8.m0;
import g8.n0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class d0 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: h  reason: collision with root package name */
    private static final int f75696h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static final int f75697i = 1;

    /* renamed from: a  reason: collision with root package name */
    private final List<OwnerBean> f75698a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f75699b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final HashSet<String> f75700c = new HashSet<>();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, g.a> f75701d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f75702e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private c f75703f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f75704g;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final m0 I;

        a(m0 m0Var) {
            super(m0Var.getRoot());
            this.I = m0Var;
            m0Var.f47417e.setText(R.string.parental_control_create_profile);
        }
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final n0 I;

        public b(n0 n0Var) {
            super(n0Var.getRoot());
            this.I = n0Var;
        }
    }

    public interface c {
        void a(View view);

        void b(View view);

        void c();
    }

    private SpannableStringBuilder j(Context context, int i10, int i11) {
        return d.H().x(context, context.getString(i10), i11, nk.b.i(context), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        if (this.f75704g == null) {
            this.f75704g = new sb.c();
        }
        if (!this.f75704g.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentalControlTrendMicroAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f75703f.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        if (this.f75704g == null) {
            this.f75704g = new sb.c();
        }
        if (!this.f75704g.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentalControlTrendMicroAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f75703f.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        if (this.f75704g == null) {
            this.f75704g = new sb.c();
        }
        if (!this.f75704g.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentalControlTrendMicroAdapter", "lambda$onBindViewHolder$4", new Object[]{view}))) {
            this.f75703f.c();
        }
    }

    private void p(b bVar, g.a aVar) {
        k<Drawable> K;
        Context context = bVar.f13134a.getContext();
        if (aVar != null) {
            if (aVar.c() != null) {
                K = com.bumptech.glide.c.E(context).f(new File(aVar.c()));
            } else if (aVar.a() != null) {
                K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(aVar.a())));
            }
            ((k) ((k) ((k) ((k) K.B0(R.mipmap.ic_avatar_default)).z(R.mipmap.ic_avatar_default)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(bVar.I.f47434c);
        }
        K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
        ((k) ((k) ((k) ((k) K.B0(R.mipmap.ic_avatar_default)).z(R.mipmap.ic_avatar_default)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(bVar.I.f47434c);
    }

    private void q(Context context, boolean z10, TPTextView tPTextView) {
        int i10 = R.color.tpds_text_color_secondary;
        tPTextView.setTextColor(z10 ? e.a.a(context, R.color.parent_control_blocked_text_color) : e.a.a(context, R.color.tpds_text_color_secondary));
        if (z10) {
            i10 = R.color.security_protect_days_enable_high_contrast;
        }
        tPTextView.setTextColorResourceHighContrast(e.a.a(context, i10));
        tPTextView.setBackground(e.a.b(context, z10 ? R.drawable.shape_rect_rounded_color_on_background_orange_16 : R.drawable.shape_rect_rounded_color_on_background_alpha_10));
    }

    public int getItemCount() {
        if (this.f75698a.isEmpty()) {
            return 1;
        }
        return this.f75698a.size();
    }

    public int getItemViewType(int i10) {
        return this.f75698a.isEmpty() ^ true ? 1 : 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x01df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r8, int r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0.b
            if (r0 == 0) goto L_0x0231
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0$b r8 = (com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0.b) r8
            g8.n0 r0 = r8.I
            com.tplink.design.card.TPConstraintCardView r0 = r0.getRoot()
            android.content.Context r0 = r0.getContext()
            java.util.List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> r1 = r7.f75698a
            java.lang.Object r9 = r1.get(r9)
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r9 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) r9
            g8.n0 r1 = r8.I
            android.widget.TextView r1 = r1.f47440i
            java.lang.String r2 = r9.getName()
            r1.setText(r2)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r7.f75699b
            java.lang.String r2 = r9.getOwnerId()
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            g8.n0 r2 = r8.I
            android.widget.ImageView r2 = r2.f47445n
            java.util.List<java.lang.String> r3 = r7.f75702e
            java.lang.String r4 = r9.getOwnerId()
            boolean r3 = r3.contains(r4)
            r4 = 0
            if (r3 == 0) goto L_0x0048
            r3 = r4
            goto L_0x004a
        L_0x0048:
            r3 = 8
        L_0x004a:
            r2.setVisibility(r3)
            android.view.View r2 = r8.f13134a
            android.content.Context r2 = r2.getContext()
            boolean r3 = r9.isInternetBlock()
            g8.n0 r5 = r8.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            r7.q(r2, r3, r5)
            boolean r2 = r9.isInternetBlock()
            r3 = 1
            if (r2 == 0) goto L_0x0080
            g8.n0 r1 = r8.I
            com.tplink.design.text.TPTextView r1 = r1.f47447p
            r2 = 2131953888(0x7f1308e0, float:1.954426E38)
            r1.setText(r2)
            g8.n0 r1 = r8.I
            android.widget.ImageView r1 = r1.f47446o
            r2 = 2131233788(0x7f080bfc, float:1.8083723E38)
        L_0x007c:
            r1.setImageResource(r2)
            goto L_0x00ed
        L_0x0080:
            java.util.List r2 = r9.getClientBean()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x00d7
            if (r1 == 0) goto L_0x00d7
            int r2 = r1.intValue()
            if (r2 != 0) goto L_0x0093
            goto L_0x00d7
        L_0x0093:
            g8.n0 r2 = r8.I
            android.widget.ImageView r2 = r2.f47446o
            r5 = 2131233815(0x7f080c17, float:1.8083778E38)
            r2.setImageResource(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x00b6
            g8.n0 r1 = r8.I
            com.tplink.design.text.TPTextView r1 = r1.f47447p
            r2 = 2131953878(0x7f1308d6, float:1.954424E38)
            r1.setText(r2)
            goto L_0x00ed
        L_0x00b6:
            g8.n0 r2 = r8.I
            com.tplink.design.text.TPTextView r2 = r2.f47447p
            g8.n0 r5 = r8.I
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r4] = r1
            r1 = 2131953879(0x7f1308d7, float:1.9544241E38)
            java.lang.String r1 = r5.getString(r1, r6)
            r2.setText(r1)
            goto L_0x00ed
        L_0x00d7:
            g8.n0 r1 = r8.I
            com.tplink.design.text.TPTextView r1 = r1.f47447p
            r2 = 2131953197(0x7f13062d, float:1.9542858E38)
            r1.setText(r2)
            g8.n0 r1 = r8.I
            android.widget.ImageView r1 = r1.f47446o
            r2 = 2131233814(0x7f080c16, float:1.8083776E38)
            goto L_0x007c
        L_0x00ed:
            java.util.Map<java.lang.String, com.tplink.apps.feature.parentalcontrols.athome.bean.g$a> r1 = r7.f75701d
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0104
            java.util.Map<java.lang.String, com.tplink.apps.feature.parentalcontrols.athome.bean.g$a> r1 = r7.f75701d
            java.lang.String r2 = r9.getOwnerId()
            java.lang.Object r1 = r1.get(r2)
            com.tplink.apps.feature.parentalcontrols.athome.bean.g$a r1 = (com.tplink.apps.feature.parentalcontrols.athome.bean.g.a) r1
            r7.p(r8, r1)
        L_0x0104:
            boolean r1 = r9.isInternetBlock()
            if (r1 == 0) goto L_0x0123
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            g8.n0 r2 = r8.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            r4 = 2131234059(0x7f080d0b, float:1.8084273E38)
            r5 = 2131960549(0x7f1322e5, float:1.955777E38)
            goto L_0x013b
        L_0x0123:
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            g8.n0 r2 = r8.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            r4 = 2131233201(0x7f0809b1, float:1.8082533E38)
            r5 = 2131953033(0x7f130589, float:1.9542526E38)
        L_0x013b:
            android.text.SpannableStringBuilder r2 = r7.j(r2, r5, r4)
            r1.setDefaultText((java.lang.CharSequence) r2)
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            g8.n0 r2 = r8.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            java.lang.String r2 = r2.getString(r5)
            r1.setContentDescription(r2)
            java.util.HashSet<java.lang.String> r1 = r7.f75700c
            java.lang.String r2 = r9.getOwnerId()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x0171
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            r1.setInProgress(r3)
            goto L_0x017a
        L_0x0171:
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            r1.O()
        L_0x017a:
            g8.n0 r1 = r8.I
            android.widget.TextView r1 = r1.f47449r
            g8.n0 r2 = r8.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            int r3 = r9.getInsightTimes()
            java.lang.String r2 = jk.a.a0(r2, r3)
            r1.setText(r2)
            g8.n0 r1 = r8.I
            com.tplink.design.card.TPConstraintCardView r1 = r1.getRoot()
            android.content.Context r1 = r1.getContext()
            int r2 = r9.getInsightTimes()
            java.lang.String r1 = jk.a.b0(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            g8.n0 r3 = r8.I
            com.tplink.design.card.TPConstraintCardView r3 = r3.getRoot()
            android.content.Context r3 = r3.getContext()
            r4 = 2131958524(0x7f131afc, float:1.9553663E38)
            java.lang.String r3 = r3.getString(r4)
            r2.append(r3)
            java.lang.String r3 = ", "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            g8.n0 r2 = r8.I
            androidx.constraintlayout.helper.widget.Layer r2 = r2.f47442k
            r2.setContentDescription(r1)
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0$c r1 = r7.f75703f
            if (r1 == 0) goto L_0x0211
            g8.n0 r1 = r8.I
            com.tplink.design.card.TPConstraintCardView r1 = r1.getRoot()
            r1.setTag(r9)
            g8.n0 r1 = r8.I
            com.tplink.design.card.TPConstraintCardView r1 = r1.getRoot()
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.y r2 = new com.tplink.tpm5.component.parentalcontrol.tm.adapter.y
            r2.<init>(r7)
            r1.setOnClickListener(r2)
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            r1.setTag(r9)
            g8.n0 r1 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f47436e
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.z r2 = new com.tplink.tpm5.component.parentalcontrol.tm.adapter.z
            r2.<init>(r7)
            r1.setOnClickListener(r2)
        L_0x0211:
            g8.n0 r1 = r8.I
            androidx.constraintlayout.helper.widget.Layer r1 = r1.f47443l
            com.tplink.design.util.accessibility.d r1 = com.tplink.design.util.accessibility.g.g(r1)
            com.tplink.design.util.accessibility.d r1 = r1.g()
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.a0 r2 = new com.tplink.tpm5.component.parentalcontrol.tm.adapter.a0
            r2.<init>(r0)
            com.tplink.design.util.accessibility.d r0 = r1.h(r2)
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.b0 r1 = new com.tplink.tpm5.component.parentalcontrol.tm.adapter.b0
            r1.<init>(r9, r8)
            r0.r(r1)
            goto L_0x0249
        L_0x0231:
            boolean r9 = r8 instanceof com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0.a
            if (r9 == 0) goto L_0x0249
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0$a r8 = (com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0.a) r8
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0$c r9 = r7.f75703f
            if (r9 == 0) goto L_0x0249
            g8.m0 r8 = r8.I
            android.widget.Button r8 = r8.f47417e
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.c0 r9 = new com.tplink.tpm5.component.parentalcontrol.tm.adapter.c0
            r9.<init>(r7)
            r8.setOnClickListener(r9)
        L_0x0249:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new a(m0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new b(n0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void r(List<OwnerBean> list, Map<String, Integer> map, Map<String, g.a> map2, List<String> list2) {
        this.f75698a.clear();
        this.f75699b.clear();
        this.f75698a.addAll(list);
        this.f75699b.putAll(map);
        this.f75701d.putAll(map2);
        this.f75702e.clear();
        this.f75702e.addAll(list2);
        notifyDataSetChanged();
    }

    public void s(c cVar) {
        this.f75703f = cVar;
    }

    public void t(Set<String> set) {
        this.f75700c.clear();
        this.f75700c.addAll(set);
        notifyDataSetChanged();
    }
}
