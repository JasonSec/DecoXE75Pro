package com.tplink.tpm5.component.appwidget.parentcontrol.normal;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity;
import com.tplink.libtpnetwork.cloud.basic.repository.WidgetParentalControlRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtputility.platform.a;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.e;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.appwidget.parentcontrol.InsightsBarchartView;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity;
import io.reactivex.e0;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import xd.b;

public class z extends e {

    /* renamed from: h  reason: collision with root package name */
    private u0 f60315h;

    /* renamed from: i  reason: collision with root package name */
    private com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 f60316i;

    /* renamed from: j  reason: collision with root package name */
    private n0 f60317j;

    /* renamed from: k  reason: collision with root package name */
    private k0 f60318k;

    /* renamed from: l  reason: collision with root package name */
    private WidgetParentalControlRepository f60319l;

    protected z(Context context) {
        super(context);
    }

    private boolean A0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, Map<String, HomeCareOwnerBean> map, Integer num, String str, Boolean bool, boolean z10) {
        AppWidgetManager appWidgetManager2 = appWidgetManager;
        boolean z11 = z10;
        boolean z12 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        RemoteViews clone = remoteViews.clone();
        c cVar = this.f60106d;
        String z13 = cVar != null ? cVar.z() : null;
        String[] split = str.split(AppInfo.f17638o);
        String str2 = split[0];
        String str3 = split[1];
        HomeCareOwnerBean homeCareOwnerBean = map.get(str2);
        if (!b.i(str2) && homeCareOwnerBean != null) {
            Integer valueOf = Integer.valueOf(T(homeCareOwnerBean.getClientList()));
            if (homeCareOwnerBean.getInternetBlocked().booleanValue() || !(homeCareOwnerBean.getTodayOnlineTime() == null || homeCareOwnerBean.getTodayAllowMaxTime() == null || homeCareOwnerBean.getTodayOnlineTime().intValue() < homeCareOwnerBean.getTodayAllowMaxTime().intValue())) {
                z12 = true;
            }
            String Q = Q(z12, homeCareOwnerBean.getClientList().isEmpty(), valueOf);
            int V = V(z12, homeCareOwnerBean.getClientList().isEmpty(), valueOf);
            String R = R(homeCareOwnerBean, z11);
            H0(clone, z11);
            J(clone, z11, str2, homeCareOwnerListResult.getOwnerList().indexOf(homeCareOwnerBean));
            z0(clone, Q, V, R, homeCareOwnerBean, z10);
            appWidgetManager.updateAppWidget(num.intValue(), clone);
            z12 = true;
        }
        if (!z12 && Boolean.TRUE.equals(bool)) {
            B0(appWidgetManager, clone, num.intValue(), Objects.equals(z13, str3));
        }
        return true;
    }

    private void B0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, int i10, boolean z10) {
        if (z10) {
            this.f60315h.S2(i10, "");
        }
        remoteViews.setViewVisibility(R.id.is_pro_view, 8);
        remoteViews.setViewVisibility(R.id.no_pro_view, 8);
        remoteViews.setViewVisibility(R.id.no_found_profile_view, 0);
        remoteViews.setViewVisibility(R.id.create_profile_view, 8);
        remoteViews.setTextViewText(R.id.not_found_profile_tv, this.f60103a.getString(z10 ? R.string.widget_parent_control_no_profile : R.string.widget_parent_control_network_changed));
        remoteViews.setOnClickPendingIntent(R.id.no_found_profile_view, i.i(this.f60103a, i.f60174w, MainActivity.class, W(), (Bundle) null, false));
        appWidgetManager.updateAppWidget(i10, remoteViews);
    }

    private void D0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60318k.W().flatMap(new h(this)).doOnNext(new i(this, appWidgetManager, remoteViews)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        this.f60319l.T2(this.f60106d.z(), this.f60106d.B(), com.tplink.tpm5.base.e.s().n()).observeOn(io.reactivex.schedulers.b.d()).doOnNext(new j(this, appWidgetManager, remoteViews)).subscribe();
    }

    private void F0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60318k.W().flatMap(new s(this)).doOnNext(new t(this, appWidgetManager, remoteViews)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        this.f60319l.T2(this.f60106d.z(), this.f60106d.B(), com.tplink.tpm5.base.e.s().n()).observeOn(io.reactivex.schedulers.b.d()).doOnNext(new u(this, appWidgetManager, remoteViews)).subscribe();
    }

    private void H0(RemoteViews remoteViews, boolean z10) {
        int i10 = 0;
        remoteViews.setViewVisibility(R.id.is_pro_view, z10 ? 0 : 8);
        if (z10) {
            i10 = 8;
        }
        remoteViews.setViewVisibility(R.id.no_pro_view, i10);
        remoteViews.setViewVisibility(R.id.no_found_profile_view, 8);
        remoteViews.setViewVisibility(R.id.create_profile_view, 8);
    }

    private void I0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, int i10, List<Integer> list) {
        int g10 = a.g(this.f60103a);
        int b10 = a.b(this.f60103a, 200.0f);
        Bitmap createBitmap = Bitmap.createBitmap(g10, b10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        InsightsBarchartView insightsBarchartView = new InsightsBarchartView(this.f60103a);
        insightsBarchartView.setViewParams(g10, b10);
        insightsBarchartView.b(list);
        insightsBarchartView.draw(canvas);
        remoteViews.setImageViewBitmap(R.id.is_pro_member_online_details, createBitmap);
        appWidgetManager.updateAppWidget(i10, remoteViews);
    }

    private void J(RemoteViews remoteViews, boolean z10, String str, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        remoteViews.setOnClickPendingIntent(z10 ? R.id.is_pro_view : R.id.no_pro_view, i.i(this.f60103a, i10 + i.f60176y, AtHomeInsightsActivity.class, W(), bundle, true));
    }

    /* access modifiers changed from: private */
    /* renamed from: J0 */
    public void f0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, ProfileElapsedTimeInfo profileElapsedTimeInfo) {
        if (profileElapsedTimeInfo != null) {
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (ProfileElapsedTimeInfo.ProfileSpendTimeBean next : profileElapsedTimeInfo.getProfileSpendTimeList()) {
                hashMap.put(next.getProfileId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new m(this, remoteViews, hashMap, appWidgetManager)).subscribe();
        }
    }

    private void K(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.is_pro_view, 8);
        remoteViews.setViewVisibility(R.id.no_pro_view, 8);
        remoteViews.setViewVisibility(R.id.no_found_profile_view, 8);
        remoteViews.setViewVisibility(R.id.create_profile_view, 0);
        Bundle bundle = new Bundle();
        bundle.putBoolean(i.H, true);
        remoteViews.setOnClickPendingIntent(R.id.create_profile_btn, i.i(this.f60103a, i.f60173v, MainActivity.class, W(), bundle, true));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, W()), remoteViews);
    }

    /* access modifiers changed from: private */
    /* renamed from: K0 */
    public void e0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, OwnerListResult ownerListResult) {
        if (ownerListResult != null) {
            if (ownerListResult.getOwnerList() == null || ownerListResult.getOwnerList().isEmpty()) {
                K(appWidgetManager, remoteViews);
                return;
            }
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (OwnerBean next : ownerListResult.getOwnerList()) {
                hashMap.put(next.getOwnerId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new p(this, remoteViews, hashMap, ownerListResult, appWidgetManager)).subscribe();
        }
    }

    private void L(RemoteViews remoteViews, com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean ownerBean, int i10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        remoteViews.setOnClickPendingIntent(R.id.no_pro_view, i.i(this.f60103a, i10 + i.f60175x, ParentControlTMInsightsActivity.class, W(), bundle, true));
    }

    /* access modifiers changed from: private */
    /* renamed from: L0 */
    public void c0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, OwnerListResult ownerListResult) {
        if (ownerListResult != null) {
            if (ownerListResult.getOwnerList() == null || ownerListResult.getOwnerList().isEmpty()) {
                K(appWidgetManager, remoteViews);
                return;
            }
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (OwnerBean next : ownerListResult.getOwnerList()) {
                hashMap.put(next.getOwnerId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new q(this, remoteViews, hashMap, ownerListResult, appWidgetManager)).subscribe();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: M0 */
    public void j0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, ProfileElapsedTimeInfo profileElapsedTimeInfo) {
        if (profileElapsedTimeInfo != null) {
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (ProfileElapsedTimeInfo.ProfileSpendTimeBean next : profileElapsedTimeInfo.getProfileSpendTimeList()) {
                hashMap.put(next.getProfileId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new b(this, remoteViews, hashMap, appWidgetManager)).subscribe();
        }
    }

    private String N(String str) {
        return a0() ? this.f60317j.b0(str) : Y() ? this.f60315h.i0(str) : this.f60316i.j0(str);
    }

    /* access modifiers changed from: private */
    /* renamed from: N0 */
    public void i0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult) {
        P0(appWidgetManager, remoteViews, homeCareOwnerListResult, true);
    }

    private g.a O(String str) {
        String P;
        g.a aVar = new g.a();
        String N = N(str);
        if (N != null) {
            aVar.f(N);
            if (("custom".equals(N) || "default".equals(N)) && (P = P(str)) != null) {
                aVar.h(P);
            }
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    /* renamed from: O0 */
    public void h0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult) {
        P0(appWidgetManager, remoteViews, homeCareOwnerListResult, false);
    }

    private String P(String str) {
        return a0() ? this.f60317j.j0(str) : Y() ? this.f60315h.y0(str) : this.f60316i.r0(str);
    }

    private void P0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, boolean z10) {
        if (homeCareOwnerListResult != null) {
            if (homeCareOwnerListResult.getOwnerList() == null || homeCareOwnerListResult.getOwnerList().isEmpty()) {
                K(appWidgetManager, remoteViews);
                return;
            }
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (HomeCareOwnerBean next : homeCareOwnerListResult.getOwnerList()) {
                hashMap.put(next.getOwnerId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new k(this, appWidgetManager, remoteViews, homeCareOwnerListResult, hashMap, z10)).subscribe();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, OwnerListObtainResult ownerListObtainResult) {
        if (ownerListObtainResult != null) {
            if (ownerListObtainResult.getOwnerBeanList() == null || ownerListObtainResult.getOwnerBeanList().isEmpty()) {
                K(appWidgetManager, remoteViews);
                return;
            }
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, W()));
            HashMap hashMap = new HashMap();
            for (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean next : ownerListObtainResult.getOwnerBeanList()) {
                hashMap.put(next.getOwnerId(), next);
            }
            ArrayList arrayList = new ArrayList(appWidgetIds.length);
            for (int valueOf : appWidgetIds) {
                arrayList.add(Integer.valueOf(valueOf));
            }
            io.reactivex.z.fromIterable(arrayList).flatMap(new e(this, remoteViews, hashMap, ownerListObtainResult, appWidgetManager)).subscribe();
        }
    }

    private String R(HomeCareOwnerBean homeCareOwnerBean, boolean z10) {
        String str;
        int i10 = 0;
        if (z10) {
            if (homeCareOwnerBean.getTimeLimitsBean() == null || !homeCareOwnerBean.getTimeLimitsBean().getEnable().booleanValue()) {
                str = "";
            } else {
                int intValue = homeCareOwnerBean.getTodayAllowMaxTime() == null ? 0 : homeCareOwnerBean.getTodayAllowMaxTime().intValue();
                if (intValue <= 0) {
                    intValue = 0;
                }
                Context context = this.f60103a;
                str = context.getString(R.string.parent_control_insights_limit_time_used, new Object[]{jk.a.a0(context, intValue)});
            }
            Object[] objArr = new Object[2];
            objArr[0] = jk.a.a0(this.f60103a, homeCareOwnerBean.getTodayOnlineTime() == null ? 0 : homeCareOwnerBean.getTodayOnlineTime().intValue());
            objArr[1] = str;
            return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, objArr);
        }
        Context context2 = this.f60103a;
        if (homeCareOwnerBean.getTodayOnlineTime() != null) {
            i10 = homeCareOwnerBean.getTodayOnlineTime().intValue();
        }
        return jk.a.a0(context2, i10);
    }

    private int S(String str) {
        int i10 = 0;
        for (ClientBean ownerId : this.f60318k.u0()) {
            if (ownerId.getOwnerId().equals(str)) {
                i10++;
            }
        }
        return i10;
    }

    private int T(List<String> list) {
        int i10 = 0;
        for (ClientBean mac : this.f60318k.u0()) {
            if (list.contains(mac.getMac())) {
                i10++;
            }
        }
        return i10;
    }

    private Bitmap U(String str) {
        g.a O = O(str);
        return O.c() != null ? M(f7.a.c(this.f60103a, new File(O.c()))) : O.a() != null ? BitmapFactory.decodeResource(this.f60103a.getResources(), com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(O.a())) : BitmapFactory.decodeResource(this.f60103a.getResources(), com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default"));
    }

    private int V(boolean z10, boolean z11, Integer num) {
        return z10 ? R.drawable.svg_network_blocked : (z11 || num == null || num.intValue() == 0) ? R.drawable.svg_network_offline : R.drawable.svg_network_online;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b0(ClientListResult clientListResult) throws Exception {
        return this.f60315h.Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 d0(ClientListResult clientListResult) throws Exception {
        return this.f60315h.Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 g0(ClientListResult clientListResult) throws Exception {
        return this.f60317j.G0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 k0(ClientListResult clientListResult) throws Exception {
        return this.f60317j.G0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 l0(ClientListResult clientListResult) throws Exception {
        return this.f60316i.J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num, String str) throws Exception {
        boolean z10;
        RemoteViews clone = remoteViews.clone();
        String str2 = str.split(AppInfo.f17638o)[0];
        ProfileElapsedTimeInfo.ProfileSpendTimeBean profileSpendTimeBean = (ProfileElapsedTimeInfo.ProfileSpendTimeBean) map.get(str2);
        if (b.i(str2) || profileSpendTimeBean == null) {
            z10 = false;
        } else {
            I0(appWidgetManager, clone, num.intValue(), profileSpendTimeBean.getElapsedTimeList());
            z10 = true;
        }
        if (!z10) {
            I0(appWidgetManager, clone, num.intValue(), Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o0(RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num) throws Exception {
        return this.f60315h.W0(num.intValue()).doOnNext(new x(this, remoteViews, map, appWidgetManager, num));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean p0(RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num, String str, Boolean bool) throws Exception {
        String str2;
        AppWidgetManager appWidgetManager2 = appWidgetManager;
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        RemoteViews clone = remoteViews.clone();
        c cVar = this.f60106d;
        String z10 = cVar != null ? cVar.z() : null;
        String[] split = str.split(AppInfo.f17638o);
        boolean z11 = false;
        String str3 = split[0];
        String str4 = split[1];
        OwnerBean ownerBean = (OwnerBean) map.get(str3);
        if (!b.i(str3) && ownerBean != null) {
            Integer valueOf = Integer.valueOf(T(ownerBean.getClientList()));
            boolean z12 = ownerBean.getInternetBlockedStatus() || ownerBean.getTodayOnlineTime().intValue() >= ownerBean.getTodayAllowMaxTime().intValue();
            String Q = Q(z12, ownerBean.getClientList().isEmpty(), valueOf);
            int V = V(z12, ownerBean.getClientList().isEmpty(), valueOf);
            if (ownerBean.getTimeLimitsBean() == null || !ownerBean.getTimeLimitsBean().getEnable().booleanValue()) {
                str2 = "";
            } else {
                int intValue = ownerBean.getTodayAllowMaxTime() == null ? 0 : ownerBean.getTodayAllowMaxTime().intValue();
                if (intValue <= 0) {
                    intValue = 0;
                }
                Context context = this.f60103a;
                str2 = context.getString(R.string.parent_control_insights_limit_time_used, new Object[]{jk.a.a0(context, intValue)});
            }
            Object[] objArr = new Object[2];
            objArr[0] = jk.a.a0(this.f60103a, ownerBean.getTodayOnlineTime() == null ? 0 : ownerBean.getTodayOnlineTime().intValue());
            objArr[1] = str2;
            String format = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, objArr);
            H0(clone, true);
            J(clone, true, str3, ownerListResult.getOwnerList().indexOf(ownerBean));
            clone.setTextViewText(R.id.is_pro_member_name, ownerBean.getName());
            clone.setTextViewText(R.id.is_pro_online_devices, Q);
            clone.setImageViewResource(R.id.is_pro_user_status_iv, V);
            clone.setTextViewText(R.id.is_pro_online_time, format);
            clone.setImageViewBitmap(R.id.is_pro_member_portrait, U(ownerBean.getOwnerId()));
            appWidgetManager2.updateAppWidget(num.intValue(), clone);
            z11 = true;
        }
        if (!z11 && bool.booleanValue()) {
            B0(appWidgetManager2, clone, num.intValue(), Objects.equals(z10, str4));
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q0(RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num) throws Exception {
        return io.reactivex.z.zip(this.f60315h.W0(num.intValue()), this.f60315h.L0(num.intValue()), new r(this, remoteViews, map, ownerListResult, appWidgetManager, num));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean r0(RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num, String str, Boolean bool) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        RemoteViews clone = remoteViews.clone();
        c cVar = this.f60106d;
        String z10 = cVar != null ? cVar.z() : null;
        String[] split = str.split(AppInfo.f17638o);
        boolean z11 = false;
        String str2 = split[0];
        String str3 = split[1];
        OwnerBean ownerBean = (OwnerBean) map.get(str2);
        if (!b.i(str2) && ownerBean != null) {
            Integer valueOf = Integer.valueOf(T(ownerBean.getClientList()));
            boolean z12 = ownerBean.getInternetBlockedStatus() || ownerBean.getTodayOnlineTime().intValue() >= ownerBean.getTodayAllowMaxTime().intValue();
            String Q = Q(z12, ownerBean.getClientList().isEmpty(), valueOf);
            int V = V(z12, ownerBean.getClientList().isEmpty(), valueOf);
            String a02 = jk.a.a0(this.f60103a, ownerBean.getTodayOnlineTime() == null ? 0 : ownerBean.getTodayOnlineTime().intValue());
            H0(clone, false);
            J(clone, false, str2, ownerListResult.getOwnerList().indexOf(ownerBean));
            clone.setTextViewText(R.id.no_pro_member_name, ownerBean.getName());
            clone.setTextViewText(R.id.online_devices, Q);
            clone.setImageViewResource(R.id.no_pro_user_status_iv, V);
            clone.setTextViewText(R.id.no_pro_online_time, a02);
            clone.setImageViewBitmap(R.id.no_pro_member_portrait, U(ownerBean.getOwnerId()));
            appWidgetManager.updateAppWidget(num.intValue(), clone);
            z11 = true;
        }
        if (!z11 && bool.booleanValue()) {
            B0(appWidgetManager, clone, num.intValue(), Objects.equals(z10, str3));
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s0(RemoteViews remoteViews, Map map, OwnerListResult ownerListResult, AppWidgetManager appWidgetManager, Integer num) throws Exception {
        return io.reactivex.z.zip(this.f60315h.W0(num.intValue()), this.f60315h.L0(num.intValue()), new l(this, remoteViews, map, ownerListResult, appWidgetManager, num));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num, String str) throws Exception {
        boolean z10;
        RemoteViews clone = remoteViews.clone();
        String str2 = str.split(AppInfo.f17638o)[0];
        ProfileElapsedTimeInfo.ProfileSpendTimeBean profileSpendTimeBean = (ProfileElapsedTimeInfo.ProfileSpendTimeBean) map.get(str2);
        if (b.i(str2) || profileSpendTimeBean == null) {
            z10 = false;
        } else {
            I0(appWidgetManager, clone, num.intValue(), profileSpendTimeBean.getElapsedTimeList());
            z10 = true;
        }
        if (!z10) {
            I0(appWidgetManager, clone, num.intValue(), Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u0(RemoteViews remoteViews, Map map, AppWidgetManager appWidgetManager, Integer num) throws Exception {
        return this.f60317j.D0(num.intValue()).doOnNext(new v(this, remoteViews, map, appWidgetManager, num));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean v0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, Map map, Integer num, boolean z10, String str, Boolean bool) throws Exception {
        return Boolean.valueOf(A0(appWidgetManager, remoteViews, homeCareOwnerListResult, map, num, str, bool, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w0(AppWidgetManager appWidgetManager, RemoteViews remoteViews, HomeCareOwnerListResult homeCareOwnerListResult, Map map, boolean z10, Integer num) throws Exception {
        return io.reactivex.z.zip(this.f60317j.D0(num.intValue()), this.f60317j.t0(num.intValue()), new y(this, appWidgetManager, remoteViews, homeCareOwnerListResult, map, num, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean x0(RemoteViews remoteViews, Map map, OwnerListObtainResult ownerListObtainResult, AppWidgetManager appWidgetManager, Integer num, String str, Boolean bool) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        RemoteViews clone = remoteViews.clone();
        c cVar = this.f60106d;
        String z10 = cVar != null ? cVar.z() : null;
        String[] split = str.split(AppInfo.f17638o);
        boolean z11 = false;
        String str2 = split[0];
        String str3 = split[1];
        com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean ownerBean = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) map.get(str2);
        if (!b.i(str2) && ownerBean != null) {
            Integer valueOf = Integer.valueOf(S(ownerBean.getOwnerId()));
            String Q = Q(ownerBean.isInternetBlock(), ownerBean.getClientBean().isEmpty(), valueOf);
            int V = V(ownerBean.isInternetBlock(), ownerBean.getClientBean().isEmpty(), valueOf);
            String a02 = jk.a.a0(this.f60103a, ownerBean.getInsightTimes());
            H0(clone, false);
            L(clone, ownerBean, ownerListObtainResult.getOwnerBeanList().indexOf(ownerBean));
            clone.setTextViewText(R.id.no_pro_member_name, ownerBean.getName());
            clone.setTextViewText(R.id.online_devices, Q);
            clone.setImageViewResource(R.id.no_pro_user_status_iv, V);
            clone.setTextViewText(R.id.no_pro_online_time, a02);
            clone.setImageViewBitmap(R.id.no_pro_member_portrait, U(ownerBean.getOwnerId()));
            appWidgetManager.updateAppWidget(num.intValue(), clone);
            z11 = true;
        }
        if (!z11 && bool.booleanValue()) {
            B0(appWidgetManager, clone, num.intValue(), Objects.equals(z10, str3));
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y0(RemoteViews remoteViews, Map map, OwnerListObtainResult ownerListObtainResult, AppWidgetManager appWidgetManager, Integer num) throws Exception {
        return io.reactivex.z.zip(this.f60315h.W0(num.intValue()), this.f60315h.L0(num.intValue()), new w(this, remoteViews, map, ownerListObtainResult, appWidgetManager, num));
    }

    private void z0(RemoteViews remoteViews, String str, int i10, String str2, HomeCareOwnerBean homeCareOwnerBean, boolean z10) {
        int i11;
        Bitmap bitmap;
        if (z10) {
            remoteViews.setTextViewText(R.id.is_pro_member_name, homeCareOwnerBean.getName());
            remoteViews.setTextViewText(R.id.is_pro_online_devices, str);
            remoteViews.setImageViewResource(R.id.is_pro_user_status_iv, i10);
            remoteViews.setTextViewText(R.id.is_pro_online_time, str2);
            bitmap = U(homeCareOwnerBean.getOwnerId());
            i11 = R.id.is_pro_member_portrait;
        } else {
            remoteViews.setTextViewText(R.id.no_pro_member_name, homeCareOwnerBean.getName());
            remoteViews.setTextViewText(R.id.online_devices, str);
            remoteViews.setImageViewResource(R.id.no_pro_user_status_iv, i10);
            remoteViews.setTextViewText(R.id.no_pro_online_time, str2);
            bitmap = U(homeCareOwnerBean.getOwnerId());
            i11 = R.id.no_pro_member_portrait;
        }
        remoteViews.setImageViewBitmap(i11, bitmap);
    }

    /* access modifiers changed from: protected */
    public void C0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60318k.W().flatMap(new n(this)).doOnNext(new o(this, appWidgetManager, remoteViews)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: protected */
    public void E0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60318k.W().flatMap(new c(this)).doOnNext(new d(this, appWidgetManager, remoteViews)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: protected */
    public void G0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60318k.W().flatMap(new f(this)).doOnNext(new g(this, appWidgetManager, remoteViews)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public Bitmap M(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f10 = ((float) min) / 2.0f;
        canvas.drawCircle(f10, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    /* access modifiers changed from: protected */
    public String Q(boolean z10, boolean z11, Integer num) {
        if (z10) {
            return this.f60103a.getString(R.string.parental_control_status_block);
        }
        if (z11 || num == null || num.intValue() == 0) {
            return this.f60103a.getString(R.string.common_offline);
        }
        if (num.equals(1)) {
            return this.f60103a.getString(R.string.widget_parent_control_device_online);
        }
        return this.f60103a.getString(R.string.widget_parent_control_devices_online, new Object[]{num});
    }

    /* access modifiers changed from: protected */
    public Class<?> W() {
        return ParentControlProvider.class;
    }

    public boolean X() {
        return this.f60106d.p1();
    }

    public boolean Y() {
        return this.f60106d.q1() || this.f60106d.p1();
    }

    public boolean Z() {
        return this.f60106d.d4();
    }

    public boolean a0() {
        return this.f60106d.e4() || this.f60106d.d4();
    }

    public void d() {
        this.f60315h = (u0) t.c(this.f60106d).a(this.f60106d, u0.class);
        this.f60316i = (com.tplink.tpm5.component.parentalcontrol.tm.repository.u0) t.c(this.f60106d).a(this.f60106d, com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.class);
        this.f60317j = (n0) t.c(this.f60106d).a(this.f60106d, n0.class);
        this.f60318k = (k0) t.c(this.f60106d).a(this.f60106d, k0.class);
        this.f60319l = (WidgetParentalControlRepository) com.tplink.apps.network.cloud.c.a(this.f60106d.g(), WidgetParentalControlRepository.class);
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        td.a.g("ParentControlFreshTask", "*****parent_control-fresh*****");
        if (a0()) {
            if (Z()) {
                F0(appWidgetManager, remoteViews);
            } else {
                E0(appWidgetManager, remoteViews);
            }
        } else if (!Y()) {
            G0(appWidgetManager, remoteViews);
        } else if (X()) {
            D0(appWidgetManager, remoteViews);
        } else {
            C0(appWidgetManager, remoteViews);
        }
    }
}
