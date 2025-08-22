package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LockDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.OccupancyTagDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SensorDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightStripDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLockDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerNetworkDeviceDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerOccupancyTagDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSecurityDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSwitchDetailBean;
import com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerThermostatDetailBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickListResult;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import java.util.List;

public class AutomationTransformUtils {

    /* renamed from: com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils.AnonymousClass1.<clinit>():void");
        }
    }

    private static Object transformActionDetail(i iVar, EnumIotCategoryType enumIotCategoryType) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (enumIotCategoryType != null) {
                switch (AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType[enumIotCategoryType.ordinal()]) {
                    case 1:
                        return new LightStripDetail((i) t10);
                    case 2:
                        return new LightDetail((i) t10);
                    case 3:
                        return new LockDetail((i) t10);
                    case 4:
                        return new SwitchDetail((i) t10);
                    case 5:
                        return new OccupancyTagDetail((i) t10);
                    case 6:
                        return new SensorDetail((i) t10);
                    case 7:
                        return new ThermostatDetail((i) t10);
                    case 8:
                        return new NetworkDeviceActionDetail(t10);
                    case 9:
                        return new NotificationActionDetail(t10);
                }
            }
        }
        return null;
    }

    public static AutomationListResult transformAutomationList(AutomationListResult automationListResult) {
        if (automationListResult == null) {
            return null;
        }
        AutomationListResult automationListResult2 = new AutomationListResult(automationListResult.getResultCode(), automationListResult.getTaskCountMax(), automationListResult.getTriggerCountMax(), automationListResult.getActionCountMax(), automationListResult.getTaskList());
        List<AutomationTaskBean> taskList = automationListResult2.getTaskList();
        if (taskList != null && taskList.size() > 0) {
            for (int i10 = 0; i10 < taskList.size(); i10++) {
                transformAutomationTask(taskList.get(i10));
            }
        }
        return automationListResult2;
    }

    public static AutomationTaskBean transformAutomationTask(AutomationTaskBean automationTaskBean) {
        if (automationTaskBean == null) {
            return null;
        }
        List<AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        if (trigger_list != null && trigger_list.size() > 0) {
            for (int i10 = 0; i10 < trigger_list.size(); i10++) {
                AutomationTriggerBean automationTriggerBean = trigger_list.get(i10);
                automationTriggerBean.setDetail(transformTriggerDetail(automationTriggerBean.getJsonDetail(), automationTriggerBean.getCategory()));
                automationTriggerBean.setJsonDetail((i) null);
            }
        }
        List<OneClickActionBean> action_list = automationTaskBean.getAction_list();
        if (action_list != null && action_list.size() > 0) {
            for (int i11 = 0; i11 < action_list.size(); i11++) {
                OneClickActionBean oneClickActionBean = action_list.get(i11);
                oneClickActionBean.setDetail(transformActionDetail(oneClickActionBean.getJsonDetail(), oneClickActionBean.getCategory()));
                oneClickActionBean.setJsonDetail((i) null);
            }
        }
        return automationTaskBean;
    }

    public static OneClickSceneBean transformOneClickScene(OneClickSceneBean oneClickSceneBean) {
        if (oneClickSceneBean == null) {
            return null;
        }
        List<OneClickActionBean> action_list = oneClickSceneBean.getAction_list();
        if (action_list != null && action_list.size() > 0) {
            for (int i10 = 0; i10 < action_list.size(); i10++) {
                OneClickActionBean oneClickActionBean = action_list.get(i10);
                oneClickActionBean.setDetail(transformActionDetail(oneClickActionBean.getJsonDetail(), oneClickActionBean.getCategory()));
                oneClickActionBean.setJsonDetail((i) null);
            }
        }
        return oneClickSceneBean;
    }

    public static OneClickListResult transformShortcutList(OneClickListResult oneClickListResult) {
        if (oneClickListResult == null) {
            return null;
        }
        OneClickListResult oneClickListResult2 = new OneClickListResult(oneClickListResult.getSceneCountMax(), oneClickListResult.getAlexaSceneCountMax(), oneClickListResult.getActionCountMax(), oneClickListResult.getSceneList(), oneClickListResult.isIpv6ClientSupport());
        List<OneClickSceneBean> sceneList = oneClickListResult2.getSceneList();
        if (sceneList != null && !sceneList.isEmpty()) {
            for (int i10 = 0; i10 < sceneList.size(); i10++) {
                transformOneClickScene(sceneList.get(i10));
            }
        }
        return oneClickListResult2;
    }

    private static Object transformTriggerDetail(i iVar, EnumIotCategoryType enumIotCategoryType) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (enumIotCategoryType != null) {
                switch (AnonymousClass1.$SwitchMap$com$tplink$tpm5$component$smart$client$repository$bo$EnumIotCategoryType[enumIotCategoryType.ordinal()]) {
                    case 1:
                        return new TriggerLightStripDetailBean(t10);
                    case 2:
                        return new TriggerLightDetailBean(t10);
                    case 3:
                        return new TriggerLockDetailBean(t10);
                    case 4:
                        return new TriggerSwitchDetailBean(t10);
                    case 5:
                        return new TriggerOccupancyTagDetailBean(t10);
                    case 6:
                        return new TriggerSensorDetailBean(t10);
                    case 7:
                        return new TriggerThermostatDetailBean(t10);
                    case 8:
                        return new TriggerNetworkDeviceDetailBean(t10);
                    case 10:
                        return new TriggerSecurityDetailBean(t10);
                }
            }
        }
        return null;
    }
}
