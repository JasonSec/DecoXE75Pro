package com.tplink.tpm5.component.network.device.viewmodel;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.Button;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.util.accessibility.c;
import com.tplink.design.util.accessibility.i;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import gm.l;
import gm.p;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u00011B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u00108\u001a\u0004\u0018\u000105¢\u0006\u0004\bQ\u0010RJ:\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J(\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002J4\u0010\u0012\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u001e\u0010\u0013\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002J$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0006\u0010 \u001a\u00020\u0017J\u0006\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u0017J4\u0010(\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\n2\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190&J\u000e\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0006J4\u00100\u001a\u0004\u0018\u00010\n2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u00042\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060.R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00108\u001a\u0004\u0018\u0001058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001d0=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R2\u0010D\u001a \u0012\u0004\u0012\u00020\u001d\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190&0A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR8\u0010G\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001d\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190&0E0=8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010?RD\u0010I\u001a2\u0012\u0004\u0012\u00020\u0019\u0012(\u0012&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001d\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190&0E0=0A8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010CR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00190=8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010?R\u0016\u0010M\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010LR\u0014\u0010P\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010O¨\u0006S"}, d2 = {"Lcom/tplink/tpm5/component/network/device/viewmodel/DeviceTopologyHelper;", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "device", "", "deviceList", "", "isDeviceSpeedSupport", "isMobileBridgeMode", "isWireless6G2Support", "", "o", "childDevice", "j", "parentDeviceName", "secondParentDeviceName", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "connectionTypes", "l", "m", "Landroid/content/Context;", "context", "k", "Lkotlin/d1;", "w", "", "keyIndex", "rootNodePriority", "x", "Lcom/tplink/design/util/accessibility/i;", "target", "i", "v", "r", "q", "Landroid/graphics/Rect;", "boundRect", "deviceStatusStr", "Lkotlin/Triple;", "priority", "t", "isMoved", "u", "Lcom/tplink/tpm5/component/network/device/bean/DeviceInfoItem;", "deviceInfoItem", "deviceInfoItems", "", "connectionContentMap", "p", "a", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "Lcom/tplink/design/util/accessibility/c;", "b", "Lcom/tplink/design/util/accessibility/c;", "touchHelper", "Lio/reactivex/disposables/b;", "c", "Lio/reactivex/disposables/b;", "mVirtualDisposable", "", "d", "Ljava/util/List;", "mChildren", "", "e", "Ljava/util/Map;", "mChildrenPriority", "", "f", "mEntryList", "g", "mRootNodeMap", "h", "mKeys", "I", "mChildrenCountsIndex", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMovedUpdate", "<init>", "(Landroid/content/Context;Lcom/tplink/design/util/accessibility/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceTopologyHelper {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f73737k = new a((u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f73738l = "isDeviceSpeedSupport";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f73739m = "isMobileBridgeMode";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f73740n = "isWireless6G2Support";

    /* renamed from: o  reason: collision with root package name */
    public static final int f73741o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f73742p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final int f73743q = 2;

    /* renamed from: r  reason: collision with root package name */
    public static final int f73744r = 3;

    /* renamed from: s  reason: collision with root package name */
    public static final int f73745s = 4;

    /* renamed from: t  reason: collision with root package name */
    public static final int f73746t = 5;

    /* renamed from: u  reason: collision with root package name */
    public static final int f73747u = 6;

    /* renamed from: v  reason: collision with root package name */
    public static final int f73748v = 7;

    /* renamed from: w  reason: collision with root package name */
    public static final int f73749w = 8;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f73750a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final c f73751b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private b f73752c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final List<i> f73753d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<i, Triple<Integer, Integer, Integer>> f73754e = new ConcurrentHashMap();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<Map.Entry<i, Triple<Integer, Integer, Integer>>> f73755f = new ArrayList();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Map<Integer, List<Map.Entry<i, Triple<Integer, Integer, Integer>>>> f73756g = new ConcurrentHashMap();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final List<Integer> f73757h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private int f73758i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final AtomicBoolean f73759j = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/component/network/device/viewmodel/DeviceTopologyHelper$a;", "", "", "DEVICE_SPEED_SUPPORT", "Ljava/lang/String;", "MOBILE_BRIDGE_MODE", "", "TOPOLOGY_DEVICE_PRIORITY_BOTTOM", "I", "TOPOLOGY_DEVICE_PRIORITY_CENTER", "TOPOLOGY_DEVICE_PRIORITY_LEFT", "TOPOLOGY_DEVICE_PRIORITY_LEFT_BOTTOM", "TOPOLOGY_DEVICE_PRIORITY_LEFT_TOP", "TOPOLOGY_DEVICE_PRIORITY_RIGHT", "TOPOLOGY_DEVICE_PRIORITY_RIGHT_BOTTOM", "TOPOLOGY_DEVICE_PRIORITY_RIGHT_TOP", "TOPOLOGY_DEVICE_PRIORITY_TOP", "WIRELESS_6G2_SUPPORT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public DeviceTopologyHelper(@NotNull Context context, @Nullable c cVar) {
        f0.p(context, "context");
        this.f73750a = context;
        this.f73751b = cVar;
        List<i> synchronizedList = Collections.synchronizedList(new ArrayList());
        f0.o(synchronizedList, "synchronizedList(ArrayList())");
        this.f73753d = synchronizedList;
    }

    /* access modifiers changed from: private */
    public static final int A(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Number) lVar.invoke(obj)).intValue();
    }

    private final void i(i iVar) {
        ListIterator<i> listIterator = this.f73753d.listIterator();
        while (listIterator.hasNext()) {
            i next = listIterator.next();
            if ((f0.g(next.d(), iVar.d()) || next.d().contains(iVar.d())) && f0.g(next.h(), iVar.h())) {
                return;
            }
        }
        this.f73753d.add(iVar);
    }

    private final String j(GenericDevice genericDevice, List<GenericDevice> list, boolean z10) {
        GenericDevice genericDevice2;
        String F = ld.b.F(genericDevice);
        String K = ld.b.K(genericDevice);
        String str = null;
        if (F != null && !f0.g(F, genericDevice.getDeviceId())) {
            if (!TextUtils.isEmpty(K)) {
                Iterator<GenericDevice> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    genericDevice2 = it2.next();
                    if (f0.g(K, genericDevice2.getDeviceId())) {
                        break;
                    }
                }
            }
            genericDevice2 = null;
            for (GenericDevice next : list) {
                if (f0.g(F, next.getDeviceId())) {
                    String deviceNickname = next.getDeviceNickname();
                    if (genericDevice2 != null) {
                        str = genericDevice2.getDeviceNickname();
                    }
                    return l(deviceNickname, str, ld.b.c(genericDevice), z10);
                }
            }
        }
        return null;
    }

    private final String k(Context context, String str, String str2) {
        String str3;
        String str4;
        if (!xd.b.i(str2)) {
            str4 = context.getString(R.string.device_topology_device_wired_wifi_connect2, new Object[]{str, str2});
            str3 = "{\n            // 不同父节点\n …e\n            )\n        }";
        } else {
            str4 = context.getString(R.string.device_topology_device_wired_wifi_connect1, new Object[]{str});
            str3 = "{\n            // 相同父节点\n …rentDeviceName)\n        }";
        }
        f0.o(str4, str3);
        return str4;
    }

    private final String l(String str, String str2, List<? extends EnumConnectionType> list, boolean z10) {
        String str3;
        String str4;
        String string;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            string = this.f73750a.getString(R.string.device_topology_device_unknown_connect, new Object[]{str});
        } else {
            EnumConnectionType enumConnectionType = EnumConnectionType.WIRED;
            if (list.contains(enumConnectionType) && com.tplink.tpm5.util.extensions.b.N(list)) {
                return k(this.f73750a, str, str2);
            }
            EnumConnectionType enumConnectionType2 = EnumConnectionType.PLC;
            if (list.contains(enumConnectionType2) && com.tplink.tpm5.util.extensions.b.N(list)) {
                str4 = this.f73750a.getString(R.string.device_topology_device_plc_wifi_connect, new Object[]{str});
                str3 = "{\n            // PLC无线聚合…rentDeviceName)\n        }";
            } else if (list.contains(enumConnectionType)) {
                str4 = this.f73750a.getString(R.string.device_topology_device_wired_connect, new Object[]{str});
                str3 = "{\n            // 仅有线连接\n …rentDeviceName)\n        }";
            } else if (list.contains(enumConnectionType2)) {
                str4 = this.f73750a.getString(R.string.device_topology_device_plc_connect, new Object[]{str});
                str3 = "{\n            // 仅PLC连接\n…rentDeviceName)\n        }";
            } else if (com.tplink.tpm5.util.extensions.b.N(list)) {
                return this.f73750a.getString(R.string.device_topology_device_wifi_connect, new Object[]{str}) + m(list, z10);
            } else {
                string = this.f73750a.getString(R.string.device_topology_device_unknown_connect, new Object[]{str});
            }
            f0.o(str4, str3);
            return str4;
        }
        f0.o(string, "{\n            context.ge…rentDeviceName)\n        }");
        return string;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x015b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String m(java.util.List<? extends com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r9, boolean r10) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "("
            r0.append(r1)
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
            boolean r1 = r9.contains(r1)
            java.lang.String r2 = "/"
            if (r1 == 0) goto L_0x0023
            android.content.Context r1 = r8.f73750a
            r3 = 2131961084(0x7f1324fc, float:1.9558855E38)
            java.lang.String r1 = r1.getString(r3)
            r0.append(r1)
            r0.append(r2)
        L_0x0023:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5
            boolean r3 = r9.contains(r1)
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x0040
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r3 = r9.contains(r3)
            if (r3 != 0) goto L_0x0040
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r3 = r9.contains(r3)
            if (r3 == 0) goto L_0x003e
            goto L_0x0040
        L_0x003e:
            r3 = r4
            goto L_0x0041
        L_0x0040:
            r3 = r5
        L_0x0041:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5
            boolean r6 = r9.contains(r6)
            if (r6 == 0) goto L_0x0061
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L_0x0061
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L_0x0061
            if (r3 != 0) goto L_0x0061
            android.content.Context r3 = r8.f73750a
            r6 = 2131961096(0x7f132508, float:1.955888E38)
            goto L_0x0087
        L_0x0061:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1
            boolean r6 = r9.contains(r6)
            if (r6 == 0) goto L_0x007a
            if (r3 != 0) goto L_0x007a
            android.content.Context r3 = r8.f73750a
            r6 = 2131961100(0x7f13250c, float:1.9558887E38)
            java.lang.String r3 = r3.getString(r6)
            r0.append(r3)
            r0.append(r2)
        L_0x007a:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2
            boolean r3 = r9.contains(r3)
            if (r3 == 0) goto L_0x0091
            android.content.Context r3 = r8.f73750a
            r6 = 2131961102(0x7f13250e, float:1.9558891E38)
        L_0x0087:
            java.lang.String r3 = r3.getString(r6)
            r0.append(r3)
            r0.append(r2)
        L_0x0091:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND6
            boolean r6 = r9.contains(r3)
            if (r6 != 0) goto L_0x00ac
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r6 = r9.contains(r6)
            if (r6 != 0) goto L_0x00ac
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r6 = r9.contains(r6)
            if (r6 == 0) goto L_0x00aa
            goto L_0x00ac
        L_0x00aa:
            r6 = r4
            goto L_0x00ad
        L_0x00ac:
            r6 = r5
        L_0x00ad:
            if (r10 == 0) goto L_0x00d6
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x00c8
            if (r6 != 0) goto L_0x00c8
            android.content.Context r10 = r8.f73750a
            r6 = 2131961113(0x7f132519, float:1.9558914E38)
            java.lang.String r10 = r10.getString(r6)
            r0.append(r10)
            r0.append(r2)
        L_0x00c8:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6_2
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x00f7
            android.content.Context r10 = r8.f73750a
            r6 = 2131961114(0x7f13251a, float:1.9558916E38)
            goto L_0x00ed
        L_0x00d6:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6
            boolean r10 = r9.contains(r10)
            if (r10 != 0) goto L_0x00e6
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6_2
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x00f7
        L_0x00e6:
            if (r6 != 0) goto L_0x00f7
            android.content.Context r10 = r8.f73750a
            r6 = 2131961107(0x7f132513, float:1.9558902E38)
        L_0x00ed:
            java.lang.String r10 = r10.getString(r6)
            r0.append(r10)
            r0.append(r2)
        L_0x00f7:
            boolean r10 = r9.contains(r1)
            r1 = 2131953655(0x7f1307f7, float:1.9543787E38)
            if (r10 == 0) goto L_0x0117
            android.content.Context r10 = r8.f73750a
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r7 = 2131961088(0x7f132500, float:1.9558863E38)
            java.lang.String r7 = r10.getString(r7)
            r6[r4] = r7
            java.lang.String r10 = r10.getString(r1, r6)
            r0.append(r10)
            r0.append(r2)
        L_0x0117:
            boolean r10 = r9.contains(r3)
            if (r10 == 0) goto L_0x0134
            android.content.Context r10 = r8.f73750a
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r6 = 2131961094(0x7f132506, float:1.9558875E38)
            java.lang.String r6 = r10.getString(r6)
            r3[r4] = r6
            java.lang.String r10 = r10.getString(r1, r3)
            r0.append(r10)
            r0.append(r2)
        L_0x0134:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x0153
            android.content.Context r10 = r8.f73750a
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r6 = 2131961104(0x7f132510, float:1.9558895E38)
            java.lang.String r6 = r10.getString(r6)
            r3[r4] = r6
            java.lang.String r10 = r10.getString(r1, r3)
            r0.append(r10)
            r0.append(r2)
        L_0x0153:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L_0x0172
            android.content.Context r9 = r8.f73750a
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r3 = 2131961092(0x7f132504, float:1.9558871E38)
            java.lang.String r3 = r9.getString(r3)
            r10[r4] = r3
            java.lang.String r9 = r9.getString(r1, r10)
            r0.append(r9)
            r0.append(r2)
        L_0x0172:
            int r9 = r0.lastIndexOf(r2)
            r0.deleteCharAt(r9)
            java.lang.String r9 = ")"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r10 = "signalStr.toString()"
            kotlin.jvm.internal.f0.o(r9, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper.m(java.util.List, boolean):java.lang.String");
    }

    private final String o(GenericDevice genericDevice, List<GenericDevice> list, boolean z10, boolean z11, boolean z12) {
        if (!z10 || z11 || genericDevice == null || ((!genericDevice.hasTmpData() && !genericDevice.hasCloudData()) || !ld.b.C0(genericDevice))) {
            return null;
        }
        return j(genericDevice, list, z12);
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void w() {
        this.f73753d.clear();
        this.f73755f.clear();
        this.f73756g.clear();
        this.f73757h.clear();
        this.f73755f.addAll(this.f73754e.entrySet());
        Map<Integer, List<Map.Entry<i, Triple<Integer, Integer, Integer>>>> map = this.f73756g;
        Object collect = this.f73755f.stream().collect(Collectors.groupingBy(new t4(DeviceTopologyHelper$sortTopologyVirtualView$1.f73760a), Collectors.toList()));
        f0.o(collect, "mEntryList.stream().coll… }, Collectors.toList()))");
        map.putAll((Map) collect);
        this.f73757h.addAll(this.f73756g.keySet());
        y.n0(this.f73757h, new u4(DeviceTopologyHelper$sortTopologyVirtualView$2.f73761a));
        x(0, 0);
    }

    private final void x(int i10, int i11) {
        if (i10 <= this.f73757h.size() - 1) {
            List<Map.Entry> list = this.f73756g.get(Integer.valueOf(this.f73757h.get(i10).intValue()));
            if (list != null) {
                Comparator comparingInt = Comparator.comparingInt(new v4(DeviceTopologyHelper$sortTopologyVirtualView$3.f73762a));
                f0.o(comparingInt, "comparingInt { (_, value…, Int>> -> value1.third }");
                y.n0(list, comparingInt);
                for (Map.Entry entry : list) {
                    i iVar = (i) entry.getKey();
                    Triple triple = (Triple) entry.getValue();
                    if (i11 == ((Number) triple.getSecond()).intValue()) {
                        i(iVar);
                        x(i10 + 1, ((Number) triple.getThird()).intValue());
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Integer y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final int z(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    @NotNull
    public final Context n() {
        return this.f73750a;
    }

    @Nullable
    public final String p(@NotNull DeviceInfoItem deviceInfoItem, @NotNull List<? extends DeviceInfoItem> list, @NotNull Map<String, Boolean> map) {
        f0.p(deviceInfoItem, "deviceInfoItem");
        f0.p(list, "deviceInfoItems");
        f0.p(map, "connectionContentMap");
        Boolean bool = map.get(f73738l);
        boolean z10 = false;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = map.get(f73739m);
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = map.get(f73740n);
        if (bool3 != null) {
            z10 = bool3.booleanValue();
        }
        boolean z11 = z10;
        GenericDevice device = deviceInfoItem.getDevice();
        ArrayList arrayList = new ArrayList();
        for (DeviceInfoItem device2 : list) {
            GenericDevice device3 = device2.getDevice();
            f0.o(device3, "item.device");
            arrayList.add(device3);
        }
        return o(device, arrayList, booleanValue, booleanValue2, z11);
    }

    public final void q() {
        this.f73758i++;
    }

    public final void r() {
        if (this.f73751b != null) {
            b bVar = this.f73752c;
            if (bVar != null) {
                f0.m(bVar);
                if (!bVar.isDisposed()) {
                    b bVar2 = this.f73752c;
                    f0.m(bVar2);
                    bVar2.dispose();
                }
            }
            this.f73752c = z.just(1).observeOn(io.reactivex.schedulers.b.d()).subscribe(new s4(new DeviceTopologyHelper$invalidateVirtualView$1(this)));
        }
    }

    public final void t(@Nullable Rect rect, @Nullable String str, @NotNull Triple<Integer, Integer, Integer> triple) {
        f0.p(triple, "priority");
        i iVar = new i(this.f73758i, rect, str, Button.class.getName());
        q();
        this.f73754e.put(iVar, triple);
    }

    public final void u(boolean z10) {
        this.f73759j.set(z10);
    }

    public final void v() {
        this.f73753d.clear();
        this.f73758i = 0;
        this.f73754e.clear();
    }
}
