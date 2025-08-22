package com.tplink.tpm5.component.network.message.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoInfantLoopContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoPairContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoUpdateContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.BlockModeContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.CoordinatorResetContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.IotClientAlertContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.LowConnectionContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NetworkDownContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.OwnerInsightContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SecurityAlertContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SecurityDBUpdateContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SomeErrorContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.SubscriptionMsgContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.UsageAlertContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent;
import java.io.Serializable;
import java.sql.Timestamp;

public class TMPMessageBean implements Serializable, Comparable {
    private AbnormalLoginContent abnormalLoginContent;
    @SerializedName("new_app_version_content")
    private AppVersionContentV2 appVersionContentV2;
    @SerializedName("auto_infant_loop_content")
    private AutoInfantLoopContentV2 autoInfantLoopContentV2;
    @SerializedName("auto_pair_content")
    private AutoPairContent autoPairContent;
    @SerializedName("auto_update_content")
    private AutoUpdateContent autoUpdateContent;
    @SerializedName("backup_alert_content")
    private BackupAlertContent backupAlertContent;
    @SerializedName("block_mode_content")
    private BlockModeContent blockModeContent;
    private CameraSecurityContent cameraSecurityContent;
    @SerializedName("client_access_content")
    private ClientAccessContent clientAccessContent;
    @SerializedName("zigbee_coord_reset_content")
    private CoordinatorResetContentV2 coordinatorResetContentV2;
    @SerializedName("extra_time_cloud_content")
    private ExtraTimeCloudContent extraTimeCloudContent;
    @SerializedName("has_read")
    private boolean hasRead;
    @SerializedName("home_care_cloud_content")
    private HomeCareCloudContent homeCareCloudContent;
    private HomeShieldProContent homeShieldProContent;
    @SerializedName("iac_message_content")
    private IacMessageContent iacMessageContent;
    @SerializedName("iot_client_alert_content")
    private IotClientAlertContentV2 iotClientAlertContentV2;
    private boolean isClosed;
    @SerializedName("is_garbage")
    private boolean isGarbage = false;
    @SerializedName("kid_request_content")
    private KidRequestContent kidRequestContent;
    @SerializedName("new_firmware_content")
    private LatestFirmwareContentV2 latestFirmwareContentV2;
    @SerializedName("low_connection_content")
    private LowConnectionContent lowConnectionContent;
    @SerializedName("message_id")
    private String messageId;
    @SerializedName("type")
    private EnumTMPMessageType messageType;
    @SerializedName("m5_monthly_report_content")
    private MonthReportBeanV2 monthReportV1Bean;
    @SerializedName("network_down_content")
    private NetworkDownContentV2 networkDownContentV2;
    @SerializedName("new_client_content")
    private NewClientContentV2 newClientContentV2;
    @SerializedName("new_report_content")
    private NewReportContentV2 newReportContentV2;
    @SerializedName("new_report_weekly_content")
    private NewReportWeeklyContent newReportWeeklyContent;
    @SerializedName("parent_insight_content")
    private OwnerInsightContentV2 ownerInsightContentV2;
    @SerializedName("security_alert_content")
    private SecurityAlertContentV2 securityAlertContentV2;
    @SerializedName("security_database_update_content")
    private SecurityDBUpdateContentV2 securityDBUpdateContentV2;
    @SerializedName("some_error_content")
    private SomeErrorContentV2 someErrorContentV2;
    private SubscriptionMsgContent subscriptionMsgContent;
    @SerializedName("timestamp")
    private long timestamp;
    @SerializedName("trigger_notify_content")
    private TriggerNotifyContentV2 triggerNotifyContentV2;
    @SerializedName("usage_alert_content")
    private UsageAlertContent usageAlertContent;
    @SerializedName("website_access_cloud_content")
    private WebsiteAccessCloudContent websiteAccessCloudContent;

    public int compareTo(@NonNull Object obj) {
        return -new Timestamp(this.timestamp * 1000).compareTo(new Timestamp(((TMPMessageBean) obj).getTimestamp() * 1000));
    }

    public AbnormalLoginContent getAbnormalLoginContent() {
        return this.abnormalLoginContent;
    }

    public AppVersionContentV2 getAppVersionContentV2() {
        return this.appVersionContentV2;
    }

    public AutoInfantLoopContentV2 getAutoInfantLoopContentV2() {
        return this.autoInfantLoopContentV2;
    }

    public AutoPairContent getAutoPairContent() {
        return this.autoPairContent;
    }

    public AutoUpdateContent getAutoUpdateContent() {
        return this.autoUpdateContent;
    }

    public BackupAlertContent getBackupAlertContent() {
        return this.backupAlertContent;
    }

    public BlockModeContent getBlockModeContent() {
        return this.blockModeContent;
    }

    public CameraSecurityContent getCameraSecurityContent() {
        return this.cameraSecurityContent;
    }

    public ClientAccessContent getClientAccessContent() {
        return this.clientAccessContent;
    }

    public CoordinatorResetContentV2 getCoordinatorResetContentV2() {
        return this.coordinatorResetContentV2;
    }

    public ExtraTimeCloudContent getExtraTimeCloudContent() {
        return this.extraTimeCloudContent;
    }

    public HomeCareCloudContent getHomeCareCloudContent() {
        return this.homeCareCloudContent;
    }

    public HomeShieldProContent getHomeShieldProContent() {
        return this.homeShieldProContent;
    }

    public IacMessageContent getIacMessageContent() {
        return this.iacMessageContent;
    }

    public IotClientAlertContentV2 getIotClientAlertContentV2() {
        return this.iotClientAlertContentV2;
    }

    public KidRequestContent getKidRequestContent() {
        return this.kidRequestContent;
    }

    public LatestFirmwareContentV2 getLatestFirmwareContentV2() {
        return this.latestFirmwareContentV2;
    }

    public LowConnectionContent getLowConnectionContent() {
        return this.lowConnectionContent;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public Timestamp getMessageMoment() {
        return new Timestamp(this.timestamp * 1000);
    }

    public EnumTMPMessageType getMessageType() {
        return this.messageType;
    }

    public MonthReportBeanV2 getMonthReportV1Bean() {
        return this.monthReportV1Bean;
    }

    public NetworkDownContentV2 getNetworkDownContentV2() {
        return this.networkDownContentV2;
    }

    public NewClientContentV2 getNewClientContentV2() {
        return this.newClientContentV2;
    }

    public NewReportContentV2 getNewReportContentV2() {
        return this.newReportContentV2;
    }

    public NewReportWeeklyContent getNewReportWeeklyContent() {
        return this.newReportWeeklyContent;
    }

    public OwnerInsightContentV2 getOwnerInsightContentV2() {
        return this.ownerInsightContentV2;
    }

    public SecurityAlertContentV2 getSecurityAlertContentV2() {
        return this.securityAlertContentV2;
    }

    public SecurityDBUpdateContentV2 getSecurityDBUpdateContentV2() {
        return this.securityDBUpdateContentV2;
    }

    public SomeErrorContentV2 getSomeErrorContentV2() {
        return this.someErrorContentV2;
    }

    public SubscriptionMsgContent getSubscriptionMsgBean() {
        return this.subscriptionMsgContent;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public TriggerNotifyContentV2 getTriggerNotifyContentV2() {
        return this.triggerNotifyContentV2;
    }

    public UsageAlertContent getUsageAlertContent() {
        return this.usageAlertContent;
    }

    public WebsiteAccessCloudContent getWebsiteAccessCloudContent() {
        return this.websiteAccessCloudContent;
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

    public void setAbnormalLoginContent(AbnormalLoginContent abnormalLoginContent2) {
        this.abnormalLoginContent = abnormalLoginContent2;
    }

    public void setAppVersionContentV2(AppVersionContentV2 appVersionContentV22) {
        this.appVersionContentV2 = appVersionContentV22;
    }

    public void setAutoInfantLoopContentV2(AutoInfantLoopContentV2 autoInfantLoopContentV22) {
        this.autoInfantLoopContentV2 = autoInfantLoopContentV22;
    }

    public void setAutoPairContent(AutoPairContent autoPairContent2) {
        this.autoPairContent = autoPairContent2;
    }

    public void setAutoUpdateContent(AutoUpdateContent autoUpdateContent2) {
        this.autoUpdateContent = autoUpdateContent2;
    }

    public void setBackupAlertContent(BackupAlertContent backupAlertContent2) {
        this.backupAlertContent = backupAlertContent2;
    }

    public void setBlockModeContent(BlockModeContent blockModeContent2) {
        this.blockModeContent = blockModeContent2;
    }

    public void setCameraSecurityContent(CameraSecurityContent cameraSecurityContent2) {
        this.cameraSecurityContent = cameraSecurityContent2;
    }

    public void setClientAccessContent(ClientAccessContent clientAccessContent2) {
        this.clientAccessContent = clientAccessContent2;
    }

    public void setClosed(boolean z10) {
        this.isClosed = z10;
    }

    public void setCoordinatorResetContentV2(CoordinatorResetContentV2 coordinatorResetContentV22) {
        this.coordinatorResetContentV2 = coordinatorResetContentV22;
    }

    public void setExtraTimeCloudContent(ExtraTimeCloudContent extraTimeCloudContent2) {
        this.extraTimeCloudContent = extraTimeCloudContent2;
    }

    public void setGarbage(boolean z10) {
        this.isGarbage = z10;
    }

    public void setHasRead(boolean z10) {
        this.hasRead = z10;
    }

    public void setHomeCareCloudContent(HomeCareCloudContent homeCareCloudContent2) {
        this.homeCareCloudContent = homeCareCloudContent2;
    }

    public void setHomeShieldProContent(HomeShieldProContent homeShieldProContent2) {
        this.homeShieldProContent = homeShieldProContent2;
    }

    public void setIacMessageContent(IacMessageContent iacMessageContent2) {
        this.iacMessageContent = iacMessageContent2;
    }

    public void setIotClientAlertContentV2(IotClientAlertContentV2 iotClientAlertContentV22) {
        this.iotClientAlertContentV2 = iotClientAlertContentV22;
    }

    public void setKidRequestContent(KidRequestContent kidRequestContent2) {
        this.kidRequestContent = kidRequestContent2;
    }

    public void setLatestFirmwareContentV2(LatestFirmwareContentV2 latestFirmwareContentV22) {
        this.latestFirmwareContentV2 = latestFirmwareContentV22;
    }

    public void setLowConnectionContent(LowConnectionContent lowConnectionContent2) {
        this.lowConnectionContent = lowConnectionContent2;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(EnumTMPMessageType enumTMPMessageType) {
        this.messageType = enumTMPMessageType;
    }

    public void setMonthReportV1Bean(MonthReportBeanV2 monthReportBeanV2) {
        this.monthReportV1Bean = monthReportBeanV2;
    }

    public void setNetworkDownContentV2(NetworkDownContentV2 networkDownContentV22) {
        this.networkDownContentV2 = networkDownContentV22;
    }

    public void setNewClientContentV2(NewClientContentV2 newClientContentV22) {
        this.newClientContentV2 = newClientContentV22;
    }

    public void setNewReportContentV2(NewReportContentV2 newReportContentV22) {
        this.newReportContentV2 = newReportContentV22;
    }

    public void setNewReportWeeklyContent(NewReportWeeklyContent newReportWeeklyContent2) {
        this.newReportWeeklyContent = newReportWeeklyContent2;
    }

    public void setOwnerInsightContentV2(OwnerInsightContentV2 ownerInsightContentV22) {
        this.ownerInsightContentV2 = ownerInsightContentV22;
    }

    public void setSecurityAlertContentV2(SecurityAlertContentV2 securityAlertContentV22) {
        this.securityAlertContentV2 = securityAlertContentV22;
    }

    public void setSecurityDBUpdateContentV2(SecurityDBUpdateContentV2 securityDBUpdateContentV22) {
        this.securityDBUpdateContentV2 = securityDBUpdateContentV22;
    }

    public void setSomeErrorContentV2(SomeErrorContentV2 someErrorContentV22) {
        this.someErrorContentV2 = someErrorContentV22;
    }

    public void setSubscriptionMsgBean(SubscriptionMsgContent subscriptionMsgContent2) {
        this.subscriptionMsgContent = subscriptionMsgContent2;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setTriggerNotifyContentV2(TriggerNotifyContentV2 triggerNotifyContentV22) {
        this.triggerNotifyContentV2 = triggerNotifyContentV22;
    }

    public void setUsageAlertContent(UsageAlertContent usageAlertContent2) {
        this.usageAlertContent = usageAlertContent2;
    }

    public void setWebsiteAccessCloudContent(WebsiteAccessCloudContent websiteAccessCloudContent2) {
        this.websiteAccessCloudContent = websiteAccessCloudContent2;
    }
}
