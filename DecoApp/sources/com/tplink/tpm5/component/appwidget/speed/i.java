package com.tplink.tpm5.component.appwidget.speed;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.widget.RemoteViews;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.e;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;
import com.tplink.tpm5.util.spannable.d;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class i extends e {

    /* renamed from: q  reason: collision with root package name */
    private static final a f60330q = new a();

    /* renamed from: h  reason: collision with root package name */
    protected b f60331h;

    /* renamed from: i  reason: collision with root package name */
    protected com.tplink.tpm5.component.more.hybridmesh.repository.a f60332i;

    /* renamed from: j  reason: collision with root package name */
    protected q f60333j;

    /* renamed from: k  reason: collision with root package name */
    protected com.tplink.tpm5.component.more.hybridmesh.repository.b f60334k;

    /* renamed from: l  reason: collision with root package name */
    protected c0 f60335l;

    /* renamed from: m  reason: collision with root package name */
    protected int f60336m = 0;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f60337n;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f60338o = false;

    /* renamed from: p  reason: collision with root package name */
    private int f60339p = -1;

    public i(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map C(List list) throws Exception {
        HashMap hashMap = new HashMap(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            DeviceSpeedBean deviceSpeedBean = (DeviceSpeedBean) it2.next();
            hashMap.put(deviceSpeedBean.getDeviceId(), deviceSpeedBean);
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(RemoteViews remoteViews, AppWidgetManager appWidgetManager, DataSettingBean dataSettingBean) throws Exception {
        K(remoteViews, dataSettingBean);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkSpeedProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(RemoteViews remoteViews, AppWidgetManager appWidgetManager, Map map) throws Exception {
        if (!z() || !this.f60338o) {
            N(remoteViews, map == null ? null : (DeviceSpeedBean) map.get(this.f60106d.B()));
            appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkSpeedProvider.class), remoteViews);
            this.f60338o = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F(Throwable th2) throws Exception {
        if (e(th2)) {
            return z.error(th2);
        }
        int i10 = this.f60107e + 1;
        this.f60107e = i10;
        return z.timer(((long) i10) * 500, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G(z zVar) throws Exception {
        return zVar.flatMap(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Object obj) throws Exception {
        this.f60107e = 0;
    }

    private void I(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        L(remoteViews);
        ArrayList arrayList = new ArrayList(4);
        if (z()) {
            arrayList.add(s());
            arrayList.add(t().doOnNext(new d(this, remoteViews, appWidgetManager)));
        }
        if (A()) {
            arrayList.add(u().doOnNext(new e(this, remoteViews, appWidgetManager)));
        }
        a aVar = f60330q;
        aVar.e();
        aVar.b(z.mergeDelayError(arrayList, 1).retryWhen(new f(this)).subscribe(new g(this)));
    }

    private void K(RemoteViews remoteViews, DataSettingBean dataSettingBean) {
        CharSequence charSequence;
        CharSequence charSequence2;
        if (dataSettingBean != null && z()) {
            if (dataSettingBean.getDownlinkRate() == null || dataSettingBean.getUplinkRate() == null || this.f60337n) {
                remoteViews.setTextViewText(R.id.simple_network_speed_download_tv, this.f60103a.getString(R.string.common_speed_no_info));
                charSequence = this.f60103a.getString(R.string.common_speed_no_info);
            } else {
                remoteViews.setTextViewText(R.id.simple_network_speed_download_tv, v(dataSettingBean.getDownlinkRate().intValue(), this.f60339p));
                charSequence = v(dataSettingBean.getUplinkRate().intValue(), this.f60339p);
            }
            remoteViews.setTextViewText(R.id.simple_network_speed_upload_tv, charSequence);
            if (dataSettingBean.getDataUsage() == null) {
                charSequence2 = null;
            } else if (dataSettingBean.getDataAllowance() == null || ((dataSettingBean.getEnable() != null && !dataSettingBean.getEnable().booleanValue()) || (dataSettingBean.getDataAllowance() != null && dataSettingBean.getDataAllowance().doubleValue() == 0.0d))) {
                remoteViews.setTextViewTextSize(R.id.simple_network_flow_used_tv, 2, ((float) this.f60339p) - 2.0f);
                charSequence2 = x(dataSettingBean.getDataUsage(), this.f60339p);
            } else {
                remoteViews.setTextViewTextSize(R.id.simple_network_flow_used_tv, 2, ((float) this.f60339p) - 3.0f);
                charSequence2 = x(dataSettingBean.getDataUsage(), this.f60339p - 2) + com.tplink.tpm5.component.more.wan.b.K + FlowUnitUtils.j(this.f60103a, Long.valueOf(Math.round(dataSettingBean.getDataAllowance().doubleValue())));
            }
            remoteViews.setTextViewText(R.id.simple_network_flow_used_tv, charSequence2);
        }
    }

    private void L(RemoteViews remoteViews) {
        int i10;
        c cVar = this.f60106d;
        if (cVar != null) {
            int i11 = 0;
            if (!cVar.q6() || this.f60106d.Y8()) {
                this.f60336m = 3;
            } else {
                if (!this.f60106d.D0().isEmpty()) {
                    i10 = 2;
                } else if (!this.f60106d.C0().isEmpty()) {
                    i10 = 4;
                } else if (!this.f60106d.E0().isEmpty()) {
                    i10 = 1;
                } else {
                    this.f60336m = 0;
                }
                this.f60336m = i10;
            }
            if (3 == this.f60336m) {
                remoteViews.setViewVisibility(R.id.no_internet_connection, 0);
                remoteViews.setViewVisibility(R.id.normal_internet_connection, 8);
                remoteViews.setViewVisibility(R.id.simple_network_cpe_data, 8);
                return;
            }
            remoteViews.setViewVisibility(R.id.no_internet_connection, 8);
            remoteViews.setViewVisibility(R.id.normal_internet_connection, 0);
            if (!z()) {
                i11 = 8;
            }
            remoteViews.setViewVisibility(R.id.simple_network_cpe_data, i11);
        }
    }

    /* access modifiers changed from: private */
    public void M(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        boolean z10 = false;
        if (cpeInternetBriefInfoBean != null && z() && (SimStatus.NO_SIM.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PIN_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PUK_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || "blocked".equals(cpeInternetBriefInfoBean.getSimStatus()) || 3 == this.f60336m)) {
            z10 = true;
        }
        this.f60337n = z10;
    }

    private void N(RemoteViews remoteViews, DeviceSpeedBean deviceSpeedBean) {
        CharSequence v10;
        if (deviceSpeedBean == null) {
            remoteViews.setTextViewText(R.id.simple_network_speed_download_tv, this.f60103a.getString(R.string.common_speed_no_info));
        } else {
            remoteViews.setTextViewText(R.id.simple_network_speed_download_tv, deviceSpeedBean.getDownloadSpeed() < 0 ? this.f60103a.getString(R.string.common_speed_no_info) : v(deviceSpeedBean.getDownloadSpeed(), this.f60339p));
            if (deviceSpeedBean.getUploadSpeed() >= 0) {
                v10 = v(deviceSpeedBean.getUploadSpeed(), this.f60339p);
                remoteViews.setTextViewText(R.id.simple_network_speed_upload_tv, v10);
            }
        }
        v10 = this.f60103a.getString(R.string.common_speed_no_info);
        remoteViews.setTextViewText(R.id.simple_network_speed_upload_tv, v10);
    }

    /* access modifiers changed from: protected */
    public boolean A() {
        return this.f60106d.U2();
    }

    /* access modifiers changed from: protected */
    public boolean B() {
        return this.f60106d.y4() && this.f60106d.I4();
    }

    public void J() {
        f60330q.e();
    }

    public void d() {
        this.f60331h = (b) t.a(this.f60106d, b.class);
        this.f60332i = (com.tplink.tpm5.component.more.hybridmesh.repository.a) t.a(this.f60106d, com.tplink.tpm5.component.more.hybridmesh.repository.a.class);
        this.f60333j = (q) t.a(this.f60106d, q.class);
        this.f60334k = (com.tplink.tpm5.component.more.hybridmesh.repository.b) t.a(this.f60106d, com.tplink.tpm5.component.more.hybridmesh.repository.b.class);
        this.f60335l = (c0) t.a(this.f60106d, c0.class);
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        td.a.g("NetworkSpeedFreshTask", "*****speed-fresh*****");
        I(appWidgetManager, remoteViews);
        remoteViews.setOnClickPendingIntent(R.id.already_login_view, com.tplink.tpm5.component.appwidget.i.i(this.f60103a, 2000, DeviceListActivity.class, NetworkSpeedProvider.class, (Bundle) null, true));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkSpeedProvider.class), remoteViews);
    }

    public z<CpeInternetBriefInfoBean> s() {
        z<CpeInternetBriefInfoBean> F;
        h hVar;
        if (y()) {
            F = this.f60333j.F();
            hVar = new h(this);
        } else if (!B()) {
            return z.empty();
        } else {
            F = this.f60334k.F();
            hVar = new h(this);
        }
        return F.doOnNext(hVar).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public z<DataSettingBean> t() {
        b bVar;
        if (y()) {
            bVar = this.f60331h;
        } else if (!B()) {
            return z.empty();
        } else {
            bVar = this.f60332i;
        }
        return bVar.f().subscribeOn(io.reactivex.schedulers.b.d());
    }

    public z<Map<String, DeviceSpeedBean>> u() {
        return this.f60335l.Q(Collections.singletonList(this.f60106d.B())).map(new c());
    }

    /* access modifiers changed from: protected */
    public SpannableString v(int i10, int i11) {
        return d.H().k(this.f60103a, FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", i11);
    }

    /* access modifiers changed from: protected */
    public SpannableString w(double d10, int i10) {
        return d.H().k(this.f60103a, FlowUnitUtils.g(d10), FlowUnitUtils.r(d10), "sans-serif-medium", i10);
    }

    /* access modifiers changed from: protected */
    public SpannableString x(Double d10, int i10) {
        return d10 != null ? w(d10.doubleValue(), i10) : w(0.0d, R.string.homecare_report_kb_num);
    }

    /* access modifiers changed from: protected */
    public boolean y() {
        return (this.f60106d.S1() && this.f60106d.j6() && this.f60106d.u2()) || this.f60106d.b5();
    }

    /* access modifiers changed from: protected */
    public boolean z() {
        return y() || B();
    }
}
