package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Intent;
import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.design.c;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;

@AndroidEntryPoint
public class DpiDateModeSelectActivity extends e4 {
    public static final String E3 = "dpi_usage_page";
    public static final String E4 = "dpi_client_page";
    public static final String G5 = "0";
    public static final String M3 = "dpi_all_client_page";
    public static final String M4 = "is_app_usage";
    public static final String S4 = "client_id";
    public static final String V2 = "dpi_page_state";

    /* renamed from: w3  reason: collision with root package name */
    public static final String f36759w3 = "dpi_all_usage_page";
    private ProfileInsightDpiUsedAppCategory O2;

    /* renamed from: v2  reason: collision with root package name */
    private String f36760v2 = f36759w3;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f36761w2 = true;

    /* renamed from: x2  reason: collision with root package name */
    private String f36762x2 = "";

    /* renamed from: y2  reason: collision with root package name */
    private ProfileInsightDpiUsedApp f36763y2;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void z2() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f36760v2
            int r1 = r0.hashCode()
            r2 = 0
            r3 = 2
            r4 = 1
            switch(r1) {
                case -1895067999: goto L_0x002b;
                case -1816412529: goto L_0x0021;
                case -424034813: goto L_0x0017;
                case 1001986797: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0035
        L_0x000d:
            java.lang.String r1 = "dpi_all_usage_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 3
            goto L_0x0036
        L_0x0017:
            java.lang.String r1 = "dpi_all_client_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r2
            goto L_0x0036
        L_0x0021:
            java.lang.String r1 = "dpi_usage_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r3
            goto L_0x0036
        L_0x002b:
            java.lang.String r1 = "dpi_client_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r4
            goto L_0x0036
        L_0x0035:
            r0 = -1
        L_0x0036:
            if (r0 == 0) goto L_0x006a
            if (r0 == r4) goto L_0x006a
            if (r0 == r3) goto L_0x003f
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_most_used_title
            goto L_0x006c
        L_0x003f:
            java.lang.String r0 = r5.f36762x2
            R r1 = r5.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r1
            boolean r1 = r1.m()
            if (r1 != 0) goto L_0x0070
            R r1 = r5.M
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r1
            boolean r1 = r1.x0()
            if (r1 == 0) goto L_0x0070
            T r1 = r5.J
            g8.f r1 = (g8.f) r1
            android.widget.LinearLayout r1 = r1.f47252d
            r3 = 8
            r1.setVisibility(r3)
            T r1 = r5.J
            g8.f r1 = (g8.f) r1
            androidx.viewpager2.widget.ViewPager2 r1 = r1.f47254f
            r1.setUserInputEnabled(r2)
            goto L_0x0070
        L_0x006a:
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_daily_traffic_hours
        L_0x006c:
            java.lang.String r0 = r5.getString(r0)
        L_0x0070:
            T r1 = r5.J
            g8.f r1 = (g8.f) r1
            com.tplink.design.topbar.TPMaterialToolBar r1 = r1.f47253e
            r1.setTitle(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiDateModeSelectActivity.z2():void");
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        String str;
        super.i2();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f36761w2 = extras.getBoolean(M4);
            this.f36760v2 = extras.getString(V2);
            this.f36762x2 = extras.getString("client_id");
            boolean z10 = this.f36761w2;
            Serializable serializable = extras.getSerializable(DpiTypeUsageFragment.Q);
            if (z10) {
                ProfileInsightDpiUsedApp profileInsightDpiUsedApp = (ProfileInsightDpiUsedApp) serializable;
                this.f36763y2 = profileInsightDpiUsedApp;
                if (profileInsightDpiUsedApp != null) {
                    str = (profileInsightDpiUsedApp.getAppId() == null || "0".equals(this.f36763y2.getAppId())) ? getString(c.k.homecare_network_scanner_name_generic) : this.f36763y2.getAppName();
                } else {
                    return;
                }
            } else {
                ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory = (ProfileInsightDpiUsedAppCategory) serializable;
                this.O2 = profileInsightDpiUsedAppCategory;
                if (profileInsightDpiUsedAppCategory != null) {
                    str = profileInsightDpiUsedAppCategory.getCategoryName();
                } else {
                    return;
                }
            }
            this.f36762x2 = str;
        }
    }

    /* access modifiers changed from: protected */
    public void l2() {
        super.l2();
        z2();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.fragment.app.Fragment v2() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f36760v2
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1895067999: goto L_0x002a;
                case -1816412529: goto L_0x0020;
                case -424034813: goto L_0x0016;
                case 1001986797: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0034
        L_0x000c:
            java.lang.String r1 = "dpi_all_usage_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0034
            r0 = 3
            goto L_0x0035
        L_0x0016:
            java.lang.String r1 = "dpi_all_client_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0034
            r0 = 0
            goto L_0x0035
        L_0x0020:
            java.lang.String r1 = "dpi_usage_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0034
            r0 = r2
            goto L_0x0035
        L_0x002a:
            java.lang.String r1 = "dpi_client_page"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0034
            r0 = r3
            goto L_0x0035
        L_0x0034:
            r0 = -1
        L_0x0035:
            if (r0 == 0) goto L_0x0060
            if (r0 == r3) goto L_0x0060
            if (r0 == r2) goto L_0x0046
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.Z
            java.lang.String r1 = r4.P
            boolean r2 = r4.f36761w2
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment.c4(r0, r1, r2)
            return r0
        L_0x0046:
            boolean r0 = r4.f36761w2
            if (r0 == 0) goto L_0x0055
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.Z
            java.lang.String r1 = r4.P
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp r2 = r4.f36763y2
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.z4(r0, r1, r2)
            return r0
        L_0x0055:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.Z
            java.lang.String r1 = r4.P
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory r2 = r4.O2
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiTypeUsageFragment.A4(r0, r1, r2)
            return r0
        L_0x0060:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r0 = r4.Z
            java.lang.String r1 = r4.P
            java.lang.String r2 = r4.f36760v2
            java.lang.String r3 = r4.f36762x2
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment.i5(r0, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiDateModeSelectActivity.v2():androidx.fragment.app.Fragment");
    }
}
