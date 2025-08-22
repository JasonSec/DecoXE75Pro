package y9;

import com.tplink.apps.data.tss.model.TssDeviceType;
import com.tplink.apps.feature.tss.c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR,\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0016"}, d2 = {"Ly9/a;", "", "", "brand", "deviceType", "", "a", "b", "I", "tssDefaultImageRes", "", "c", "Ljava/util/Map;", "brandDefaultImageMap", "d", "tapoDeviceTypeDefaultImageMap", "e", "archerDeviceTypeDefaultImageMap", "f", "brandToDeviceTypeMap", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f53346a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final int f53347b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, Integer> f53348c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, Integer> f53349d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Integer> f53350e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Map<String, Integer>> f53351f;

    static {
        int i10 = c.e.ic_device_router;
        f53347b = i10;
        f53348c = u0.W(j0.a("Archer", Integer.valueOf(i10)), j0.a("Tapo", Integer.valueOf(c.e.ill_tss_default_device_icon)), j0.a("Deco", Integer.valueOf(i10)), j0.a("Aginet", Integer.valueOf(i10)), j0.a("TP-Link", Integer.valueOf(i10)));
        String deviceType = TssDeviceType.SMART_TAPO_BULB.getDeviceType();
        int i11 = c.e.ic_tapo_l510;
        String deviceType2 = TssDeviceType.IOT_KASA_CAMERA.getDeviceType();
        int i12 = c.e.ic_tapo_c200;
        String deviceType3 = TssDeviceType.SMART_KASA_HUB.getDeviceType();
        int i13 = c.e.ic_kasa_kh100;
        String deviceType4 = TssDeviceType.SMART_TAPO_PLUG.getDeviceType();
        int i14 = c.e.ic_tapo_p100;
        String deviceType5 = TssDeviceType.SMART_TAPO_SWITCH.getDeviceType();
        int i15 = c.e.ic_tapo_s220;
        Map<String, Integer> W = u0.W(j0.a(deviceType, Integer.valueOf(i11)), j0.a(TssDeviceType.SMART_KASA_BULB.getDeviceType(), Integer.valueOf(i11)), j0.a(TssDeviceType.IOT_KASA_BULB.getDeviceType(), Integer.valueOf(i11)), j0.a(deviceType2, Integer.valueOf(i12)), j0.a(TssDeviceType.SMART_IP_CAMERA.getDeviceType(), Integer.valueOf(i12)), j0.a(TssDeviceType.SMART_TAPO_DOORBELL.getDeviceType(), Integer.valueOf(i12)), j0.a(TssDeviceType.SMART_TAPO_HUB.getDeviceType(), Integer.valueOf(c.e.ic_tapo_h100)), j0.a(deviceType3, Integer.valueOf(i13)), j0.a(TssDeviceType.IOT_KASA_HUB.getDeviceType(), Integer.valueOf(i13)), j0.a(deviceType4, Integer.valueOf(i14)), j0.a(TssDeviceType.SMART_KASA_PLUG.getDeviceType(), Integer.valueOf(i14)), j0.a(TssDeviceType.SMART_TAPO_ROBOVAC.getDeviceType(), Integer.valueOf(c.e.ic_tapo_robot)), j0.a(TssDeviceType.SMART_TAPO_SENSOR.getDeviceType(), Integer.valueOf(c.e.ic_tapo_t110)), j0.a(deviceType5, Integer.valueOf(i15)), j0.a(TssDeviceType.SMART_KASA_SWITCH.getDeviceType(), Integer.valueOf(i15)), j0.a(TssDeviceType.IOT_KASA_PLUGSWITCH.getDeviceType(), Integer.valueOf(i15)), j0.a(TssDeviceType.SMART_TAPO_ENERGY.getDeviceType(), Integer.valueOf(c.e.ic_tapo_e100)), j0.a(TssDeviceType.SMART_KASA_ENERGY.getDeviceType(), Integer.valueOf(c.e.ic_kasa_ke100)), j0.a(TssDeviceType.SMART_TAPO_CHIME.getDeviceType(), Integer.valueOf(c.e.ic_tapo_d100c)), j0.a(TssDeviceType.SMART_TAPO_REMOTE.getDeviceType(), Integer.valueOf(c.b.ic_tapo_irremote)), j0.a(TssDeviceType.SMART_TAPO_LOCK.getDeviceType(), Integer.valueOf(c.b.ic_tapo_dl110)));
        f53349d = W;
        Map<String, Integer> W2 = u0.W(j0.a(TssDeviceType.POWER_LINE.getDeviceType(), Integer.valueOf(c.e.ic_archer_powerline)), j0.a(TssDeviceType.RANGE_EXTENDER.getDeviceType(), Integer.valueOf(c.e.ic_archer_repeater)));
        f53350e = W2;
        f53351f = u0.W(j0.a("Archer", W2), j0.a("Tapo", W));
    }

    private a() {
    }

    public static /* synthetic */ int b(a aVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return aVar.a(str, str2);
    }

    public final int a(@Nullable String str, @Nullable String str2) {
        Map map = f53351f.get(str);
        if (map == null) {
            return f53348c.getOrDefault(str, Integer.valueOf(f53347b)).intValue();
        }
        Integer num = (Integer) map.get(str2);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = f53348c.get(str);
        return num2 != null ? num2.intValue() : f53347b;
    }
}
