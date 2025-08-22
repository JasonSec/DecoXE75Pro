package com.tplink.tpm5.component.network.message.repository.bo.upgrade;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.BaseMessageBean;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.NewMessageBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rd.b;
import td.a;

public class MessageFactoryUtil {

    /* renamed from: com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType;
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType;

        /* JADX WARNING: Can't wrap try/catch for region: R(40:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|(3:51|52|54)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Can't wrap try/catch for region: R(47:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0065 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0079 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0083 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x008d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0097 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00a1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00ad */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00b9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00c5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00d1 */
        static {
            /*
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType[] r0 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType = r0
                r1 = 1
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r2 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.PREVENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r3 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.BLOCK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r4 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.INFECTED_BLOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r5 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.LOW_BATTERY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r6 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.SMOKE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r7 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.CO     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r8 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType.WATER_LEAK     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType[] r7 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.values()
                int r7 = r7.length
                int[] r7 = new int[r7]
                $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType = r7
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r8 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.new_client     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r7[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                int[] r1 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x006f }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r7 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.some_error     // Catch:{ NoSuchFieldError -> 0x006f }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r1[r7] = r0     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x0079 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.inet_down     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x0083 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.trigger_noti     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x008d }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.sec_db_updt     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x0097 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.sec_alert     // Catch:{ NoSuchFieldError -> 0x0097 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0097 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0097 }
            L_0x0097:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00a1 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.parctrl_ins_ws     // Catch:{ NoSuchFieldError -> 0x00a1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a1 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x00a1 }
            L_0x00a1:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00ad }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.iot_client_alert     // Catch:{ NoSuchFieldError -> 0x00ad }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ad }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00ad }
            L_0x00ad:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00b9 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.auto_infnt_loop     // Catch:{ NoSuchFieldError -> 0x00b9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b9 }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b9 }
            L_0x00b9:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00c5 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.new_report_v2     // Catch:{ NoSuchFieldError -> 0x00c5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c5 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c5 }
            L_0x00c5:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00d1 }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.new_report     // Catch:{ NoSuchFieldError -> 0x00d1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d1 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d1 }
            L_0x00d1:
                int[] r0 = $SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType     // Catch:{ NoSuchFieldError -> 0x00dd }
                com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType.new_fw     // Catch:{ NoSuchFieldError -> 0x00dd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00dd }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00dd }
            L_0x00dd:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil.AnonymousClass1.<clinit>():void");
        }
    }

    private MessageFactoryUtil() {
    }

    private static String AlertTypeToString(AlertType alertType) {
        if (alertType != null) {
            switch (AnonymousClass1.$SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$AlertType[alertType.ordinal()]) {
                case 1:
                    return "prevent";
                case 2:
                    return "block";
                case 3:
                    return "infected_block";
                case 4:
                    return "low_battery";
                case 5:
                    return "smoke";
                case 6:
                    return "co";
                case 7:
                    return "water_leak";
            }
        }
        return "";
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.gson.k addContentParams(com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.NewMessageBean r15, com.google.gson.k r16) {
        /*
            r0 = r16
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.MessageType r1 = r15.getType()
            com.google.gson.k r2 = new com.google.gson.k
            r2.<init>()
            if (r1 == 0) goto L_0x0418
            int[] r3 = com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil.AnonymousClass1.$SwitchMap$com$tplink$tpm5$libtpnetwork$tmpnetwork$bean$messagecenter$enumbean$MessageType
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            java.lang.String r4 = "module"
            java.lang.String r5 = "mac"
            java.lang.String r6 = "client_name"
            java.lang.String r7 = "client_type"
            if (r1 == r3) goto L_0x03ce
            java.lang.String r3 = "website"
            java.lang.String r8 = "month"
            java.lang.String r9 = "task_name"
            java.lang.String r10 = "name"
            java.lang.String r11 = "year"
            java.lang.String r12 = "owner_id"
            java.lang.String r13 = "task_id"
            java.lang.String r14 = "owner_name"
            switch(r1) {
                case 4: goto L_0x0372;
                case 5: goto L_0x034e;
                case 6: goto L_0x0310;
                case 7: goto L_0x02c5;
                case 8: goto L_0x0264;
                case 9: goto L_0x020b;
                case 10: goto L_0x01e7;
                case 11: goto L_0x006a;
                case 12: goto L_0x0035;
                default: goto L_0x0033;
            }
        L_0x0033:
            goto L_0x0418
        L_0x0035:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.firmware.LatestFirmBean r1 = r15.getNew_firmware_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r3 = r1.getName()
            if (r3 == 0) goto L_0x0048
            java.lang.String r3 = r1.getName()
            r2.W(r10, r3)
        L_0x0048:
            java.lang.String r3 = r1.getVersion()
            if (r3 == 0) goto L_0x0057
            java.lang.String r3 = "version"
            java.lang.String r4 = r1.getVersion()
            r2.W(r3, r4)
        L_0x0057:
            java.lang.String r3 = r1.getRelease_note()
            if (r3 == 0) goto L_0x0066
            java.lang.String r3 = "release_note"
            java.lang.String r1 = r1.getRelease_note()
            r2.W(r3, r1)
        L_0x0066:
            java.lang.String r1 = "new_firmware_content"
            goto L_0x036d
        L_0x006a:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versionone.MonthReportBean r1 = r15.getM5_monthly_report_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r4 = r1.getYear()
            if (r4 == 0) goto L_0x007d
            java.lang.String r4 = r1.getYear()
            r2.W(r11, r4)
        L_0x007d:
            java.lang.String r4 = r1.getMonth()
            if (r4 == 0) goto L_0x008a
            java.lang.String r4 = r1.getMonth()
            r2.W(r8, r4)
        L_0x008a:
            int r4 = r1.getHighest_speed()
            if (r4 <= 0) goto L_0x009d
            int r4 = r1.getHighest_speed()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r8 = "highest_speed"
            r2.V(r8, r4)
        L_0x009d:
            int r4 = r1.getConnected_devices()
            if (r4 <= 0) goto L_0x00b0
            int r4 = r1.getConnected_devices()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r8 = "connected_devices"
            r2.V(r8, r4)
        L_0x00b0:
            int r4 = r1.getAttacks_blocked()
            if (r4 <= 0) goto L_0x00c3
            int r4 = r1.getAttacks_blocked()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r8 = "attacks_blocked"
            r2.V(r8, r4)
        L_0x00c3:
            java.util.List r4 = r1.getSpend_online_top3()
            java.lang.String r8 = "spend_online"
            if (r4 == 0) goto L_0x0141
            java.util.List r4 = r1.getSpend_online_top3()
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x0141
            com.google.gson.f r4 = new com.google.gson.f
            r4.<init>()
            java.util.List r9 = r1.getSpend_online_top3()
            java.util.Iterator r9 = r9.iterator()
        L_0x00e2:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x013c
            java.lang.Object r10 = r9.next()
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versionone.ClientSpendOnlineBean r10 = (com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versionone.ClientSpendOnlineBean) r10
            com.google.gson.k r11 = new com.google.gson.k
            r11.<init>()
            java.lang.String r13 = r10.getClient_name()
            if (r13 == 0) goto L_0x0100
            java.lang.String r13 = r10.getClient_name()
            r11.W(r14, r13)
        L_0x0100:
            java.lang.String r13 = r10.getClient_type()
            if (r13 == 0) goto L_0x010d
            java.lang.String r13 = r10.getClient_type()
            r11.W(r7, r13)
        L_0x010d:
            java.lang.String r13 = r10.getClient_type()
            if (r13 == 0) goto L_0x011a
            java.lang.String r13 = r10.getClient_type()
            r11.W(r6, r13)
        L_0x011a:
            java.lang.String r13 = r10.getMac()
            if (r13 == 0) goto L_0x0127
            java.lang.String r13 = r10.getMac()
            r11.W(r5, r13)
        L_0x0127:
            int r13 = r10.getSpend_online()
            if (r13 <= 0) goto L_0x0138
            int r10 = r10.getSpend_online()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.V(r8, r10)
        L_0x0138:
            r4.Q(r11)
            goto L_0x00e2
        L_0x013c:
            java.lang.String r5 = "spend_online_top3"
            r2.Q(r5, r4)
        L_0x0141:
            java.util.List r4 = r1.getInternet_history()
            if (r4 == 0) goto L_0x01e3
            java.util.List r4 = r1.getInternet_history()
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x01e3
            com.google.gson.f r4 = new com.google.gson.f
            r4.<init>()
            java.util.List r1 = r1.getInternet_history()
            java.util.Iterator r1 = r1.iterator()
        L_0x015e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x01de
            java.lang.Object r5 = r1.next()
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versionone.InternetHistoryBean r5 = (com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versionone.InternetHistoryBean) r5
            com.google.gson.k r6 = new com.google.gson.k
            r6.<init>()
            java.lang.String r7 = r5.getOwner_id()
            if (r7 == 0) goto L_0x017c
            java.lang.String r7 = r5.getOwner_id()
            r6.W(r12, r7)
        L_0x017c:
            java.lang.String r7 = r5.getOwner_name()
            if (r7 == 0) goto L_0x0189
            java.lang.String r7 = r5.getOwner_name()
            r6.W(r14, r7)
        L_0x0189:
            java.util.List r7 = r5.getMost_visited_app_or_website()
            if (r7 == 0) goto L_0x01da
            java.util.List r7 = r5.getMost_visited_app_or_website()
            int r7 = r7.size()
            if (r7 <= 0) goto L_0x01da
            com.google.gson.f r7 = new com.google.gson.f
            r7.<init>()
            java.util.List r5 = r5.getMost_visited_app_or_website()
            java.util.Iterator r5 = r5.iterator()
        L_0x01a6:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x01d5
            java.lang.Object r9 = r5.next()
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.parentcontrol.WebsiteSpendBean r9 = (com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.parentcontrol.WebsiteSpendBean) r9
            com.google.gson.k r10 = new com.google.gson.k
            r10.<init>()
            java.lang.String r11 = r9.getSpend_online()
            if (r11 == 0) goto L_0x01c4
            java.lang.String r11 = r9.getSpend_online()
            r10.W(r8, r11)
        L_0x01c4:
            java.lang.String r11 = r9.getWebsite()
            if (r11 == 0) goto L_0x01d1
            java.lang.String r9 = r9.getWebsite()
            r10.W(r3, r9)
        L_0x01d1:
            r7.Q(r10)
            goto L_0x01a6
        L_0x01d5:
            java.lang.String r5 = "most_visited_app_or_website"
            r6.Q(r5, r7)
        L_0x01da:
            r4.Q(r6)
            goto L_0x015e
        L_0x01de:
            java.lang.String r1 = "internet_history"
            r2.Q(r1, r4)
        L_0x01e3:
            java.lang.String r1 = "m5_monthly_report_content"
            goto L_0x036d
        L_0x01e7:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.NewReportContent r1 = r15.getNew_report_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r3 = r1.getYear()
            if (r3 == 0) goto L_0x01fa
            java.lang.String r3 = r1.getYear()
            r2.W(r11, r3)
        L_0x01fa:
            java.lang.String r3 = r1.getMonth()
            if (r3 == 0) goto L_0x0207
            java.lang.String r1 = r1.getMonth()
            r2.W(r8, r1)
        L_0x0207:
            java.lang.String r1 = "new_report_content"
            goto L_0x036d
        L_0x020b:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.AutoInfantLoopContent r1 = r15.getAuto_infant_loop_content()
            if (r1 == 0) goto L_0x0418
            java.util.List r3 = r1.getExc_task_list()
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0418
            com.google.gson.f r3 = new com.google.gson.f
            r3.<init>()
            java.util.List r1 = r1.getExc_task_list()
            java.util.Iterator r1 = r1.iterator()
        L_0x0228:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x025b
            java.lang.Object r4 = r1.next()
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.TriggerNotifyContent r4 = (com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.TriggerNotifyContent) r4
            java.lang.String r5 = r4.getTask_id()
            if (r5 == 0) goto L_0x0228
            java.lang.String r5 = r4.getTask_name()
            if (r5 == 0) goto L_0x0228
            com.google.gson.k r5 = new com.google.gson.k
            r5.<init>()
            java.lang.String r6 = r4.getTask_name()
            r5.W(r13, r6)
            java.lang.String r4 = r4.getTask_name()
            java.lang.String r4 = xd.a.e(r4)
            r5.W(r9, r4)
            r3.Q(r5)
            goto L_0x0228
        L_0x025b:
            java.lang.String r1 = "exc_task_list"
            r2.Q(r1, r3)
            java.lang.String r1 = "auto_infant_loop_content"
            goto L_0x036d
        L_0x0264:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.IotClientAlertContent r1 = r15.getIot_client_alert_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r3 = r1.getIot_client_id()
            if (r3 == 0) goto L_0x0279
            java.lang.String r3 = "iot_client_id"
            java.lang.String r5 = r1.getIot_client_id()
            r2.W(r3, r5)
        L_0x0279:
            java.lang.String r3 = r1.getName()
            if (r3 == 0) goto L_0x028a
            java.lang.String r3 = r1.getName()
            java.lang.String r3 = xd.a.e(r3)
            r2.W(r10, r3)
        L_0x028a:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotModuleType r3 = r1.getModule()
            if (r3 == 0) goto L_0x029b
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotModuleType r3 = r1.getModule()
            java.lang.String r3 = r3.toString()
            r2.W(r4, r3)
        L_0x029b:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotCategory r3 = r1.getCategory()
            if (r3 == 0) goto L_0x02ae
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotCategory r3 = r1.getCategory()
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "category"
            r2.W(r4, r3)
        L_0x02ae:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r3 = r1.getAlert_type()
            if (r3 == 0) goto L_0x02c1
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r1 = r1.getAlert_type()
            java.lang.String r1 = AlertTypeToString(r1)
            java.lang.String r3 = "alert_type"
            r2.W(r3, r1)
        L_0x02c1:
            java.lang.String r1 = "iot_client_alert_content"
            goto L_0x036d
        L_0x02c5:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.OwnerInsightContent r1 = r15.getParent_insight_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r4 = r1.getOwner_id()
            if (r4 == 0) goto L_0x02d8
            java.lang.String r4 = r1.getOwner_id()
            r2.W(r12, r4)
        L_0x02d8:
            java.lang.String r4 = r1.getOwner_name()
            if (r4 == 0) goto L_0x02e9
            java.lang.String r4 = r1.getOwner_name()
            java.lang.String r4 = xd.a.e(r4)
            r2.W(r14, r4)
        L_0x02e9:
            java.lang.String r4 = r1.getWebsite()
            if (r4 == 0) goto L_0x02f6
            java.lang.String r4 = r1.getWebsite()
            r2.W(r3, r4)
        L_0x02f6:
            long r3 = r1.getAccess_timestamp()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x030d
            long r3 = r1.getAccess_timestamp()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "access_timestamp"
            r2.V(r3, r1)
        L_0x030d:
            java.lang.String r1 = "parent_insight_content"
            goto L_0x036d
        L_0x0310:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.SecurityAlertContent r1 = r15.getSecurity_alert_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r3 = r1.getEvent_id()
            if (r3 == 0) goto L_0x0325
            java.lang.String r3 = "event_id"
            java.lang.String r4 = r1.getEvent_id()
            r2.W(r3, r4)
        L_0x0325:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r3 = r1.getType()
            if (r3 == 0) goto L_0x0338
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.AlertType r3 = r1.getType()
            java.lang.String r3 = AlertTypeToString(r3)
            java.lang.String r4 = "type"
            r2.W(r4, r3)
        L_0x0338:
            java.lang.String r3 = r1.getClient()
            if (r3 == 0) goto L_0x034b
            java.lang.String r1 = r1.getClient()
            java.lang.String r1 = xd.a.e(r1)
            java.lang.String r3 = "client"
            r2.W(r3, r1)
        L_0x034b:
            java.lang.String r1 = "security_alert_content"
            goto L_0x036d
        L_0x034e:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.SecurityDBUpdateContent r1 = r15.getSecurity_database_update_content()
            if (r1 == 0) goto L_0x0418
            long r3 = r1.getCheck_time()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x036b
            long r3 = r1.getCheck_time()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "check_time"
            r2.V(r3, r1)
        L_0x036b:
            java.lang.String r1 = "security_database_update_content"
        L_0x036d:
            r0.Q(r1, r2)
            goto L_0x0418
        L_0x0372:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.TriggerNotifyContent r1 = r15.getTrigger_notify_content()
            if (r1 == 0) goto L_0x0418
            java.lang.String r3 = r1.getTask_id()
            if (r3 == 0) goto L_0x0385
            java.lang.String r3 = r1.getTask_id()
            r2.W(r13, r3)
        L_0x0385:
            java.lang.String r3 = r1.getTask_name()
            if (r3 == 0) goto L_0x0396
            java.lang.String r3 = r1.getTask_name()
            java.lang.String r3 = xd.a.e(r3)
            r2.W(r9, r3)
        L_0x0396:
            java.lang.String r3 = r1.getAction_id()
            if (r3 == 0) goto L_0x03a5
            java.lang.String r3 = "action_id"
            java.lang.String r4 = r1.getAction_id()
            r2.W(r3, r4)
        L_0x03a5:
            java.lang.String r3 = r1.getAction_name()
            if (r3 == 0) goto L_0x03b8
            java.lang.String r3 = r1.getAction_name()
            java.lang.String r3 = xd.a.e(r3)
            java.lang.String r4 = "action_name"
            r2.W(r4, r3)
        L_0x03b8:
            java.lang.String r3 = r1.getCustom_info()
            if (r3 == 0) goto L_0x03cb
            java.lang.String r1 = r1.getCustom_info()
            java.lang.String r1 = xd.a.e(r1)
            java.lang.String r3 = "custom_info"
            r2.W(r3, r1)
        L_0x03cb:
            java.lang.String r1 = "trigger_notify_content"
            goto L_0x036d
        L_0x03ce:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content.NewClientContent r1 = r15.getNew_client_content()
            if (r1 == 0) goto L_0x0418
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.ClientType r3 = r1.getClient_type()
            if (r3 == 0) goto L_0x03e5
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.ClientType r3 = r1.getClient_type()
            java.lang.String r3 = r3.toString()
            r2.W(r7, r3)
        L_0x03e5:
            java.lang.String r3 = r1.getClient_name()
            if (r3 == 0) goto L_0x03f6
            java.lang.String r3 = r1.getClient_name()
            java.lang.String r3 = xd.a.e(r3)
            r2.W(r6, r3)
        L_0x03f6:
            java.lang.String r3 = r1.getMac()
            if (r3 == 0) goto L_0x0403
            java.lang.String r3 = r1.getMac()
            r2.W(r5, r3)
        L_0x0403:
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotModuleType r3 = r1.getModule()
            if (r3 == 0) goto L_0x0414
            com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean.IotModuleType r1 = r1.getModule()
            java.lang.String r1 = r1.toString()
            r2.W(r4, r1)
        L_0x0414:
            java.lang.String r1 = "new_client_content"
            goto L_0x036d
        L_0x0418:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil.addContentParams(com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.NewMessageBean, com.google.gson.k):com.google.gson.k");
    }

    private static List<TMPMessageBean> convertTMPMessageList(List<NewMessageBean> list) {
        UpgradeMessageBean parseUpgradeMessageBean;
        ArrayList arrayList = new ArrayList();
        for (NewMessageBean next : list) {
            if (isMessageValid(next) && (parseUpgradeMessageBean = parseUpgradeMessageBean(next)) != null) {
                arrayList.add(parseUpgradeMessageBean);
            }
        }
        return transformUpgradeData(arrayList);
    }

    public static f getArrayFromJson(String str, String str2) {
        if (str == null) {
            return null;
        }
        i c10 = new l().c(str);
        if (!c10.K()) {
            return null;
        }
        i Z = c10.t().Z(str2);
        if (Z.H()) {
            return Z.p();
        }
        return null;
    }

    public static String getDataFromJson(String str, String str2) {
        i Z;
        if (str == null) {
            return null;
        }
        i c10 = new l().c(str);
        if (!c10.K() || (Z = c10.t().Z(str2)) == null || !Z.L()) {
            return null;
        }
        m u10 = Z.u();
        if (u10.W()) {
            return u10.G();
        }
        return null;
    }

    public static String getDataFromJson(String str, String str2, String str3) {
        i Z;
        if (str == null) {
            return null;
        }
        i c10 = new l().c(str);
        if (!c10.K() || (Z = c10.t().Z(str2).t().Z(str3)) == null || !Z.L()) {
            return null;
        }
        m u10 = Z.u();
        if (u10.W()) {
            return u10.G();
        }
        return null;
    }

    public static Number getNumberFromJson(String str, String str2) {
        if (str == null) {
            return null;
        }
        i c10 = new l().c(str);
        if (!c10.K()) {
            return null;
        }
        i Z = c10.t().Z(str2);
        if (!Z.L()) {
            return null;
        }
        m u10 = Z.u();
        if (u10.V()) {
            return u10.w();
        }
        return null;
    }

    private static boolean isMessageValid(NewMessageBean newMessageBean) {
        return newMessageBean != null && newMessageBean.getTimestamp() > 0 && EnumTMPMessageType.fromString(newMessageBean.getType().toString()) != null && !TextUtils.isEmpty(newMessageBean.getMessage_id());
    }

    private static String oldMessageToJSON(NewMessageBean newMessageBean) {
        k kVar = new k();
        if (newMessageBean.getMessage_id() != null) {
            kVar.W("message_id", newMessageBean.getMessage_id());
        }
        if (newMessageBean.getType() != null) {
            kVar.W("type", newMessageBean.getType().toString());
        }
        if (newMessageBean.getTimestamp() > 0) {
            kVar.V("timestamp", Long.valueOf(newMessageBean.getTimestamp()));
        }
        kVar.S("has_read", Boolean.valueOf(newMessageBean.isHasRead()));
        kVar.S("is_garbage", Boolean.valueOf(newMessageBean.isGarbage()));
        addContentParams(newMessageBean, kVar);
        return kVar.toString();
    }

    private static UpgradeMessageBean parseUpgradeMessageBean(NewMessageBean newMessageBean) {
        Gson a10 = b.a();
        String oldMessageToJSON = oldMessageToJSON(newMessageBean);
        a.l("json-test", oldMessageToJSON);
        if (!TextUtils.isEmpty(oldMessageToJSON)) {
            return (UpgradeMessageBean) a10.n(oldMessageToJSON, UpgradeMessageBean.class);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:104:0x03a5, code lost:
        r3.setKidRequestContent(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0212, code lost:
        r8 = (int) r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean> transformCloudData(com.tplink.cloud.bean.push.result.NotificationMsgListResult r18) {
        /*
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r0 = r18.getNotifications()
            java.util.Iterator r2 = r0.iterator()
        L_0x000d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0630
            java.lang.Object r0 = r2.next()
            com.tplink.cloud.bean.push.NotificationMsgBean r0 = (com.tplink.cloud.bean.push.NotificationMsgBean) r0
            com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean r3 = new com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean
            r3.<init>()
            java.lang.String r4 = r0.getMsgId()
            r3.setMessageId(r4)
            long r4 = r0.getTime()
            r3.setTimestamp(r4)
            java.lang.String r4 = r0.getMsgType()
            if (r4 != 0) goto L_0x0033
            goto L_0x000d
        L_0x0033:
            java.lang.String r4 = r0.getMsgType()
            r4.hashCode()
            int r5 = r4.hashCode()
            r8 = 0
            r9 = -1
            switch(r5) {
                case -1981252875: goto L_0x0164;
                case -1524685556: goto L_0x0159;
                case -1440884190: goto L_0x014e;
                case -1118824826: goto L_0x0143;
                case -1065701389: goto L_0x0138;
                case -988896242: goto L_0x012d;
                case -290017821: goto L_0x0122;
                case -60847161: goto L_0x0117;
                case 106069776: goto L_0x0109;
                case 138253279: goto L_0x00fb;
                case 156781895: goto L_0x00ed;
                case 720670571: goto L_0x00df;
                case 925614840: goto L_0x00d1;
                case 1091043329: goto L_0x00c3;
                case 1179900124: goto L_0x00b5;
                case 1294421271: goto L_0x00a7;
                case 1349220491: goto L_0x0099;
                case 1444824792: goto L_0x008b;
                case 1461844446: goto L_0x007d;
                case 1468981488: goto L_0x006f;
                case 1478015393: goto L_0x0061;
                case 1877617121: goto L_0x0053;
                case 1909905524: goto L_0x0045;
                default: goto L_0x0043;
            }
        L_0x0043:
            goto L_0x016e
        L_0x0045:
            java.lang.String r5 = "Deco.HomeCareMoreInternetTime"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x004f
            goto L_0x016e
        L_0x004f:
            r9 = 22
            goto L_0x016e
        L_0x0053:
            java.lang.String r5 = "Deco.HomeCareWebSiteAccessRequest"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x005d
            goto L_0x016e
        L_0x005d:
            r9 = 21
            goto L_0x016e
        L_0x0061:
            java.lang.String r5 = "MORE_INTERNET_TIME"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x006b
            goto L_0x016e
        L_0x006b:
            r9 = 20
            goto L_0x016e
        L_0x006f:
            java.lang.String r5 = "REQUEST_SCREEN_TIME"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0079
            goto L_0x016e
        L_0x0079:
            r9 = 19
            goto L_0x016e
        L_0x007d:
            java.lang.String r5 = "new_client_notify"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0087
            goto L_0x016e
        L_0x0087:
            r9 = 18
            goto L_0x016e
        L_0x008b:
            java.lang.String r5 = "WEBSITE_ACCESS_REQUEST"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0095
            goto L_0x016e
        L_0x0095:
            r9 = 17
            goto L_0x016e
        L_0x0099:
            java.lang.String r5 = "SKIP_TIME_CONTROL"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00a3
            goto L_0x016e
        L_0x00a3:
            r9 = 16
            goto L_0x016e
        L_0x00a7:
            java.lang.String r5 = "UNLOCK_TERMINAL"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00b1
            goto L_0x016e
        L_0x00b1:
            r9 = 15
            goto L_0x016e
        L_0x00b5:
            java.lang.String r5 = "brandPromotion"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00bf
            goto L_0x016e
        L_0x00bf:
            r9 = 14
            goto L_0x016e
        L_0x00c3:
            java.lang.String r5 = "abnormalLogin"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00cd
            goto L_0x016e
        L_0x00cd:
            r9 = 13
            goto L_0x016e
        L_0x00d1:
            java.lang.String r5 = "SECURITY_EVENTS"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00db
            goto L_0x016e
        L_0x00db:
            r9 = 12
            goto L_0x016e
        L_0x00df:
            java.lang.String r5 = "KIDS_CERTIFICATE_EXPIRED"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00e9
            goto L_0x016e
        L_0x00e9:
            r9 = 11
            goto L_0x016e
        L_0x00ed:
            java.lang.String r5 = "announcement"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00f7
            goto L_0x016e
        L_0x00f7:
            r9 = 10
            goto L_0x016e
        L_0x00fb:
            java.lang.String r5 = "WEEK_REPORT"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0105
            goto L_0x016e
        L_0x0105:
            r9 = 9
            goto L_0x016e
        L_0x0109:
            java.lang.String r5 = "other"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0113
            goto L_0x016e
        L_0x0113:
            r9 = 8
            goto L_0x016e
        L_0x0117:
            java.lang.String r5 = "marketPromotion"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0120
            goto L_0x016e
        L_0x0120:
            r9 = 7
            goto L_0x016e
        L_0x0122:
            java.lang.String r5 = "SUBSCRIPTION_EXPIRED"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x012b
            goto L_0x016e
        L_0x012b:
            r9 = 6
            goto L_0x016e
        L_0x012d:
            java.lang.String r5 = "camera_security_notify"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0136
            goto L_0x016e
        L_0x0136:
            r9 = 5
            goto L_0x016e
        L_0x0138:
            java.lang.String r5 = "MONTH_REPORT"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0141
            goto L_0x016e
        L_0x0141:
            r9 = 4
            goto L_0x016e
        L_0x0143:
            java.lang.String r5 = "userResearch"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x014c
            goto L_0x016e
        L_0x014c:
            r9 = 3
            goto L_0x016e
        L_0x014e:
            java.lang.String r5 = "RELIEVE_APP_LIMIT"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0157
            goto L_0x016e
        L_0x0157:
            r9 = 2
            goto L_0x016e
        L_0x0159:
            java.lang.String r5 = "KIDS_ONLINE_STATUS"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0162
            goto L_0x016e
        L_0x0162:
            r9 = 1
            goto L_0x016e
        L_0x0164:
            java.lang.String r5 = "Deco.RenewalFail"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x016d
            goto L_0x016e
        L_0x016d:
            r9 = r8
        L_0x016e:
            r4 = 60000(0xea60, double:2.9644E-319)
            java.lang.String r10 = "adjustTime"
            java.lang.String r11 = "MessageFactoryUtil"
            java.lang.String r12 = "module"
            java.lang.String r13 = "rangeOfDate"
            java.lang.String r14 = "productGroup"
            java.lang.String r15 = "ownerName"
            java.lang.String r6 = "profileId"
            r16 = 0
            java.lang.String r7 = "profileName"
            switch(r9) {
                case 0: goto L_0x05fc;
                case 1: goto L_0x05d1;
                case 2: goto L_0x058c;
                case 3: goto L_0x0561;
                case 4: goto L_0x051e;
                case 5: goto L_0x04c9;
                case 6: goto L_0x0469;
                case 7: goto L_0x0561;
                case 8: goto L_0x0561;
                case 9: goto L_0x0447;
                case 10: goto L_0x0561;
                case 11: goto L_0x041c;
                case 12: goto L_0x03f3;
                case 13: goto L_0x03aa;
                case 14: goto L_0x0561;
                case 15: goto L_0x037c;
                case 16: goto L_0x0300;
                case 17: goto L_0x02a4;
                case 18: goto L_0x0229;
                case 19: goto L_0x01d2;
                case 20: goto L_0x0188;
                case 21: goto L_0x02a4;
                case 22: goto L_0x0188;
                default: goto L_0x0186;
            }
        L_0x0186:
            goto L_0x062b
        L_0x0188:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent
            java.lang.String r8 = r0.getTitle()
            java.lang.String r9 = r0.getContent()
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r7 = r0.getAttachments()
            java.lang.String r5 = r5.y(r7)
            java.lang.String r10 = getDataFromJson(r5, r6)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r11 = getDataFromJson(r5, r15)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r5.y(r0)
            java.lang.String r5 = "todayTotalAllowTime"
            java.lang.String r12 = getDataFromJson(r0, r5)
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12)
            r3.setExtraTimeCloudContent(r4)
            goto L_0x062b
        L_0x01d2:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r6 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME
            r3.setMessageType(r6)
            java.lang.String r6 = r0.getMsgId()
            r3.setMessageId(r6)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r6 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r9 = r0.getTitle()
            java.lang.String r12 = r0.getContent()
            com.google.gson.Gson r13 = rd.b.a()
            com.google.gson.i r14 = r0.getAttachments()
            java.lang.String r13 = r13.y(r14)
            java.lang.String r7 = getDataFromJson(r13, r7)
            r6.<init>(r9, r12, r7)
            com.google.gson.Gson r7 = rd.b.a()     // Catch:{ Exception -> 0x0215 }
            com.google.gson.i r0 = r0.getAttachments()     // Catch:{ Exception -> 0x0215 }
            java.lang.String r0 = r7.y(r0)     // Catch:{ Exception -> 0x0215 }
            java.lang.Number r0 = getNumberFromJson(r0, r10)     // Catch:{ Exception -> 0x0215 }
            if (r0 == 0) goto L_0x021d
            long r9 = r0.longValue()     // Catch:{ Exception -> 0x0215 }
            long r9 = r9 / r4
        L_0x0212:
            int r0 = (int) r9
            r8 = r0
            goto L_0x021d
        L_0x0215:
            r0 = move-exception
        L_0x0216:
            java.lang.String r0 = r0.getMessage()
            td.a.g(r11, r0)
        L_0x021d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r6.setAdjustTime(r0)
            r3.setKidRequestContent(r6)
            goto L_0x062b
        L_0x0229:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2
            r4.<init>()
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "mac"
            java.lang.String r5 = getDataFromJson(r5, r6)
            r4.setMac(r5)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "name"
            java.lang.String r5 = getDataFromJson(r5, r6)
            boolean r6 = xd.b.i(r5)
            if (r6 != 0) goto L_0x026c
            java.lang.String r6 = "^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$"
            boolean r6 = r5.matches(r6)
            if (r6 == 0) goto L_0x026c
            java.lang.String r5 = xd.a.a(r5)
        L_0x026c:
            r4.setClientName(r5)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "type"
            java.lang.String r5 = getDataFromJson(r5, r6)
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType r5 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType.value(r5)
            r4.setClientType(r5)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r5.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r12)
            com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.fromName(r0)
            r4.setModule(r0)
            r3.setNewClientContentV2(r4)
            goto L_0x062b
        L_0x02a4:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent
            java.lang.String r8 = r0.getTitle()
            java.lang.String r9 = r0.getContent()
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r7 = r0.getAttachments()
            java.lang.String r5 = r5.y(r7)
            java.lang.String r10 = getDataFromJson(r5, r6)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r11 = getDataFromJson(r5, r15)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "urlType"
            java.lang.String r12 = getDataFromJson(r5, r6)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r5.y(r0)
            java.lang.String r5 = "url"
            java.lang.String r13 = getDataFromJson(r0, r5)
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r3.setWebsiteAccessCloudContent(r4)
            goto L_0x062b
        L_0x0300:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL
            r3.setMessageType(r4)
            java.lang.String r4 = r0.getMsgId()
            r3.setMessageId(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r5 = r0.getTitle()
            java.lang.String r6 = r0.getContent()
            com.google.gson.Gson r8 = rd.b.a()
            com.google.gson.i r9 = r0.getAttachments()
            java.lang.String r8 = r8.y(r9)
            java.lang.String r7 = getDataFromJson(r8, r7)
            com.google.gson.Gson r8 = rd.b.a()
            com.google.gson.i r9 = r0.getAttachments()
            java.lang.String r8 = r8.y(r9)
            java.lang.String r8 = getDataFromJson(r8, r12)
            r4.<init>(r5, r6, r7, r8)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "beginTime"
            java.lang.Number r5 = getNumberFromJson(r5, r6)
            com.google.gson.Gson r6 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r6.y(r0)
            java.lang.String r6 = "endTime"
            java.lang.Number r0 = getNumberFromJson(r0, r6)
            if (r5 != 0) goto L_0x0362
            r5 = r16
            goto L_0x0366
        L_0x0362:
            long r5 = r5.longValue()
        L_0x0366:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r4.setTimeControlBeginTime(r5)
            if (r0 != 0) goto L_0x0370
            goto L_0x0374
        L_0x0370:
            long r16 = r0.longValue()
        L_0x0374:
            java.lang.Long r0 = java.lang.Long.valueOf(r16)
            r4.setTimeControlEndTime(r0)
            goto L_0x03a5
        L_0x037c:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL
            r3.setMessageType(r4)
            java.lang.String r4 = r0.getMsgId()
            r3.setMessageId(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r5 = r0.getTitle()
            java.lang.String r6 = r0.getContent()
            com.google.gson.Gson r8 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r8.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r7)
            r4.<init>(r5, r6, r0)
        L_0x03a5:
            r3.setKidRequestContent(r4)
            goto L_0x062b
        L_0x03aa:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.ABNORMAL_LOGIN
            r3.setMessageType(r4)
            com.google.gson.Gson r4 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r4.y(r0)
            java.lang.String r4 = "loginTime"
            java.lang.Number r4 = getNumberFromJson(r0, r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent r13 = new com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent
            java.lang.String r5 = "terminalMeta"
            java.lang.String r6 = getDataFromJson(r0, r5)
            java.lang.String r5 = "terminalName"
            java.lang.String r7 = getDataFromJson(r0, r5)
            java.lang.String r5 = "terminalModel"
            java.lang.String r8 = getDataFromJson(r0, r5)
            java.lang.String r5 = "ipAddress"
            java.lang.String r9 = getDataFromJson(r0, r5)
            java.lang.String r5 = "location"
            java.lang.String r10 = getDataFromJson(r0, r5)
            if (r4 != 0) goto L_0x03e4
            goto L_0x03e8
        L_0x03e4:
            long r16 = r4.longValue()
        L_0x03e8:
            r11 = r16
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r3.setAbnormalLoginContent(r13)
            goto L_0x062b
        L_0x03f3:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent
            java.lang.String r5 = r0.getTitle()
            java.lang.String r6 = r0.getContent()
            com.google.gson.Gson r7 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r7.y(r0)
            java.lang.String r7 = "attackType"
            java.lang.String r0 = getDataFromJson(r0, r7)
            r4.<init>(r5, r6, r0)
            r3.setHomeCareCloudContent(r4)
            goto L_0x062b
        L_0x041c:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED
            r3.setMessageType(r4)
            java.lang.String r4 = r0.getMsgId()
            r3.setMessageId(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r5 = r0.getTitle()
            java.lang.String r6 = r0.getContent()
            com.google.gson.Gson r8 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r8.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r7)
            r4.<init>(r5, r6, r0)
            goto L_0x03a5
        L_0x0447:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent
            r4.<init>()
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r5.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r13)
            r4.setDateRange(r0)
            r3.setNewReportWeeklyContent(r4)
            goto L_0x062b
        L_0x0469:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.SubscriptionMsgContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.SubscriptionMsgContent
            r4.<init>()
            java.lang.String r5 = r0.getMsgId()
            r4.setPushMsgId(r5)
            long r5 = r0.getTime()
            r4.setTime(r5)
            java.lang.String r5 = r0.getContent()
            r4.setContent(r5)
            java.lang.String r5 = r0.getTitle()
            r4.setTitle(r5)
            java.lang.String r5 = r0.getMsgType()
            r4.setMsgType(r5)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "messageType"
            java.lang.String r5 = getDataFromJson(r5, r6)
            r4.setNbuMsgType(r5)
            com.google.gson.i r0 = r0.getAttachments()
            com.google.gson.k r0 = r0.t()
            java.lang.String r5 = "extraData"
            com.google.gson.i r0 = r0.Z(r5)
            java.lang.String r0 = r0.G()
            java.lang.String r0 = getDataFromJson(r0, r14)
            r4.setProductGroup(r0)
            r3.setSubscriptionMsgBean(r4)
            goto L_0x062b
        L_0x04c9:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CAMERA_SECURITY
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent
            r4.<init>()
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "camera_status"
            java.lang.String r5 = getDataFromJson(r5, r6)
            r4.setCameraStatus(r5)
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r5.y(r0)
            java.lang.String r5 = "camera_list"
            com.google.gson.f r0 = getArrayFromJson(r0, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r0 == 0) goto L_0x0516
        L_0x0501:
            int r6 = r0.size()
            if (r8 >= r6) goto L_0x0516
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent$CameraNotifyContent r6 = new com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent$CameraNotifyContent
            com.google.gson.i r7 = r0.a0(r8)
            r6.<init>(r7)
            r5.add(r6)
            int r8 = r8 + 1
            goto L_0x0501
        L_0x0516:
            r4.setCameraList(r5)
            r3.setCameraSecurityContent(r4)
            goto L_0x062b
        L_0x051e:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2
            r3.setMessageType(r4)
            com.google.gson.Gson r4 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r4.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r13)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L_0x062b
            java.lang.String r4 = "-"
            java.lang.String[] r4 = r0.split(r4)
            r4 = r4[r8]
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x062b
            r4 = 4
            java.lang.String r5 = r0.substring(r8, r4)
            r6 = 6
            java.lang.String r0 = r0.substring(r4, r6)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2 r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2
            r4.<init>()
            r4.setMonth(r0)
            r4.setYear(r5)
            r3.setNewReportContentV2(r4)
            goto L_0x062b
        L_0x0561:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC
            r3.setMessageType(r4)
            com.google.gson.Gson r4 = rd.b.a()
            com.google.gson.i r5 = r0.getAttachments()
            java.lang.String r4 = r4.y(r5)
            java.lang.String r5 = "iac"
            java.lang.String r6 = "taskId"
            java.lang.String r4 = getDataFromJson(r4, r5, r6)
            com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent r5 = new com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent
            java.lang.String r6 = r0.getTitle()
            java.lang.String r0 = r0.getContent()
            r5.<init>(r6, r0, r4)
            r3.setIacMessageContent(r5)
            goto L_0x062b
        L_0x058c:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r6 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT
            r3.setMessageType(r6)
            java.lang.String r6 = r0.getMsgId()
            r3.setMessageId(r6)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r6 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r9 = r0.getTitle()
            java.lang.String r12 = r0.getContent()
            com.google.gson.Gson r13 = rd.b.a()
            com.google.gson.i r14 = r0.getAttachments()
            java.lang.String r13 = r13.y(r14)
            java.lang.String r7 = getDataFromJson(r13, r7)
            r6.<init>(r9, r12, r7)
            com.google.gson.Gson r7 = rd.b.a()     // Catch:{ Exception -> 0x05ce }
            com.google.gson.i r0 = r0.getAttachments()     // Catch:{ Exception -> 0x05ce }
            java.lang.String r0 = r7.y(r0)     // Catch:{ Exception -> 0x05ce }
            java.lang.Number r0 = getNumberFromJson(r0, r10)     // Catch:{ Exception -> 0x05ce }
            if (r0 == 0) goto L_0x021d
            long r9 = r0.longValue()     // Catch:{ Exception -> 0x05ce }
            long r9 = r9 / r4
            goto L_0x0212
        L_0x05ce:
            r0 = move-exception
            goto L_0x0216
        L_0x05d1:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS
            r3.setMessageType(r4)
            java.lang.String r4 = r0.getMsgId()
            r3.setMessageId(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent
            java.lang.String r5 = r0.getTitle()
            java.lang.String r6 = r0.getContent()
            com.google.gson.Gson r8 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r8.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r7)
            r4.<init>(r5, r6, r0)
            goto L_0x03a5
        L_0x05fc:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL
            r3.setMessageType(r4)
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent r4 = new com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent
            com.google.gson.Gson r5 = rd.b.a()
            com.google.gson.i r6 = r0.getAttachments()
            java.lang.String r5 = r5.y(r6)
            java.lang.String r6 = "msgType"
            java.lang.String r5 = getDataFromJson(r5, r6)
            com.google.gson.Gson r6 = rd.b.a()
            com.google.gson.i r0 = r0.getAttachments()
            java.lang.String r0 = r6.y(r0)
            java.lang.String r0 = getDataFromJson(r0, r14)
            r4.<init>(r5, r0)
            r3.setHomeShieldProContent(r4)
        L_0x062b:
            r1.add(r3)
            goto L_0x000d
        L_0x0630:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil.transformCloudData(com.tplink.cloud.bean.push.result.NotificationMsgListResult):java.util.List");
    }

    public static List<TMPMessageBean> transformData(List<BaseMessageBean> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (BaseMessageBean tMPMessageBean : list) {
            TMPMessageBean tMPMessageBean2 = tMPMessageBean.toTMPMessageBean(z10);
            if (tMPMessageBean2 != null) {
                arrayList.add(tMPMessageBean2);
            }
        }
        return arrayList;
    }

    private static List<TMPMessageBean> transformUpgradeData(List<UpgradeMessageBean> list) {
        ArrayList arrayList = new ArrayList();
        for (UpgradeMessageBean tMPMessageBean : list) {
            TMPMessageBean tMPMessageBean2 = tMPMessageBean.toTMPMessageBean();
            if (tMPMessageBean2 != null) {
                arrayList.add(tMPMessageBean2);
            }
        }
        return arrayList;
    }

    public static void upgradeOldVersionMessage(List<TMPMessageBean> list, List<NewMessageBean> list2) {
        boolean z10;
        if (list2 != null && list2.size() > 0) {
            List<TMPMessageBean> convertTMPMessageList = convertTMPMessageList(list2);
            if (list.isEmpty()) {
                list.addAll(convertTMPMessageList);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (TMPMessageBean next : convertTMPMessageList) {
                Iterator<TMPMessageBean> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().getMessageId().equals(next.getMessageId())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
            list.addAll(arrayList);
        }
    }
}
