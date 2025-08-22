package com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.data.parentalcontrols.onthego.model.CloudMessagePushBean;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.nbu.bean.kidshield.MessagePushBean;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.core.notification.a;
import com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class d extends a {

    /* renamed from: c  reason: collision with root package name */
    public static final d f75659c = new d();

    /* renamed from: d  reason: collision with root package name */
    public static final String f75660d = "KidShieldInstallAlarmReceiver";

    /* renamed from: e  reason: collision with root package name */
    private static final String f75661e = "kid_shield_notification_type";

    private d() {
    }

    private double n(Map<String, String> map, String str) {
        try {
            return Double.parseDouble(m(map, str));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private long o(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private long p(Map<String, String> map, String str) {
        try {
            return Long.parseLong(m(map, str));
        } catch (Exception unused) {
            return 0;
        }
    }

    private void q(Activity activity, CloudMessageBean cloudMessageBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("cloud_message_bean", s(cloudMessageBean));
        r(activity, "tplink://modular.platform/feature/parental_controls/on_the_go/profile_request", bundle);
    }

    private void r(Activity activity, String str, Bundle bundle) {
        try {
            Intent intent = new Intent(activity.getPackageName() + ".apps.intent.action.VIEW", Uri.parse(str));
            intent.setPackage(activity.getPackageName());
            intent.putExtras(bundle);
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            td.a.i(e10, str, new Object[0]);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.nbu.bean.kidshield.MessagePushBean$LocationMessageData} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: com.tplink.nbu.bean.kidshield.MessagePushBean$PairMessageData} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.tplink.nbu.bean.kidshield.MessagePushBean$TimeMessageData} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: com.tplink.nbu.bean.kidshield.MessagePushBean$ProfileMessageData} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: java.lang.String} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009d, code lost:
        r0.setTag((java.io.Serializable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010f, code lost:
        if ("RELIEVE_APP_LIMIT".equals(r2) != false) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x014c, code lost:
        r0.setTag(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x017b, code lost:
        r0.setTag(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x017e, code lost:
        return r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.network.notification.model.CloudMessageBean b(com.google.firebase.messaging.RemoteMessage r11) {
        /*
            r10 = this;
            com.tplink.apps.network.notification.model.CloudMessageBean r0 = super.b(r11)
            java.util.Map r11 = r11.getData()
            java.lang.String r1 = "msgType"
            java.lang.String r1 = r10.m(r11, r1)
            java.lang.String r2 = "requestType"
            java.lang.String r2 = r10.m(r11, r2)
            r1.hashCode()
            int r3 = r1.hashCode()
            java.lang.String r4 = "KidShieldInstallAlarmReceiver"
            r5 = -1
            switch(r3) {
                case -1611296843: goto L_0x0062;
                case -1524685556: goto L_0x0057;
                case -958150188: goto L_0x004e;
                case -83322200: goto L_0x0043;
                case 2575053: goto L_0x0038;
                case 408556937: goto L_0x002d;
                case 720670571: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x006c
        L_0x0022:
            java.lang.String r3 = "KIDS_CERTIFICATE_EXPIRED"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x002b
            goto L_0x006c
        L_0x002b:
            r5 = 6
            goto L_0x006c
        L_0x002d:
            java.lang.String r3 = "PROFILE"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0036
            goto L_0x006c
        L_0x0036:
            r5 = 5
            goto L_0x006c
        L_0x0038:
            java.lang.String r3 = "TIME"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0041
            goto L_0x006c
        L_0x0041:
            r5 = 4
            goto L_0x006c
        L_0x0043:
            java.lang.String r3 = "PAIRING"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x004c
            goto L_0x006c
        L_0x004c:
            r5 = 3
            goto L_0x006c
        L_0x004e:
            boolean r3 = r1.equals(r4)
            if (r3 != 0) goto L_0x0055
            goto L_0x006c
        L_0x0055:
            r5 = 2
            goto L_0x006c
        L_0x0057:
            java.lang.String r3 = "KIDS_ONLINE_STATUS"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0060
            goto L_0x006c
        L_0x0060:
            r5 = 1
            goto L_0x006c
        L_0x0062:
            java.lang.String r3 = "LOCATION"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r5 = 0
        L_0x006c:
            java.lang.String r3 = "profileId"
            java.lang.String r6 = "ctimeStamp"
            r7 = 0
            java.lang.String r8 = "terminalId"
            java.lang.String r9 = "kid_shield_notification_type"
            switch(r5) {
                case 0: goto L_0x0150;
                case 1: goto L_0x017b;
                case 2: goto L_0x013e;
                case 3: goto L_0x0123;
                case 4: goto L_0x00a2;
                case 5: goto L_0x007a;
                case 6: goto L_0x017b;
                default: goto L_0x0078;
            }
        L_0x0078:
            goto L_0x017e
        L_0x007a:
            r0.setMessageType(r9)
            java.lang.String r1 = "UPDATE_PROFILE"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x009d
            com.tplink.nbu.bean.kidshield.MessagePushBean$ProfileMessageData r1 = new com.tplink.nbu.bean.kidshield.MessagePushBean$ProfileMessageData
            r1.<init>()
            r1.setRequestType(r2)
            java.lang.String r2 = r10.m(r11, r3)
            r1.setProfileId(r2)
            java.lang.String r11 = r10.m(r11, r8)
            r1.setTerminalId(r11)
            goto L_0x017b
        L_0x009d:
            r0.setTag(r7)
            goto L_0x017e
        L_0x00a2:
            r0.setMessageType(r9)
            java.lang.String r1 = r0.getTimestamp()
            if (r1 == 0) goto L_0x00b5
            java.lang.String r1 = r0.getTimestamp()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x00bc
        L_0x00b5:
            java.lang.String r1 = r10.m(r11, r6)
            r0.setTimestamp(r1)
        L_0x00bc:
            java.lang.String r1 = "ADJUST_TIME_LIMIT"
            boolean r4 = r1.equals(r2)
            java.lang.String r5 = "RELIEVE_APP_LIMIT"
            if (r4 != 0) goto L_0x00e4
            java.lang.String r4 = "RELIEVE_OFF_TIME"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x00e4
            java.lang.String r4 = "RELIEVE_BED_TIME"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x00e4
            java.lang.String r4 = "UNLOCK"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x00e4
            boolean r4 = r5.equals(r2)
            if (r4 == 0) goto L_0x009d
        L_0x00e4:
            com.tplink.nbu.bean.kidshield.MessagePushBean$TimeMessageData r4 = new com.tplink.nbu.bean.kidshield.MessagePushBean$TimeMessageData
            r4.<init>()
            r4.setRequestType(r2)
            java.lang.String r6 = "applicationId"
            java.lang.String r6 = r10.m(r11, r6)
            r4.setApplicationId(r6)
            java.lang.String r3 = r10.m(r11, r3)
            r4.setProfileId(r3)
            java.lang.String r3 = "profileName"
            java.lang.String r3 = r10.m(r11, r3)
            r4.setProfileName(r3)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0111
            boolean r1 = r5.equals(r2)
            if (r1 == 0) goto L_0x014c
        L_0x0111:
            java.lang.String r1 = "adjustTime"
            long r1 = r10.p(r11, r1)
            r5 = 60000(0xea60, double:2.9644E-319)
            long r1 = r1 / r5
            java.lang.Long r11 = java.lang.Long.valueOf(r1)
            r4.setAdjustTime(r11)
            goto L_0x014c
        L_0x0123:
            r0.setMessageType(r9)
            java.lang.String r1 = "REMOVE_TERMINAL"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x009d
            com.tplink.nbu.bean.kidshield.MessagePushBean$PairMessageData r1 = new com.tplink.nbu.bean.kidshield.MessagePushBean$PairMessageData
            r1.<init>()
            r1.setRequestType(r2)
            java.lang.String r11 = r10.m(r11, r8)
            r1.setTerminalId(r11)
            goto L_0x017b
        L_0x013e:
            r0.setMessageType(r9)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r11 = java.lang.String.valueOf(r1)
            r0.setTimestamp(r11)
        L_0x014c:
            r0.setTag(r4)
            goto L_0x017e
        L_0x0150:
            r0.setMessageType(r9)
            java.lang.String r1 = r10.m(r11, r6)
            r0.setTimestamp(r1)
            com.tplink.nbu.bean.kidshield.MessagePushBean$LocationMessageData r1 = new com.tplink.nbu.bean.kidshield.MessagePushBean$LocationMessageData
            r1.<init>()
            r1.setRequestType(r2)
            java.lang.String r2 = r10.m(r11, r8)
            r1.setTerminalId(r2)
            java.lang.String r2 = "longitude"
            double r2 = r10.n(r11, r2)
            r1.setLongitude(r2)
            java.lang.String r2 = "latitude"
            double r2 = r10.n(r11, r2)
            r1.setLatitude(r2)
        L_0x017b:
            r0.setTag(r1)
        L_0x017e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification.d.b(com.google.firebase.messaging.RemoteMessage):com.tplink.apps.network.notification.model.CloudMessageBean");
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        if (f75660d.equals(cloudMessageBean.getTag()) || "KIDS_CERTIFICATE_EXPIRED".equals(cloudMessageBean.getTag()) || "KIDS_ONLINE_STATUS".equals(cloudMessageBean.getTag()) || (cloudMessageBean.getTag() instanceof MessagePushBean.PairMessageData) || (cloudMessageBean.getTag() instanceof MessagePushBean.TimeMessageData)) {
            return new ya.a(EnumMsgSubscribeType.UNKNOWN.getName(), R.string.client_type_other, R.string.client_type_other);
        }
        return null;
    }

    public List<String> f() {
        return Collections.singletonList(f75661e);
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (cloudMessageBean.getTag() instanceof MessagePushBean.ProfileMessageData) {
            MessagePushBean.ProfileMessageData profileMessageData = (MessagePushBean.ProfileMessageData) cloudMessageBean.getTag();
            if (profileMessageData.getProfileId() != null && profileMessageData.getTerminalId() != null) {
                ParentalControlModule.f75320a.e(cVar).t(profileMessageData.getProfileId(), profileMessageData.getTerminalId()).J0();
            }
        } else if (cloudMessageBean.getTag() instanceof MessagePushBean.LocationMessageData) {
            MessagePushBean.LocationMessageData locationMessageData = (MessagePushBean.LocationMessageData) cloudMessageBean.getTag();
            long o10 = o(cloudMessageBean.getTimestamp());
            double latitude = locationMessageData.getLatitude();
            double longitude = locationMessageData.getLongitude();
            if (o10 <= 0) {
                o10 = System.currentTimeMillis();
            }
            ParentalControlModule.f75320a.e(cVar).a(locationMessageData.getTerminalId(), new TerminalLocationBean(latitude, longitude, o10));
        } else if (cloudMessageBean.getTag() instanceof MessagePushBean.PairMessageData) {
            MessagePushBean.PairMessageData pairMessageData = (MessagePushBean.PairMessageData) cloudMessageBean.getTag();
            if (pairMessageData.getTerminalId() != null) {
                ParentalControlModule.f75320a.e(cVar).g(pairMessageData.getTerminalId());
            }
        } else if ((cloudMessageBean.getTag() instanceof MessagePushBean.TimeMessageData) && z10) {
            Activity p10 = e.p();
            if ((p10 instanceof FragmentActivity) && !p10.isDestroyed() && !p10.isFinishing()) {
                td.a.g("firebase_kidshield", "show dialog #2");
                q(p10, cloudMessageBean);
            }
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        if (cloudMessageBean.getTag() instanceof MessagePushBean.TimeMessageData) {
            Activity p10 = e.p();
            if ((p10 instanceof FragmentActivity) && !p10.isDestroyed() && !p10.isFinishing()) {
                td.a.g("firebase_kidshield", "show dialog background");
                Bundle bundle = new Bundle();
                bundle.putSerializable("cloud_message_bean", s(cloudMessageBean));
                Intent intent = new Intent(p10.getPackageName() + ".apps.intent.action.VIEW", Uri.parse("tplink://modular.platform/feature/parental_controls/on_the_go/profile_request"));
                intent.setPackage(p10.getPackageName());
                intent.putExtras(bundle);
                return intent;
            }
        }
        return f75660d.equals(cloudMessageBean.getTag()) ? a.l(context, cVar) : super.k(context, cloudMessageBean, cVar);
    }

    public CloudMessagePushBean s(CloudMessageBean cloudMessageBean) {
        return new CloudMessagePushBean(cloudMessageBean.getMessageId(), cloudMessageBean.getTaskId(), cloudMessageBean.getMessageType(), cloudMessageBean.getTimestamp(), cloudMessageBean.getMessageId(), cloudMessageBean.getTitle(), cloudMessageBean.getSubTitle(), cloudMessageBean.getTag());
    }
}
