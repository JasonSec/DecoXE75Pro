package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.q3;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import g8.m0;
import g8.n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sb.c;
import sb.d;

public class s extends q3 {

    /* renamed from: q  reason: collision with root package name */
    private final List<ProfileSummaryBean> f37595q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private final HashMap<String, Integer> f37596r = new HashMap<>();

    /* renamed from: s  reason: collision with root package name */
    private boolean f37597s = false;

    /* renamed from: t  reason: collision with root package name */
    private final View.OnClickListener f37598t;

    /* renamed from: u  reason: collision with root package name */
    private c f37599u;

    public s(a.e eVar, View.OnClickListener onClickListener) {
        super(eVar);
        this.f37598t = onClickListener;
    }

    private int O(Context context, int i10) {
        return (int) (context.getResources().getConfiguration().fontScale * ((float) i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(ProfileSummaryBean profileSummaryBean, View view) {
        View.OnClickListener onClickListener;
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (!this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && TerminalInfoBean.TerminalStatus.PROTECTED.equals(profileSummaryBean.getTerminalStatus()) && TerminalInfoBean.OnlineStatus.OFFLINE.equals(profileSummaryBean.getOnlineStatus()) && (onClickListener = this.f37598t) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(ProfileSummaryBean profileSummaryBean, View view) {
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$3", new Object[]{view})) || this.f35994i == null) {
            return;
        }
        if (TerminalInfoBean.TerminalStatus.PROTECTED.equals(profileSummaryBean.getTerminalStatus()) || TerminalInfoBean.TerminalStatus.LOCKED.equals(profileSummaryBean.getTerminalStatus()) || "UNDONE".equals(profileSummaryBean.getTerminalStatus())) {
            this.f35994i.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(q3.d dVar, View view) {
        q3.e eVar;
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (!this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$4", new Object[]{view})) && (eVar = this.f35994i) != null) {
            eVar.b(view);
            dVar.I.f47436e.setInProgress(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(q3.d dVar, View view) {
        q3.e eVar;
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (!this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$5", new Object[]{view})) && (eVar = this.f35994i) != null) {
            eVar.c(view);
            dVar.I.f47444m.setInProgress(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(View view) {
        q3.e eVar;
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (!this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$7", new Object[]{view})) && (eVar = this.f35994i) != null) {
            eVar.d();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        r12.setText(r13);
        r12.setContentDescription(r11.getString(r13));
        r13 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        r11 = androidx.core.content.ContextCompat.getColor(r11, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005b, code lost:
        r12.setTextColor(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b0(android.content.Context r11, android.widget.TextView r12, com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r13) {
        /*
            r10 = this;
            java.lang.String r0 = r13.getTerminalStatus()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -1
            switch(r1) {
                case -2116912242: goto L_0x0031;
                case -2044123382: goto L_0x0026;
                case -1787350629: goto L_0x001b;
                case -591252731: goto L_0x0010;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x003b
        L_0x0010:
            java.lang.String r1 = "EXPIRED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0019
            goto L_0x003b
        L_0x0019:
            r2 = 3
            goto L_0x003b
        L_0x001b:
            java.lang.String r1 = "UNDONE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0024
            goto L_0x003b
        L_0x0024:
            r2 = 2
            goto L_0x003b
        L_0x0026:
            java.lang.String r1 = "LOCKED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002f
            goto L_0x003b
        L_0x002f:
            r2 = 1
            goto L_0x003b
        L_0x0031:
            java.lang.String r1 = "PROTECTED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r2 = 0
        L_0x003b:
            switch(r2) {
                case 0: goto L_0x005f;
                case 1: goto L_0x0052;
                case 2: goto L_0x004f;
                case 3: goto L_0x0040;
                default: goto L_0x003e;
            }
        L_0x003e:
            goto L_0x00ba
        L_0x0040:
            int r13 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_expired
        L_0x0042:
            r12.setText(r13)
            java.lang.String r13 = r11.getString(r13)
            r12.setContentDescription(r13)
            int r13 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
            goto L_0x0057
        L_0x004f:
            int r13 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_setup_incomplete
            goto L_0x0042
        L_0x0052:
            com.tplink.apps.feature.parentalcontrols.onthego.view.n0.k(r11, r12, r13)
            int r13 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_locked_text_color
        L_0x0057:
            int r11 = androidx.core.content.ContextCompat.getColor(r11, r13)
        L_0x005b:
            r12.setTextColor(r11)
            goto L_0x00ba
        L_0x005f:
            java.lang.String r0 = r13.getOnlineStatus()
            java.lang.String r1 = "ONLINE"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0072
            int r0 = com.tplink.apps.design.c.k.common_online
            java.lang.String r0 = r11.getString(r0)
            goto L_0x0089
        L_0x0072:
            com.tplink.apps.extensions.spannable.a r2 = com.tplink.apps.extensions.spannable.a.H()
            int r0 = com.tplink.apps.design.c.k.common_offline
            java.lang.String r4 = r11.getString(r0)
            int r5 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_terminal_offline
            r6 = 0
            r7 = 16
            r8 = 16
            r9 = 0
            r3 = r11
            android.text.SpannableStringBuilder r0 = r2.A(r3, r4, r5, r6, r7, r8, r9)
        L_0x0089:
            r12.setText(r0)
            java.lang.String r0 = r13.getOnlineStatus()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0099
            int r0 = com.tplink.apps.design.c.k.common_online
            goto L_0x009b
        L_0x0099:
            int r0 = com.tplink.apps.design.c.k.common_offline
        L_0x009b:
            java.lang.String r0 = r11.getString(r0)
            r12.setContentDescription(r0)
            int r0 = pb.b.c.colorOnSuccessContainer
            int r0 = e7.c.c(r11, r0)
            java.lang.String r13 = r13.getOnlineStatus()
            boolean r13 = r1.equals(r13)
            if (r13 == 0) goto L_0x00b3
            goto L_0x00b5
        L_0x00b3:
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
        L_0x00b5:
            int r11 = androidx.core.content.ContextCompat.getColor(r11, r0)
            goto L_0x005b
        L_0x00ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.adapter.s.b0(android.content.Context, android.widget.TextView, com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        q3.e eVar;
        if (this.f37599u == null) {
            this.f37599u = new c();
        }
        if (!this.f37599u.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/OnTheGoProfileAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (eVar = this.f35994i) != null) {
            eVar.a(view);
        }
    }

    public void X(Boolean bool) {
        if (bool != null) {
            this.f37597s = bool.booleanValue();
            notifyDataSetChanged();
        }
    }

    public void Y(List<ProfileSummaryBean> list, boolean z10, boolean z11) {
        this.f35986a = z10;
        this.f37597s = z11;
        this.f37595q.clear();
        this.f37595q.addAll(list);
        Collections.sort(this.f37595q, new r());
        notifyDataSetChanged();
    }

    public void Z(List<ProfileInsights> list) {
        if (list == null || list.isEmpty()) {
            this.f35995j.clear();
        } else {
            for (ProfileInsights next : list) {
                this.f35995j.put(next.getProfileId(), next.getElapsedTimeList());
            }
        }
        notifyDataSetChanged();
    }

    public void a0(Map<String, Integer> map, boolean z10) {
        this.f37596r.clear();
        this.f37596r.putAll(map);
        if (z10) {
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        if (this.f37595q.isEmpty()) {
            return 1;
        }
        return this.f37595q.size();
    }

    public int getItemViewType(int i10) {
        return this.f37595q.isEmpty() ^ true ? 1 : 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r5v37 */
    /* JADX WARNING: type inference failed for: r5v53 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0213, code lost:
        r1.I.getRoot().setClickable(true);
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r5v29, types: [int, boolean] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x04f8  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0534  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0552  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x056b  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x056d  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x059b  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0644  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0451  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r27, int r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            boolean r2 = r1 instanceof com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.d
            r3 = 8
            r4 = 0
            if (r2 == 0) goto L_0x06fb
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$d r1 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.d) r1
            android.view.View r2 = r1.f13134a
            android.content.Context r2 = r2.getContext()
            java.util.List<com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean> r5 = r0.f37595q
            r6 = r28
            java.lang.Object r5 = r5.get(r6)
            r13 = r5
            com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean r13 = (com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean) r13
            if (r13 != 0) goto L_0x0021
            return
        L_0x0021:
            com.bumptech.glide.l r5 = com.bumptech.glide.c.E(r2)
            java.lang.String r6 = r13.getAvatarId()
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.view.n0.e(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            com.bumptech.glide.k r5 = r5.p(r6)
            r6 = 1111490560(0x42400000, float:48.0)
            int r6 = com.tplink.libtputility.platform.a.b(r2, r6)
            com.bumptech.glide.request.a r5 = r5.z0(r6)
            com.bumptech.glide.k r5 = (com.bumptech.glide.k) r5
            com.bumptech.glide.request.a r5 = r5.k()
            com.bumptech.glide.k r5 = (com.bumptech.glide.k) r5
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.g.ic_avatar_default
            com.bumptech.glide.request.a r5 = r5.z(r6)
            com.bumptech.glide.k r5 = (com.bumptech.glide.k) r5
            com.bumptech.glide.request.a r5 = r5.B0(r6)
            com.bumptech.glide.k r5 = (com.bumptech.glide.k) r5
            g8.n0 r6 = r1.I
            com.google.android.material.imageview.ShapeableImageView r6 = r6.f47434c
            r5.u1(r6)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47440i
            java.lang.String r6 = r13.getProfileName()
            r5.setText(r6)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47448q
            int r14 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_screen_time
            r5.setText(r14)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            r6 = 0
            r5.setBackground(r6)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            r5.setPadding(r4, r4, r4, r4)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            java.lang.String r6 = r13.getTerminalStatus()
            java.lang.String r15 = "PROTECTED"
            boolean r6 = r15.equals(r6)
            java.lang.String r7 = "OFFLINE"
            r12 = 2
            r11 = 1
            if (r6 == 0) goto L_0x009f
            java.lang.String r6 = r13.getOnlineStatus()
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x009f
            r6 = r11
            goto L_0x00a0
        L_0x009f:
            r6 = r12
        L_0x00a0:
            r5.setImportantForAccessibility(r6)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.j r6 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.j
            r6.<init>(r0, r13)
            r5.setOnClickListener(r6)
            java.lang.String r5 = r13.getTerminalStatus()
            boolean r5 = r15.equals(r5)
            if (r5 == 0) goto L_0x00db
            java.lang.String r5 = r13.getOnlineStatus()
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x00db
            android.view.View$OnClickListener r5 = r0.f37598t
            if (r5 == 0) goto L_0x00db
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            com.tplink.design.util.accessibility.d r5 = com.tplink.design.util.accessibility.g.g(r5)
            com.tplink.design.util.accessibility.d r5 = r5.g()
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.k r6 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.k
            r6.<init>(r2)
            r5.h(r6)
        L_0x00db:
            g8.n0 r5 = r1.I
            android.widget.ProgressBar r5 = r5.f47450s
            r5.setImportantForAccessibility(r12)
            java.lang.String r5 = r13.getTerminalStatus()
            java.lang.String r10 = "UNDONE"
            java.lang.String r9 = "LOCKED"
            r16 = -1
            if (r5 == 0) goto L_0x03a0
            java.lang.String r5 = r13.getTerminalStatus()
            r5.hashCode()
            int r6 = r5.hashCode()
            switch(r6) {
                case -2116912242: goto L_0x011c;
                case -2044123382: goto L_0x0113;
                case -1787350629: goto L_0x010a;
                case -591252731: goto L_0x00ff;
                default: goto L_0x00fc;
            }
        L_0x00fc:
            r5 = r16
            goto L_0x0124
        L_0x00ff:
            java.lang.String r6 = "EXPIRED"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0108
            goto L_0x00fc
        L_0x0108:
            r5 = 3
            goto L_0x0124
        L_0x010a:
            boolean r5 = r5.equals(r10)
            if (r5 != 0) goto L_0x0111
            goto L_0x00fc
        L_0x0111:
            r5 = r12
            goto L_0x0124
        L_0x0113:
            boolean r5 = r5.equals(r9)
            if (r5 != 0) goto L_0x011a
            goto L_0x00fc
        L_0x011a:
            r5 = r11
            goto L_0x0124
        L_0x011c:
            boolean r5 = r5.equals(r15)
            if (r5 != 0) goto L_0x0123
            goto L_0x00fc
        L_0x0123:
            r5 = r4
        L_0x0124:
            r6 = 4
            switch(r5) {
                case 0: goto L_0x02c3;
                case 1: goto L_0x021e;
                case 2: goto L_0x01a4;
                case 3: goto L_0x012a;
                default: goto L_0x0128;
            }
        L_0x0128:
            goto L_0x03a0
        L_0x012a:
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47446o
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_grey
            r5.setImageResource(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_profile_expired
            r5.setText(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            java.lang.String r8 = r2.getString(r7)
            r5.setContentDescription(r8)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            java.lang.String r7 = r2.getString(r7)
            r5.setContentDescription(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
            int r7 = androidx.core.content.ContextCompat.getColor(r2, r7)
            r5.setTextColor(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            int r7 = com.tplink.apps.design.c.k.common_manage
            r5.setDefaultText((int) r7)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47444m
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47433b
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            com.tplink.design.divider.MaterialDivider r5 = r5.f47438g
            r5.setVisibility(r6)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47448q
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47449r
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            com.tplink.apps.design.chart.BarChart r5 = r5.f47437f
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            r5.setClickable(r4)
            goto L_0x03a0
        L_0x01a4:
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47446o
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_yellow
            r5.setImageResource(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_setup_incomplete
            r5.setText(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            java.lang.String r7 = r2.getString(r7)
            r5.setContentDescription(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
            int r7 = androidx.core.content.ContextCompat.getColor(r2, r7)
            r5.setTextColor(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_continue_to_setup
            r5.setDefaultText((int) r7)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            java.lang.String r7 = r2.getString(r7)
            r5.setContentDescription(r7)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47444m
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47433b
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            com.tplink.design.divider.MaterialDivider r5 = r5.f47438g
            r5.setVisibility(r6)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47448q
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47449r
            r5.setVisibility(r3)
            g8.n0 r5 = r1.I
            com.tplink.apps.design.chart.BarChart r5 = r5.f47437f
            r5.setVisibility(r3)
        L_0x0213:
            g8.n0 r5 = r1.I
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            r5.setClickable(r11)
            goto L_0x03a0
        L_0x021e:
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47446o
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield_user_lock
            r5.setImageResource(r6)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            com.tplink.apps.feature.parentalcontrols.onthego.view.n0.k(r2, r5, r13)
            boolean r5 = r13.timeLimitEnabled()
            if (r5 == 0) goto L_0x0248
            java.lang.Integer r5 = r13.getTodayScreenTimeLimit()
            int r5 = r5.intValue()
            java.lang.Integer r6 = r13.getTodayScreenTimeUsed()
            int r6 = r6.intValue()
            if (r5 > r6) goto L_0x0248
            r5 = r11
            goto L_0x0249
        L_0x0248:
            r5 = r4
        L_0x0249:
            g8.n0 r6 = r1.I
            com.tplink.design.text.TPTextView r6 = r6.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_locked_text_color
            int r7 = androidx.core.content.ContextCompat.getColor(r2, r7)
            r6.setTextColor(r7)
            g8.n0 r6 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f47436e
            boolean r7 = r13.timeLimitEnabled()
            if (r7 == 0) goto L_0x0274
            java.lang.Integer r7 = r13.getTodayScreenTimeUsed()
            int r7 = r7.intValue()
            java.lang.Integer r8 = r13.getTodayScreenTimeLimit()
            int r8 = r8.intValue()
            if (r7 < r8) goto L_0x0274
            r7 = r3
            goto L_0x0275
        L_0x0274:
            r7 = r4
        L_0x0275:
            r6.setVisibility(r7)
            g8.n0 r6 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f47436e
            int r7 = com.tplink.apps.design.c.k.common_unlock
            int r8 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_unlock_device
            android.text.SpannableStringBuilder r8 = r0.k(r2, r7, r8)
            r6.setDefaultText((java.lang.CharSequence) r8)
            g8.n0 r6 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f47436e
            java.lang.String r7 = r2.getString(r7)
            r6.setContentDescription(r7)
            g8.n0 r6 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r6 = r6.f47444m
            if (r5 == 0) goto L_0x029a
            r5 = r4
            goto L_0x029b
        L_0x029a:
            r5 = r3
        L_0x029b:
            r6.setVisibility(r5)
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47433b
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            com.tplink.design.divider.MaterialDivider r5 = r5.f47438g
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47448q
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            android.widget.TextView r5 = r5.f47449r
            r5.setVisibility(r4)
            g8.n0 r5 = r1.I
            com.tplink.apps.design.chart.BarChart r5 = r5.f47437f
            r5.setVisibility(r4)
            goto L_0x0213
        L_0x02c3:
            java.lang.String r5 = "ONLINE"
            java.lang.String r6 = r13.getOnlineStatus()
            boolean r17 = r5.equals(r6)
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47446o
            if (r17 == 0) goto L_0x02d6
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kidshield
            goto L_0x02d8
        L_0x02d6:
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_attention_grey
        L_0x02d8:
            r5.setImageResource(r6)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r8 = r5.f47447p
            if (r17 == 0) goto L_0x02ed
            int r5 = com.tplink.apps.design.c.k.common_online
            java.lang.String r5 = r2.getString(r5)
            r3 = r8
            r23 = r9
            r24 = r10
            goto L_0x0315
        L_0x02ed:
            com.tplink.apps.extensions.spannable.a r5 = com.tplink.apps.extensions.spannable.a.H()
            int r6 = com.tplink.apps.design.c.k.common_offline
            java.lang.String r7 = r2.getString(r6)
            int r18 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_terminal_offline
            r19 = 0
            r20 = 16
            r21 = 16
            r22 = 0
            r6 = r2
            r3 = r8
            r8 = r18
            r23 = r9
            r9 = r19
            r24 = r10
            r10 = r20
            r11 = r21
            r12 = r22
            android.text.SpannableStringBuilder r5 = r5.A(r6, r7, r8, r9, r10, r11, r12)
        L_0x0315:
            r3.setText(r5)
            g8.n0 r3 = r1.I
            com.tplink.design.text.TPTextView r3 = r3.f47447p
            if (r17 == 0) goto L_0x0321
            int r5 = com.tplink.apps.design.c.k.common_online
            goto L_0x0323
        L_0x0321:
            int r5 = com.tplink.apps.design.c.k.common_offline
        L_0x0323:
            java.lang.String r5 = r2.getString(r5)
            r3.setContentDescription(r5)
            int r3 = pb.b.c.colorOnSuccessContainer
            int r3 = e7.c.c(r2, r3)
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r5 = r5.f47447p
            if (r17 == 0) goto L_0x0337
            goto L_0x0339
        L_0x0337:
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
        L_0x0339:
            int r3 = androidx.core.content.ContextCompat.getColor(r2, r3)
            r5.setTextColor(r3)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            int r5 = com.tplink.apps.design.c.k.common_lock
            int r6 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_lock_device
            android.text.SpannableStringBuilder r6 = r0.k(r2, r5, r6)
            r3.setDefaultText((java.lang.CharSequence) r6)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            java.lang.String r5 = r2.getString(r5)
            r3.setContentDescription(r5)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            boolean r5 = r13.timeLimitEnabled()
            if (r5 == 0) goto L_0x036d
            r5 = r4
            goto L_0x036f
        L_0x036d:
            r5 = 8
        L_0x036f:
            r3.setVisibility(r5)
            g8.n0 r3 = r1.I
            android.widget.ImageView r3 = r3.f47433b
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.divider.MaterialDivider r3 = r3.f47438g
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            android.widget.TextView r3 = r3.f47448q
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            android.widget.TextView r3 = r3.f47449r
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            com.tplink.apps.design.chart.BarChart r3 = r3.f47437f
            r3.setVisibility(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.card.TPConstraintCardView r3 = r3.getRoot()
            r5 = 1
            r3.setClickable(r5)
            goto L_0x03a5
        L_0x03a0:
            r23 = r9
            r24 = r10
            r5 = r11
        L_0x03a5:
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            int r6 = com.tplink.apps.design.c.k.common_adjust
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_adjust
            android.text.SpannableStringBuilder r7 = r0.k(r2, r6, r7)
            r3.setDefaultText((java.lang.CharSequence) r7)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            java.lang.String r6 = r2.getString(r6)
            r3.setContentDescription(r6)
            g8.n0 r3 = r1.I
            com.tplink.design.text.TPTextView r3 = r3.f47447p
            java.lang.CharSequence r3 = r3.getContentDescription()
            if (r3 != 0) goto L_0x03de
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            java.lang.String[] r6 = new java.lang.String[r5]
            java.lang.String r7 = r13.getProfileName()
            r6[r4] = r7
            java.lang.String r6 = com.tplink.design.util.accessibility.g.s(r6)
            r3.setContentDescription(r6)
            r6 = 2
            goto L_0x0400
        L_0x03de:
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            r6 = 2
            java.lang.String[] r7 = new java.lang.String[r6]
            java.lang.String r8 = r13.getProfileName()
            r7[r4] = r8
            g8.n0 r8 = r1.I
            com.tplink.design.text.TPTextView r8 = r8.f47447p
            java.lang.CharSequence r8 = r8.getContentDescription()
            java.lang.String r8 = r8.toString()
            r7[r5] = r8
            java.lang.String r7 = com.tplink.design.util.accessibility.g.s(r7)
            r3.setContentDescription(r7)
        L_0x0400:
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            r3.setTag(r13)
            java.lang.String r3 = r13.getTerminalStatus()
            boolean r3 = r15.equals(r3)
            if (r3 != 0) goto L_0x0432
            java.lang.String r3 = r13.getTerminalStatus()
            r7 = r23
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x0432
            java.lang.String r3 = r13.getTerminalStatus()
            r7 = r24
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L_0x042a
            goto L_0x0432
        L_0x042a:
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            r3.setClickable(r4)
            goto L_0x0445
        L_0x0432:
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            r3.setClickable(r5)
            g8.n0 r3 = r1.I
            androidx.constraintlayout.helper.widget.Layer r3 = r3.f47443l
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.l r7 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.l
            r7.<init>(r0)
            r3.setOnClickListener(r7)
        L_0x0445:
            java.util.HashMap<java.lang.String, java.lang.Integer> r3 = r0.f37596r
            java.lang.String r7 = r13.getProfileId()
            boolean r3 = r3.containsKey(r7)
            if (r3 == 0) goto L_0x04f8
            g8.n0 r3 = r1.I
            com.tplink.design.indicator.TPLoadingIndicator r3 = r3.f47439h
            r3.setVisibility(r4)
            java.util.HashMap<java.lang.String, java.lang.Integer> r3 = r0.f37596r
            java.lang.String r7 = r13.getProfileId()
            java.lang.Object r3 = r3.get(r7)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x048a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r16)
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto L_0x048a
            g8.n0 r7 = r1.I
            com.tplink.design.text.TPTextView r7 = r7.f47447p
            int r8 = r3.intValue()
            r7.setText(r8)
            g8.n0 r7 = r1.I
            com.tplink.design.text.TPTextView r7 = r7.f47447p
            int r3 = r3.intValue()
            java.lang.String r3 = r2.getString(r3)
            r7.setContentDescription(r3)
        L_0x048a:
            g8.n0 r3 = r1.I
            com.tplink.design.text.TPTextView r3 = r3.f47447p
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.a.kid_shield_expired_text_color
            int r7 = androidx.core.content.ContextCompat.getColor(r2, r7)
            r3.setTextColor(r7)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_unlocking_device
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.util.HashMap<java.lang.String, java.lang.Integer> r8 = r0.f37596r
            java.lang.String r9 = r13.getProfileId()
            java.lang.Object r8 = r8.get(r9)
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 != 0) goto L_0x04ca
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_locking_device
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.util.HashMap<java.lang.String, java.lang.Integer> r8 = r0.f37596r
            java.lang.String r9 = r13.getProfileId()
            java.lang.Object r8 = r8.get(r9)
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L_0x04c8
            goto L_0x04ca
        L_0x04c8:
            r11 = r4
            goto L_0x04cb
        L_0x04ca:
            r11 = r5
        L_0x04cb:
            r3.setInProgress(r11)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            int r7 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_adjusting_time
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.util.HashMap<java.lang.String, java.lang.Integer> r8 = r0.f37596r
            java.lang.String r9 = r13.getProfileId()
            java.lang.Object r8 = r8.get(r9)
            boolean r7 = java.util.Objects.equals(r7, r8)
            r3.setInProgress(r7)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            r3.setEnabled(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            r3.setEnabled(r4)
            goto L_0x052a
        L_0x04f8:
            g8.n0 r3 = r1.I
            com.tplink.design.indicator.TPLoadingIndicator r3 = r3.f47439h
            r7 = 8
            r3.setVisibility(r7)
            android.view.View r3 = r1.f13134a
            android.content.Context r3 = r3.getContext()
            g8.n0 r7 = r1.I
            com.tplink.design.text.TPTextView r7 = r7.f47447p
            r0.b0(r3, r7, r13)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            r3.setInProgress(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            r3.setInProgress(r4)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47436e
            r3.setEnabled(r5)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            r3.setEnabled(r5)
        L_0x052a:
            g8.n0 r3 = r1.I
            android.widget.TextView r3 = r3.f47448q
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L_0x0552
            int[] r3 = new int[r6]
            g8.n0 r7 = r1.I
            android.widget.TextView r7 = r7.f47449r
            int r7 = r7.getId()
            r3[r4] = r7
            g8.n0 r7 = r1.I
            android.widget.TextView r7 = r7.f47448q
            int r7 = r7.getId()
            r3[r5] = r7
            g8.n0 r7 = r1.I
            androidx.constraintlayout.helper.widget.Layer r7 = r7.f47442k
            r7.setReferencedIds(r3)
            goto L_0x0565
        L_0x0552:
            int[] r3 = new int[r5]
            g8.n0 r7 = r1.I
            android.widget.TextView r7 = r7.f47449r
            int r7 = r7.getId()
            r3[r4] = r7
            g8.n0 r7 = r1.I
            androidx.constraintlayout.helper.widget.Layer r7 = r7.f47442k
            r7.setReferencedIds(r3)
        L_0x0565:
            java.lang.Integer r3 = r13.getTodayScreenTimeUsed()
            if (r3 != 0) goto L_0x056d
            r3 = r4
            goto L_0x0575
        L_0x056d:
            java.lang.Integer r3 = r13.getTodayScreenTimeUsed()
            int r3 = r3.intValue()
        L_0x0575:
            java.lang.String r3 = b7.b.c0(r2, r3)
            java.lang.Integer r7 = r13.getTodayScreenTimeLimit()
            if (r7 == 0) goto L_0x0644
            java.lang.Integer r7 = r13.getTodayScreenTimeLimit()
            int r7 = r7.intValue()
            r8 = 1440(0x5a0, float:2.018E-42)
            if (r7 > r8) goto L_0x0644
            java.lang.Integer r7 = r13.getTodayScreenTimeLimit()
            int r7 = r7.intValue()
            if (r7 < 0) goto L_0x0644
            boolean r7 = r13.timeLimitEnabled()
            if (r7 == 0) goto L_0x0644
            java.lang.Integer r7 = r13.getTodayScreenTimeLimit()
            int r7 = r7.intValue()
            java.lang.Integer r8 = r13.getTodayScreenTimeUsed()
            if (r8 != 0) goto L_0x05ab
            r8 = r4
            goto L_0x05b3
        L_0x05ab:
            java.lang.Integer r8 = r13.getTodayScreenTimeUsed()
            int r8 = r8.intValue()
        L_0x05b3:
            int r9 = r13.getAdjustTime()
            r10 = -1440(0xfffffffffffffa60, float:NaN)
            if (r9 != r10) goto L_0x05bc
            r7 = r8
        L_0x05bc:
            if (r7 > 0) goto L_0x05c2
            r7 = 100
            r9 = r4
            goto L_0x05ca
        L_0x05c2:
            int r9 = r8 * 100
            int r9 = r9 / r7
            r25 = r9
            r9 = r7
            r7 = r25
        L_0x05ca:
            g8.n0 r10 = r1.I
            android.widget.ProgressBar r10 = r10.f47450s
            r10.setVisibility(r4)
            g8.n0 r10 = r1.I
            android.widget.ProgressBar r10 = r10.f47450s
            r10.setProgress(r7)
            int r7 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_limit_time_used
            java.lang.Object[] r10 = new java.lang.Object[r5]
            java.lang.String r11 = r0.l(r2, r9, r8)
            r10[r4] = r11
            java.lang.String r17 = r2.getString(r7, r10)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            java.lang.String r10 = " %s"
            r7.append(r10)
            java.lang.String r16 = r7.toString()
            com.tplink.apps.extensions.spannable.a r15 = com.tplink.apps.extensions.spannable.a.H()
            java.lang.String r18 = "sans-serif-body"
            r7 = 16
            int r19 = r0.O(r2, r7)
            int r7 = pb.b.e.tpds_color_text_color_secondary
            int r20 = androidx.core.content.ContextCompat.getColor(r2, r7)
            android.text.SpannableString r7 = r15.u(r16, r17, r18, r19, r20)
            g8.n0 r10 = r1.I
            android.widget.TextView r10 = r10.f47449r
            r10.setText(r7)
            r7 = 3
            java.lang.String[] r7 = new java.lang.String[r7]
            java.lang.String r10 = r2.getString(r14)
            r7[r4] = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r3)
            java.lang.String r3 = " "
            r10.append(r3)
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_used
            java.lang.String r3 = r2.getString(r3)
            r10.append(r3)
            java.lang.String r3 = r10.toString()
            r7[r5] = r3
            java.lang.String r3 = r0.m(r2, r9, r8)
            r7[r6] = r3
            java.lang.String r3 = com.tplink.design.util.accessibility.g.s(r7)
            goto L_0x0673
        L_0x0644:
            r7 = 3
            g8.n0 r8 = r1.I
            android.widget.ProgressBar r8 = r8.f47450s
            r9 = 8
            r8.setVisibility(r9)
            g8.n0 r8 = r1.I
            android.widget.TextView r8 = r8.f47449r
            java.lang.Object[] r9 = new java.lang.Object[r6]
            r9[r4] = r3
            java.lang.String r10 = ""
            r9[r5] = r10
            java.lang.String r11 = "%s %s"
            java.lang.String r9 = java.lang.String.format(r11, r9)
            r8.setText(r9)
            java.lang.String[] r7 = new java.lang.String[r7]
            java.lang.String r8 = r2.getString(r14)
            r7[r4] = r8
            r7[r5] = r3
            r7[r6] = r10
            java.lang.String r3 = com.tplink.design.util.accessibility.g.s(r7)
        L_0x0673:
            g8.n0 r5 = r1.I
            androidx.constraintlayout.helper.widget.Layer r5 = r5.f47442k
            r5.setContentDescription(r3)
            java.util.Map<java.lang.String, java.util.List<java.lang.Integer>> r3 = r0.f35995j
            java.lang.String r5 = r13.getProfileId()
            java.lang.Object r3 = r3.get(r5)
            java.util.List r3 = (java.util.List) r3
            java.util.Map<java.lang.String, java.util.List<java.lang.Integer>> r5 = r0.f35995j
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0697
            if (r3 == 0) goto L_0x0697
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x0697
            goto L_0x06a6
        L_0x0697:
            java.util.ArrayList r3 = new java.util.ArrayList
            r5 = 24
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.util.List r4 = java.util.Collections.nCopies(r5, r4)
            r3.<init>(r4)
        L_0x06a6:
            r0.o(r1, r3, r2)
            g8.n0 r2 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f47436e
            r2.setTag(r13)
            g8.n0 r2 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f47444m
            r2.setTag(r13)
            g8.n0 r2 = r1.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            r2.setTag(r13)
            g8.n0 r2 = r1.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.m r3 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.m
            r3.<init>(r0, r13)
            r2.setOnClickListener(r3)
            g8.n0 r2 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f47436e
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.n r3 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.n
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
            g8.n0 r2 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f47444m
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.o r3 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.o
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
            g8.n0 r2 = r1.I
            androidx.constraintlayout.helper.widget.Layer r2 = r2.f47443l
            com.tplink.design.util.accessibility.d r2 = com.tplink.design.util.accessibility.g.g(r2)
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.p r3 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.p
            r3.<init>(r1)
            com.tplink.design.util.accessibility.d r1 = r2.h(r3)
            r1.g()
            goto L_0x0759
        L_0x06fb:
            r9 = r3
            boolean r2 = r1 instanceof com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.c
            if (r2 == 0) goto L_0x0759
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$c r1 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.c) r1
            g8.m0 r2 = r1.I
            com.tplink.design.blank.TPBlankView r2 = r2.f47416d
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kid_shield_empty
            r2.setBlankImage((int) r3)
            g8.m0 r2 = r1.I
            com.tplink.design.blank.TPBlankView r2 = r2.f47416d
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_empty_profile_note
            r2.setBlankLabel((int) r3)
            g8.m0 r2 = r1.I
            android.widget.Button r2 = r2.f47417e
            boolean r3 = r0.f35986a
            if (r3 != 0) goto L_0x0724
            boolean r3 = r0.f37597s
            if (r3 == 0) goto L_0x0721
            goto L_0x0724
        L_0x0721:
            int r3 = com.tplink.apps.design.c.k.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower
            goto L_0x0726
        L_0x0724:
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.on_the_go_create_profile
        L_0x0726:
            r2.setText(r3)
            g8.m0 r2 = r1.I
            com.google.android.material.card.MaterialCardView r2 = r2.f47414b
            boolean r3 = r0.f37597s
            if (r3 == 0) goto L_0x0733
            r3 = r4
            goto L_0x0734
        L_0x0733:
            r3 = r9
        L_0x0734:
            r2.setVisibility(r3)
            g8.m0 r2 = r1.I
            com.tplink.design.text.TPTextViewDrawable r2 = r2.f47415c
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_beta_limit_note
            r2.setText(r3)
            g8.m0 r2 = r1.I
            com.tplink.design.text.TPTextViewDrawable r2 = r2.f47415c
            int r3 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_kid_shield_notice
            r2.setCompoundDrawablesRelativeWithIntrinsicBounds((int) r3, (int) r4, (int) r4, (int) r4)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$e r2 = r0.f35994i
            if (r2 == 0) goto L_0x0759
            g8.m0 r1 = r1.I
            android.widget.Button r1 = r1.f47417e
            com.tplink.apps.feature.parentalcontrols.onthego.adapter.q r2 = new com.tplink.apps.feature.parentalcontrols.onthego.adapter.q
            r2.<init>(r0)
            r1.setOnClickListener(r2)
        L_0x0759:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.adapter.s.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new q3.c(m0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new q3.d(n0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
