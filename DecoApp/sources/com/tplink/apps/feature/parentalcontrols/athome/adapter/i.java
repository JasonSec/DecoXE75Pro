package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.d1;

public class i extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    protected e f35848a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35849b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f35850c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, ProfileAppMetadata> f35851d = new HashMap();

    public i(e eVar) {
        this.f35848a = new e(eVar);
        o();
    }

    private String g(Context context, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (!"daily".equals(profileDpiAppLimitRule.getMode())) {
            return "workday".equals(profileDpiAppLimitRule.getMode()) ? context.getString(c.h.family_care_time_mode_workday) : context.getString(c.h.family_care_time_mode_custom);
        }
        int intValue = profileDpiAppLimitRule.getDailyTime() == null ? 0 : profileDpiAppLimitRule.getDailyTime().intValue();
        StringBuilder sb2 = new StringBuilder();
        int i10 = intValue / 60;
        sb2.append(i10);
        sb2.append(context.getString(c.k.parent_control_time_limit_dail_time_hour));
        String sb3 = sb2.toString();
        int i11 = intValue % 60;
        if (i11 != 0) {
            if (i10 == 0) {
                sb3 = i11 + context.getString(c.k.common_unit_minute_title);
            } else {
                sb3 = sb3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i11 + context.getString(c.k.common_unit_minute_title);
            }
        }
        return sb3 + ", " + context.getString(c.h.family_care_time_mode_daily);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 i(d dVar) {
        this.f35850c.onLongClick(dVar.T());
        return null;
    }

    private void l(d dVar) {
        TPThreeLineItemView T = dVar.T();
        Context context = T.getContext();
        RecyclerView.m mVar = (RecyclerView.m) T.getLayoutParams();
        mVar.height = -2;
        dVar.T().setLayoutParams(mVar);
        ((ConstraintLayout.b) T.getTitle().getLayoutParams()).topMargin = a.b(context, 10.0f);
        ((ConstraintLayout.b) T.getContent().getLayoutParams()).f7629z = a.b(context, 10.0f);
        ((ConstraintLayout.b) T.getDetail().getLayoutParams()).bottomMargin = a.b(context, 10.0f);
    }

    private void o() {
        e eVar = this.f35848a;
        if (eVar != null && eVar.f() != null && !this.f35848a.f().isEmpty()) {
            for (ProfileDpiAppLimitRule sortCategoryList : this.f35848a.f()) {
                sortCategoryList.sortCategoryList();
            }
        }
    }

    /* access modifiers changed from: protected */
    public ProfileDpiAppLimitRule f(int i10) {
        List<ProfileDpiAppLimitRule> f10 = this.f35848a.f();
        Objects.requireNonNull(f10);
        return new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) f10.get(i10));
    }

    public int getItemCount() {
        e eVar = this.f35848a;
        if (eVar == null || eVar.f() == null) {
            return 0;
        }
        return this.f35848a.f().size();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0098 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String h(android.content.Context r5, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.List r1 = r6.getCategoryList()
            r2 = 0
            if (r1 == 0) goto L_0x002c
            java.util.List r1 = r6.getCategoryList()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x002c
            java.util.List r1 = r6.getCategoryList()
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.utils.e.d(r1)
            java.lang.String r1 = r5.getString(r1)
        L_0x0028:
            r0.append(r1)
            goto L_0x0053
        L_0x002c:
            java.util.List r1 = r6.getAppList()
            if (r1 == 0) goto L_0x0053
            java.util.List r1 = r6.getAppList()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0053
            java.util.Map<java.lang.String, com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata> r1 = r4.f35851d
            java.util.List r3 = r6.getAppList()
            java.lang.Object r3 = r3.get(r2)
            java.lang.Object r1 = r1.get(r3)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata r1 = (com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata) r1
            if (r1 == 0) goto L_0x0053
            java.lang.String r1 = r1.getLocalizeAppName()
            goto L_0x0028
        L_0x0053:
            java.util.List r1 = r6.getCategoryList()
            if (r1 != 0) goto L_0x005b
            r1 = r2
            goto L_0x0063
        L_0x005b:
            java.util.List r1 = r6.getCategoryList()
            int r1 = r1.size()
        L_0x0063:
            java.util.List r3 = r6.getAppList()
            if (r3 != 0) goto L_0x006b
            r6 = r2
            goto L_0x0073
        L_0x006b:
            java.util.List r6 = r6.getAppList()
            int r6 = r6.size()
        L_0x0073:
            int r1 = r1 + r6
            r6 = 1
            int r1 = r1 - r6
            if (r1 <= 0) goto L_0x008e
            java.lang.String r3 = ", & "
            r0.append(r3)
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_dpi_app_limit_item_title
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r6[r2] = r1
            java.lang.String r5 = r5.getString(r3, r6)
            r0.append(r5)
        L_0x008e:
            java.lang.String r5 = r0.toString()
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x009b
            java.lang.String r5 = "--"
            return r5
        L_0x009b:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.i.h(android.content.Context, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule):java.lang.String");
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        ProfileDpiAppLimitRule f10 = f(i10);
        boolean z10 = false;
        dVar.T().getTitle().setSingleLine(false);
        dVar.T().getContent().setSingleLine(false);
        dVar.T().setTitleText(h(dVar.T().getContext(), f10));
        dVar.T().setContentText(g(dVar.T().getContext(), f10));
        if (f10.getEnable() == null || f10.getEnable().booleanValue()) {
            dVar.T().getDetail().setText((CharSequence) null);
            dVar.T().getDetail().setVisibility(8);
        } else {
            dVar.T().getDetail().setText(c.k.common_disabled);
            dVar.T().getDetail().setVisibility(0);
        }
        dVar.T().setTag(f10);
        dVar.T().setOnClickListener(this.f35849b);
        dVar.T().setOnLongClickListener(this.f35850c);
        TPThreeLineItemView T = dVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
        com.tplink.design.util.accessibility.d g10 = g.g(dVar.T());
        int i11 = c.h.parent_control_delete_limit;
        g10.q(i11, dVar.T().getContext().getString(i11), new h(this, dVar));
    }

    @NonNull
    /* renamed from: k */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        d S = d.S(viewGroup);
        l(S);
        return S;
    }

    public void m(View.OnClickListener onClickListener) {
        this.f35849b = onClickListener;
    }

    public void n(View.OnLongClickListener onLongClickListener) {
        this.f35850c = onLongClickListener;
    }

    public void p(e eVar) {
        this.f35848a = new e(eVar);
        o();
        notifyDataSetChanged();
    }

    public void q(Map<String, ProfileAppMetadata> map) {
        this.f35851d.clear();
        this.f35851d.putAll(map);
        notifyDataSetChanged();
    }
}
