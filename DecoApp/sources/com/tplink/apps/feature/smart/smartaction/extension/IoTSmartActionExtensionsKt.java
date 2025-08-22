package com.tplink.apps.feature.smart.smartaction.extension;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Pair;
import android.widget.CheckBox;
import androidx.annotation.RequiresPermission;
import b7.a;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.utils.b;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p9.t;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001aL\u0010\u000e\u001a\u00020\u0001*\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t\u001a9\u0010\u0013\u001a\u00020\u0001*\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001a\u0010\u0018\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016*\u00020\u0015\u001aX\u0010\u001d\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0002\u001a\u001c\u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016*\u00020\u0000H\u0002\u001a\u001c\u0010#\u001a\u00020\"*\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 \u001a\u0014\u0010&\u001a\u00020\"*\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020$\u001a%\u0010)\u001a\u00020\"*\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*\u001a%\u0010,\u001a\u00020\"*\u00020+2\b\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b,\u0010-\u001a\u000e\u0010/\u001a\u0004\u0018\u00010\u0005*\u00020.H\u0007\u001a\n\u00101\u001a\u00020\t*\u000200\u001a\u0012\u00104\u001a\u00020\"*\u0002022\u0006\u00103\u001a\u00020.\u001a\u001c\u00107\u001a\u00020\"*\u0002052\u0006\u00103\u001a\u00020.2\u0006\u00106\u001a\u00020\u0017H\u0002¨\u00068"}, d2 = {"Lcom/tplink/apps/data/iot/client/model/network/SimpleClientBean;", "Lcom/tplink/apps/data/smartaction/model/automation/ClientSimpleModel;", "e", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "", "", "cameraBlockList", "", "blockMap", "", "isGuestNetworkAccess", "isWhiteListMode", "isWiredConnected", "supportSpeedLimit", "f", "mac", "block", "cameraClock", "isSpeedLimitSupport", "a", "(Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/smartaction/model/automation/ClientSimpleModel;", "Lcom/tplink/apps/data/iot/client/model/network/SimpleLinkedDeviceBean;", "Landroid/util/Pair;", "", "d", "clientBlockMap", "isOnline", "interfaceType", "isIotClient", "j", "c", "iconRes", "Lcom/tplink/design/list/TPListItemView;", "itemView", "Lkotlin/d1;", "k", "Lcom/tplink/design/list/e;", "holder", "l", "linkIconRes", "linkTextRes", "n", "(Lcom/tplink/design/list/e;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lcom/tplink/design/list/TPTwoLineItemView;", "m", "(Lcom/tplink/design/list/TPTwoLineItemView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/content/Context;", "g", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTaskBean;", "b", "Lp9/t;", "context", "i", "Landroid/widget/CheckBox;", "contentStrRes", "h", "smartaction_release"}, k = 2, mv = {1, 7, 1})
public final class IoTSmartActionExtensionsKt {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r3.getLinked_device_info();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel a(com.tplink.apps.data.iot.client.model.base.IotClientBean r3, java.lang.String r4, boolean r5, java.lang.Boolean r6, java.lang.Boolean r7) {
        /*
            boolean r0 = r3.isOnline()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean r0 = r3.getLinked_device_info()
            if (r0 == 0) goto L_0x0012
            android.util.Pair r0 = d(r0)
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r2)
            if (r7 == 0) goto L_0x0023
            boolean r3 = r3.isSpeedLimited()
            if (r3 == 0) goto L_0x0023
            r3 = 1
            goto L_0x0024
        L_0x0023:
            r3 = 0
        L_0x0024:
            com.tplink.apps.architecture.lifecycle.a$e r7 = com.tplink.apps.architecture.lifecycle.a.h()
            if (r7 == 0) goto L_0x0039
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Integer r3 = r7.e(r5, r6, r2, r3)
            goto L_0x003a
        L_0x0039:
            r3 = r1
        L_0x003a:
            com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel r5 = new com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel
            if (r0 == 0) goto L_0x0043
            java.lang.Object r6 = r0.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L_0x0044
        L_0x0043:
            r6 = r1
        L_0x0044:
            if (r0 == 0) goto L_0x004b
            java.lang.Object r7 = r0.second
            r1 = r7
            java.lang.Integer r1 = (java.lang.Integer) r1
        L_0x004b:
            r5.<init>(r4, r3, r6, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt.a(com.tplink.apps.data.iot.client.model.base.IotClientBean, java.lang.String, boolean, java.lang.Boolean, java.lang.Boolean):com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel");
    }

    public static final boolean b(@NotNull AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "<this>");
        List<AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        f0.o(trigger_list, "this.trigger_list");
        if (!(!trigger_list.isEmpty()) && b.o(automationTaskBean.getTask_mode()) == 3) {
            return automationTaskBean.getAction_list().size() == 1 && automationTaskBean.getAction_list().get(0).getIot_client_list().size() == 1 && f0.g(automationTaskBean.getSubType(), "schedule");
        }
        return false;
    }

    private static final Pair<Integer, Integer> c(SimpleClientBean simpleClientBean) {
        Integer num;
        int g10;
        List<EnumIoTClientConnectionType> connectionType = simpleClientBean.getConnectionType();
        Integer num2 = null;
        if (connectionType != null) {
            if (connectionType.contains(EnumIoTClientConnectionType.PLC)) {
                num2 = Integer.valueOf(c.k.common_plc);
                g10 = c.b.mp_iot_svg_connection_plc;
            } else if (connectionType.contains(EnumIoTClientConnectionType.WIRED)) {
                num2 = Integer.valueOf(c.k.common_ethernet);
                g10 = c.b.mp_iot_svg_cable;
            } else if (connectionType.contains(EnumIoTClientConnectionType.BAND2_4) || connectionType.contains(EnumIoTClientConnectionType.BAND5) || connectionType.contains(EnumIoTClientConnectionType.BAND5_1) || connectionType.contains(EnumIoTClientConnectionType.BAND5_2) || connectionType.contains(EnumIoTClientConnectionType.BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND5) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND5_BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND5_BAND6)) {
                int prioritySignal = simpleClientBean.getPrioritySignal();
                if (prioritySignal > 0) {
                    g10 = a.g(prioritySignal);
                }
            } else if (connectionType.contains(EnumIoTClientConnectionType.ZIGBEE)) {
                num2 = Integer.valueOf(c.f.mp_iot_sub_page_iot_detail_connect_type_zigbee);
                g10 = c.b.mp_iot_svg_zigbee;
            }
            Integer num3 = num2;
            num2 = Integer.valueOf(g10);
            num = num3;
            return new Pair<>(num2, num);
        }
        num = null;
        return new Pair<>(num2, num);
    }

    @NotNull
    public static final Pair<Integer, Integer> d(@NotNull SimpleLinkedDeviceBean simpleLinkedDeviceBean) {
        Integer num;
        int g10;
        f0.p(simpleLinkedDeviceBean, "<this>");
        List<EnumIoTClientConnectionType> connectionType = simpleLinkedDeviceBean.getConnectionType();
        Integer num2 = null;
        if (connectionType != null) {
            if (connectionType.contains(EnumIoTClientConnectionType.PLC)) {
                num2 = Integer.valueOf(c.k.common_plc);
                g10 = c.b.mp_iot_svg_connection_plc;
            } else if (connectionType.contains(EnumIoTClientConnectionType.WIRED)) {
                num2 = Integer.valueOf(c.k.common_ethernet);
                g10 = c.b.mp_iot_svg_cable;
            } else if (connectionType.contains(EnumIoTClientConnectionType.BAND2_4) || connectionType.contains(EnumIoTClientConnectionType.BAND5) || connectionType.contains(EnumIoTClientConnectionType.BAND5_1) || connectionType.contains(EnumIoTClientConnectionType.BAND5_2) || connectionType.contains(EnumIoTClientConnectionType.BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND5) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND5_BAND6) || connectionType.contains(EnumIoTClientConnectionType.BAND2_BAND5_BAND6)) {
                int prioritySignal = simpleLinkedDeviceBean.getPrioritySignal();
                if (prioritySignal > 0) {
                    g10 = a.g(prioritySignal);
                }
            } else if (connectionType.contains(EnumIoTClientConnectionType.ZIGBEE)) {
                num2 = Integer.valueOf(c.f.mp_iot_sub_page_iot_detail_connect_type_zigbee);
                g10 = c.b.mp_iot_svg_zigbee;
            }
            Integer num3 = num2;
            num2 = Integer.valueOf(g10);
            num = num3;
            return new Pair<>(num2, num);
        }
        num = null;
        return new Pair<>(num2, num);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel e(@org.jetbrains.annotations.NotNull com.tplink.apps.data.iot.client.model.network.SimpleClientBean r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r7, r0)
            boolean r0 = r7.isOnline()
            r1 = 0
            if (r0 == 0) goto L_0x0011
            android.util.Pair r0 = c(r7)
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            com.tplink.apps.architecture.lifecycle.a$e r2 = com.tplink.apps.architecture.lifecycle.a.h()
            if (r2 == 0) goto L_0x003d
            boolean r3 = r7.isBlock()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r4 = r7.isCameraBlock()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r5 = r7.isPriority()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r6 = r7.isSpeedLimit()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Integer r2 = r2.e(r3, r4, r5, r6)
            goto L_0x003e
        L_0x003d:
            r2 = r1
        L_0x003e:
            com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel r3 = new com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel
            java.lang.String r7 = r7.getMac()
            if (r0 == 0) goto L_0x004b
            java.lang.Object r4 = r0.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L_0x004c
        L_0x004b:
            r4 = r1
        L_0x004c:
            if (r0 == 0) goto L_0x0053
            java.lang.Object r0 = r0.second
            r1 = r0
            java.lang.Integer r1 = (java.lang.Integer) r1
        L_0x0053:
            r3.<init>(r7, r2, r4, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt.e(com.tplink.apps.data.iot.client.model.network.SimpleClientBean):com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel");
    }

    @NotNull
    public static final ClientSimpleModel f(@NotNull IotClientBean iotClientBean, @NotNull List<String> list, @NotNull Map<String, ? extends SimpleClientBean> map, boolean z10, boolean z11, boolean z12, boolean z13) {
        f0.p(iotClientBean, "<this>");
        f0.p(list, "cameraBlockList");
        f0.p(map, "blockMap");
        String mac = iotClientBean.getMac();
        return a(iotClientBean, mac, j(map, mac, iotClientBean.isOnline(), z10, z11, z12, iotClientBean.getInterfaceType(), true), Boolean.valueOf(list.contains(mac)), Boolean.valueOf(z13));
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Nullable
    public static final String g(@NotNull Context context) {
        f0.p(context, "<this>");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        f0.n(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        if (connectionInfo == null) {
            return null;
        }
        int ipAddress = connectionInfo.getIpAddress();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ipAddress & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 8) & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 16) & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 24) & 255);
        return sb2.toString();
    }

    private static final void h(CheckBox checkBox, Context context, int i10) {
        g.g(checkBox).g().r(new IoTSmartActionExtensionsKt$initAccessibilityFeature$1(context, i10)).f(new IoTSmartActionExtensionsKt$initAccessibilityFeature$2(checkBox)).o(IoTSmartActionExtensionsKt$initAccessibilityFeature$3.f42579a).setCheckable(false);
    }

    public static final void i(@NotNull t tVar, @NotNull Context context) {
        f0.p(tVar, "<this>");
        f0.p(context, "context");
        CheckBox checkBox = tVar.f51528e;
        f0.o(checkBox, "this.workdayEditSundayCb");
        h(checkBox, context, c.k.parent_control_time_control_sunday);
        CheckBox checkBox2 = tVar.f51526c;
        f0.o(checkBox2, "this.workdayEditMondayCb");
        h(checkBox2, context, c.k.parent_control_time_control_monday);
        CheckBox checkBox3 = tVar.f51530g;
        f0.o(checkBox3, "this.workdayEditTuesdayCb");
        h(checkBox3, context, c.k.parent_control_time_control_tuesday);
        CheckBox checkBox4 = tVar.f51531h;
        f0.o(checkBox4, "this.workdayEditWednesdayCb");
        h(checkBox4, context, c.k.parent_control_time_control_wednesday);
        CheckBox checkBox5 = tVar.f51529f;
        f0.o(checkBox5, "this.workdayEditThursdayCb");
        h(checkBox5, context, c.k.parent_control_time_control_thursday);
        CheckBox checkBox6 = tVar.f51525b;
        f0.o(checkBox6, "this.workdayEditFridayCb");
        h(checkBox6, context, c.k.parent_control_time_control_friday);
        CheckBox checkBox7 = tVar.f51527d;
        f0.o(checkBox7, "this.workdayEditSaturdayCb");
        h(checkBox7, context, c.k.parent_control_time_control_saturday);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if ((r3 == null || r3.length() == 0) != false) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean j(java.util.Map<java.lang.String, ? extends com.tplink.apps.data.iot.client.model.network.SimpleClientBean> r2, java.lang.String r3, boolean r4, boolean r5, boolean r6, boolean r7, java.lang.String r8, boolean r9) {
        /*
            java.lang.Object r2 = r2.get(r3)
            com.tplink.apps.data.iot.client.model.network.SimpleClientBean r2 = (com.tplink.apps.data.iot.client.model.network.SimpleClientBean) r2
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L_0x0019
            if (r3 == 0) goto L_0x0015
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r3 = r1
            goto L_0x0016
        L_0x0015:
            r3 = r0
        L_0x0016:
            if (r3 == 0) goto L_0x0019
            goto L_0x0030
        L_0x0019:
            if (r6 == 0) goto L_0x002d
            if (r4 == 0) goto L_0x001f
            if (r7 != 0) goto L_0x0030
        L_0x001f:
            java.lang.String r3 = "guest"
            boolean r3 = kotlin.jvm.internal.f0.g(r8, r3)
            if (r3 == 0) goto L_0x002a
            if (r5 == 0) goto L_0x002a
            goto L_0x0030
        L_0x002a:
            if (r2 != 0) goto L_0x0030
            goto L_0x0031
        L_0x002d:
            if (r2 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt.j(java.util.Map, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean):boolean");
    }

    public static final void k(@Nullable ClientSimpleModel clientSimpleModel, int i10, @NotNull TPListItemView tPListItemView) {
        f0.p(tPListItemView, "itemView");
        tPListItemView.setStartIcon(i10);
        if ((clientSimpleModel != null ? clientSimpleModel.getIconMarkRes() : null) != null) {
            Context context = tPListItemView.getContext();
            Integer iconMarkRes = clientSimpleModel.getIconMarkRes();
            f0.m(iconMarkRes);
            tPListItemView.setStartIcon((Drawable) new tb.a(tPListItemView.getStartIcon().getDrawable(), e.a.b(context, iconMarkRes.intValue()), com.tplink.libtputility.platform.a.b(tPListItemView.getContext(), 24.0f)));
        }
    }

    public static final void l(@Nullable ClientSimpleModel clientSimpleModel, @NotNull e eVar) {
        f0.p(eVar, "holder");
        eVar.T().getTag().setVisibility(8);
        eVar.T().getEndIcon().setVisibility(8);
        eVar.T().setTagText((String) null);
        if (clientSimpleModel != null) {
            n(eVar, clientSimpleModel.getLinkIconRes(), clientSimpleModel.getLinkTextRes());
        }
    }

    public static final void m(@NotNull TPTwoLineItemView tPTwoLineItemView, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(tPTwoLineItemView, "<this>");
        if (num != null && num2 != null) {
            tPTwoLineItemView.getTag().setVisibility(0);
            tPTwoLineItemView.setTagText(num2.intValue());
            tPTwoLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(num.intValue(), 0, 0, 0);
        } else if (num != null) {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(num.intValue());
        }
    }

    public static final void n(@NotNull e eVar, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(eVar, "<this>");
        m(eVar.T(), num, num2);
    }
}
