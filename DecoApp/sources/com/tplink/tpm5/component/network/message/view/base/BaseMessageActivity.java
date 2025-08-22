package com.tplink.tpm5.component.network.message.view.base;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.feature.security.homeshield.bean.AttackType;
import com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityTypeActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import com.tplink.tpm5.component.account.security.view.AbnormalLoginActivity;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityDetailActivity;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityInfoSettingActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraSecurityActivity;
import com.tplink.tpm5.component.more.report.tm.view.MonthlyReportActivity;
import com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.AutoInfantLoopContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.IotClientAlertContentV2;
import com.tplink.tpm5.component.network.message.view.RepeatAutomationActivity;
import com.tplink.tpm5.component.network.message.viewmodel.k;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsHistoryActivity;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import java.io.Serializable;
import java.util.List;
import t1.c;
import x2.b;

public class BaseMessageActivity<T extends c> extends BaseActivity<T> {
    /* access modifiers changed from: protected */
    public k Q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74179a;

        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|(3:55|56|58)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|58) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74179a = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.ABNORMAL_LOGIN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SOME_ERROR     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.INTERNET_DOWN     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_PAIR     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74179a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity.a.<clinit>():void");
        }
    }

    private void A2() {
        startActivity(new Intent(this, SecurityInfoSettingActivity.class));
    }

    private void B2() {
        startActivity(new Intent(this, SecurityDetailActivity.class));
    }

    private void C2(String str) {
        b bVar = new b(this);
        bVar.n(str).B(R.string.common_ok, (DialogInterface.OnClickListener) null);
        bVar.a().show();
    }

    private void n2(MessageListItem messageListItem) {
        TMPMessageBean D = this.Q.D(messageListItem.centerMessage.getMessageId());
        if (D != null && D.getAbnormalLoginContent() != null) {
            Intent intent = new Intent(this, AbnormalLoginActivity.class);
            intent.putExtra(AbnormalLoginActivity.P, D.getAbnormalLoginContent());
            startActivity(intent);
        }
    }

    private void o2(MessageListItem messageListItem) {
        AntivirusSecurityType antivirusSecurityType;
        String attackType = messageListItem.centerMessage.getAttackType();
        Intent intent = new Intent(this, AntivirusSecurityTypeActivity.class);
        if (AttackType.PORT_SCANNING.equals(attackType) || AttackType.INCOMING.equals(attackType) || AttackType.OUTGOING.equals(attackType)) {
            antivirusSecurityType = AntivirusSecurityType.INTRUSION_PREVENTION;
        } else {
            if (AttackType.ATTACK_DDOS.equals(attackType)) {
                antivirusSecurityType = AntivirusSecurityType.IOT_PROTECTION;
            }
            startActivity(intent);
        }
        intent.putExtra("ANTIVIRUS_SECURITY_TYPE", antivirusSecurityType);
        startActivity(intent);
    }

    private void p2(MessageListItem messageListItem) {
        String str;
        TMPMessageBean D = this.Q.D(messageListItem.centerMessage.getMessageId());
        if (!(D == null || D.getAutoInfantLoopContentV2() == null)) {
            AutoInfantLoopContentV2 autoInfantLoopContentV2 = D.getAutoInfantLoopContentV2();
            List<AutomationTaskBean> w10 = this.Q.w();
            if (autoInfantLoopContentV2.getExecutedTaskList().size() > 0) {
                List<AutomationTaskBean> y10 = k.y(autoInfantLoopContentV2.getExecutedTaskList(), w10);
                if (y10.size() > 0) {
                    z2(y10);
                    return;
                } else if (autoInfantLoopContentV2.getExecutedTaskList().size() != 1) {
                    str = getString(R.string.m6_message_center_automations_remove_hint);
                    C2(str);
                }
            }
        }
        str = getString(R.string.m6_message_center_automation_remove_hint);
        C2(str);
    }

    private void q2() {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, "homepage");
        R1("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    private void r2() {
        startActivity(new Intent(this, CameraSecurityActivity.class));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: com.tplink.apps.data.iot.client.model.base.IotClientBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: com.tplink.apps.data.iot.client.model.base.IotClientBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v18, resolved type: com.tplink.apps.data.iot.client.model.base.IotClientBean} */
    /* JADX WARNING: type inference failed for: r5v15 */
    /* JADX WARNING: type inference failed for: r5v17, types: [com.tplink.apps.data.iot.client.model.base.IotClientBean] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void s2(com.tplink.tpm5.component.network.message.bean.MessageListItem r5) {
        /*
            r4 = this;
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r4.Q
            com.tplink.tpm5.component.network.message.bean.CenterMessage r5 = r5.centerMessage
            java.lang.String r5 = r5.getMessageId()
            com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean r5 = r0.D(r5)
            if (r5 == 0) goto L_0x007d
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r0 = r5.getNewClientContentV2()
            if (r0 == 0) goto L_0x007d
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r5 = r5.getNewClientContentV2()
            java.lang.String r0 = r5.getMac()
            java.lang.String r1 = r5.getMac()
            com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r5 = r5.getModule()
            r2 = 0
            if (r5 != 0) goto L_0x005b
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L_0x006c
            com.tplink.tpm5.component.network.message.viewmodel.k r5 = r4.Q
            java.util.List r5 = r5.t()
            java.util.Iterator r5 = r5.iterator()
        L_0x0037:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x004e
            java.lang.Object r1 = r5.next()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r1 = (com.tplink.tpm5.component.network.client.repository.bo.ClientBean) r1
            java.lang.String r3 = r1.getMac()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0037
            goto L_0x004f
        L_0x004e:
            r1 = r2
        L_0x004f:
            if (r1 != 0) goto L_0x0058
            com.tplink.tpm5.component.network.message.viewmodel.k r5 = r4.Q
            com.tplink.apps.data.iot.client.model.base.IotClientBean r5 = r5.S(r0)
            r2 = r5
        L_0x0058:
            r5 = r2
            r2 = r1
            goto L_0x006d
        L_0x005b:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L_0x006c
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r4.Q
            java.lang.String r5 = r5.toString()
            com.tplink.apps.data.iot.client.model.base.IotClientBean r5 = r0.z(r1, r5)
            goto L_0x006d
        L_0x006c:
            r5 = r2
        L_0x006d:
            if (r2 == 0) goto L_0x0073
            com.tplink.tpm5.util.extensions.b.J(r4, r2)
            goto L_0x007d
        L_0x0073:
            if (r5 == 0) goto L_0x0079
            com.tplink.tpm5.util.extensions.b.K(r4, r5)
            goto L_0x007d
        L_0x0079:
            r5 = 0
            com.tplink.tpm5.util.extensions.b.I(r4, r5)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity.s2(com.tplink.tpm5.component.network.message.bean.MessageListItem):void");
    }

    private void t2() {
        startActivity(new Intent(this, DeviceListActivity.class));
    }

    private void u2(MessageListItem messageListItem) {
        TMPMessageBean D = this.Q.D(messageListItem.centerMessage.getMessageId());
        if (D != null && D.getIotClientAlertContentV2() != null) {
            IotClientAlertContentV2 iotClientAlertContentV2 = D.getIotClientAlertContentV2();
            IotClientBean z10 = this.Q.z(iotClientAlertContentV2.getIotClientId(), iotClientAlertContentV2.getModule().toString());
            if (z10 != null) {
                com.tplink.tpm5.util.extensions.b.K(this, z10);
            } else {
                C2(getString(R.string.m6_message_center_device_remove_hint));
            }
        }
    }

    private void v2(String str) {
        Intent intent = new Intent(this, MonthlyReportActivity.class);
        intent.putExtra("message_id", str);
        startActivity(intent);
    }

    private void w2(String str) {
        Intent intent = new Intent(this, TMMonthlyReportActivity.class);
        intent.putExtra(TMMonthlyReportActivity.f64511v2, 2);
        intent.putExtra(TMMonthlyReportActivity.f64510i2, str);
        startActivity(intent);
    }

    private void x2(MessageListItem messageListItem) {
        TMPMessageBean D = this.Q.D(messageListItem.centerMessage.getMessageId());
        if (D != null && D.getOwnerInsightContentV2() != null) {
            OwnerBean O = this.Q.O(D.getOwnerInsightContentV2().getOwnerId());
            if (O == null) {
                new b(this).m(R.string.message_center_profile_has_been_removed).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
                return;
            }
            Intent intent = new Intent(this, ParentControlTMInsightsHistoryActivity.class);
            intent.putExtra(ParentControlTMProfileSettingFragment.M4, O);
            startActivity(intent);
        }
    }

    private void z2(List<AutomationTaskBean> list) {
        Intent intent = new Intent(this, RepeatAutomationActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("repeat_task", (Serializable) list);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (k) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k.class);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0095, code lost:
        if (r2.Q.Y() != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a0, code lost:
        r2.Q.T(r3.centerMessage.getReportWeeklyRange());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d0, code lost:
        onPageReadOnly(r2.J.getRoot());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y2(com.tplink.tpm5.component.network.message.bean.MessageListItem r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x00e1
            com.tplink.tpm5.component.network.message.bean.CenterMessage r0 = r3.centerMessage
            if (r0 == 0) goto L_0x00e1
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r0.getMessageType()
            if (r0 == 0) goto L_0x00e1
            int[] r0 = com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity.a.f74179a
            com.tplink.tpm5.component.network.message.bean.CenterMessage r1 = r3.centerMessage
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = r1.getMessageType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x00de;
                case 2: goto L_0x00da;
                case 3: goto L_0x00be;
                case 4: goto L_0x0098;
                case 5: goto L_0x008f;
                case 6: goto L_0x0084;
                case 7: goto L_0x0084;
                case 8: goto L_0x0084;
                case 9: goto L_0x0084;
                case 10: goto L_0x0080;
                case 11: goto L_0x0074;
                case 12: goto L_0x0067;
                case 13: goto L_0x0052;
                case 14: goto L_0x0045;
                case 15: goto L_0x0040;
                case 16: goto L_0x003b;
                case 17: goto L_0x0036;
                case 18: goto L_0x0031;
                case 19: goto L_0x0024;
                case 20: goto L_0x001f;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x00e1
        L_0x001f:
            r2.q2()
            goto L_0x00e1
        L_0x0024:
            com.tplink.tpm5.component.network.message.bean.CenterMessage r3 = r3.centerMessage
            java.lang.String r3 = r3.getTaskId()
            if (r3 == 0) goto L_0x00e1
            com.tplink.tpm5.component.account.iac.g.F(r3)
            goto L_0x00e1
        L_0x0031:
            r2.t2()
            goto L_0x00e1
        L_0x0036:
            r2.r2()
            goto L_0x00e1
        L_0x003b:
            r2.p2(r3)
            goto L_0x00e1
        L_0x0040:
            r2.u2(r3)
            goto L_0x00e1
        L_0x0045:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.g0()
            if (r0 == 0) goto L_0x00d0
            r2.x2(r3)
            goto L_0x00e1
        L_0x0052:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.W()
            if (r0 == 0) goto L_0x00d0
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.b0()
            if (r0 == 0) goto L_0x00d0
            r2.o2(r3)
            goto L_0x00e1
        L_0x0067:
            com.tplink.tpm5.component.network.message.viewmodel.k r3 = r2.Q
            boolean r3 = r3.f0()
            if (r3 == 0) goto L_0x00d0
            r2.B2()
            goto L_0x00e1
        L_0x0074:
            com.tplink.tpm5.component.network.message.viewmodel.k r3 = r2.Q
            boolean r3 = r3.f0()
            if (r3 == 0) goto L_0x00d0
            r2.A2()
            goto L_0x00e1
        L_0x0080:
            com.tplink.tpm5.util.extensions.ExtensionsKt.w(r2)
            goto L_0x00e1
        L_0x0084:
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.tplink.tpm5.component.more.firmware.view.FirmwareActivity> r0 = com.tplink.tpm5.component.more.firmware.view.FirmwareActivity.class
            r3.<init>(r2, r0)
            r2.startActivity(r3)
            goto L_0x00e1
        L_0x008f:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.Y()
            if (r0 == 0) goto L_0x00d0
            goto L_0x00a0
        L_0x0098:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.Y()
            if (r0 == 0) goto L_0x00ac
        L_0x00a0:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            com.tplink.tpm5.component.network.message.bean.CenterMessage r3 = r3.centerMessage
            java.lang.String r3 = r3.getReportWeeklyRange()
            r0.T(r3)
            goto L_0x00e1
        L_0x00ac:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.d0()
            if (r0 == 0) goto L_0x00d0
            com.tplink.tpm5.component.network.message.bean.CenterMessage r3 = r3.centerMessage
            java.lang.String r3 = r3.getMessageId()
            r2.w2(r3)
            goto L_0x00e1
        L_0x00be:
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r2.Q
            boolean r0 = r0.d0()
            if (r0 == 0) goto L_0x00d0
            com.tplink.tpm5.component.network.message.bean.CenterMessage r3 = r3.centerMessage
            java.lang.String r3 = r3.getMessageId()
            r2.v2(r3)
            goto L_0x00e1
        L_0x00d0:
            T r3 = r2.J
            android.view.View r3 = r3.getRoot()
            r2.onPageReadOnly(r3)
            goto L_0x00e1
        L_0x00da:
            r2.s2(r3)
            goto L_0x00e1
        L_0x00de:
            r2.n2(r3)
        L_0x00e1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity.y2(com.tplink.tpm5.component.network.message.bean.MessageListItem):void");
    }
}
