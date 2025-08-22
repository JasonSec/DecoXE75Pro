package com.tplink.apps.network.tdp;

import android.content.Context;
import android.net.Network;
import com.tplink.apps.network.tdp.bean.TDPArcherDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import com.tplink.apps.network.tdp.bean.TDPIspDevice;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.apps.network.tdp.bean.TdpPacketMetadata;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.h0;
import io.reactivex.z;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.f;
import pe.g;
import pe.j;
import pe.k;
import qe.n;

@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bq\u0010rJ\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002JN\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0002H\u0002J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\u001c\u0010\u001d\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0002J<\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u001e*\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0002J,\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020\u0003H\u0002J\b\u0010&\u001a\u0004\u0018\u00010\u0015J\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nJ4\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003J2\u0010,\u001a\u00020+2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010*\u001a\u00020)J\u0006\u0010-\u001a\u00020+JB\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020.0\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0007J,\u00101\u001a\b\u0012\u0004\u0012\u00020.0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007JL\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002020\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u0003H\u0007J8\u00104\u001a\b\u0012\u0004\u0012\u0002020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007JJ\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002020\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0007JL\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002060\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u0003H\u0007JJ\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002060\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0007J\\\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002090\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007JZ\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002090\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007Jf\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007Jf\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007JF\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u0006\u0010?\u001a\u00020+Jd\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u0006\u0010A\u001a\u00020+J\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010FR\u0014\u0010M\u001a\u00020)8\u0002XT¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\bN\u0010\u001aR\u0014\u0010Q\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\bP\u0010\u001aR\u0014\u0010S\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\bR\u0010\u001aR\u0014\u0010U\u001a\u00020\u000f8\u0002XT¢\u0006\u0006\n\u0004\bT\u0010\u001aR\u0014\u0010Y\u001a\u00020V8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010`R\u0014\u0010e\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010`R\u0014\u0010i\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR*\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010j8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\b\u001e\u0010m\"\u0004\bn\u0010o¨\u0006s"}, d2 = {"Lcom/tplink/apps/network/tdp/TDPNetworkService;", "", "", "", "targetDeviceTypes", "Lqe/n;", "J", "Lcom/tplink/apps/network/tdp/bean/c;", "config", "Lio/reactivex/z;", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "K", "", "broadcast", "", "count", "interval", "endWaitTimeout", "Landroid/content/Context;", "context", "Landroid/net/Network;", "network", "Lpe/g;", "packetConfigs", "Lpe/k;", "I", "W", "userSSID", "Y", "T", "Ljava/lang/Class;", "clazz", "P1", "ip", "G", "targetDeviceKey", "U", "V", "X", "Q", "", "initialDelay", "Lkotlin/d1;", "z1", "P", "Lcom/tplink/apps/network/tdp/bean/TDPIoTDevice;", "N0", "wifiSsid", "R0", "Lcom/tplink/apps/network/tdp/bean/TDPMeshDevice;", "l1", "q1", "w1", "Lcom/tplink/apps/network/tdp/bean/TDPIspDevice;", "Y0", "e1", "Lcom/tplink/apps/network/tdp/bean/TDPArcherDevice;", "f0", "m0", "u0", "C0", "G0", "N1", "K1", "O1", "Lpe/j;", "H", "(Z)Lpe/j;", "b", "Ljava/util/List;", "IOT_DEVICE_TYPE", "c", "ISP_DEVICE_TYPE", "d", "ARCHER_DEVICE_TYPE", "e", "TDP_CACHE_AGING_INITIAL_DELAY_MILLS", "f", "TDP_CACHE_AGING_SEND_COUNT", "g", "TDP_CACHE_AGING_SEND_INTERVAL", "h", "TDP_CACHE_AGING_WAIT_TIMEOUT", "i", "TDP_CACHE_AGING_CONFIG_MAX_COUNT", "Lpe/f;", "j", "Lpe/f;", "tdpClient", "", "k", "Ljava/util/Map;", "tdpCacheMap", "Lio/reactivex/disposables/a;", "l", "Lio/reactivex/disposables/a;", "broadcastDisposable", "m", "unicastDisposable", "n", "agingDaemonDisposable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "o", "Ljava/util/concurrent/atomic/AtomicBoolean;", "agingDaemon", "Ljava/util/concurrent/Callable;", "p", "Ljava/util/concurrent/Callable;", "()Ljava/util/concurrent/Callable;", "Z", "(Ljava/util/concurrent/Callable;)V", "accountIdCallable", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class TDPNetworkService {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService f44820a = new TDPNetworkService();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f44821b = CollectionsKt__CollectionsKt.M("SMART.TAPOPLUG", "SMART.TAPOBULB", "SMART.TAPOSWITCH", "IOT.SMARTBULB", "SMART.KASAPLUG", "IOT.SMARTPLUGSWITCH", "SMART.KASASWITCH");
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final List<String> f44822c = CollectionsKt__CollectionsKt.M("ISP.MESH", "ISP.WIRELESSROUTER", "ISP.XDSLMODEMROUTER", "PON", "ISP.MBBCPE", "RANGEEXTENDER", "ISP.OUTDOOR", "ISP.POE");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final List<String> f44823d = CollectionsKt__CollectionsKt.M("WirelessRouter", "Wireless Router", "RangeExtender", "Range Extender", "xDSLModem", "xDSL Modem", "CableModem", "Cable Modem", "LTEGateway", "LTE Gateway", "Powerline", "MIFI");

    /* renamed from: e  reason: collision with root package name */
    private static final long f44824e = 15000;

    /* renamed from: f  reason: collision with root package name */
    private static final int f44825f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f44826g = 1000;

    /* renamed from: h  reason: collision with root package name */
    private static final int f44827h = 3000;

    /* renamed from: i  reason: collision with root package name */
    private static final int f44828i = 5;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final f f44829j = new f();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final Map<String, TDPGenericDevice> f44830k = new LinkedHashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final io.reactivex.disposables.a f44831l = new io.reactivex.disposables.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final io.reactivex.disposables.a f44832m = new io.reactivex.disposables.a();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final io.reactivex.disposables.a f44833n = new io.reactivex.disposables.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final AtomicBoolean f44834o = new AtomicBoolean(false);
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private static Callable<String> f44835p;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(Integer.valueOf(vd.b.a((String) t10)), Integer.valueOf(vd.b.a((String) t11)));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$d", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(Long.valueOf(((TDPGenericDevice) t11).getTtl()), Long.valueOf(((TDPGenericDevice) t10).getTtl()));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/tdp/TDPNetworkService$c", "Lcom/tplink/apps/extensions/rx/b;", "", "throwable", "", "d", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.apps.extensions.rx.b {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(h0 h0Var) {
            super(2, 2000, h0Var);
            f0.o(h0Var, "trampoline()");
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) throws Exception {
            f0.p(th2, "throwable");
            if (!(th2 instanceof SocketException)) {
                return false;
            }
            String message = th2.getMessage();
            return message != null ? StringsKt__StringsKt.V2(message, "Network is unreachable", false, 2, (Object) null) : false;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/tdp/TDPNetworkService$d", "Lcom/tplink/apps/extensions/rx/f;", "", "throwable", "", "d", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.apps.extensions.rx.f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Context f44837e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f44838f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Context context, String str, h0 h0Var) {
            super(5000, 500, 0, h0Var, 4, (u) null);
            this.f44837e = context;
            this.f44838f = str;
            f0.o(h0Var, "trampoline()");
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) throws Exception {
            f0.p(th2, "throwable");
            return (th2 instanceof TPGeneralNetworkException) && TDPNetworkService.f44820a.Y(this.f44837e, this.f44838f);
        }
    }

    private TDPNetworkService() {
    }

    public static /* synthetic */ void A1(TDPNetworkService tDPNetworkService, Context context, Network network, List list, long j10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j10 = 15000;
        }
        tDPNetworkService.z1(context, network, list, j10);
    }

    /* access modifiers changed from: private */
    public static final void B1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean C1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ z D0(TDPNetworkService tDPNetworkService, Context context, List list, int i10, int i11, int i12, String str, Network network, int i13, Object obj) {
        return tDPNetworkService.C0(context, list, (i13 & 4) != 0 ? 5 : i10, (i13 & 8) != 0 ? 500 : i11, (i13 & 16) != 0 ? 500 : i12, (i13 & 32) != 0 ? "255.255.255.255" : str, (i13 & 64) != 0 ? null : network);
    }

    /* access modifiers changed from: private */
    public static final e0 D1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 E1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 F1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final List<g<?>> G(List<String> list, String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            TdpPacketMetadata tdpPacketMetadata = f0.g(str2, "HOMEWIFISYSTEM") ? TdpPacketMetadata.MESH_CONFIG : f44821b.contains(str2) ? TdpPacketMetadata.IOT_CONFIG : f44822c.contains(str2) ? TdpPacketMetadata.ISP_CONFIG : f44823d.contains(str2) ? TdpPacketMetadata.ARCHER_CONFIG : null;
            if (tdpPacketMetadata != null) {
                arrayList.add(tdpPacketMetadata);
            }
        }
        Iterable<TdpPacketMetadata> V1 = CollectionsKt___CollectionsKt.V1(arrayList);
        ArrayList arrayList2 = new ArrayList(v.Z(V1, 10));
        for (TdpPacketMetadata buildConfig : V1) {
            arrayList2.add(buildConfig.buildConfig(str, z10));
        }
        return arrayList2;
    }

    public static /* synthetic */ z H0(TDPNetworkService tDPNetworkService, Context context, String str, List list, int i10, Network network, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 5;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            network = null;
        }
        return tDPNetworkService.G0(context, str, list, i12, network);
    }

    private final k I(boolean z10, int i10, int i11, int i12, Context context, Network network, List<? extends g<?>> list) {
        return new k(new com.tplink.tdp.android.b(context, network), new n(i10, i11, i12, z10, list));
    }

    /* access modifiers changed from: private */
    public static final Iterable I0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Iterable) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final List<n> J(List<String> list) {
        int i10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object next : f44830k.values()) {
            if (((TDPGenericDevice) next).isTtlRefresh()) {
                arrayList3.add(next);
            }
        }
        Iterator it2 = CollectionsKt___CollectionsKt.p5(arrayList3, new b()).iterator();
        while (true) {
            i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            TDPGenericDevice tDPGenericDevice = (TDPGenericDevice) it2.next();
            TdpPacketMetadata tdpPacketMetadata = null;
            if (CollectionsKt___CollectionsKt.R1(list, tDPGenericDevice.getDeviceType())) {
                if (f0.g(tDPGenericDevice.getDeviceType(), "HOMEWIFISYSTEM")) {
                    tdpPacketMetadata = TdpPacketMetadata.MESH_CONFIG;
                } else if (CollectionsKt___CollectionsKt.R1(f44821b, tDPGenericDevice.getDeviceType())) {
                    tdpPacketMetadata = TdpPacketMetadata.IOT_CONFIG;
                } else if (CollectionsKt___CollectionsKt.R1(f44822c, tDPGenericDevice.getDeviceType())) {
                    tdpPacketMetadata = TdpPacketMetadata.ISP_CONFIG;
                } else if (CollectionsKt___CollectionsKt.R1(f44823d, tDPGenericDevice.getDeviceType())) {
                    tdpPacketMetadata = TdpPacketMetadata.ARCHER_CONFIG;
                }
            }
            if (tdpPacketMetadata != null) {
                arrayList2.add(tdpPacketMetadata.buildConfig(tDPGenericDevice.getIp(), false));
                if (arrayList2.size() >= 5) {
                    arrayList.add(new n(1, 1000, 3000, false, arrayList2));
                    arrayList2.clear();
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(new n(1, 1000, 3000, false, arrayList2));
        }
        if (arrayList.isEmpty()) {
            Iterable<TDPGenericDevice> values = f44830k.values();
            if (!(values instanceof Collection) || !((Collection) values).isEmpty()) {
                for (TDPGenericDevice isTtlValid : values) {
                    if (isTtlValid.isTtlValid() && (i10 = i10 + 1) < 0) {
                        CollectionsKt__CollectionsKt.W();
                    }
                }
            }
            if (i10 < 0) {
                arrayList.add(new n(1, 1000, 3000, true, G(list, "255.255.255.255", true)));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final String J0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<Map<String, TDPGenericDevice>> K(com.tplink.apps.network.tdp.bean.c cVar) {
        z<R> doOnDispose = f44829j.d(cVar.b()).map(new c(new TDPNetworkService$buildTdpTask$1(cVar))).retryWhen(new c(io.reactivex.schedulers.b.i())).defaultIfEmpty(new HashMap()).onErrorReturnItem(new HashMap()).doOnNext(new d(TDPNetworkService$buildTdpTask$3.f44836a)).doFinally(new e()).doOnDispose(new f());
        f0.o(doOnDispose, "config: TDPTaskMetadata)…pareAndSet(true, false) }");
        return doOnDispose;
    }

    /* access modifiers changed from: private */
    public static final Map L(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    public static /* synthetic */ z L1(TDPNetworkService tDPNetworkService, Context context, List list, String str, int i10, int i11, int i12, Network network, int i13, Object obj) {
        return tDPNetworkService.K1(context, list, str, (i13 & 8) != 0 ? 2 : i10, (i13 & 16) != 0 ? 300 : i11, (i13 & 32) != 0 ? 400 : i12, (i13 & 64) != 0 ? null : network);
    }

    /* access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N() {
        f44834o.compareAndSet(false, true);
    }

    /* access modifiers changed from: private */
    public static final void O() {
        f44834o.compareAndSet(true, false);
    }

    public static /* synthetic */ z O0(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        if ((i13 & 4) != 0) {
            i11 = 500;
        }
        if ((i13 & 8) != 0) {
            i12 = 500;
        }
        return tDPNetworkService.N0(context, i10, i11, i12);
    }

    /* access modifiers changed from: private */
    public static final Map P0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final <T extends TDPGenericDevice> Map<String, T> P1(Map<String, ? extends TDPGenericDevice> map, Class<T> cls) {
        HashMap hashMap = new HashMap(map.size());
        for (Map.Entry next : map.entrySet()) {
            if (cls.isInstance(next.getValue())) {
                Object key = next.getKey();
                Object value = next.getValue();
                f0.n(value, "null cannot be cast to non-null type T of com.tplink.apps.network.tdp.TDPNetworkService.transform$lambda$31");
                hashMap.put(key, (TDPGenericDevice) value);
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static final e0 R(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean S(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ z S0(TDPNetworkService tDPNetworkService, Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 5;
        }
        return tDPNetworkService.R0(context, str, i10);
    }

    /* access modifiers changed from: private */
    public static final boolean T0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final TDPGenericDevice U(String str) {
        Object obj;
        Iterator it2 = X().values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (u.K1(str, ((TDPGenericDevice) obj).getDeviceId(), true)) {
                break;
            }
        }
        return (TDPGenericDevice) obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r3 = r3.getApplicationContext();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String W(android.content.Context r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x0010
            android.content.Context r3 = r3.getApplicationContext()
            if (r3 == 0) goto L_0x0010
            java.lang.String r1 = "wifi"
            java.lang.Object r3 = r3.getSystemService(r1)
            goto L_0x0011
        L_0x0010:
            r3 = r0
        L_0x0011:
            android.net.wifi.WifiManager r3 = (android.net.wifi.WifiManager) r3
            if (r3 == 0) goto L_0x0019
            android.net.DhcpInfo r0 = r3.getDhcpInfo()
        L_0x0019:
            if (r0 == 0) goto L_0x002c
            int r3 = r0.ipAddress
            int r0 = r0.netmask
            r3 = r3 & r0
            int r0 = ~r0
            r3 = r3 | r0
            java.lang.String r3 = android.text.format.Formatter.formatIpAddress(r3)
            java.lang.String r0 = "formatIpAddress(broadcastAddress)"
            kotlin.jvm.internal.f0.o(r3, r0)
            goto L_0x002e
        L_0x002c:
            java.lang.String r3 = "255.255.255.255"
        L_0x002e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.TDPNetworkService.W(android.content.Context):java.lang.String");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r5 = r5.getApplicationContext();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Y(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x000f
            android.content.Context r5 = r5.getApplicationContext()
            if (r5 == 0) goto L_0x000f
            java.lang.String r0 = "wifi"
            java.lang.Object r5 = r5.getSystemService(r0)
            goto L_0x0010
        L_0x000f:
            r5 = 0
        L_0x0010:
            android.net.wifi.WifiManager r5 = (android.net.wifi.WifiManager) r5
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x001e
            boolean r2 = r5.isWifiEnabled()
            if (r2 != r0) goto L_0x001e
            r2 = r0
            goto L_0x001f
        L_0x001e:
            r2 = r1
        L_0x001f:
            if (r2 != 0) goto L_0x0022
            return r1
        L_0x0022:
            android.net.wifi.WifiInfo r5 = r5.getConnectionInfo()
            if (r5 == 0) goto L_0x0067
            if (r6 == 0) goto L_0x0067
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 34
            r2.append(r3)
            r2.append(r6)
            r2.append(r3)
            java.lang.String r6 = r2.toString()
            java.lang.String r2 = r5.getSSID()
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r6 == 0) goto L_0x0067
            java.lang.String r6 = r5.getBSSID()
            if (r6 == 0) goto L_0x0057
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r6 = r1
            goto L_0x0058
        L_0x0057:
            r6 = r0
        L_0x0058:
            if (r6 != 0) goto L_0x0067
            java.lang.String r5 = r5.getBSSID()
            java.lang.String r6 = "00:00:00:00:00:00"
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 != 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r0 = r1
        L_0x0068:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.TDPNetworkService.Y(android.content.Context, java.lang.String):boolean");
    }

    public static /* synthetic */ z Z0(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        if ((i13 & 4) != 0) {
            i11 = 1000;
        }
        int i15 = i11;
        if ((i13 & 8) != 0) {
            i12 = 900;
        }
        int i16 = i12;
        if ((i13 & 16) != 0) {
            str = "255.255.255.255";
        }
        return tDPNetworkService.Y0(context, i14, i15, i16, str);
    }

    /* access modifiers changed from: private */
    public static final Map a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    public static /* synthetic */ z f1(TDPNetworkService tDPNetworkService, Context context, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        if ((i13 & 8) != 0) {
            i11 = 1000;
        }
        int i15 = i11;
        if ((i13 & 16) != 0) {
            i12 = 900;
        }
        return tDPNetworkService.e1(context, str, i14, i15, i12);
    }

    public static /* synthetic */ z g0(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, String str, List<String> list, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        if ((i13 & 4) != 0) {
            i11 = 1000;
        }
        int i15 = i11;
        if ((i13 & 8) != 0) {
            i12 = 900;
        }
        int i16 = i12;
        if ((i13 & 16) != 0) {
            str = "255.255.255.255";
        }
        String str2 = str;
        if ((i13 & 32) != 0) {
            list = f44823d;
        }
        return tDPNetworkService.f0(context, i14, i15, i16, str2, list);
    }

    /* access modifiers changed from: private */
    public static final Map g1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Map h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    public static /* synthetic */ z m1(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        int i15 = (i13 & 4) != 0 ? 500 : i11;
        int i16 = (i13 & 8) != 0 ? 500 : i12;
        if ((i13 & 16) != 0) {
            str = "255.255.255.255";
        }
        return tDPNetworkService.l1(context, i14, i15, i16, str);
    }

    public static /* synthetic */ z n0(TDPNetworkService tDPNetworkService, Context context, String str, int i10, int i11, int i12, List<String> list, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        if ((i13 & 8) != 0) {
            i11 = 1000;
        }
        int i15 = i11;
        if ((i13 & 16) != 0) {
            i12 = 900;
        }
        int i16 = i12;
        if ((i13 & 32) != 0) {
            list = f44823d;
        }
        return tDPNetworkService.m0(context, str, i14, i15, i16, list);
    }

    /* access modifiers changed from: private */
    public static final Map n1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Map o0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    public static /* synthetic */ z r1(TDPNetworkService tDPNetworkService, Context context, String str, int i10, Network network, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 5;
        }
        if ((i11 & 8) != 0) {
            network = null;
        }
        return tDPNetworkService.q1(context, str, i10, network);
    }

    /* access modifiers changed from: private */
    public static final boolean s1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ z v0(TDPNetworkService tDPNetworkService, Context context, List list, int i10, int i11, int i12, String str, Network network, int i13, Object obj) {
        return tDPNetworkService.u0(context, list, (i13 & 4) != 0 ? 5 : i10, (i13 & 8) != 0 ? 500 : i11, (i13 & 16) != 0 ? 500 : i12, (i13 & 32) != 0 ? "255.255.255.255" : str, (i13 & 64) != 0 ? null : network);
    }

    /* access modifiers changed from: private */
    public static final void w0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ z x1(TDPNetworkService tDPNetworkService, Context context, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i10 = 2;
        }
        int i14 = i10;
        if ((i13 & 8) != 0) {
            i11 = 300;
        }
        int i15 = i11;
        if ((i13 & 16) != 0) {
            i12 = 400;
        }
        return tDPNetworkService.w1(context, str, i14, i15, i12);
    }

    /* access modifiers changed from: private */
    public static final Map y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> A0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12) {
        f0.p(list, "targetDeviceTypes");
        return D0(this, context, list, i10, i11, i12, (String) null, (Network) null, 96, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> B0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12, @NotNull String str) {
        f0.p(list, "targetDeviceTypes");
        String str2 = str;
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return D0(this, context, list, i10, i11, i12, str2, (Network) null, 64, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> C0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12, @NotNull String str, @Nullable Network network) {
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<Map<String, TDPGenericDevice>> takeLast = u0(context, list, i10, i11, i12, str, network).takeLast(1);
        f0.o(takeLast, "startBroadcast(context, …\n            .takeLast(1)");
        return takeLast;
    }

    @NotNull
    @JvmOverloads
    public final z<TDPGenericDevice> E0(@Nullable Context context, @Nullable String str, @NotNull List<String> list) {
        f0.p(list, "targetDeviceTypes");
        return H0(this, context, str, list, 0, (Network) null, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<TDPGenericDevice> F0(@Nullable Context context, @Nullable String str, @NotNull List<String> list, int i10) {
        f0.p(list, "targetDeviceTypes");
        return H0(this, context, str, list, i10, (Network) null, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<TDPGenericDevice> G0(@Nullable Context context, @Nullable String str, @NotNull List<String> list, int i10, @Nullable Network network) {
        f0.p(list, "targetDeviceTypes");
        z<U> onErrorResumeNext = u0(context, list, i10, 500, 500, W(context), network).flatMapIterable(new w(TDPNetworkService$startBroadcastRetry$1.f44843a)).distinct(new x(TDPNetworkService$startBroadcastRetry$2.f44844a)).switchIfEmpty(z.error((Throwable) new TPGeneralNetworkException(-1))).retryWhen(new d(context, str, io.reactivex.schedulers.b.i())).onErrorResumeNext(z.empty());
        f0.o(onErrorResumeNext, "context: Context?, wifiS…eNext(Observable.empty())");
        return onErrorResumeNext;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> G1(@Nullable Context context, @NotNull List<String> list, @NotNull String str) {
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return L1(this, context, list, str, 0, 0, 0, (Network) null, 120, (Object) null);
    }

    @Nullable
    public final j H(boolean z10) {
        String str = null;
        if (!z10) {
            return null;
        }
        ArrayList<TDPGenericDevice> arrayList = new ArrayList<>();
        for (Object next : f44830k.values()) {
            if (((TDPGenericDevice) next).isTtlValid()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (TDPGenericDevice ip2 : arrayList) {
            arrayList2.add(ip2.getIp());
        }
        List p52 = CollectionsKt___CollectionsKt.p5(arrayList2, new a());
        Callable<String> callable = f44835p;
        if (callable != null) {
            str = callable.call();
        }
        return new j(str, (byte) 2, true, (List<String>) null, p52);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> H1(@Nullable Context context, @NotNull List<String> list, @NotNull String str, int i10) {
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return L1(this, context, list, str, i10, 0, 0, (Network) null, 112, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> I1(@Nullable Context context, @NotNull List<String> list, @NotNull String str, int i10, int i11) {
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return L1(this, context, list, str, i10, i11, 0, (Network) null, 96, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> J1(@Nullable Context context, @NotNull List<String> list, @NotNull String str, int i10, int i11, int i12) {
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return L1(this, context, list, str, i10, i11, i12, (Network) null, 64, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIoTDevice>> K0(@Nullable Context context) {
        return O0(this, context, 0, 0, 0, 14, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> K1(@Nullable Context context, @NotNull List<String> list, @NotNull String str, int i10, int i11, int i12, @Nullable Network network) {
        List<String> list2 = list;
        String str2 = str;
        f0.p(list, "targetDeviceTypes");
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<Map<String, TDPGenericDevice>> doOnSubscribe = K(new com.tplink.apps.network.tdp.bean.c(I(false, i10, i11, i12, context, network, G(list, str, false)), list)).doOnSubscribe(new n(TDPNetworkService$startUnicast$1.f44854a));
        f0.o(doOnSubscribe, "buildTdpTask(\n          …add(disposable)\n        }");
        return doOnSubscribe;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIoTDevice>> L0(@Nullable Context context, int i10) {
        return O0(this, context, i10, 0, 0, 12, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIoTDevice>> M0(@Nullable Context context, int i10, int i11) {
        return O0(this, context, i10, i11, 0, 8, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIoTDevice>> N0(@Nullable Context context, int i10, int i11, int i12) {
        z<R> map = u0(context, f44821b, i10, i11, i12, "255.255.255.255", (Network) null).map(new b(TDPNetworkService$startIoTBroadcast$1.f44845a));
        f0.o(map, "startBroadcast(\n        …ce::class.java)\n        }");
        return map;
    }

    public final void N1() {
        f44831l.e();
    }

    public final void O1() {
        f44832m.e();
    }

    public final void P() {
        f44829j.j();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.tplink.apps.network.tdp.bean.TDPGenericDevice} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.tplink.apps.network.tdp.bean.TDPMeshDevice} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.tplink.apps.network.tdp.bean.TDPMeshDevice} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.reactivex.z<com.tplink.apps.network.tdp.bean.TDPGenericDevice> Q(@org.jetbrains.annotations.Nullable android.content.Context r31, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r32, @org.jetbrains.annotations.NotNull java.lang.String r33, @org.jetbrains.annotations.NotNull java.lang.String r34) {
        /*
            r30 = this;
            r0 = r33
            java.lang.String r1 = "targetDeviceTypes"
            r4 = r32
            kotlin.jvm.internal.f0.p(r4, r1)
            java.lang.String r1 = "targetDeviceKey"
            kotlin.jvm.internal.f0.p(r0, r1)
            java.lang.String r1 = "ip"
            r5 = r34
            kotlin.jvm.internal.f0.p(r5, r1)
            r30.O1()
            r6 = 1
            r7 = 300(0x12c, float:4.2E-43)
            r8 = 700(0x2bc, float:9.81E-43)
            r9 = 0
            r10 = 64
            r11 = 0
            r2 = r30
            r3 = r31
            io.reactivex.z r1 = L1(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.tplink.apps.network.tdp.TDPNetworkService$fetchTargetTdpDevice$1 r2 = com.tplink.apps.network.tdp.TDPNetworkService$fetchTargetTdpDevice$1.f44839a
            com.tplink.apps.network.tdp.i r3 = new com.tplink.apps.network.tdp.i
            r3.<init>(r2)
            io.reactivex.z r1 = r1.flatMap(r3)
            com.tplink.apps.network.tdp.TDPNetworkService$fetchTargetTdpDevice$2 r2 = new com.tplink.apps.network.tdp.TDPNetworkService$fetchTargetTdpDevice$2
            r2.<init>(r0)
            com.tplink.apps.network.tdp.j r3 = new com.tplink.apps.network.tdp.j
            r3.<init>(r2)
            io.reactivex.z r1 = r1.filter(r3)
            r2 = 1400(0x578, double:6.917E-321)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.z r1 = r1.timeout((long) r2, (java.util.concurrent.TimeUnit) r4)
            r2 = r30
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r2.U(r0)
            if (r0 != 0) goto L_0x0081
            com.tplink.apps.network.tdp.bean.TDPMeshDevice r0 = new com.tplink.apps.network.tdp.bean.TDPMeshDevice
            r3 = r0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 16777215(0xffffff, float:2.3509886E-38)
            r29 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
        L_0x0081:
            io.reactivex.z r0 = r1.defaultIfEmpty(r0)
            java.lang.String r1 = "targetDeviceKey: String,…eKey) ?: TDPMeshDevice())"
            kotlin.jvm.internal.f0.o(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.TDPNetworkService.Q(android.content.Context, java.util.List, java.lang.String, java.lang.String):io.reactivex.z");
    }

    @NotNull
    @JvmOverloads
    public final z<TDPIoTDevice> Q0(@Nullable Context context, @Nullable String str) {
        return S0(this, context, str, 0, 4, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<TDPIoTDevice> R0(@Nullable Context context, @Nullable String str, int i10) {
        z<U> cast = G0(context, str, f44821b, i10, (Network) null).filter(new h(TDPNetworkService$startIoTBroadcastRetry$1.f44846a)).cast(TDPIoTDevice.class);
        f0.o(cast, "startBroadcastRetry(cont…TDPIoTDevice::class.java)");
        return cast;
    }

    @Nullable
    public final Callable<String> T() {
        return f44835p;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> U0(@Nullable Context context) {
        return Z0(this, context, 0, 0, 0, (String) null, 30, (Object) null);
    }

    @Nullable
    public final Network V() {
        f fVar = f44829j;
        if (!(fVar.f() instanceof com.tplink.tdp.android.b)) {
            return null;
        }
        k.a f10 = fVar.f();
        f0.n(f10, "null cannot be cast to non-null type com.tplink.tdp.android.AndroidNetworkProxy");
        return ((com.tplink.tdp.android.b) f10).d();
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> V0(@Nullable Context context, int i10) {
        return Z0(this, context, i10, 0, 0, (String) null, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> W0(@Nullable Context context, int i10, int i11) {
        return Z0(this, context, i10, i11, 0, (String) null, 24, (Object) null);
    }

    @NotNull
    public final Map<String, TDPGenericDevice> X() {
        Map<String, TDPGenericDevice> map = f44830k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            if (((TDPGenericDevice) next.getValue()).isTtlValid()) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> X0(@Nullable Context context, int i10, int i11, int i12) {
        return Z0(this, context, i10, i11, i12, (String) null, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> Y0(@Nullable Context context, int i10, int i11, int i12, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> map = u0(context, f44822c, i10, i11, i12, str, (Network) null).map(new m(TDPNetworkService$startIspBroadcast$1.f44847a));
        f0.o(map, "startBroadcast(\n        …ce::class.java)\n        }");
        return map;
    }

    public final void Z(@Nullable Callable<String> callable) {
        f44835p = callable;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> a0(@Nullable Context context) {
        return g0(this, context, 0, 0, 0, (String) null, (List) null, 62, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> b0(@Nullable Context context, int i10) {
        return g0(this, context, i10, 0, 0, (String) null, (List) null, 60, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> b1(@Nullable Context context, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return f1(this, context, str, 0, 0, 0, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> c0(@Nullable Context context, int i10, int i11) {
        return g0(this, context, i10, i11, 0, (String) null, (List) null, 56, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> c1(@Nullable Context context, @NotNull String str, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return f1(this, context, str, i10, 0, 0, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> d0(@Nullable Context context, int i10, int i11, int i12) {
        return g0(this, context, i10, i11, i12, (String) null, (List) null, 48, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> d1(@Nullable Context context, @NotNull String str, int i10, int i11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return f1(this, context, str, i10, i11, 0, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> e0(@Nullable Context context, int i10, int i11, int i12, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return g0(this, context, i10, i11, i12, str, (List) null, 32, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPIspDevice>> e1(@Nullable Context context, @NotNull String str, int i10, int i11, int i12) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> map = K1(context, f44822c, str, i10, i11, i12, (Network) null).map(new o(TDPNetworkService$startIspUnicast$1.f44848a));
        f0.o(map, "startUnicast(\n          …PIspDevice::class.java) }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> f0(@Nullable Context context, int i10, int i11, int i12, @NotNull String str, @NotNull List<String> list) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(list, "targetDeviceTypes");
        z<R> map = u0(context, list, i10, i11, i12, str, (Network) null).map(new g(TDPNetworkService$startArcherBroadcast$1.f44840a));
        f0.o(map, "startBroadcast(\n        …ce::class.java)\n        }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> h1(@Nullable Context context) {
        return m1(this, context, 0, 0, 0, (String) null, 30, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> i0(@Nullable Context context, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return n0(this, context, str, 0, 0, 0, (List) null, 60, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> i1(@Nullable Context context, int i10) {
        return m1(this, context, i10, 0, 0, (String) null, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> j0(@Nullable Context context, @NotNull String str, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return n0(this, context, str, i10, 0, 0, (List) null, 56, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> j1(@Nullable Context context, int i10, int i11) {
        return m1(this, context, i10, i11, 0, (String) null, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> k0(@Nullable Context context, @NotNull String str, int i10, int i11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return n0(this, context, str, i10, i11, 0, (List) null, 48, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> k1(@Nullable Context context, int i10, int i11, int i12) {
        return m1(this, context, i10, i11, i12, (String) null, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> l0(@Nullable Context context, @NotNull String str, int i10, int i11, int i12) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return n0(this, context, str, i10, i11, i12, (List) null, 32, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> l1(@Nullable Context context, int i10, int i11, int i12, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> map = u0(context, u.l("HOMEWIFISYSTEM"), i10, i11, i12, str, (Network) null).map(new a(TDPNetworkService$startMeshBroadcast$1.f44849a));
        f0.o(map, "startBroadcast(\n        …ce::class.java)\n        }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPArcherDevice>> m0(@Nullable Context context, @NotNull String str, int i10, int i11, int i12, @NotNull List<String> list) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(list, "targetDeviceTypes");
        z<R> map = K1(context, list, str, i10, i11, i12, (Network) null).map(new k(TDPNetworkService$startArcherUnicast$1.f44841a));
        f0.o(map, "startUnicast(\n          …cherDevice::class.java) }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<TDPMeshDevice> o1(@Nullable Context context, @Nullable String str) {
        return r1(this, context, str, 0, (Network) null, 12, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> p0(@Nullable Context context, @NotNull List<String> list) {
        f0.p(list, "targetDeviceTypes");
        return v0(this, context, list, 0, 0, 0, (String) null, (Network) null, 124, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<TDPMeshDevice> p1(@Nullable Context context, @Nullable String str, int i10) {
        return r1(this, context, str, i10, (Network) null, 8, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> q0(@Nullable Context context, @NotNull List<String> list, int i10) {
        f0.p(list, "targetDeviceTypes");
        return v0(this, context, list, i10, 0, 0, (String) null, (Network) null, 120, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<TDPMeshDevice> q1(@Nullable Context context, @Nullable String str, int i10, @Nullable Network network) {
        z<U> cast = G0(context, str, u.l("HOMEWIFISYSTEM"), i10, network).filter(new p(TDPNetworkService$startMeshBroadcastRetry$1.f44850a)).cast(TDPMeshDevice.class);
        f0.o(cast, "startBroadcastRetry(cont…DPMeshDevice::class.java)");
        return cast;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> r0(@Nullable Context context, @NotNull List<String> list, int i10, int i11) {
        f0.p(list, "targetDeviceTypes");
        return v0(this, context, list, i10, i11, 0, (String) null, (Network) null, 112, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> s0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12) {
        f0.p(list, "targetDeviceTypes");
        return v0(this, context, list, i10, i11, i12, (String) null, (Network) null, 96, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> t0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12, @NotNull String str) {
        f0.p(list, "targetDeviceTypes");
        String str2 = str;
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return v0(this, context, list, i10, i11, i12, str2, (Network) null, 64, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> t1(@Nullable Context context, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x1(this, context, str, 0, 0, 0, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> u0(@Nullable Context context, @NotNull List<String> list, int i10, int i11, int i12, @NotNull String str, @Nullable Network network) {
        List<String> list2 = list;
        String str2 = str;
        f0.p(list, "targetDeviceTypes");
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<Map<String, TDPGenericDevice>> doOnSubscribe = K(new com.tplink.apps.network.tdp.bean.c(I(true, i10, i11, i12, context, network, G(list, str2, true)), list)).doOnSubscribe(new v(TDPNetworkService$startBroadcast$1.f44842a));
        f0.o(doOnSubscribe, "buildTdpTask(\n          …posable.add(disposable) }");
        return doOnSubscribe;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> u1(@Nullable Context context, @NotNull String str, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x1(this, context, str, i10, 0, 0, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> v1(@Nullable Context context, @NotNull String str, int i10, int i11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x1(this, context, str, i10, i11, 0, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPMeshDevice>> w1(@Nullable Context context, @NotNull String str, int i10, int i11, int i12) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> map = K1(context, u.l("HOMEWIFISYSTEM"), str, i10, i11, i12, (Network) null).map(new u(TDPNetworkService$startMeshUnicast$1.f44851a));
        f0.o(map, "startUnicast(\n          …MeshDevice::class.java) }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> x0(@Nullable Context context, @NotNull List<String> list) {
        f0.p(list, "targetDeviceTypes");
        return D0(this, context, list, 0, 0, 0, (String) null, (Network) null, 124, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> y0(@Nullable Context context, @NotNull List<String> list, int i10) {
        f0.p(list, "targetDeviceTypes");
        return D0(this, context, list, i10, 0, 0, (String) null, (Network) null, 120, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPGenericDevice>> z0(@Nullable Context context, @NotNull List<String> list, int i10, int i11) {
        f0.p(list, "targetDeviceTypes");
        return D0(this, context, list, i10, i11, 0, (String) null, (Network) null, 112, (Object) null);
    }

    public final void z1(@Nullable Context context, @Nullable Network network, @NotNull List<String> list, long j10) {
        f0.p(list, "targetDeviceTypes");
        td.a.e("TDP", "startTdpCacheAgingDaemon");
        io.reactivex.disposables.a aVar = f44833n;
        aVar.e();
        aVar.b(f44829j.e().subscribe(new l(TDPNetworkService$startTdpCacheAgingDaemon$1.f44852a)));
        aVar.b(z.timer(j10, TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.d()).filter(new q(TDPNetworkService$startTdpCacheAgingDaemon$2.f44853a)).flatMap(new r(new TDPNetworkService$startTdpCacheAgingDaemon$3(list))).flatMap(new s(new TDPNetworkService$startTdpCacheAgingDaemon$4(context, network, list))).repeatWhen(new t(new TDPNetworkService$startTdpCacheAgingDaemon$5(j10))).subscribe());
    }
}
