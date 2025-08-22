package com.tplink.tpm5.component.network.message.repository.bo.upgrade;

import com.google.gson.annotations.SerializedName;
import com.google.gson.d;
import com.google.gson.i;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoInfantLoopContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.CoordinatorResetContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.IotClientAlertContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NetworkDownContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.OwnerInsightContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SecurityAlertContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SecurityDBUpdateContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SomeErrorContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2;

public class UpgradeMessageBean {
    @SerializedName("has_read")
    private boolean hasRead;
    private boolean isClosed;
    @SerializedName("is_garbage")
    private boolean isGarbage;
    @SerializedName("new_firmware_content")
    private i jsonElementFirm;
    @SerializedName("auto_infant_loop_content")
    private i jsonElementInfantLoop;
    @SerializedName("iot_client_alert_content")
    private i jsonElementIotAl;
    @SerializedName("m5_monthly_report_content")
    private i jsonElementM5Repo;
    @SerializedName("network_down_content")
    private i jsonElementNetworkDown;
    @SerializedName("new_client_content")
    private i jsonElementNewClient;
    @SerializedName("new_report_content")
    private i jsonElementNewRepo;
    @SerializedName("parent_insight_content")
    private i jsonElementParentInsight;
    @SerializedName("security_alert_content")
    private i jsonElementSecAl;
    @SerializedName("security_database_update_content")
    private i jsonElementSecDb;
    @SerializedName("some_error_content")
    private i jsonElementSomeError;
    @SerializedName("trigger_notify_content")
    private i jsonElementTrigNotify;
    @SerializedName("zigbee_coord_reset_content")
    private i jsonElementZigbee;
    @SerializedName("message_id")
    private String messageId;
    @SerializedName("type")
    private EnumTMPMessageType messageType;
    @SerializedName("timestamp")
    private String timestamp;

    /* renamed from: com.tplink.tpm5.component.network.message.repository.bo.upgrade.UpgradeMessageBean$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SOME_ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.INTERNET_DOWN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0054 }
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
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.repository.bo.upgrade.UpgradeMessageBean.AnonymousClass1.<clinit>():void");
        }
    }

    private void setupMessageContent(d dVar, TMPMessageBean tMPMessageBean, EnumTMPMessageType enumTMPMessageType) {
        if (tMPMessageBean != null && enumTMPMessageType != null) {
            switch (AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$network$message$repository$bo$EnumTMPMessageType[enumTMPMessageType.ordinal()]) {
                case 1:
                    if (this.jsonElementNewClient != null) {
                        tMPMessageBean.setNewClientContentV2((NewClientContentV2) dVar.d().i(this.jsonElementNewClient, NewClientContentV2.class));
                        return;
                    }
                    return;
                case 2:
                    if (this.jsonElementSomeError != null) {
                        tMPMessageBean.setSomeErrorContentV2((SomeErrorContentV2) dVar.d().i(this.jsonElementSomeError, SomeErrorContentV2.class));
                        return;
                    }
                    return;
                case 3:
                    if (this.jsonElementNetworkDown != null) {
                        tMPMessageBean.setNetworkDownContentV2((NetworkDownContentV2) dVar.d().i(this.jsonElementNetworkDown, NetworkDownContentV2.class));
                        return;
                    }
                    return;
                case 4:
                    if (this.jsonElementM5Repo != null) {
                        tMPMessageBean.setMonthReportV1Bean((MonthReportBeanV2) dVar.d().i(this.jsonElementM5Repo, MonthReportBeanV2.class));
                        return;
                    }
                    return;
                case 5:
                    if (this.jsonElementFirm != null) {
                        tMPMessageBean.setLatestFirmwareContentV2((LatestFirmwareContentV2) dVar.d().i(this.jsonElementFirm, LatestFirmwareContentV2.class));
                        return;
                    }
                    return;
                case 8:
                    if (this.jsonElementTrigNotify != null) {
                        tMPMessageBean.setTriggerNotifyContentV2((TriggerNotifyContentV2) dVar.d().i(this.jsonElementTrigNotify, TriggerNotifyContentV2.class));
                        return;
                    }
                    return;
                case 9:
                    if (this.jsonElementSecDb != null) {
                        tMPMessageBean.setSecurityDBUpdateContentV2((SecurityDBUpdateContentV2) dVar.d().i(this.jsonElementSecDb, SecurityDBUpdateContentV2.class));
                        return;
                    }
                    return;
                case 10:
                    if (this.jsonElementSecAl != null) {
                        tMPMessageBean.setSecurityAlertContentV2((SecurityAlertContentV2) dVar.d().i(this.jsonElementSecAl, SecurityAlertContentV2.class));
                        return;
                    }
                    return;
                case 11:
                    if (this.jsonElementParentInsight != null) {
                        tMPMessageBean.setOwnerInsightContentV2((OwnerInsightContentV2) dVar.d().i(this.jsonElementParentInsight, OwnerInsightContentV2.class));
                        return;
                    }
                    return;
                case 12:
                    if (this.jsonElementIotAl != null) {
                        tMPMessageBean.setIotClientAlertContentV2((IotClientAlertContentV2) dVar.d().i(this.jsonElementIotAl, IotClientAlertContentV2.class));
                        return;
                    }
                    return;
                case 13:
                    if (this.jsonElementInfantLoop != null) {
                        tMPMessageBean.setAutoInfantLoopContentV2((AutoInfantLoopContentV2) dVar.d().i(this.jsonElementInfantLoop, AutoInfantLoopContentV2.class));
                        return;
                    }
                    return;
                case 14:
                    if (this.jsonElementNewRepo != null) {
                        tMPMessageBean.setNewReportContentV2((NewReportContentV2) dVar.d().i(this.jsonElementNewRepo, NewReportContentV2.class));
                        return;
                    }
                    return;
                case 15:
                    if (this.jsonElementZigbee != null) {
                        tMPMessageBean.setCoordinatorResetContentV2((CoordinatorResetContentV2) dVar.d().i(this.jsonElementZigbee, CoordinatorResetContentV2.class));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public i getJsonElementFirm() {
        return this.jsonElementFirm;
    }

    public i getJsonElementInfantLoop() {
        return this.jsonElementInfantLoop;
    }

    public i getJsonElementIotAl() {
        return this.jsonElementIotAl;
    }

    public i getJsonElementM5Repo() {
        return this.jsonElementM5Repo;
    }

    public i getJsonElementNetworkDown() {
        return this.jsonElementNetworkDown;
    }

    public i getJsonElementNewClient() {
        return this.jsonElementNewClient;
    }

    public i getJsonElementNewRepo() {
        return this.jsonElementNewRepo;
    }

    public i getJsonElementParentInsight() {
        return this.jsonElementParentInsight;
    }

    public i getJsonElementSecAl() {
        return this.jsonElementSecAl;
    }

    public i getJsonElementSecDb() {
        return this.jsonElementSecDb;
    }

    public i getJsonElementSomeError() {
        return this.jsonElementSomeError;
    }

    public i getJsonElementTrigNotify() {
        return this.jsonElementTrigNotify;
    }

    public i getJsonElementZigbee() {
        return this.jsonElementZigbee;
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

    public boolean isClosed() {
        return this.isClosed;
    }

    public boolean isGarbage() {
        return this.isGarbage;
    }

    public boolean isHasRead() {
        return this.hasRead;
    }

    public void setClosed(boolean z10) {
        this.isClosed = z10;
    }

    public void setGarbage(boolean z10) {
        this.isGarbage = z10;
    }

    public void setHasRead(boolean z10) {
        this.hasRead = z10;
    }

    public void setJsonElementFirm(i iVar) {
        this.jsonElementFirm = iVar;
    }

    public void setJsonElementInfantLoop(i iVar) {
        this.jsonElementInfantLoop = iVar;
    }

    public void setJsonElementIotAl(i iVar) {
        this.jsonElementIotAl = iVar;
    }

    public void setJsonElementM5Repo(i iVar) {
        this.jsonElementM5Repo = iVar;
    }

    public void setJsonElementNetworkDown(i iVar) {
        this.jsonElementNetworkDown = iVar;
    }

    public void setJsonElementNewClient(i iVar) {
        this.jsonElementNewClient = iVar;
    }

    public void setJsonElementNewRepo(i iVar) {
        this.jsonElementNewRepo = iVar;
    }

    public void setJsonElementParentInsight(i iVar) {
        this.jsonElementParentInsight = iVar;
    }

    public void setJsonElementSecAl(i iVar) {
        this.jsonElementSecAl = iVar;
    }

    public void setJsonElementSecDb(i iVar) {
        this.jsonElementSecDb = iVar;
    }

    public void setJsonElementSomeError(i iVar) {
        this.jsonElementSomeError = iVar;
    }

    public void setJsonElementTrigNotify(i iVar) {
        this.jsonElementTrigNotify = iVar;
    }

    public void setJsonElementZigbee(i iVar) {
        this.jsonElementZigbee = iVar;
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

    public TMPMessageBean toTMPMessageBean() {
        try {
            TMPMessageBean tMPMessageBean = new TMPMessageBean();
            tMPMessageBean.setMessageId(this.messageId);
            tMPMessageBean.setMessageType(this.messageType);
            tMPMessageBean.setTimestamp(Long.parseLong(this.timestamp));
            tMPMessageBean.setHasRead(this.hasRead);
            tMPMessageBean.setClosed(this.isClosed);
            tMPMessageBean.setGarbage(this.isGarbage);
            setupMessageContent(new d(), tMPMessageBean, this.messageType);
            return tMPMessageBean;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
