package com.tplink.tpm5.component.appwidget.vpn;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.e;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class j extends e {

    /* renamed from: k  reason: collision with root package name */
    private static final a f60388k = new a();

    /* renamed from: h  reason: collision with root package name */
    protected MeshVPNClientRepository f60389h;

    /* renamed from: i  reason: collision with root package name */
    protected final AppDataStoreDAO f60390i = AppDataStoreDAO.A();

    /* renamed from: j  reason: collision with root package name */
    private boolean f60391j;

    protected j(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(VPNClientInfoBean vPNClientInfoBean) throws Exception {
        boolean z10 = vPNClientInfoBean != null && Boolean.TRUE.equals(vPNClientInfoBean.getEnable());
        this.f60391j = z10;
        this.f60390i.M1(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(AppWidgetManager appWidgetManager, RemoteViews remoteViews) throws Exception {
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, VpnProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(AppWidgetManager appWidgetManager, RemoteViews remoteViews) throws Exception {
        t(appWidgetManager, remoteViews).doFinally(new h(this, appWidgetManager, remoteViews)).subscribe();
    }

    /* access modifiers changed from: private */
    /* renamed from: H */
    public void B(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        VPNClientInfoBean vPNClientInfoBean = new VPNClientInfoBean();
        vPNClientInfoBean.setEnable(Boolean.valueOf(!this.f60391j));
        this.f60389h.x0(vPNClientInfoBean).N0(b.d()).L(new d(this, appWidgetManager, remoteViews)).J0();
    }

    private void J(AppWidgetManager appWidgetManager, RemoteViews remoteViews, VPNClientInfoBean vPNClientInfoBean) {
        if (vPNClientInfoBean != null) {
            boolean equals = Boolean.TRUE.equals(vPNClientInfoBean.getEnable());
            this.f60391j = equals;
            this.f60390i.M1(equals);
            ServerSettingBean serverSetting = vPNClientInfoBean.getServerSetting();
            remoteViews.setTextViewText(R.id.create_vpn_tv, this.f60103a.getString(R.string.widget_vpn_client_create_tip));
            if (serverSetting == null || TextUtils.isEmpty(serverSetting.getId())) {
                remoteViews.setViewVisibility(R.id.create_vpn_tv, 0);
                remoteViews.setViewVisibility(R.id.vpn_client_server_name, 8);
                remoteViews.setViewVisibility(R.id.vpn_client_create_root_view, 8);
                remoteViews.setViewVisibility(R.id.vpn_client_loading_progress, 8);
                remoteViews.setViewVisibility(R.id.vpn_client_enabled_switch_bt, 8);
                remoteViews.setOnClickPendingIntent(R.id.already_login_view, i.i(this.f60103a, i.E, VPNClientActivity.class, VpnProvider.class, (Bundle) null, true));
                return;
            }
            remoteViews.setViewVisibility(R.id.create_vpn_tv, 8);
            remoteViews.setViewVisibility(R.id.vpn_client_server_name, 0);
            remoteViews.setViewVisibility(R.id.vpn_client_create_root_view, 0);
            remoteViews.setViewVisibility(R.id.vpn_client_enabled_switch_bt, 0);
            K(remoteViews, serverSetting);
            L(remoteViews);
            appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, VpnProvider.class), remoteViews);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007e, code lost:
        if (android.text.TextUtils.isEmpty(r5.getServerIP()) == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0037, code lost:
        if (android.text.TextUtils.isEmpty(r5.getServerIP()) == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x003e, code lost:
        r5 = r3.f60103a.getString(com.tplink.tpm5.R.string.common_no_info);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K(android.widget.RemoteViews r4, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5) {
        /*
            r3 = this;
            java.lang.String r0 = r5.getName()
            r1 = 2131304074(0x7f091e8a, float:1.822628E38)
            r4.setTextViewText(r1, r0)
            java.lang.String r0 = r5.getStatus()
            java.lang.CharSequence r0 = r3.u(r0)
            r1 = 2131304088(0x7f091e98, float:1.8226309E38)
            r4.setTextViewText(r1, r0)
            java.lang.String r0 = r5.getStatus()
            int r0 = r3.v(r0)
            r4.setTextColor(r1, r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r0 = r5.getVpnServerInfo()
            r1 = 2131953185(0x7f130621, float:1.9542834E38)
            r2 = 2131304080(0x7f091e90, float:1.8226292E38)
            if (r0 != 0) goto L_0x0045
            java.lang.String r0 = r5.getServerIP()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x003e
        L_0x0039:
            java.lang.String r5 = r5.getServerIP()
            goto L_0x005b
        L_0x003e:
            android.content.Context r5 = r3.f60103a
            java.lang.String r5 = r5.getString(r1)
            goto L_0x005b
        L_0x0045:
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r0 = r5.getVpnServerInfo()
            java.lang.String r0 = r0.getCountry()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x005f
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r5 = r5.getVpnServerInfo()
            java.lang.String r5 = r5.getCountry()
        L_0x005b:
            r4.setTextViewText(r2, r5)
            goto L_0x0081
        L_0x005f:
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r0 = r5.getVpnServerInfo()
            java.lang.String r0 = r0.getRegion()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0076
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r5 = r5.getVpnServerInfo()
            java.lang.String r5 = r5.getRegion()
            goto L_0x005b
        L_0x0076:
            java.lang.String r0 = r5.getServerIP()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x003e
            goto L_0x0039
        L_0x0081:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.appwidget.vpn.j.K(android.widget.RemoteViews, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):void");
    }

    private void L(RemoteViews remoteViews) {
        int i10;
        Context context;
        remoteViews.setViewVisibility(R.id.vpn_client_loading_progress, 8);
        if (this.f60391j) {
            remoteViews.setImageViewResource(R.id.vpn_client_enabled_switch_bt, R.drawable.svg_widget_vpn_on);
            context = this.f60103a;
            i10 = R.string.talkback_widget_vpn_switch_btn_on;
        } else {
            remoteViews.setImageViewResource(R.id.vpn_client_enabled_switch_bt, R.drawable.svg_widget_vpn_off);
            context = this.f60103a;
            i10 = R.string.talkback_widget_vpn_switch_btn_off;
        }
        remoteViews.setContentDescription(R.id.vpn_client_enabled_switch_bt, context.getString(i10));
    }

    private z<VPNClientInfoBean> t(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        return this.f60389h.V().doOnNext(new b(this, appWidgetManager, remoteViews)).retryWhen(new c(this)).subscribeOn(b.d());
    }

    private CharSequence u(String str) {
        Context context;
        int i10;
        if (str == null) {
            return "--";
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1381388741:
                if (str.equals("disconnected")) {
                    c10 = 0;
                    break;
                }
                break;
            case -775651656:
                if (str.equals("connecting")) {
                    c10 = 1;
                    break;
                }
                break;
            case -579210487:
                if (str.equals("connected")) {
                    c10 = 2;
                    break;
                }
                break;
            case 126626246:
                if (str.equals("disconnecting")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                context = this.f60103a;
                i10 = R.string.m6_automation_add_new_task_trigger_complete_disconnected;
                break;
            case 1:
                context = this.f60103a;
                i10 = R.string.common_connecting;
                break;
            case 2:
                context = this.f60103a;
                i10 = R.string.m6_automation_add_new_task_trigger_complete_connected;
                break;
            case 3:
                context = this.f60103a;
                i10 = R.string.vpn_client_disconnecting;
                break;
            default:
                return "--";
        }
        return context.getString(i10);
    }

    private int v(String str) {
        Resources resources;
        int i10 = R.color.tpds_color_text_color_secondary;
        if (str == null) {
            resources = this.f60103a.getResources();
        } else {
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1381388741:
                    if (str.equals("disconnected")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -775651656:
                    if (str.equals("connecting")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -579210487:
                    if (str.equals("connected")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 126626246:
                    if (str.equals("disconnecting")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            resources = this.f60103a.getResources();
            switch (c10) {
                case 0:
                    i10 = R.color.tpds_color_error;
                    break;
                case 1:
                case 3:
                    return resources.getColor(R.color.tpds_color_text_color_secondary);
                case 2:
                    i10 = R.color.tpds_green;
                    break;
                default:
                    return resources.getColor(R.color.tpds_color_text_color_secondary);
            }
        }
        return resources.getColor(i10);
    }

    /* access modifiers changed from: private */
    /* renamed from: w */
    public void E(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        remoteViews.setOnClickPendingIntent(R.id.already_login_view, i.i(this.f60103a, i.E, VPNClientActivity.class, VpnProvider.class, (Bundle) null, true));
        Class<VpnProvider> cls = VpnProvider.class;
        remoteViews.setOnClickPendingIntent(R.id.vpn_client_enabled_switch_bt, i.j(this.f60103a, i.F, cls, i.f60159h));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, cls), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(AppWidgetManager appWidgetManager, RemoteViews remoteViews, VPNClientInfoBean vPNClientInfoBean) throws Exception {
        this.f60107e = 0;
        J(appWidgetManager, remoteViews, vPNClientInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y(Throwable th2) throws Exception {
        if (e(th2)) {
            return z.error(th2);
        }
        int i10 = this.f60107e + 1;
        this.f60107e = i10;
        return z.timer(((long) i10) * 500, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z(z zVar) throws Exception {
        return zVar.flatMap(new e(this));
    }

    public void F() {
        f60388k.e();
    }

    public void G(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60391j = this.f60390i.B0();
        remoteViews.setViewVisibility(R.id.vpn_client_enabled_switch_bt, 0);
        remoteViews.setImageViewResource(R.id.vpn_client_enabled_switch_bt, R.drawable.svg_widget_vpn_loading);
        remoteViews.setViewVisibility(R.id.vpn_client_loading_progress, 0);
        remoteViews.setTextViewText(R.id.vpn_client_status_tv, u(this.f60391j ? "disconnecting" : "connecting"));
        remoteViews.setTextColor(R.id.vpn_client_status_tv, this.f60103a.getResources().getColor(R.color.tpds_color_text_color_secondary));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, VpnProvider.class), remoteViews);
        f60388k.b(this.f60389h.V().doOnNext(new f(this)).doFinally(new g(this, appWidgetManager, remoteViews)).subscribe());
    }

    public void I(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        if (!this.f60106d.O8()) {
            remoteViews.setViewVisibility(R.id.create_vpn_tv, 0);
            remoteViews.setViewVisibility(R.id.vpn_client_server_name, 8);
            remoteViews.setViewVisibility(R.id.vpn_client_create_root_view, 8);
            remoteViews.setViewVisibility(R.id.vpn_client_loading_progress, 8);
            remoteViews.setViewVisibility(R.id.vpn_client_enabled_switch_bt, 8);
            remoteViews.setTextViewText(R.id.create_vpn_tv, this.f60103a.getString(R.string.widget_vpn_client_unsupport_tip));
            remoteViews.setOnClickPendingIntent(R.id.already_login_view, i.i(this.f60103a, i.E, MainActivity.class, VpnProvider.class, (Bundle) null, true));
            appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, VpnProvider.class), remoteViews);
            return;
        }
        f60388k.b(t(appWidgetManager, remoteViews).doFinally(new i(this, appWidgetManager, remoteViews)).subscribe());
    }

    public void d() {
        this.f60389h = (MeshVPNClientRepository) t.a(this.f60106d, MeshVPNClientRepository.class);
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        td.a.g("VPNFreshTask", "*****vpn-fresh*****");
    }
}
