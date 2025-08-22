package com.tplink.tpm5.component.appwidget.guest;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.appwidget.e;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity;
import com.tplink.tpm5.component.network.client.view.q7;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class l extends e {

    /* renamed from: m  reason: collision with root package name */
    private static final a f60145m = new a();

    /* renamed from: n  reason: collision with root package name */
    private static int f60146n = 0;

    /* renamed from: h  reason: collision with root package name */
    protected MeshWirelessRepository f60147h;

    /* renamed from: i  reason: collision with root package name */
    protected final AppDataStoreDAO f60148i = AppDataStoreDAO.A();

    /* renamed from: j  reason: collision with root package name */
    private boolean f60149j;

    /* renamed from: k  reason: collision with root package name */
    private String f60150k = "";

    /* renamed from: l  reason: collision with root package name */
    private boolean f60151l = true;

    public l(Context context) {
        super(context);
    }

    private void A(AppWidgetManager appWidgetManager, RemoteViews remoteViews, boolean z10) {
        PendingIntent pendingIntent;
        Class<NetworkGuestProvider> cls = NetworkGuestProvider.class;
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFirstTurnOnGuestNetwork", true);
            pendingIntent = i.i(this.f60103a, i.f60169r, WirelessGuestHomeActivity.class, NetworkGuestProvider.class, bundle, true);
        } else {
            pendingIntent = i.j(this.f60103a, i.D, cls, i.f60155d);
        }
        remoteViews.setOnClickPendingIntent(R.id.guest_network_enabled_switch_bt, pendingIntent);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, cls), remoteViews);
    }

    /* access modifiers changed from: private */
    /* renamed from: B */
    public void K(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        String str;
        if (!this.f60151l) {
            remoteViews.setImageViewResource(R.id.guest_network_password_switch_bt, R.drawable.svg_design_ic_visibility_off);
            str = "**********";
        } else {
            remoteViews.setImageViewResource(R.id.guest_network_password_switch_bt, R.drawable.svg_design_ic_visibility);
            str = this.f60150k;
        }
        remoteViews.setTextViewText(R.id.guest_network_password_tv, str);
        this.f60148i.L1(!this.f60151l);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkGuestProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    /* renamed from: C */
    public void I(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        remoteViews.setOnClickPendingIntent(R.id.already_login_view, i.i(this.f60103a, i.f60168q, WirelessGuestHomeActivity.class, NetworkGuestProvider.class, (Bundle) null, true));
        Class<NetworkGuestProvider> cls = NetworkGuestProvider.class;
        remoteViews.setOnClickPendingIntent(R.id.guest_network_password_switch_bt, i.j(this.f60103a, i.C, cls, i.f60154c));
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, cls), remoteViews);
        this.f60147h.y0().subscribeOn(b.d()).doOnNext(new e(this, appWidgetManager, remoteViews)).subscribe();
    }

    private boolean D() {
        int i10 = f60146n;
        boolean z10 = i10 == 0;
        f60146n = (i10 + 1) % 3;
        return z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WirelessInfoBean E(WirelessInfoBean wirelessInfoBean) throws Exception {
        return wirelessInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(RemoteViews remoteViews, WirelessInfoBean wirelessInfoBean) throws Exception {
        this.f60107e = 0;
        if (!this.f60106d.i9()) {
            wirelessInfoBean.setBandOn5G2((WirelessBandBean) null);
        }
        if (!this.f60106d.j9()) {
            wirelessInfoBean.setBandOn6G2((WirelessBandBean) null);
        }
        P(remoteViews, wirelessInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G(Throwable th2) throws Exception {
        if (e(th2)) {
            return z.error(th2);
        }
        int i10 = this.f60107e + 1;
        this.f60107e = i10;
        return z.timer(((long) i10) * 500, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 H(z zVar) throws Exception {
        return zVar.flatMap(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(AppWidgetManager appWidgetManager, RemoteViews remoteViews) throws Exception {
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkGuestProvider.class), remoteViews);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(RemoteViews remoteViews, AppWidgetManager appWidgetManager) throws Exception {
        remoteViews.setViewVisibility(R.id.guest_network_enabled_switch_bt, 0);
        remoteViews.setViewVisibility(R.id.guest_network_loading_progress, 8);
        this.f60151l = this.f60148i.A0();
        v(appWidgetManager, remoteViews).doFinally(new i(this, appWidgetManager, remoteViews)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(AppWidgetManager appWidgetManager, RemoteViews remoteViews, Boolean bool) throws Exception {
        A(appWidgetManager, remoteViews, Boolean.TRUE.equals(bool) && !this.f60147h.F0() && !this.f60147h.B0());
    }

    private void P(RemoteViews remoteViews, WirelessInfoBean wirelessInfoBean) {
        String str;
        if (wirelessInfoBean != null) {
            this.f60149j = wirelessInfoBean.isWirelessGuestBandEnable();
            WirelessGuestBean anyWirelessGuest = wirelessInfoBean.getAnyWirelessGuest();
            if (anyWirelessGuest != null) {
                this.f60150k = anyWirelessGuest.getPassword();
                Integer remainTime = anyWirelessGuest.getRemainTime();
                if (remainTime == null || remainTime.intValue() <= 0) {
                    remoteViews.setViewVisibility(R.id.guest_network_runtime, 8);
                } else {
                    remoteViews.setViewVisibility(R.id.guest_network_runtime, 0);
                    remoteViews.setTextViewText(R.id.guest_network_runtime_tv, q7.i(this.f60103a, remainTime.intValue() / 60));
                }
            }
            this.f60148i.J1(this.f60149j);
            this.f60148i.K1(this.f60150k);
            if (this.f60149j) {
                remoteViews.setImageViewResource(R.id.guest_network_enabled_switch_bt, R.drawable.svg_widget_network_wifi_on);
                remoteViews.setContentDescription(R.id.guest_network_enabled_switch_bt, this.f60103a.getString(R.string.talkback_widget_guest_switch_btn_on));
                remoteViews.setViewVisibility(R.id.guest_network_passwd_on_root_view, 0);
                remoteViews.setViewVisibility(R.id.guest_network_passwd_off_root_view, 8);
            } else {
                remoteViews.setImageViewResource(R.id.guest_network_enabled_switch_bt, R.drawable.svg_widget_network_wifi_off);
                remoteViews.setContentDescription(R.id.guest_network_enabled_switch_bt, this.f60103a.getString(R.string.talkback_widget_guest_switch_btn_off));
                remoteViews.setViewVisibility(R.id.guest_network_runtime, 8);
                remoteViews.setViewVisibility(R.id.guest_network_passwd_on_root_view, 8);
                remoteViews.setViewVisibility(R.id.guest_network_passwd_off_root_view, 0);
            }
            if (TextUtils.isEmpty(this.f60150k)) {
                remoteViews.setTextViewText(R.id.guest_network_passwd_tv, this.f60103a.getString(R.string.iot_network_encryption_option_no_passwd));
                remoteViews.setViewVisibility(R.id.guest_network_password_tv, 4);
                remoteViews.setViewVisibility(R.id.guest_network_password_switch_bt, 8);
                return;
            }
            remoteViews.setTextViewText(R.id.guest_network_passwd_tv, this.f60103a.getString(R.string.common_password));
            remoteViews.setViewVisibility(R.id.guest_network_password_tv, 0);
            remoteViews.setViewVisibility(R.id.guest_network_password_switch_bt, 0);
            if (this.f60151l) {
                remoteViews.setImageViewResource(R.id.guest_network_password_switch_bt, R.drawable.svg_design_ic_visibility_off);
                remoteViews.setContentDescription(R.id.guest_network_password_switch_bt, this.f60103a.getString(R.string.talkback_password_not_check));
                str = "**********";
            } else {
                remoteViews.setImageViewResource(R.id.guest_network_password_switch_bt, R.drawable.svg_design_ic_visibility);
                remoteViews.setContentDescription(R.id.guest_network_password_switch_bt, this.f60103a.getString(R.string.talkback_password_check));
                str = this.f60150k;
            }
            remoteViews.setTextViewText(R.id.guest_network_password_tv, str);
        }
    }

    private z<WirelessInfoBean> v(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        return this.f60147h.o0(new f(), (String) null, (f0<k<WirelessInfoBean>>) null).doOnNext(new g(this, remoteViews)).retryWhen(new h(this)).subscribeOn(b.d());
    }

    /* access modifiers changed from: private */
    /* renamed from: z */
    public void J(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        if (this.f60149j) {
            this.f60148i.L1(true);
            remoteViews.setViewVisibility(R.id.guest_network_passwd_on_root_view, 8);
            remoteViews.setViewVisibility(R.id.guest_network_passwd_off_root_view, 0);
        } else {
            remoteViews.setViewVisibility(R.id.guest_network_passwd_on_root_view, 0);
            remoteViews.setViewVisibility(R.id.guest_network_passwd_off_root_view, 8);
        }
        this.f60147h.c0(true ^ this.f60149j).N0(b.d()).L(new c(this, remoteViews, appWidgetManager)).J0();
    }

    public void O() {
        f60145m.e();
        f60146n = 0;
    }

    public void d() {
        this.f60147h = (MeshWirelessRepository) t.a(this.f60106d, MeshWirelessRepository.class);
    }

    public void j(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        td.a.g("NetworkGuestFreshTask", "*****guest-fresh*****");
        this.f60151l = this.f60148i.A0();
    }

    public void w(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        if (D()) {
            f60145m.b(v(appWidgetManager, remoteViews).doFinally(new d(this, appWidgetManager, remoteViews)).subscribe());
        }
    }

    public void x(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        this.f60149j = this.f60148i.z0();
        remoteViews.setViewVisibility(R.id.guest_network_enabled_switch_bt, 4);
        remoteViews.setViewVisibility(R.id.guest_network_loading_progress, 0);
        appWidgetManager.updateAppWidget(new ComponentName(this.f60103a, NetworkGuestProvider.class), remoteViews);
        if (!this.f60149j) {
            f60145m.b(v(appWidgetManager, remoteViews).doFinally(new k(this, appWidgetManager, remoteViews)).subscribe());
        } else {
            J(appWidgetManager, remoteViews);
        }
    }

    public void y(AppWidgetManager appWidgetManager, RemoteViews remoteViews) {
        String Y = this.f60148i.Y();
        this.f60150k = Y;
        if (TextUtils.isEmpty(Y)) {
            f60145m.b(v(appWidgetManager, remoteViews).doFinally(new j(this, appWidgetManager, remoteViews)).subscribe());
        } else {
            K(appWidgetManager, remoteViews);
        }
    }
}
