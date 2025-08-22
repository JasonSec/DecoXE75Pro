package com.tplink.apps.data.tss.model;

import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b,\b\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/tplink/apps/data/tss/model/TssDeviceType;", "", "", "deviceType", "Ljava/lang/String;", "getDeviceType", "()Ljava/lang/String;", "brandType", "getBrandType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Companion", "a", "TSS_DEVICE_TYPE_DEFAULT", "HOME_WIFI_SYSTEM", "WIRELESS_ROUTER", "RANGE_EXTENDER", "X_DSL_MODEM_ROUTER", "LTE_GATEWAY", "CABLE_MODEM_ROUTER", "PON", "POWER_LINE", "ISP_MESH", "DESKTOP_AP", "MI_FI", "SMART_IP_CAMERA", "SMART_TAPO_BULB", "SMART_TAPO_PLUG", "SMART_TAPO_SWITCH", "SMART_TAPO_ENERGY", "SMART_TAPO_SENSOR", "SMART_TAPO_HUB", "SMART_TAPO_ROBOVAC", "SMART_TAPO_DOORBELL", "SMART_TAPO_CHIME", "SMART_TAPO_REMOTE", "SMART_TAPO_LOCK", "SMART_KASA_BULB", "SMART_KASA_PLUG", "SMART_KASA_SWITCH", "SMART_KASA_HUB", "SMART_KASA_ENERGY", "IOT_KASA_CAMERA", "IOT_KASA_HUB", "IOT_KASA_BULB", "IOT_KASA_PLUGSWITCH", "tss_release"}, k = 1, mv = {1, 7, 1})
public enum TssDeviceType {
    TSS_DEVICE_TYPE_DEFAULT("TP-Link", "TP-Link"),
    HOME_WIFI_SYSTEM("HOMEWIFISYSTEM", "Deco"),
    WIRELESS_ROUTER("WIRELESSROUTER", "Archer"),
    RANGE_EXTENDER("RANGEEXTENDER", "Archer"),
    X_DSL_MODEM_ROUTER("XDSLMODEMROUTER", "Archer"),
    LTE_GATEWAY("LTEGATEWAY", "Archer"),
    CABLE_MODEM_ROUTER("CABLEMODEMROUTER", "Archer"),
    PON("PON", "Archer"),
    POWER_LINE("POWERLINE", "Archer"),
    ISP_MESH("ISP.MESH", "Archer"),
    DESKTOP_AP("DESKTOPAP", "Archer"),
    MI_FI("MIFI", "Archer"),
    SMART_IP_CAMERA("SMART.IPCAMERA", "Tapo"),
    SMART_TAPO_BULB("SMART.TAPOBULB", "Tapo"),
    SMART_TAPO_PLUG("SMART.TAPOPLUG", "Tapo"),
    SMART_TAPO_SWITCH("SMART.TAPOSWITCH", "Tapo"),
    SMART_TAPO_ENERGY("SMART.TAPOENERGY", "Tapo"),
    SMART_TAPO_SENSOR("SMART.TAPOSENSOR", "Tapo"),
    SMART_TAPO_HUB("SMART.TAPOHUB", "Tapo"),
    SMART_TAPO_ROBOVAC("SMART.TAPOROBOVAC", "Tapo"),
    SMART_TAPO_DOORBELL("SMART.TAPODOORBELL", "Tapo"),
    SMART_TAPO_CHIME("SMART.TAPOCHIME", "Tapo"),
    SMART_TAPO_REMOTE("SMART.TAPOREMOTE", "Tapo"),
    SMART_TAPO_LOCK("SMART.TAPOLOCK", "Tapo"),
    SMART_KASA_BULB("SMART.KASABULB", "Tapo"),
    SMART_KASA_PLUG("SMART.KASAPLUG", "Tapo"),
    SMART_KASA_SWITCH("SMART.KASASWITCH", "Tapo"),
    SMART_KASA_HUB("SMART.KASAHUB", "Tapo"),
    SMART_KASA_ENERGY("SMART.KASAENERGY", "Tapo"),
    IOT_KASA_CAMERA(DeviceRegistry.IOT_CAMERA, "Tapo"),
    IOT_KASA_HUB(DeviceRegistry.IOT_HUB, "Tapo"),
    IOT_KASA_BULB("IOT.SMARTBULB", "Tapo"),
    IOT_KASA_PLUGSWITCH("IOT.SMARTPLUGSWITCH", "Tapo");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String brandType;
    @NotNull
    private final String deviceType;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssDeviceType$a;", "", "", "deviceType", "Lcom/tplink/apps/data/tss/model/TssDeviceType;", "a", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final TssDeviceType a(@NotNull String str) {
            TssDeviceType tssDeviceType;
            f0.p(str, "deviceType");
            TssDeviceType[] values = TssDeviceType.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    tssDeviceType = null;
                    break;
                }
                tssDeviceType = values[i10];
                if (u.K1(tssDeviceType.getDeviceType(), str, true)) {
                    break;
                }
                i10++;
            }
            return tssDeviceType == null ? TssDeviceType.TSS_DEVICE_TYPE_DEFAULT : tssDeviceType;
        }
    }

    static {
        Companion = new a((u) null);
    }

    private TssDeviceType(String str, String str2) {
        this.deviceType = str;
        this.brandType = str2;
    }

    @NotNull
    public final String getBrandType() {
        return this.brandType;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }
}
