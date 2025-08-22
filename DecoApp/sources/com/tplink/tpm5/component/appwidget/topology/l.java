package com.tplink.tpm5.component.appwidget.topology;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.speed.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;
import com.tplink.tpm5.component.network.device.view.DeviceTopologyView;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class l extends i {
    private static final a A = new a();
    private static int B = 0;
    private static final AtomicInteger C = new AtomicInteger(0);

    /* renamed from: r  reason: collision with root package name */
    private final Paint f60358r = new Paint();

    /* renamed from: s  reason: collision with root package name */
    private final RectF f60359s = new RectF();

    /* renamed from: t  reason: collision with root package name */
    private final RectF f60360t = new RectF();

    /* renamed from: u  reason: collision with root package name */
    protected k0 f60361u;

    /* renamed from: v  reason: collision with root package name */
    protected r f60362v;

    /* renamed from: w  reason: collision with root package name */
    private Bitmap f60363w;

    /* renamed from: x  reason: collision with root package name */
    private Bitmap f60364x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f60365y = false;

    /* renamed from: z  reason: collision with root package name */
    private boolean f60366z = true;

    public l(Context context) {
        super(context);
    }

    private void A0(RemoteViews remoteViews) {
        String str;
        c cVar = this.f60106d;
        if (cVar != null) {
            if (!cVar.q6() || this.f60106d.Y8()) {
                str = this.f60103a.getString(R.string.internet_unavailable_notice);
                this.f60336m = 3;
            } else {
                int i10 = 1;
                if (!this.f60106d.D0().isEmpty()) {
                    if (this.f60106d.D0().size() > 1) {
                        str = this.f60103a.getString(this.f60106d.L0() ? R.string.network_easy_mesh_device_status_offline_plural : R.string.network_device_status_offline_plural, new Object[]{Integer.valueOf(this.f60106d.D0().size())});
                    } else {
                        str = this.f60103a.getString(R.string.network_device_status_offline_singular, new Object[]{this.f60106d.D0().get(0).getDeviceNickname()});
                    }
                    i10 = 2;
                } else if (!this.f60106d.C0().isEmpty()) {
                    str = this.f60103a.getString(R.string.network_device_status_looks_well);
                    i10 = 4;
                } else if (!this.f60106d.E0().isEmpty()) {
                    str = this.f60103a.getString(R.string.network_device_status_looks_well);
                } else {
                    str = this.f60103a.getString(R.string.network_device_status_looks_well);
                    this.f60336m = 0;
                }
                this.f60336m = i10;
            }
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, e0(), 0, 0, 0);
            remoteViews.setTextViewText(R.id.network_status_title_tv, str);
            if (3 == this.f60336m) {
                remoteViews.setViewVisibility(R.id.simple_network_speed_item, 8);
            } else if (z()) {
                remoteViews.setViewVisibility(R.id.simple_network_speed_item, 8);
                remoteViews.setViewVisibility(R.id.cpe_network_speed_item, 0);
                return;
            } else {
                remoteViews.setViewVisibility(R.id.simple_network_speed_item, 0);
            }
            remoteViews.setViewVisibility(R.id.cpe_network_speed_item, 8);
        }
    }

    private void B0(RemoteViews remoteViews, Integer num) {
        if (num == null || num.intValue() == -1) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status2_title_tv, R.drawable.shape_circle_network_normal, 0, 0, 0);
        } else if (num.intValue() == 0) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status2_title_tv, R.drawable.shape_circle_network_normal, 0, R.mipmap.ic_network_signal_weak, 0);
        } else {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status2_title_tv, R.drawable.shape_circle_network_normal, 0, g0((num.intValue() - 1) / 20), 0);
        }
    }

    private void C0(RemoteViews remoteViews, Integer num, boolean z10) {
        if (num == null || num.intValue() == -1) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, z10 ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error, 0, 0, 0);
        } else if (num.intValue() == 0) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, z10 ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error, 0, R.mipmap.ic_network_signal_weak, 0);
        } else {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, z10 ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error, 0, g0((num.intValue() - 1) / 20), 0);
        }
    }

    private void D0(RemoteViews remoteViews, Integer num, boolean z10) {
        if (num == null) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, z10 ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error, 0, g0(-1), 0);
        } else {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, z10 ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error, 0, g0((num.intValue() - 1) / 20), 0);
        }
    }

    private void E0(RemoteViews remoteViews, DeviceSpeedBean deviceSpeedBean) {
        CharSequence v10;
        if (deviceSpeedBean == null) {
            remoteViews.setTextViewText(R.id.simple_network_speed_download_speed_tv, this.f60103a.getString(R.string.common_speed_no_info));
        } else {
            remoteViews.setTextViewText(R.id.simple_network_speed_download_speed_tv, deviceSpeedBean.getDownloadSpeed() < 0 ? this.f60103a.getString(R.string.common_speed_no_info) : v(deviceSpeedBean.getDownloadSpeed(), 20));
            if (deviceSpeedBean.getUploadSpeed() >= 0) {
                v10 = v(deviceSpeedBean.getUploadSpeed(), 20);
                remoteViews.setTextViewText(R.id.simple_network_speed_upload_speed_tv, v10);
            }
        }
        v10 = this.f60103a.getString(R.string.common_speed_no_info);
        remoteViews.setTextViewText(R.id.simple_network_speed_upload_speed_tv, v10);
    }

    private void Y(RemoteViews remoteViews, int i10, int i11) {
        int color = ContextCompat.getColor(this.f60103a, R.color.color_report_barchart_dash_line);
        int g10 = ((com.tplink.libtputility.platform.a.g(this.f60103a) - com.tplink.libtputility.platform.a.b(this.f60103a, 72.0f)) / 3) - com.tplink.libtputility.platform.a.b(this.f60103a, 20.0f);
        int b10 = com.tplink.libtputility.platform.a.b(this.f60103a, 5.0f);
        this.f60364x = Bitmap.createBitmap(g10, b10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f60364x);
        this.f60358r.setAntiAlias(true);
        this.f60358r.setStyle(Paint.Style.FILL);
        this.f60358r.setColor(color);
        float f10 = (float) g10;
        float f11 = (float) b10;
        this.f60359s.set(0.0f, 0.0f, f10, f11);
        canvas.drawRoundRect(this.f60359s, 10.0f, 10.0f, this.f60358r);
        this.f60358r.setColor(i11);
        this.f60360t.set(0.0f, 0.0f, f10 * (((float) i10) / 100.0f), f11);
        canvas.drawRoundRect(this.f60360t, 10.0f, 10.0f, this.f60358r);
        remoteViews.setImageViewBitmap(R.id.cpe_limited_data_usage_indicator, this.f60364x);
    }

    private List<ClientBean> Z() {
        return this.f60361u.d0();
    }

    private List<IotClientBean> a0() {
        return this.f60362v.K();
    }

    private Map<String, Integer> b0() {
        String str;
        String str2;
        this.f60366z = true;
        HashMap hashMap = new HashMap(16);
        if (Z() == null) {
            return hashMap;
        }
        for (ClientBean next : Z()) {
            if (next.isOnline()) {
                if (next.getLinkedDeviceInfo() == null || TextUtils.isEmpty(next.getLinkedDeviceInfo().getDeviceId())) {
                    this.f60366z = false;
                    str2 = this.f60106d.B();
                } else {
                    str2 = next.getLinkedDeviceInfo().getDeviceId();
                }
                Integer num = (Integer) hashMap.get(str2);
                if (num == null) {
                    num = 0;
                }
                hashMap.put(str2, Integer.valueOf(num.intValue() + 1));
            }
        }
        for (IotClientBean next2 : a0()) {
            if (next2.isOnline()) {
                if (next2.getLinked_device_info() == null) {
                    this.f60366z = false;
                    str = this.f60106d.B();
                } else {
                    str = next2.getLinked_device_info().getDeviceId();
                }
                Integer num2 = (Integer) hashMap.get(str);
                if (num2 == null) {
                    num2 = 0;
                }
                hashMap.put(str, Integer.valueOf(num2.intValue() + 1));
            }
        }
        return hashMap;
    }

    private List<DeviceInfoItem> c0(List<GenericDevice> list) {
        Map<String, Integer> b02 = b0();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        if (list == null) {
            return arrayList;
        }
        DeviceInfoItem deviceInfoItem = null;
        for (GenericDevice next : list) {
            DeviceInfoItem deviceInfoItem2 = new DeviceInfoItem(next);
            c cVar = this.f60106d;
            if (cVar != null) {
                deviceInfoItem2.setMasterDeviceOperationMode(cVar.F0());
                deviceInfoItem2.setMasterDeviceId(this.f60106d.r0());
            }
            next.getDeviceId();
            Integer num = b02.get(next.getDeviceId());
            deviceInfoItem2.setClientNum(num == null ? 0 : num.intValue());
            if (deviceInfoItem2.isReBackup()) {
                deviceInfoItem = deviceInfoItem2;
            }
            arrayList.add(deviceInfoItem2);
            hashMap.put(deviceInfoItem2.getDeviceId(), deviceInfoItem2);
        }
        h0(deviceInfoItem, hashMap);
        return arrayList;
    }

    private List<GenericDevice> d0() {
        return this.f60106d.i();
    }

    private int e0() {
        int i10 = this.f60336m;
        return (i10 == 0 || i10 == 1 || i10 == 4) ? R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error;
    }

    private String f0(String str) {
        Context context;
        int i10;
        if (NetworkType.GSM.equals(str)) {
            context = this.f60103a;
            i10 = R.string.internet_network_type_gsm;
        } else if (NetworkType.WCDMA.equals(str)) {
            context = this.f60103a;
            i10 = R.string.internet_network_type_wcdma;
        } else if ("lte".equals(str)) {
            context = this.f60103a;
            i10 = R.string.internet_network_type_lte;
        } else if (NetworkType.LTE_PLUS.equals(str)) {
            context = this.f60103a;
            i10 = R.string.internet_network_type_lte_plus;
        } else if ("nr".equals(str)) {
            context = this.f60103a;
            i10 = R.string.internet_network_type_nr;
        } else {
            context = this.f60103a;
            i10 = R.string.wireless_encryption_none;
        }
        return context.getString(i10);
    }

    private int g0(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? R.drawable.svg_network_signal_strong : R.drawable.svg_network_signal_medium_strong : R.drawable.svg_network_signal_medium : R.drawable.svg_network_signal_weak_medium : R.drawable.svg_network_signal_weak : R.drawable.svg_network_signal_error;
    }

    private void h0(DeviceInfoItem deviceInfoItem, Map<String, DeviceInfoItem> map) {
        if (deviceInfoItem != null && map != null && !map.isEmpty()) {
            while (deviceInfoItem != null && !deviceInfoItem.isGatewayDevice()) {
                deviceInfoItem.setBackupConnectionLine(true);
                deviceInfoItem = map.get(deviceInfoItem.getParentDeviceId());
            }
        }
    }

    private void i0(RemoteViews remoteViews, List<DeviceInfoItem> list) {
        int g10 = com.tplink.libtputility.platform.a.g(this.f60103a);
        int b10 = com.tplink.libtputility.platform.a.b(this.f60103a, 200.0f);
        HashMap hashMap = new HashMap();
        hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.f60106d.U2()));
        hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.f60106d.h6()));
        hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.f60106d.j9()));
        this.f60363w = Bitmap.createBitmap(g10, b10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f60363w);
        DeviceTopologyView deviceTopologyView = new DeviceTopologyView(this.f60103a);
        deviceTopologyView.setViewParams(g10, b10);
        deviceTopologyView.x(list, this.f60106d.V1() && this.f60366z, k0(), hashMap);
        deviceTopologyView.draw(canvas);
        remoteViews.setImageViewBitmap(R.id.network_topology_iv, this.f60363w);
    }

    private static boolean j0(int i10) {
        AtomicInteger atomicInteger = C;
        boolean z10 = false;
        if (i10 > atomicInteger.get()) {
            B = 0;
        }
        atomicInteger.set(i10);
        int i11 = B;
        if (i11 == 0) {
            z10 = true;
        }
        B = (i11 + 1) % 3;
        return z10;
    }

    private boolean k0() {
        return "band24_off".equals(this.f60106d.J0()) || "band24_on".equals(this.f60106d.J0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map l0(String str, Class cls) {
        return (Map) kk.a.a(this.f60103a.getApplicationContext(), str, cls);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(RemoteViews remoteViews, AppWidgetManager appWidgetManager, Map map) throws Exception {
        if (!z() || !this.f60338o) {
            E0(remoteViews, map == null ? null : (DeviceSpeedBean) map.get(this.f60106d.B()));
            appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkTopologyProvider.class), remoteViews);
            this.f60338o = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(RemoteViews remoteViews, AppWidgetManager appWidgetManager, CpeInternetBriefInfoBean cpeInternetBriefInfoBean) throws Exception {
        y0(remoteViews, cpeInternetBriefInfoBean);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkTopologyProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(RemoteViews remoteViews, AppWidgetManager appWidgetManager, DataSettingBean dataSettingBean) throws Exception {
        z0(remoteViews, dataSettingBean);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkTopologyProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        Bitmap bitmap = this.f60364x;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f60364x.recycle();
            this.f60364x = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(RemoteViews remoteViews, AppWidgetManager appWidgetManager) throws Exception {
        i0(remoteViews, c0(d0()));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkTopologyProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0() throws Exception {
        Bitmap bitmap = this.f60363w;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f60363w.recycle();
            this.f60363w = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s0(Throwable th2) throws Exception {
        if (e(th2)) {
            return z.error(th2);
        }
        int i10 = this.f60107e + 1;
        this.f60107e = i10;
        return z.timer(((long) i10) * 500, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t0(z zVar) throws Exception {
        return zVar.flatMap(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(Object obj) throws Exception {
        this.f60107e = 0;
    }

    private void v0(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        if (!this.f60365y) {
            A0(remoteViews);
            this.f60365y = true;
        }
        ArrayList arrayList = new ArrayList(4);
        boolean j02 = j0(appWidgetManager.getAppWidgetIds(new ComponentName(this.f60103a, NetworkTopologyProvider.class)).length);
        if (A()) {
            arrayList.add(u().doOnNext(new d(this, remoteViews, appWidgetManager)));
        }
        if (z() && j02) {
            arrayList.add(s().doOnNext(new e(this, remoteViews, appWidgetManager)));
            arrayList.add(t().doOnNext(new f(this, remoteViews, appWidgetManager)).doFinally(new g(this)));
        }
        if (j02) {
            arrayList.add(z.merge(this.f60335l.L(), (z<List<TMPDeviceBaseBean>>) this.f60361u.l0()).doOnComplete(new h(this, remoteViews, appWidgetManager)).doFinally(new i(this)));
        }
        a aVar = A;
        aVar.e();
        aVar.b(z.mergeDelayError(arrayList, 1).retryWhen(new j(this)).subscribe(new k(this)));
    }

    private void w0(RemoteViews remoteViews, CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        String str;
        boolean z10 = true;
        if (cpeInternetBriefInfoBean.getOperator() == null || cpeInternetBriefInfoBean.getOperator().getAlphaShort() == null) {
            str = this.f60103a.getString(R.string.common_no_info);
        } else {
            str = this.f60103a.getString(R.string.common_placeholder_within_blank, new Object[]{cpeInternetBriefInfoBean.getOperator().getAlphaShort(), f0(cpeInternetBriefInfoBean.getNetworkType())});
        }
        remoteViews.setTextViewText(R.id.network_status_title_tv, str);
        if (!SimStatus.PIN_VERIFIED.equals(cpeInternetBriefInfoBean.getSimStatus()) && !SimStatus.READY.equals(cpeInternetBriefInfoBean.getSimStatus())) {
            z10 = false;
        }
        if (cpeInternetBriefInfoBean.getSignalStrengthLte() == null && cpeInternetBriefInfoBean.getSignalStrengthNr() == null) {
            D0(remoteViews, cpeInternetBriefInfoBean.getSignalStrength(), z10);
            remoteViews.setViewVisibility(R.id.network_status2_title_tv, 8);
        } else if ("nr".equals(cpeInternetBriefInfoBean.getNetworkType())) {
            remoteViews.setViewVisibility(R.id.network_status2_title_tv, 0);
            B0(remoteViews, cpeInternetBriefInfoBean.getSignalStrengthLte());
            C0(remoteViews, cpeInternetBriefInfoBean.getSignalStrengthNr(), z10);
        } else {
            remoteViews.setViewVisibility(R.id.network_status2_title_tv, 8);
            D0(remoteViews, cpeInternetBriefInfoBean.getSignalStrength(), z10);
        }
    }

    private void x0(RemoteViews remoteViews, DataSettingBean dataSettingBean) {
        int i10;
        Context context;
        remoteViews.setViewVisibility(R.id.cpe_limited_data_usage_indicator, 0);
        int doubleValue = (int) ((dataSettingBean.getDataUsage().doubleValue() * 100.0d) / dataSettingBean.getDataAllowance().doubleValue());
        if (doubleValue < 80) {
            context = this.f60103a;
            i10 = R.color.tpds_green;
        } else if (doubleValue >= 90) {
            context = this.f60103a;
            i10 = R.color.tpds_red;
        } else {
            context = this.f60103a;
            i10 = R.color.tpds_orange;
        }
        Y(remoteViews, doubleValue, ContextCompat.getColor(context, i10));
    }

    private void y0(RemoteViews remoteViews, CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (this.f60337n) {
            remoteViews.setTextViewCompoundDrawablesRelative(R.id.network_status_title_tv, R.drawable.shape_circle_network_error, 0, 0, 0);
            remoteViews.setTextViewText(R.id.network_status_title_tv, this.f60103a.getString(R.string.internet_unavailable_notice));
            remoteViews.setViewVisibility(R.id.network_status2_title_tv, 8);
            return;
        }
        w0(remoteViews, cpeInternetBriefInfoBean);
    }

    private void z0(RemoteViews remoteViews, DataSettingBean dataSettingBean) {
        CharSequence charSequence;
        CharSequence charSequence2;
        if (dataSettingBean != null && z()) {
            if (dataSettingBean.getDownlinkRate() == null || dataSettingBean.getUplinkRate() == null || this.f60337n) {
                remoteViews.setTextViewText(R.id.cpe_download_speed_tv, this.f60103a.getString(R.string.common_speed_no_info));
                charSequence = this.f60103a.getString(R.string.common_speed_no_info);
            } else {
                remoteViews.setTextViewText(R.id.cpe_download_speed_tv, v(dataSettingBean.getDownlinkRate().intValue(), 20));
                charSequence = v(dataSettingBean.getUplinkRate().intValue(), 20);
            }
            remoteViews.setTextViewText(R.id.cpe_upload_speed_tv, charSequence);
            if (dataSettingBean.getDataUsage() == null) {
                remoteViews.setViewVisibility(R.id.cpe_limited_data_usage_indicator, 8);
                remoteViews.setViewVisibility(R.id.cpe_data_usage_tv, 0);
                charSequence2 = null;
            } else if (dataSettingBean.getDataAllowance() == null || ((dataSettingBean.getEnable() != null && !dataSettingBean.getEnable().booleanValue()) || (dataSettingBean.getDataAllowance() != null && dataSettingBean.getDataAllowance().doubleValue() == 0.0d))) {
                remoteViews.setViewVisibility(R.id.cpe_limited_data_usage_indicator, 8);
                remoteViews.setViewVisibility(R.id.cpe_data_usage_tv, 0);
                remoteViews.setTextViewTextSize(R.id.cpe_data_use_num_tv, 2, 14.0f);
                charSequence2 = x(dataSettingBean.getDataUsage(), 20);
            } else {
                x0(remoteViews, dataSettingBean);
                remoteViews.setViewVisibility(R.id.cpe_data_usage_tv, 8);
                remoteViews.setTextViewTextSize(R.id.cpe_data_use_num_tv, 2, 12.0f);
                charSequence2 = x(dataSettingBean.getDataUsage(), 20) + b.K + FlowUnitUtils.j(this.f60103a, Long.valueOf(Math.round(dataSettingBean.getDataAllowance().doubleValue())));
            }
            remoteViews.setTextViewText(R.id.cpe_data_use_num_tv, charSequence2);
        }
    }

    public void J() {
        A.e();
        B = 0;
    }

    public void d() {
        super.d();
        this.f60361u = (k0) t.a(this.f60106d, k0.class);
        this.f60362v = (r) t.a(this.f60106d, r.class);
        this.f60361u.u2(new c(this));
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        td.a.g("NetworkTopologyFreshTask", "*****topology-fresh*****");
        v0(appWidgetManager, remoteViews);
        remoteViews.setOnClickPendingIntent(R.id.already_login_view, com.tplink.tpm5.component.appwidget.i.i(this.f60103a, com.tplink.tpm5.component.appwidget.i.f60170s, DeviceListActivity.class, NetworkTopologyProvider.class, (Bundle) null, true));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkTopologyProvider.class), remoteViews);
    }
}
