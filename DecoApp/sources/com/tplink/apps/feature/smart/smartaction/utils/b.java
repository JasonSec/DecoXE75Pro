package com.tplink.apps.feature.smart.smartaction.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerTemperatureFunction;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.thermostat.TriggerHumidityFunction;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.SelectTriggerActionClientBean;
import com.tplink.apps.feature.smart.smartaction.c;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f42991a = 4;

    /* renamed from: b  reason: collision with root package name */
    private static final int f42992b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static final int f42993c = (Build.VERSION.SDK_INT >= 26 ? 4 : 1);

    /* renamed from: d  reason: collision with root package name */
    private static final int f42994d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f42995e = 7;

    /* renamed from: f  reason: collision with root package name */
    private static final int f42996f = 1;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42997a;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42997a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.TIME     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f42997a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.utils.b.a.<clinit>():void");
        }
    }

    private b() {
    }

    public static List<SimpleClientBean> a(List<String> list, List<SimpleClientBean> list2) {
        if (list2 != null && list2.size() > 0 && list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                s(list.get(i10), list2);
            }
        }
        return list2;
    }

    public static List<? extends IotClientBean> b(List<String> list, List<? extends IotClientBean> list2) {
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                t(list.get(i10), list2);
            }
        }
        return list2;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0069, code lost:
        if (r6.equals("off") == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x014c, code lost:
        r6 = ((com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail) r6).getNotificationFunction();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(android.content.Context r5, com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean r6) {
        /*
            java.lang.String r0 = ""
            if (r6 != 0) goto L_0x0005
            return r0
        L_0x0005:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = r6.getCategory()
            if (r1 != 0) goto L_0x000c
            return r0
        L_0x000c:
            java.lang.Object r6 = r6.getDetail()
            if (r6 != 0) goto L_0x0013
            return r0
        L_0x0013:
            int[] r2 = com.tplink.apps.feature.smart.smartaction.utils.b.a.f42997a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L_0x01ab
            r3 = 4
            if (r1 == r3) goto L_0x0191
            r4 = 6
            if (r1 == r4) goto L_0x016a
            r4 = 7
            if (r1 == r4) goto L_0x0148
            r4 = 0
            switch(r1) {
                case 9: goto L_0x00ff;
                case 10: goto L_0x00bc;
                case 11: goto L_0x002c;
                default: goto L_0x002b;
            }
        L_0x002b:
            return r0
        L_0x002c:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail
            if (r0 == 0) goto L_0x00b1
            com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail) r6
            java.lang.String r6 = r6.getHvac_mode()
            if (r6 == 0) goto L_0x00b1
            int r0 = r6.hashCode()
            r1 = -1
            switch(r0) {
                case 100241: goto L_0x006c;
                case 109935: goto L_0x0063;
                case 3059529: goto L_0x0058;
                case 3198448: goto L_0x004d;
                case 238800952: goto L_0x0042;
                default: goto L_0x0040;
            }
        L_0x0040:
            r2 = r1
            goto L_0x0076
        L_0x0042:
            java.lang.String r0 = "heat_cool"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x004b
            goto L_0x0040
        L_0x004b:
            r2 = r3
            goto L_0x0076
        L_0x004d:
            java.lang.String r0 = "heat"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0056
            goto L_0x0040
        L_0x0056:
            r2 = 3
            goto L_0x0076
        L_0x0058:
            java.lang.String r0 = "cool"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0061
            goto L_0x0040
        L_0x0061:
            r2 = 2
            goto L_0x0076
        L_0x0063:
            java.lang.String r0 = "off"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0076
            goto L_0x0040
        L_0x006c:
            java.lang.String r0 = "eco"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0075
            goto L_0x0040
        L_0x0075:
            r2 = r4
        L_0x0076:
            switch(r2) {
                case 0: goto L_0x00a6;
                case 1: goto L_0x009b;
                case 2: goto L_0x0090;
                case 3: goto L_0x0085;
                case 4: goto L_0x007a;
                default: goto L_0x0079;
            }
        L_0x0079:
            goto L_0x00b1
        L_0x007a:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_thermostat_mode_heat_cool
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x0085:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_thermostat_mode_heat
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x0090:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_thermostat_mode_cool
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x009b:
            int r6 = com.tplink.apps.design.c.k.common_off
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x00a6:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_thermostat_mode_eco
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x00b1:
            int r6 = com.tplink.apps.design.c.k.common_off
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r5 = r5.toUpperCase()
            return r5
        L_0x00bc:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LightDetail
            if (r0 == 0) goto L_0x00f8
            com.tplink.apps.data.iot.client.model.iotdetail.LightDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.LightDetail) r6
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r0 = r6.getOnOffFunction()
            if (r0 == 0) goto L_0x00d3
            java.lang.Boolean r0 = r0.is_on()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r2 = r4
        L_0x00d4:
            com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction r0 = r6.getDimingDegreeFunction()
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction r1 = r6.getColorTemperatureFunction()
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction r6 = r6.getColorFunction()
            if (r2 == 0) goto L_0x00ef
            if (r0 != 0) goto L_0x00e8
            if (r1 != 0) goto L_0x00e8
            if (r6 == 0) goto L_0x00ef
        L_0x00e8:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_smart_action_light_custom
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x00ef:
            if (r2 == 0) goto L_0x00f8
            int r6 = com.tplink.apps.design.c.k.common_turn_on
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x00f8:
            int r6 = com.tplink.apps.design.c.k.common_turn_off
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x00ff:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail
            if (r0 == 0) goto L_0x0141
            com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail) r6
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r0 = r6.getOnOffFunction()
            if (r0 == 0) goto L_0x0116
            java.lang.Boolean r0 = r0.is_on()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0116
            goto L_0x0117
        L_0x0116:
            r2 = r4
        L_0x0117:
            com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction r0 = r6.getDimingDegreeFunction()
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction r1 = r6.getColorTemperatureFunction()
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction r3 = r6.getColorFunction()
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction r6 = r6.getLightingEffectFunction()
            if (r2 == 0) goto L_0x0138
            if (r0 != 0) goto L_0x0131
            if (r1 != 0) goto L_0x0131
            if (r3 != 0) goto L_0x0131
            if (r6 == 0) goto L_0x0138
        L_0x0131:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_smart_action_light_custom
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x0138:
            if (r2 == 0) goto L_0x0141
            int r6 = com.tplink.apps.design.c.k.common_turn_on
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x0141:
            int r6 = com.tplink.apps.design.c.k.common_turn_off
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x0148:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail
            if (r0 == 0) goto L_0x0163
            com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail) r6
            com.tplink.apps.data.iot.client.model.iotfunction.notification.NotificationFunction r6 = r6.getNotificationFunction()
            if (r6 == 0) goto L_0x0163
            java.lang.String r0 = r6.getCustom_info()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0163
            java.lang.String r5 = r6.getCustom_info()
            return r5
        L_0x0163:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_notification
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x016a:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail
            if (r0 == 0) goto L_0x018a
            com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail) r6
            boolean r0 = r6.isEnable_priority()
            if (r0 == 0) goto L_0x018a
            boolean r6 = r6.isLowPriorityLevel()
            if (r6 == 0) goto L_0x0183
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_low_priority
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x0183:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_device_clients_ai_chose
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x018a:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_action_complete_network_device_no_priority
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x0191:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail
            if (r0 == 0) goto L_0x01a4
            com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail) r6
            boolean r6 = r6.is_on()
            if (r6 == 0) goto L_0x01a4
            int r6 = com.tplink.apps.design.c.k.common_turn_on
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x01a4:
            int r6 = com.tplink.apps.design.c.k.common_turn_off
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x01ab:
            boolean r0 = r6 instanceof com.tplink.apps.data.iot.client.model.iotdetail.LockDetail
            if (r0 == 0) goto L_0x01c6
            com.tplink.apps.data.iot.client.model.iotdetail.LockDetail r6 = (com.tplink.apps.data.iot.client.model.iotdetail.LockDetail) r6
            com.tplink.apps.data.iot.client.model.iotfunction.lock.LockStatusFunction r6 = r6.getLockStatusFunction()
            if (r6 == 0) goto L_0x01c6
            com.tplink.apps.data.iot.client.model.EnumIotLockStatus r6 = r6.getLock_status()
            com.tplink.apps.data.iot.client.model.EnumIotLockStatus r0 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.LOCKED
            if (r6 != r0) goto L_0x01c6
            int r6 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_complete_lock_locked
            java.lang.String r5 = r5.getString(r6)
            return r5
        L_0x01c6:
            int r6 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_lock_unlocked
            java.lang.String r5 = r5.getString(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.utils.b.c(android.content.Context, com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean):java.lang.String");
    }

    public static int d(List<TriggerActionClientBean> list) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        if (list.size() == 1) {
            return list.get(0).getSubcategory();
        }
        int subcategory = list.get(0).getSubcategory();
        for (int i10 = 0; i10 < list.size(); i10++) {
            subcategory |= list.get(i10).getSubcategory();
        }
        return subcategory;
    }

    private static String e(Context context, TriggerHumidityFunction triggerHumidityFunction) {
        StringBuilder sb2;
        double humidity_min = triggerHumidityFunction.getHumidity_min();
        double humidity_max = triggerHumidityFunction.getHumidity_max();
        if (humidity_min < humidity_max) {
            sb2 = new StringBuilder();
            sb2.append(humidity_min);
            sb2.append("%");
            sb2.append("<");
            sb2.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_humi));
            sb2.append("<");
        } else {
            sb2 = new StringBuilder();
            sb2.append(">");
            sb2.append(humidity_min);
            sb2.append("%");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_or));
            sb2.append(" <");
        }
        sb2.append(humidity_max);
        sb2.append("%");
        return sb2.toString();
    }

    public static int f(List<TriggerActionClientBean> list) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        if (list.size() == 1) {
            return list.get(0).getSubcategory();
        }
        int subcategory = list.get(0).getSubcategory();
        for (int i10 = 0; i10 < list.size(); i10++) {
            subcategory &= list.get(i10).getSubcategory();
        }
        return subcategory;
    }

    public static String g(int i10) {
        return i10 != 2 ? i10 != 3 ? "all_day" : "certain_time" : "period";
    }

    private static String h(Context context, TriggerTemperatureFunction triggerTemperatureFunction) {
        String str;
        StringBuilder sb2;
        StringBuilder sb3;
        double amb_temp_min = triggerTemperatureFunction.getAmb_temp_min();
        double amb_temp_max = triggerTemperatureFunction.getAmb_temp_max();
        String temp_scale = triggerTemperatureFunction.getTemp_scale();
        if (temp_scale == null || !temp_scale.equals("C")) {
            str = "°F";
            if (amb_temp_min < amb_temp_max) {
                sb3 = new StringBuilder();
            } else {
                sb2 = new StringBuilder();
                sb3.append(">");
                sb3.append(amb_temp_min);
                sb3.append(str);
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_or));
                sb3.append(" <");
                sb3.append(amb_temp_max);
                sb3.append(str);
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_detected));
                return sb3.toString();
            }
        } else {
            str = "°C";
            if (amb_temp_min < amb_temp_max) {
                sb3 = new StringBuilder();
            } else {
                sb2 = new StringBuilder();
                sb3.append(">");
                sb3.append(amb_temp_min);
                sb3.append(str);
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_or));
                sb3.append(" <");
                sb3.append(amb_temp_max);
                sb3.append(str);
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_detected));
                return sb3.toString();
            }
        }
        sb3.append(amb_temp_min);
        sb3.append(str);
        sb3.append("<");
        sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_temp));
        sb3.append("<");
        sb3.append(amb_temp_max);
        sb3.append(str);
        sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb3.append(context.getString(c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_detected));
        return sb3.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003b, code lost:
        return r6.getString(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0083, code lost:
        if (r7.is_on() != false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0085, code lost:
        r7 = com.tplink.apps.design.c.k.common_on;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0088, code lost:
        r7 = com.tplink.apps.design.c.k.common_off;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x009b, code lost:
        if (r7.is_on() != false) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00ca, code lost:
        if (r7.is_on() != false) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String i(android.content.Context r6, com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean r7) {
        /*
            java.lang.String r0 = ""
            if (r7 != 0) goto L_0x0005
            return r0
        L_0x0005:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = r7.getCategory()
            if (r1 != 0) goto L_0x000c
            return r0
        L_0x000c:
            java.lang.Object r7 = r7.getDetail()
            if (r7 != 0) goto L_0x0013
            return r0
        L_0x0013:
            int[] r2 = com.tplink.apps.feature.smart.smartaction.utils.b.a.f42997a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 0
            switch(r1) {
                case 1: goto L_0x01d9;
                case 2: goto L_0x01bf;
                case 3: goto L_0x00cd;
                case 4: goto L_0x00ba;
                case 5: goto L_0x00b6;
                case 6: goto L_0x009e;
                case 7: goto L_0x0020;
                case 8: goto L_0x0020;
                case 9: goto L_0x008b;
                case 10: goto L_0x0073;
                case 11: goto L_0x0021;
                default: goto L_0x0020;
            }
        L_0x0020:
            return r0
        L_0x0021:
            boolean r1 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerThermostatDetailBean
            if (r1 == 0) goto L_0x0072
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerThermostatDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerThermostatDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.thermostat.TriggerAwayHomeFunction r1 = r7.getTriggerAwayHomeFunction()
            if (r1 == 0) goto L_0x003c
            com.tplink.apps.data.iot.client.model.EnumIotThermostatAwayHomeMode r1 = r1.getAway_home_mode()
            com.tplink.apps.data.iot.client.model.EnumIotThermostatAwayHomeMode r4 = com.tplink.apps.data.iot.client.model.EnumIotThermostatAwayHomeMode.AWAY
            if (r1 != r4) goto L_0x003c
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_away_mode
        L_0x0037:
            java.lang.String r6 = r6.getString(r7)
            return r6
        L_0x003c:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerTemperatureFunction r1 = r7.getTriggerTemperatureFunction()
            if (r1 == 0) goto L_0x0057
            double r4 = r1.getAmb_temp_min()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x0052
            double r4 = r1.getAmb_temp_max()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0057
        L_0x0052:
            java.lang.String r6 = h(r6, r1)
            return r6
        L_0x0057:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.thermostat.TriggerHumidityFunction r7 = r7.getTriggerHumidityFunction()
            if (r7 == 0) goto L_0x0072
            double r4 = r7.getHumidity_min()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x006d
            double r4 = r7.getHumidity_max()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x0072
        L_0x006d:
            java.lang.String r6 = e(r6, r7)
            return r6
        L_0x0072:
            return r0
        L_0x0073:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean
            if (r0 == 0) goto L_0x0088
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction r7 = r7.getTriggerOnOffFunction()
            if (r7 == 0) goto L_0x0088
            boolean r7 = r7.is_on()
            if (r7 == 0) goto L_0x0088
        L_0x0085:
            int r7 = com.tplink.apps.design.c.k.common_on
            goto L_0x0037
        L_0x0088:
            int r7 = com.tplink.apps.design.c.k.common_off
            goto L_0x0037
        L_0x008b:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightStripDetailBean
            if (r0 == 0) goto L_0x0088
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightStripDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLightStripDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction r7 = r7.getTriggerOnOffFunction()
            if (r7 == 0) goto L_0x0088
            boolean r7 = r7.is_on()
            if (r7 == 0) goto L_0x0088
            goto L_0x0085
        L_0x009e:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerNetworkDeviceDetailBean
            if (r0 == 0) goto L_0x00b3
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerNetworkDeviceDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerNetworkDeviceDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.networkdevice.TriggerNetworkDeviceFunction r7 = r7.getTriggerNetworkDeviceFunction()
            if (r7 == 0) goto L_0x00b3
            boolean r7 = r7.isConnected()
            if (r7 == 0) goto L_0x00b3
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_connected
            goto L_0x0037
        L_0x00b3:
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_disconnected
            goto L_0x0037
        L_0x00b6:
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_smart_trigger_security_detected
            goto L_0x0037
        L_0x00ba:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSwitchDetailBean
            if (r0 == 0) goto L_0x0088
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSwitchDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSwitchDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction r7 = r7.getTriggerOnOffFunction()
            if (r7 == 0) goto L_0x0088
            boolean r7 = r7.is_on()
            if (r7 == 0) goto L_0x0088
            goto L_0x0085
        L_0x00cd:
            boolean r1 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean
            if (r1 == 0) goto L_0x01be
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerSensorDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerStandCIESensorFunction r1 = r7.getTriggerStandCIESensorFunction()
            if (r1 == 0) goto L_0x00eb
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getAlarm()
            if (r4 == 0) goto L_0x00eb
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getAlarm()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            if (r1 != r4) goto L_0x00eb
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_standard_detected
            goto L_0x0037
        L_0x00eb:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerMotionSensorFunction r1 = r7.getTriggerMotionSensorFunction()
            if (r1 == 0) goto L_0x0103
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getPresence()
            if (r4 == 0) goto L_0x0103
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getPresence()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.DETECT
            if (r1 != r4) goto L_0x0103
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_motion_detected
            goto L_0x0037
        L_0x0103:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerContactSensorFunction r1 = r7.getTriggerContactSensorFunction()
            if (r1 == 0) goto L_0x011b
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getOpen()
            if (r4 == 0) goto L_0x011b
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getOpen()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.OPEN
            if (r4 != r5) goto L_0x011b
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_open_detected
            goto L_0x0037
        L_0x011b:
            if (r1 == 0) goto L_0x012f
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getOpen()
            if (r4 == 0) goto L_0x012f
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getOpen()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.CLOSE
            if (r1 != r4) goto L_0x012f
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_close_detected
            goto L_0x0037
        L_0x012f:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerFireSensorFunction r1 = r7.getTriggerFireSensorFunction()
            if (r1 == 0) goto L_0x0147
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getFire()
            if (r4 == 0) goto L_0x0147
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getFire()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            if (r1 != r4) goto L_0x0147
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_fire_detected
            goto L_0x0037
        L_0x0147:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerWaterSensorFunction r1 = r7.getTriggerWaterSensorFunction()
            if (r1 == 0) goto L_0x015f
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getWater()
            if (r4 == 0) goto L_0x015f
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getWater()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            if (r1 != r4) goto L_0x015f
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_water_detected
            goto L_0x0037
        L_0x015f:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerBatterySensorFunction r1 = r7.getTriggerBatterySensorFunction()
            if (r1 == 0) goto L_0x0177
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getBattery()
            if (r4 == 0) goto L_0x0177
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getBattery()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r5 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.NORMAL
            if (r4 != r5) goto L_0x0177
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_normal_battery_detected
            goto L_0x0037
        L_0x0177:
            if (r1 == 0) goto L_0x018b
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getBattery()
            if (r4 == 0) goto L_0x018b
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getBattery()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.LOW
            if (r1 != r4) goto L_0x018b
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_low_battery_detected
            goto L_0x0037
        L_0x018b:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor.TriggerCOSmokeSensorFunction r1 = r7.getTriggerCOSmokeSensorFunction()
            if (r1 == 0) goto L_0x01a3
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = r1.getCo_smoke()
            if (r4 == 0) goto L_0x01a3
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r1 = r1.getCo_smoke()
            com.tplink.apps.data.iot.client.model.EnumIotSensorStatus r4 = com.tplink.apps.data.iot.client.model.EnumIotSensorStatus.ALL
            if (r1 != r4) goto L_0x01a3
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_sensor_co_smoke_detected
            goto L_0x0037
        L_0x01a3:
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerTemperatureFunction r7 = r7.getTriggerTemperatureFunction()
            if (r7 == 0) goto L_0x01be
            double r4 = r7.getAmb_temp_min()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x01b9
            double r4 = r7.getAmb_temp_max()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x01be
        L_0x01b9:
            java.lang.String r6 = h(r6, r7)
            return r6
        L_0x01be:
            return r0
        L_0x01bf:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerOccupancyTagDetailBean
            if (r0 == 0) goto L_0x01d5
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerOccupancyTagDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerOccupancyTagDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.occupancytag.TriggerOccupancyArrivalFunction r7 = r7.getTriggerOccupancyArrivalFunction()
            if (r7 == 0) goto L_0x01d5
            boolean r7 = r7.is_arrival()
            if (r7 == 0) goto L_0x01d5
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_iot_location_home
            goto L_0x0037
        L_0x01d5:
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_occupancy_away
            goto L_0x0037
        L_0x01d9:
            boolean r0 = r7 instanceof com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLockDetailBean
            if (r0 == 0) goto L_0x01f1
            com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLockDetailBean r7 = (com.tplink.apps.data.smartaction.model.automation.triggerdetail.TriggerLockDetailBean) r7
            com.tplink.apps.data.smartaction.model.automation.triggerfunction.lock.TriggerLockStatusFunction r7 = r7.getTriggerLockStatusFunction()
            if (r7 == 0) goto L_0x01f1
            com.tplink.apps.data.iot.client.model.EnumIotLockStatus r7 = r7.getLock_status()
            com.tplink.apps.data.iot.client.model.EnumIotLockStatus r0 = com.tplink.apps.data.iot.client.model.EnumIotLockStatus.LOCKED
            if (r7 != r0) goto L_0x01f1
            int r7 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_complete_lock_locked
            goto L_0x0037
        L_0x01f1:
            int r7 = com.tplink.apps.feature.smart.smartaction.c.f.mp_iot_m6_automation_add_new_task_trigger_complete_lock_unlocked
            goto L_0x0037
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.utils.b.i(android.content.Context, com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean):java.lang.String");
    }

    public static int j(List<TriggerActionClientBean> list) {
        if (list == null || list.size() == 0) {
            return 0;
        }
        if (list.size() == 1) {
            return list.get(0).getTrigger_type();
        }
        int trigger_type = list.get(0).getTrigger_type();
        for (int i10 = 0; i10 < list.size(); i10++) {
            trigger_type &= list.get(i10).getTrigger_type();
        }
        return trigger_type;
    }

    public static String k(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, r(i10));
        String displayName = instance.getDisplayName(7, f42994d, locale);
        return displayName == null ? "" : displayName;
    }

    public static String l(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, r(i10));
        String displayName = instance.getDisplayName(7, f42993c, locale);
        return displayName == null ? "" : displayName;
    }

    public static String m(Context context, int i10) {
        int currentTimeMillis = (int) ((System.currentTimeMillis() / 1000) / 86400);
        return currentTimeMillis == i10 ? context.getString(c.k.common_today).toUpperCase(Locale.getDefault()) : currentTimeMillis - i10 == 1 ? context.getString(c.k.common_yesterday).toUpperCase(Locale.getDefault()) : new SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(Long.valueOf(((long) i10) * 86400 * 1000));
    }

    public static String n(int i10) {
        String str;
        String str2;
        StringBuilder sb2;
        Date date = new Date(((long) i10) * 1000);
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i11 = instance.get(11);
        int i12 = instance.get(12);
        if (i11 >= 12) {
            i11 -= 12;
            str = "PM";
        } else {
            str = "AM";
        }
        if (i12 < 10) {
            sb2 = new StringBuilder();
            str2 = "0";
        } else {
            sb2 = new StringBuilder();
            str2 = "";
        }
        sb2.append(str2);
        sb2.append(i12);
        return i11 + ":" + sb2.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    public static int o(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.equals("certain_time")) {
            return 3;
        }
        return str.equals("period") ? 2 : 1;
    }

    public static String p(int i10) {
        String str;
        String str2;
        StringBuilder sb2;
        int i11 = i10 / 3600;
        int i12 = (i10 - (i11 * 3600)) / 60;
        if (i11 >= 12) {
            i11 -= 12;
            str = "PM";
        } else {
            str = "AM";
        }
        if (i12 < 10) {
            sb2 = new StringBuilder();
            str2 = "0";
        } else {
            sb2 = new StringBuilder();
            str2 = "";
        }
        sb2.append(str2);
        sb2.append(i12);
        return i11 + ":" + sb2.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    public static String q(Context context, int i10) {
        if (i10 == 0) {
            return "";
        }
        if (i10 == 62) {
            return context.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekday);
        }
        if (i10 == 65) {
            return context.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekend);
        }
        if (i10 == 127) {
            return context.getString(c.f.mp_iot_smart_device_schedule_repeat_everyday);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((i10 & 1) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_sun));
        }
        if ((i10 & 2) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_mon));
        }
        if ((i10 & 4) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_tue));
        }
        if ((i10 & 8) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_wed));
        }
        if ((i10 & 16) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_thu));
        }
        if ((i10 & 32) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_fri));
        }
        if ((i10 & 64) > 0) {
            if (sb2.length() != 0) {
                sb2.append(", ");
            }
            sb2.append(context.getString(c.f.mp_iot_family_care_weekdays_sat));
        }
        return context.getString(c.f.mp_iot_common_every_week_day, new Object[]{sb2.toString()});
    }

    public static int r(int i10) {
        int i11 = i10 + 1;
        return i11 > 7 ? i11 - 7 : i11;
    }

    private static void s(String str, List<SimpleClientBean> list) {
        if (str != null && list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10) != null && str.equals(list.get(i10).getMac())) {
                    list.remove(i10);
                }
            }
        }
    }

    private static void t(String str, List<? extends IotClientBean> list) {
        if (str != null && list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10) != null && str.equals(((IotClientBean) list.get(i10)).getIot_client_id())) {
                    list.remove(i10);
                }
            }
        }
    }

    public static int u(SelectTriggerActionClientBean selectTriggerActionClientBean) {
        EnumIotCategoryType category = selectTriggerActionClientBean.getCategory();
        int subcategory = selectTriggerActionClientBean.getSubcategory();
        boolean isOnlineIoTDevice = selectTriggerActionClientBean.isOnlineIoTDevice();
        if (category == null) {
            return isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_list_light : c.b.mp_iot_svg_network_list_light_offline;
        }
        int i10 = a.f42997a[selectTriggerActionClientBean.getCategory().ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 6 ? i10 != 9 ? i10 != 11 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_list_light : c.b.mp_iot_svg_network_list_light_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_thermostat : c.b.mp_iot_svg_network_thermostat_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_list_light_strip : c.b.mp_iot_svg_network_list_light_strip_offline : b7.a.d(selectTriggerActionClientBean.getDevice_type(), selectTriggerActionClientBean.isOnlineNetworkDevice()) : (subcategory & 4) > 0 ? isOnlineIoTDevice ? c.b.mp_iot_svg_network_smart_plug : c.b.mp_iot_svg_network_smart_plug_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_smart_switch : c.b.mp_iot_svg_network_list_smart_switch_offline : (subcategory & 1) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_common_sensor : c.b.mp_iot_svg_network_list_common_sensor_offline : (subcategory & 2) > 0 ? isOnlineIoTDevice ? c.b.mp_iot_svg_network_motion_detector : c.b.mp_iot_svg_network_motion_detector_offline : (subcategory & 4) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_contact_sensor : c.b.mp_iot_svg_network_contact_sensor_offline : (subcategory & 8) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_fire_sensor : c.b.mp_iot_svg_network_fire_sensor_offline : (subcategory & 16) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_water_sensor : c.b.mp_iot_svg_network_water_sensor_offline : (subcategory & 32) > 0 ? isOnlineIoTDevice ? c.b.mp_iot_svg_network_smoke_detector : c.b.mp_iot_svg_network_smoke_detector_offline : (subcategory & 64) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_cosmoke_sensor : c.b.mp_iot_svg_network_cosmoke_sensor_offline : (subcategory & 256) > 0 ? isOnlineIoTDevice ? c.b.mp_iot_svg_network_thermostats_1 : c.b.mp_iot_svg_network_thermostats_1_offline : (subcategory & 512) > 0 ? isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_cosmoke_sensor : c.b.mp_iot_svg_network_cosmoke_sensor_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_common_sensor : c.b.mp_iot_svg_network_list_common_sensor_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_occupancy_tag : c.b.mp_iot_svg_network_list_occupancy_tag_offline : isOnlineIoTDevice ? c.C0344c.mp_iot_svg_network_lock : c.b.mp_iot_svg_network_list_lock_offline;
    }

    public static int v(EnumIotCategoryType enumIotCategoryType) {
        switch (a.f42997a[enumIotCategoryType.ordinal()]) {
            case 1:
                return c.C0344c.mp_iot_svg_iot_smart_lock;
            case 2:
                return c.b.mp_iot_svg_iot_automation_occupancy_tag;
            case 3:
                return c.C0344c.mp_iot_svg_iot_smart_contact_sensor;
            case 4:
                return c.C0344c.mp_iot_svg_iot_smart_plug;
            case 5:
                return c.b.mp_iot_svg_iot_smart_security;
            case 6:
                return c.b.mp_iot_svg_iot_smart_network_device;
            case 7:
                return c.b.mp_iot_svg_iot_smart_notification;
            case 8:
                return c.C0344c.mp_iot_svg_iot_smart_time;
            case 9:
                return c.C0344c.mp_iot_svg_iot_smart_light_strip;
            default:
                return c.C0344c.mp_iot_svg_iot_smart_light;
        }
    }

    public static int w(EnumIotCategoryType enumIotCategoryType) {
        switch (a.f42997a[enumIotCategoryType.ordinal()]) {
            case 1:
                return c.C0344c.mp_iot_svg_iot_smart_lock;
            case 2:
                return c.b.mp_iot_svg_iot_automation_occupancy_tag;
            case 3:
                return c.C0344c.mp_iot_svg_iot_smart_contact_sensor;
            case 4:
                return c.C0344c.mp_iot_svg_iot_smart_plug;
            case 5:
                return c.b.mp_iot_svg_iot_smart_security;
            case 6:
                return c.b.mp_iot_svg_iot_smart_network_device;
            case 7:
                return c.b.mp_iot_svg_iot_smart_notification;
            case 8:
                return c.C0344c.mp_iot_svg_iot_smart_time;
            case 9:
                return c.C0344c.mp_iot_svg_iot_smart_light_strip;
            default:
                return c.C0344c.mp_iot_svg_iot_smart_light;
        }
    }

    public static String x(Context context, EnumIotCategoryType enumIotCategoryType) {
        int i10;
        switch (a.f42997a[enumIotCategoryType.ordinal()]) {
            case 1:
                i10 = c.f.mp_iot_m6_automation_device_type_lock;
                break;
            case 2:
                i10 = c.f.mp_iot_m6_automation_device_type_occupancy;
                break;
            case 3:
                i10 = c.f.mp_iot_iot_profile_sensors;
                break;
            case 4:
                i10 = c.f.mp_iot_m6_automation_device_type_switch;
                break;
            case 5:
                i10 = c.k.common_security;
                break;
            case 6:
                i10 = c.f.mp_iot_m6_automation_device_type_network_device;
                break;
            case 7:
                i10 = c.f.mp_iot_m6_automation_add_new_task_action_complete_notification_custom;
                break;
            case 8:
                i10 = c.f.mp_iot_sub_page_iot_switch_usage_time;
                break;
            case 9:
                i10 = c.f.mp_iot_iot_light_strips;
                break;
            case 11:
                i10 = c.f.mp_iot_m6_automation_device_type_thermostat;
                break;
            default:
                i10 = c.f.mp_iot_m6_automation_device_type_light;
                break;
        }
        return context.getString(i10);
    }
}
