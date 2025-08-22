package com.tplink.tpm5.component.account.notify.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.bean.push.AccountSubscribeMsgBean;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean;
import com.tplink.libtpnetwork.cloud.basic.bean.UnsubscribeMsgBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.nbu.bean.homecare.MessageConfigBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mb.d;

public class c extends com.tplink.tpm5.component.core.a {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f58769i = {R.string.m6_advanced_notify_new_firmware_title, R.string.m6_advanced_notify_security_update_title, R.string.m6_advanced_notify_security_alert_title, R.string.advanced_notify_security_events_title, R.string.m6_setting_setting_parent_control, R.string.m6_advanced_notify_new_device_title, R.string.m6_advanced_notify_monthly_report_title, R.string.camera_security_title, R.string.m6_advanced_notify_iot_device_alert_title, R.string.wifi_access_requests_title, R.string.advanced_data_setting_usage_alerts};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f58770j = {R.string.m6_advanced_notify_new_firmware_content, R.string.m6_advanced_notify_security_update_content, R.string.m6_advanced_notify_security_alert_content, R.string.m6_advanced_notify_security_alert_content, R.string.m6_advanced_notify_parental_insight_content, R.string.m6_advanced_notify_new_device_content, R.string.m6_advanced_notify_monthly_report_content, R.string.camera_security_blocked_tip, R.string.m6_advanced_notify_iot_device_alert_content, R.string.notify_access_client_alert_tip, R.string.advanced_data_setting_notify_usage_alert_illusion};

    /* renamed from: k  reason: collision with root package name */
    private static final EnumMsgSubscribeType[] f58771k = {EnumMsgSubscribeType.DECO_NEW_FIRMWARE, EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE, EnumMsgSubscribeType.SECURITY_ALERT, EnumMsgSubscribeType.SECURITY_EVENTS, EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE, EnumMsgSubscribeType.NEW_CLIENT_NOTIFY, EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY, EnumMsgSubscribeType.CAMERA_SECURITY, EnumMsgSubscribeType.IOT_CLIENT_ALERT, EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY, EnumMsgSubscribeType.USAGE_ALERT};

    /* renamed from: c  reason: collision with root package name */
    private final TCMessagePushRepository f58772c;

    /* renamed from: d  reason: collision with root package name */
    private final j f58773d;

    /* renamed from: e  reason: collision with root package name */
    private final NbuHomeCareCloudRepository f58774e;

    /* renamed from: f  reason: collision with root package name */
    private b f58775f;

    /* renamed from: g  reason: collision with root package name */
    private final MeshNetworkManager f58776g;

    /* renamed from: h  reason: collision with root package name */
    private final com.tplink.libtpnetwork.mesh.context.c f58777h;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f58778a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r0 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f58778a = r0
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.DECO_NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.HALO_NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.NEW_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f58778a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r1 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.notify.viewmodel.c.a.<clinit>():void");
        }
    }

    public c(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        com.tplink.cloud.core.repository.b c10 = com.tplink.apps.network.cloud.c.c(dVar);
        this.f58772c = (TCMessagePushRepository) c10.a(TCMessagePushRepository.class);
        this.f58773d = (j) c10.a(NbuNotificationIntegratedRepository.class);
        this.f58774e = (NbuHomeCareCloudRepository) c10.a(NbuHomeCareCloudRepository.class);
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        this.f58776g = meshNetworkManager;
        com.tplink.libtpnetwork.mesh.context.c T2 = meshNetworkManager.T2();
        this.f58777h = T2;
        if (T2 != null) {
            this.f58775f = (b) t.a(T2, b.class);
        }
    }

    private SubscribeItemBean l() {
        SubscribeItemBean subscribeItemBean;
        List<SubscribeItemBean> r32 = this.f58772c.r3();
        if (r32.size() == 0) {
            this.f58772c.u3();
            r32 = this.f58772c.r3();
        }
        String str = null;
        if (r32.size() > 0) {
            com.tplink.libtpnetwork.mesh.context.c cVar = this.f58777h;
            subscribeItemBean = new SubscribeItemBean(cVar == null ? null : cVar.B(), 0);
            for (SubscribeItemBean subscribeBit : r32) {
                subscribeItemBean.setSubscribeBit(subscribeBit.getSubscribeBit() | subscribeItemBean.getSubscribeBit());
            }
        } else {
            subscribeItemBean = null;
        }
        if (subscribeItemBean == null) {
            com.tplink.libtpnetwork.mesh.context.c cVar2 = this.f58777h;
            if (cVar2 != null) {
                str = cVar2.B();
            }
            subscribeItemBean = new SubscribeItemBean(str, 0);
            subscribeItemBean.addSubscribeFunc(EnumMsgSubscribeType.ALL);
        }
        return subscribeItemBean;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b4, code lost:
        r0.add(r1.getDeviceId());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.String> o(java.util.List<com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean> r5, com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r6) {
        /*
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0009:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x00bd
            java.lang.Object r1 = r5.next()
            com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean r1 = (com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean) r1
            int[] r2 = com.tplink.tpm5.component.account.notify.viewmodel.c.a.f58778a
            int r3 = r6.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L_0x00ae;
                case 2: goto L_0x00ae;
                case 3: goto L_0x009d;
                case 4: goto L_0x008c;
                case 5: goto L_0x007b;
                case 6: goto L_0x006e;
                case 7: goto L_0x005d;
                case 8: goto L_0x0056;
                case 9: goto L_0x0045;
                case 10: goto L_0x0033;
                case 11: goto L_0x0021;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x0009
        L_0x0021:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.d9()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeAccessControl()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x0033:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.N1()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeCameraSecurity()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x0045:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.S1()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeUsageAlert()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x0056:
            boolean r2 = r1.isSubscribeMonthlyReport()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x005d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.m5()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeIotClientAlert()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x006e:
            boolean r2 = r4.r()
            if (r2 != 0) goto L_0x0009
            boolean r2 = r1.isSubscribeNewClientNotify()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x007b:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.N6()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeParentInsight()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x008c:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.E7()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeSecurityAlert()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x009d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r4.f58777h
            if (r2 == 0) goto L_0x0009
            boolean r2 = r2.E7()
            if (r2 == 0) goto L_0x0009
            boolean r2 = r1.isSubscribeSecurityDbUpdate()
            if (r2 == 0) goto L_0x0009
            goto L_0x00b4
        L_0x00ae:
            boolean r2 = r1.isSubscribeNewFirmware()
            if (r2 == 0) goto L_0x0009
        L_0x00b4:
            java.lang.String r1 = r1.getDeviceId()
            r0.add(r1)
            goto L_0x0009
        L_0x00bd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.notify.viewmodel.c.o(java.util.List, com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType):java.util.List");
    }

    /* access modifiers changed from: private */
    public Boolean p(List<AccountSubscribeMsgBean> list) {
        for (AccountSubscribeMsgBean next : list) {
            if (next.getMsgType().equals("marketPromotion")) {
                return Boolean.valueOf(next.isSubscribeState());
            }
        }
        return Boolean.FALSE;
    }

    private boolean t() {
        for (MessageConfigBean next : this.f58774e.G0()) {
            if (next.getMessageConfigType() == 3) {
                return next.isMessageSwitch();
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* renamed from: y */
    public void u(List<String> list) {
        new UnsubscribeMsgParams().setMsgTypes(list);
    }

    public List<AccountSubscribeMsgBean> d(boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AccountSubscribeMsgBean("marketPromotion", z10 ? 1 : 0));
        return arrayList;
    }

    public void e() {
        ((TcProtocolIntegratedRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, TcProtocolIntegratedRepository.class)).T2().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x014f, code lost:
        r0.add(r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean> f() {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean r1 = r10.l()
            com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository r2 = r10.f58772c
            java.util.List r2 = r2.r3()
            int[] r3 = f58769i
            int r3 = r3.length
            com.tplink.libtpnetwork.mesh.global.MeshNetworkManager r4 = r10.f58776g
            java.util.List r4 = r4.b3()
            boolean r4 = r4.isEmpty()
            r5 = 0
        L_0x001d:
            if (r5 >= r3) goto L_0x0156
            com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean r6 = new com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean
            r6.<init>()
            android.app.Application r7 = r10.getApplication()
            int[] r8 = f58769i
            r8 = r8[r5]
            java.lang.String r7 = r7.getString(r8)
            r6.setNotifyTitle(r7)
            android.app.Application r7 = r10.getApplication()
            int[] r8 = f58770j
            r8 = r8[r5]
            java.lang.String r7 = r7.getString(r8)
            r6.setNotifyContent(r7)
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType[] r7 = f58771k
            r8 = r7[r5]
            r6.setSubscribeMsgType(r8)
            int[] r8 = com.tplink.tpm5.component.account.notify.viewmodel.c.a.f58778a
            r9 = r7[r5]
            int r9 = r9.ordinal()
            r8 = r8[r9]
            r9 = 1
            switch(r8) {
                case 1: goto L_0x013b;
                case 2: goto L_0x013b;
                case 3: goto L_0x011c;
                case 4: goto L_0x00fd;
                case 5: goto L_0x00de;
                case 6: goto L_0x00c2;
                case 7: goto L_0x0057;
                case 8: goto L_0x00ac;
                case 9: goto L_0x008c;
                case 10: goto L_0x006c;
                case 11: goto L_0x0057;
                case 12: goto L_0x0059;
                default: goto L_0x0057;
            }
        L_0x0057:
            goto L_0x0152
        L_0x0059:
            com.tplink.libtpnetwork.mesh.context.c r7 = r10.f58777h
            if (r7 == 0) goto L_0x0152
            boolean r7 = r7.h1()
            if (r7 == 0) goto L_0x0152
            boolean r7 = r10.t()
            r6.initializeSubscribe(r7)
            goto L_0x014f
        L_0x006c:
            com.tplink.libtpnetwork.mesh.context.c r8 = r10.f58777h
            if (r8 == 0) goto L_0x0152
            boolean r8 = r8.N1()
            if (r8 == 0) goto L_0x0152
            boolean r8 = r1.isSubscribeCameraSecurity()
            if (r8 == 0) goto L_0x007f
            r6.initializeSubscribe(r9)
        L_0x007f:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x008c:
            com.tplink.libtpnetwork.mesh.context.c r8 = r10.f58777h
            if (r8 == 0) goto L_0x0152
            boolean r8 = r8.S1()
            if (r8 == 0) goto L_0x0152
            boolean r8 = r1.isSubscribeUsageAlert()
            if (r8 == 0) goto L_0x009f
            r6.initializeSubscribe(r9)
        L_0x009f:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x00ac:
            boolean r8 = r1.isSubscribeMonthlyReport()
            if (r8 == 0) goto L_0x00b5
            r6.initializeSubscribe(r9)
        L_0x00b5:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x00c2:
            boolean r8 = r10.r()
            if (r8 != 0) goto L_0x0152
            boolean r8 = r1.isSubscribeNewClientNotify()
            if (r8 == 0) goto L_0x00d1
            r6.initializeSubscribe(r9)
        L_0x00d1:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x00de:
            com.tplink.libtpnetwork.mesh.context.c r8 = r10.f58777h
            if (r8 == 0) goto L_0x0152
            boolean r8 = r8.N6()
            if (r8 == 0) goto L_0x0152
            boolean r8 = r1.isSubscribeParentInsight()
            if (r8 == 0) goto L_0x00f1
            r6.initializeSubscribe(r9)
        L_0x00f1:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x00fd:
            com.tplink.libtpnetwork.mesh.context.c r8 = r10.f58777h
            if (r8 == 0) goto L_0x0152
            boolean r8 = r8.E7()
            if (r8 == 0) goto L_0x0152
            boolean r8 = r1.isSubscribeSecurityAlert()
            if (r8 == 0) goto L_0x0110
            r6.initializeSubscribe(r9)
        L_0x0110:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x011c:
            com.tplink.libtpnetwork.mesh.context.c r8 = r10.f58777h
            if (r8 == 0) goto L_0x0152
            boolean r8 = r8.E7()
            if (r8 == 0) goto L_0x0152
            boolean r8 = r1.isSubscribeSecurityDbUpdate()
            if (r8 == 0) goto L_0x012f
            r6.initializeSubscribe(r9)
        L_0x012f:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
            goto L_0x014f
        L_0x013b:
            boolean r8 = r1.isSubscribeNewFirmware()
            if (r8 == 0) goto L_0x0144
            r6.initializeSubscribe(r9)
        L_0x0144:
            r7 = r7[r5]
            java.util.List r7 = r10.o(r2, r7)
            r6.setSelectDeviceIdList(r7)
            if (r4 != 0) goto L_0x0152
        L_0x014f:
            r0.add(r6)
        L_0x0152:
            int r5 = r5 + 1
            goto L_0x001d
        L_0x0156:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.notify.viewmodel.c.f():java.util.List");
    }

    public AdvancedNotifyInfoBean g() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f58777h;
        if (cVar == null || !cVar.d9()) {
            return null;
        }
        SubscribeItemBean l10 = l();
        List<SubscribeItemBean> r32 = this.f58772c.r3();
        AdvancedNotifyInfoBean advancedNotifyInfoBean = new AdvancedNotifyInfoBean();
        advancedNotifyInfoBean.setNotifyTitle(getApplication().getString(R.string.wifi_access_requests_title));
        advancedNotifyInfoBean.setNotifyContent(getApplication().getString(R.string.notify_access_client_alert_tip));
        EnumMsgSubscribeType enumMsgSubscribeType = EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY;
        advancedNotifyInfoBean.setSubscribeMsgType(enumMsgSubscribeType);
        if (l10.isSubscribeAccessControl()) {
            advancedNotifyInfoBean.initializeSubscribe(true);
        }
        advancedNotifyInfoBean.setSelectDeviceIdList(o(r32, enumMsgSubscribeType));
        return advancedNotifyInfoBean;
    }

    public LiveData<Boolean> h() {
        return r0.b(this.f58772c.P0(), new b(this));
    }

    public void i() {
        this.f58772c.C1().J0();
    }

    public AdvancedNotifyInfoBean j() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f58777h;
        if (cVar == null || !cVar.m5()) {
            return null;
        }
        SubscribeItemBean l10 = l();
        List<SubscribeItemBean> r32 = this.f58772c.r3();
        AdvancedNotifyInfoBean advancedNotifyInfoBean = new AdvancedNotifyInfoBean();
        advancedNotifyInfoBean.setNotifyTitle(getApplication().getString(R.string.m6_advanced_notify_iot_device_alert_title));
        advancedNotifyInfoBean.setNotifyContent(getApplication().getString(R.string.m6_advanced_notify_iot_device_alert_content));
        EnumMsgSubscribeType enumMsgSubscribeType = EnumMsgSubscribeType.IOT_CLIENT_ALERT;
        advancedNotifyInfoBean.setSubscribeMsgType(enumMsgSubscribeType);
        if (l10.isSubscribeIotClientAlert()) {
            advancedNotifyInfoBean.initializeSubscribe(true);
        }
        advancedNotifyInfoBean.setSelectDeviceIdList(o(r32, enumMsgSubscribeType));
        return advancedNotifyInfoBean;
    }

    public AdvancedNotifyInfoBean k() {
        AdvancedNotifyInfoBean advancedNotifyInfoBean = new AdvancedNotifyInfoBean();
        advancedNotifyInfoBean.setNotifyTitle(getApplication().getString(R.string.advanced_notify_iac_title));
        advancedNotifyInfoBean.setNotifyContent(getApplication().getString(R.string.advanced_notify_iac_content));
        advancedNotifyInfoBean.setSubscribeMsgType(EnumMsgSubscribeType.IAC_EVENTS);
        UnsubscribeMsgBean s32 = this.f58772c.s3();
        advancedNotifyInfoBean.initializeSubscribe(s32.getMsgTypes() != null && !s32.getMsgTypes().isEmpty());
        return advancedNotifyInfoBean;
    }

    public List<String> m() {
        List<GenericNetwork> b32 = this.f58776g.b3();
        ArrayList arrayList = new ArrayList();
        Iterator<GenericNetwork> it2 = b32.iterator();
        while (it2.hasNext()) {
            GenericNetwork next = it2.next();
            if (next == null) {
                it2.remove();
            } else {
                arrayList.add(next.u());
            }
        }
        return arrayList;
    }

    public List<DeviceSelectBean> n(List<String> list) {
        List<GenericNetwork> b32 = this.f58776g.b3();
        ArrayList arrayList = new ArrayList();
        Iterator<GenericNetwork> it2 = b32.iterator();
        while (it2.hasNext()) {
            GenericNetwork next = it2.next();
            if (next == null) {
                it2.remove();
            } else {
                arrayList.add(new DeviceSelectBean(next.p(), list.contains(next.u()), next.L()));
            }
        }
        return arrayList;
    }

    public boolean q() {
        return this.f58772c.isCloudAvailable();
    }

    public boolean r() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f58777h;
        return cVar != null && this.f58773d.N(cVar.B());
    }

    public boolean s() {
        k f10 = this.f58775f.g().f();
        DataSettingBean dataSettingBean = f10 != null ? (DataSettingBean) f10.c() : null;
        return dataSettingBean != null && dataSettingBean.getEnable().booleanValue();
    }

    public void v(List<String> list) {
        this.f58772c.X(d(list.isEmpty())).M(new a(this, list)).J0();
    }

    public void w(List<SubscribeItemBean> list, MessageConfigBean messageConfigBean, List<String> list2) {
        boolean z10;
        if (list != null) {
            List<String> G1 = ((TCDeviceRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, TCDeviceRepository.class)).G1(false);
            List<SubscribeItemBean> r32 = this.f58772c.r3();
            ArrayList arrayList = new ArrayList();
            for (SubscribeItemBean next : list) {
                Iterator<SubscribeItemBean> it2 = r32.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    SubscribeItemBean next2 = it2.next();
                    if (!TextUtils.isEmpty(next2.getDeviceId()) && next2.getDeviceId().equals(next.getDeviceId())) {
                        com.tplink.libtpnetwork.mesh.context.c cVar = this.f58777h;
                        if (cVar == null || !cVar.v8() || !next2.isSubscribeAutoUpgrade()) {
                            next2.setSubscribeBit(next.getSubscribeBit());
                        } else {
                            next2.setSubscribeBit(next.getSubscribeBit());
                            next2.addSubscribeFunc(EnumMsgSubscribeType.AUTO_UPGRADE);
                        }
                        z10 = true;
                    }
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
            r32.addAll(arrayList);
            this.f58772c.D3(G1, r32);
        }
        if (messageConfigBean != null) {
            NbuHomeCareCloudRepository nbuHomeCareCloudRepository = this.f58774e;
            com.tplink.libtpnetwork.mesh.context.c cVar2 = this.f58777h;
            nbuHomeCareCloudRepository.f0(cVar2 == null ? null : cVar2.B(), Collections.singletonList(messageConfigBean)).subscribe();
        }
        if (list2 != null) {
            v(list2);
        }
    }

    public void x(boolean z10, List<AdvancedNotifyInfoBean> list, boolean z11, boolean z12) {
        p.t().K0(z10, z11, z12, list);
    }
}
