package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.d;
import com.google.gson.i;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;

public class BaseMessageBean {
    private static final Gson GSON = new d().d();
    @SerializedName("content")
    private i jsonElement;
    @SerializedName("message_id")
    private String messageId;
    @SerializedName("type")
    private EnumTMPMessageType messageType;
    private String timestamp;

    /* renamed from: com.tplink.tpm5.component.network.message.repository.bo.content.BaseMessageBean$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType;

        /* JADX WARNING: Can't wrap try/catch for region: R(42:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|(3:41|42|44)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|44) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SOME_ERROR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.INTERNET_DOWN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_PAIR     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.repository.bo.content.BaseMessageBean.AnonymousClass1.<clinit>():void");
        }
    }

    private void setupMessageContent(TMPMessageBean tMPMessageBean, EnumTMPMessageType enumTMPMessageType, i iVar, boolean z10) {
        if (tMPMessageBean != null && enumTMPMessageType != null && iVar != null) {
            int i10 = AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType[enumTMPMessageType.ordinal()];
            if (i10 == 1) {
                tMPMessageBean.setSomeErrorContentV2((SomeErrorContentV2) GSON.i(iVar, SomeErrorContentV2.class));
            } else if (i10 == 2) {
                tMPMessageBean.setNetworkDownContentV2((NetworkDownContentV2) GSON.i(iVar, NetworkDownContentV2.class));
            } else if (i10 != 3) {
                switch (i10) {
                    case 8:
                        tMPMessageBean.setTriggerNotifyContentV2((TriggerNotifyContentV2) GSON.i(iVar, TriggerNotifyContentV2.class));
                        return;
                    case 9:
                        tMPMessageBean.setSecurityDBUpdateContentV2((SecurityDBUpdateContentV2) GSON.i(iVar, SecurityDBUpdateContentV2.class));
                        return;
                    case 10:
                        tMPMessageBean.setSecurityAlertContentV2((SecurityAlertContentV2) GSON.i(iVar, SecurityAlertContentV2.class));
                        return;
                    case 11:
                        tMPMessageBean.setOwnerInsightContentV2((OwnerInsightContentV2) GSON.i(iVar, OwnerInsightContentV2.class));
                        return;
                    case 12:
                        tMPMessageBean.setIotClientAlertContentV2((IotClientAlertContentV2) GSON.i(iVar, IotClientAlertContentV2.class));
                        return;
                    case 13:
                        tMPMessageBean.setAutoInfantLoopContentV2((AutoInfantLoopContentV2) GSON.i(iVar, AutoInfantLoopContentV2.class));
                        return;
                    case 14:
                        if (z10) {
                            tMPMessageBean.setNewReportContentV2((NewReportContentV2) GSON.i(iVar, NewReportContentV2.class));
                            return;
                        }
                        return;
                    case 15:
                        tMPMessageBean.setCoordinatorResetContentV2((CoordinatorResetContentV2) GSON.i(iVar, CoordinatorResetContentV2.class));
                        return;
                    case 16:
                        tMPMessageBean.setAutoPairContent((AutoPairContent) GSON.i(iVar, AutoPairContent.class));
                        return;
                    case 17:
                        tMPMessageBean.setAutoUpdateContent((AutoUpdateContent) GSON.i(iVar, AutoUpdateContent.class));
                        return;
                    case 18:
                        tMPMessageBean.setUsageAlertContent((UsageAlertContent) GSON.i(iVar, UsageAlertContent.class));
                        return;
                    case 19:
                        tMPMessageBean.setBackupAlertContent((BackupAlertContent) GSON.i(iVar, BackupAlertContent.class));
                        return;
                    case 20:
                        tMPMessageBean.setLowConnectionContent((LowConnectionContent) GSON.i(iVar, LowConnectionContent.class));
                        return;
                    case 21:
                        tMPMessageBean.setIacMessageContent((IacMessageContent) GSON.i(iVar, IacMessageContent.class));
                        return;
                    default:
                        return;
                }
            } else {
                tMPMessageBean.setMonthReportV1Bean((MonthReportBeanV2) GSON.i(iVar, MonthReportBeanV2.class));
            }
        }
    }

    public i getJsonElement() {
        return this.jsonElement;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public EnumTMPMessageType getMessageType() {
        return this.messageType;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setJsonElement(i iVar) {
        this.jsonElement = iVar;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(EnumTMPMessageType enumTMPMessageType) {
        this.messageType = enumTMPMessageType;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public TMPMessageBean toTMPMessageBean(boolean z10) {
        if (EnumTMPMessageType.NEW_CLIENT.equals(this.messageType) || EnumTMPMessageType.NEW_REPORT_WEEKLY.equals(this.messageType)) {
            return null;
        }
        if (EnumTMPMessageType.NEW_REPORT_V2.equals(this.messageType) && !z10) {
            return null;
        }
        try {
            TMPMessageBean tMPMessageBean = new TMPMessageBean();
            tMPMessageBean.setMessageId(this.messageId);
            tMPMessageBean.setMessageType(this.messageType);
            tMPMessageBean.setTimestamp(Long.parseLong(this.timestamp));
            setupMessageContent(tMPMessageBean, this.messageType, this.jsonElement, z10);
            return tMPMessageBean;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
