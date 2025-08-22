package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.DhcpInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.data.security.norton.model.g;
import com.tplink.apps.data.security.norton.model.h;
import com.tplink.apps.data.security.norton.model.i;
import com.tplink.apps.data.security.norton.model.j;
import com.tplink.apps.data.security.norton.repository.d;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.security.norton.bean.PortItemViewType;
import com.tplink.apps.feature.security.norton.utils.PortScanUtil;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.e;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ­\u00012\u00020\u0001:\u0002®\u0001B%\b\u0007\u0012\b\u0010ª\u0001\u001a\u00030©\u0001\u0012\u0006\u0010G\u001a\u00020D\u0012\u0006\u0010K\u001a\u00020H¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002J \u0010\u0018\u001a\u00020\u00062\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dJ\b\u0010 \u001a\u0004\u0018\u00010\u000bJ\u0006\u0010!\u001a\u00020\rJ\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0#J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0#J\u0006\u0010&\u001a\u00020\u0006J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0#J\u000e\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000bJ\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*J\u000e\u0010-\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u000bJ\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dJ\u0006\u0010/\u001a\u00020\u0006J\u000e\u00100\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000bJ\u000e\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0015J\u000e\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u00104\u001a\u00020\u0006J\u000e\u00105\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u00107\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002060\u0014j\b\u0012\u0004\u0012\u000206`\u00160\u001dJ\u0006\u00108\u001a\u00020\rJ\u0010\u0010:\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020\rJ\u0006\u0010;\u001a\u00020\u001aJ\u0016\u0010<\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020=J\u000e\u0010@\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010B\u001a\u0002062\u0006\u0010A\u001a\u00020\u0015J\u000e\u0010C\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010G\u001a\u00020D8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0#8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR*\u0010Q\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002060\u0014j\b\u0012\u0004\u0012\u000206`\u00160\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010MR\"\u0010V\u001a\u0010\u0012\f\u0012\n T*\u0004\u0018\u00010\u001a0\u001a0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010PR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010MR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00150]8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00150]8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010dR\u001f\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0#8\u0006¢\u0006\f\n\u0004\bp\u0010M\u001a\u0004\bd\u0010qR(\u0010x\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bs\u0010P\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR(\u0010|\u001a\b\u0012\u0004\u0012\u00020\r0\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\by\u0010P\u001a\u0004\bz\u0010u\"\u0004\b{\u0010wR)\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b}\u0010P\u001a\u0004\b~\u0010u\"\u0004\b\u0010wR-\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0001\u0010M\u001a\u0005\b\u0001\u0010q\"\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0006¢\u0006\u000e\n\u0005\b\u0001\u0010P\u001a\u0005\b\u0001\u0010uR+\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R+\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R4\u0010\u0001\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0001j\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0001R'\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u0002060\u0014j\b\u0012\u0004\u0012\u000206`\u00168\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010¡\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010 \u0001R(\u0010§\u0001\u001a\u00020=8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bB\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u001d\u0010¨\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010P¨\u0006¯\u0001"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lcom/tplink/apps/data/security/norton/model/j;", "portScanSetting", "Landroid/content/Context;", "context", "Lkotlin/d1;", "u0", "t0", "A0", "x0", "", "url", "", "isUrlValid", "", "timeStamp", "F", "pattern", "G", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/i;", "Lkotlin/collections/ArrayList;", "list", "q0", "getScanRange", "", "ip", "d0", "Landroidx/lifecycle/f0;", "Lcom/tplink/apps/data/security/norton/model/h;", "R", "O", "f0", "w0", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "S", "P", "z", "L", "host", "D", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "K", "U", "getScanProgress", "H", "j0", "it", "b0", "B0", "i0", "e0", "Lp8/e;", "getOpenPortInfoList", "checkHostValid", "needStoreData", "onScanFinish", "T", "s0", "Lcom/tplink/apps/data/security/norton/model/g;", "record", "r0", "Q", "scanResult", "C", "c0", "Lcom/tplink/apps/data/security/norton/repository/d;", "c", "Lcom/tplink/apps/data/security/norton/repository/d;", "portCheckerRepository", "Lq4/a;", "d", "Lq4/a;", "clientRepository", "e", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "errorCode", "f", "Landroidx/lifecycle/f0;", "openPortList", "g", "clearHistoryEvent", "kotlin.jvm.PlatformType", "h", "scanProcess", "i", "scanning", "Ljava/util/concurrent/locks/Lock;", "j", "Ljava/util/concurrent/locks/Lock;", "dequeLock", "Ljava/util/Deque;", "k", "Ljava/util/Deque;", "openingPorts", "l", "closePorts", "m", "Z", "isStartReceiver", "Landroid/content/BroadcastReceiver;", "n", "Landroid/content/BroadcastReceiver;", "connectivityReceiver", "Ljava/lang/Thread;", "o", "Ljava/lang/Thread;", "sendEventThread", "p", "isStopped", "q", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "showHistoryTimeInfo", "r", "Y", "()Landroidx/lifecycle/f0;", "p0", "(Landroidx/lifecycle/f0;)V", "scanResultMutableLiveData", "s", "M", "k0", "connectChangeResultMutableLiveData", "t", "W", "n0", "portOpenResultMutableLiveData", "u", "X", "o0", "(Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;)V", "portScanFinishResultMutableLiveData", "v", "a0", "targetHostLivedata", "w", "Ljava/lang/String;", "getTargetHost", "()Ljava/lang/String;", "setTargetHost", "(Ljava/lang/String;)V", "targetHost", "x", "N", "l0", "currentDeviceHost", "Lio/reactivex/disposables/b;", "y", "Lio/reactivex/disposables/b;", "counterDisposable", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "portProtocolDescMap", "A", "Ljava/util/ArrayList;", "tempOpenPortInfoList", "B", "I", "maxPortNum", "Lcom/tplink/apps/data/security/norton/model/g;", "V", "()Lcom/tplink/apps/data/security/norton/model/g;", "m0", "(Lcom/tplink/apps/data/security/norton/model/g;)V", "portCheckRecord", "historyData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/security/norton/repository/d;Lq4/a;)V", "E", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PortCheckerViewModel extends BaseSavedStateViewModel {
    @NotNull
    public static final a E = new a((u) null);
    public static final int F = -1108;
    public static final int G = -1111;
    public static final int H = -1;
    public static final long I = 300;
    public static final int J = 100;
    public static final int K = 255;
    public static final int L = 8;
    public static final int M = 16;
    public static final int P = 24;
    @NotNull
    private static final String Q = "00:00:00:00:00:00";
    @NotNull
    private static final String S = "ports_desc.xml";
    private static final int W = 0;
    private static final int X = 65535;
    @NotNull
    private static final String Y = "yyyy-MM-dd HH:mm:ss";
    @NotNull
    private static final String Z = "yyyy-MM-dd hh:mm:ss a";
    @NotNull
    private final ArrayList<e> A = new ArrayList<>();
    private int B;
    @NotNull
    private g C = new g("", new ArrayList(), "");
    @NotNull
    private final f0<h> D = new f0<>();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d f39923c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final q4.a f39924d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f39925e = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<ArrayList<e>> f39926f = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f39927g = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f39928h = new f0<>(0);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private SingleLiveEvent<Boolean> f39929i = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final Lock f39930j = new ReentrantLock();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final Deque<i> f39931k = new ArrayDeque();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final Deque<i> f39932l = new ArrayDeque();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f39933m = true;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private volatile BroadcastReceiver f39934n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public Thread f39935o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f39936p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent<String> f39937q = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private f0<String> f39938r = new f0<>();
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private f0<Boolean> f39939s = new f0<>();
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private f0<i> f39940t = new f0<>();
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private SingleLiveEvent<Boolean> f39941u = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final f0<String> f39942v = new f0<>();
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private String f39943w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private String f39944x;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    public io.reactivex.disposables.b f39945y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final HashMap<String, String> f39946z = new HashMap<>();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00108\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel$a;", "", "", "END_PORT", "I", "ERROR_CODE_NO_NETWORK", "ERROR_CODE_TARGET_HOST_UNREACHABLE", "FLAG", "", "NONE_BSSID", "Ljava/lang/String;", "NUM_100", "NUM_16", "NUM_24", "NUM_8", "PORTS_DESC_XML", "", "SEND_EVENT_PERIOD", "J", "START_PORT", "TIME_12_HOUR_FORMAT_PATTERN", "TIME_24_HOUR_FORMAT_PATTERN", "URL_INVALID", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel$b", "Lcom/tplink/apps/feature/security/norton/utils/PortScanUtil$a;", "Lcom/tplink/apps/data/security/norton/model/i;", "portScanResult", "Lkotlin/d1;", "a", "onFinish", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PortScanUtil.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerViewModel f39947a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f39948b;

        b(PortCheckerViewModel portCheckerViewModel, Context context) {
            this.f39947a = portCheckerViewModel;
            this.f39948b = context;
        }

        public void a(@Nullable i iVar) {
            this.f39947a.f39930j.lock();
            (iVar != null ? kotlin.jvm.internal.f0.g(iVar.h(), Boolean.TRUE) : false ? this.f39947a.f39931k : this.f39947a.f39932l).addLast(iVar);
            this.f39947a.f39930j.unlock();
        }

        public void onFinish() {
            this.f39947a.A0(this.f39948b);
            Thread u10 = this.f39947a.f39935o;
            if (u10 != null) {
                u10.interrupt();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PortCheckerViewModel(@NotNull m0 m0Var, @NotNull d dVar, @NotNull q4.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(dVar, "portCheckerRepository");
        kotlin.jvm.internal.f0.p(aVar, "clientRepository");
        this.f39923c = dVar;
        this.f39924d = aVar;
    }

    /* access modifiers changed from: private */
    public static final void A(PortCheckerViewModel portCheckerViewModel) {
        kotlin.jvm.internal.f0.p(portCheckerViewModel, "this$0");
        portCheckerViewModel.R().n(new h(new ArrayList()));
        portCheckerViewModel.f39927g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public final void A0(Context context) {
        if (this.f39934n != null) {
            try {
                context.getApplicationContext().unregisterReceiver(this.f39934n);
            } catch (IllegalArgumentException unused) {
                td.a.A("Receiver not registered");
            } catch (Throwable th2) {
                this.f39934n = null;
                throw th2;
            }
            this.f39934n = null;
        }
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E(PortCheckerViewModel portCheckerViewModel, ArrayList arrayList) {
        kotlin.jvm.internal.f0.p(portCheckerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(arrayList, "$list");
        portCheckerViewModel.R().n(new h(arrayList));
    }

    private final String F(Context context, long j10) {
        return G(j10, DateFormat.is24HourFormat(context) ? "yyyy-MM-dd HH:mm:ss" : Z);
    }

    private final String G(long j10, String str) {
        String format = new SimpleDateFormat(str, Locale.getDefault()).format(Long.valueOf(j10));
        kotlin.jvm.internal.f0.o(format, "simpleDateFormat.format(timeStamp)");
        return format;
    }

    /* access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String d0(int i10) {
        if (i10 == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10 & 255);
        sb2.append('.');
        sb2.append((i10 >> 8) & 255);
        sb2.append('.');
        sb2.append((i10 >> 16) & 255);
        sb2.append('.');
        sb2.append((i10 >> 24) & 255);
        return sb2.toString();
    }

    public static /* synthetic */ void g0(PortCheckerViewModel portCheckerViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        portCheckerViewModel.onScanFinish(z10);
    }

    private final String getScanRange() {
        s0 s0Var = s0.f92571a;
        String format = String.format("%d-%d", Arrays.copyOf(new Object[]{0, 65535}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    /* access modifiers changed from: private */
    public static final void h0(PortCheckerViewModel portCheckerViewModel, ArrayList arrayList) {
        kotlin.jvm.internal.f0.p(portCheckerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(arrayList, "$newList");
        portCheckerViewModel.R().n(new h(arrayList));
    }

    private final boolean isUrlValid(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Pattern compile = Pattern.compile("^(http(s)?://)?(www\\.)?[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+(:\\d+)*(/.*)*$");
        kotlin.jvm.internal.f0.o(compile, "compile(regex)");
        Matcher matcher = compile.matcher(str);
        kotlin.jvm.internal.f0.o(matcher, "pattern.matcher(url)");
        return matcher.find();
    }

    private final void q0(ArrayList<i> arrayList) {
        for (i iVar : arrayList) {
            Integer f10 = iVar.f();
            if (f10 != null) {
                f10.intValue();
                if (kotlin.jvm.internal.f0.g(iVar.h(), Boolean.TRUE)) {
                    this.C.g().add(iVar);
                    this.A.add(C(iVar));
                }
            }
        }
        this.f39926f.n(this.A);
    }

    private final void t0(Context context) {
        if (this.f39934n == null) {
            this.f39934n = new PortCheckerViewModel$startConnectivityListener$1(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.f39933m = true;
            context.getApplicationContext().registerReceiver(this.f39934n, intentFilter);
        }
    }

    private final void u0(j jVar, Context context) {
        t0(context);
        new Thread(new v(jVar, this, context)).start();
    }

    /* access modifiers changed from: private */
    public static final void v0(j jVar, PortCheckerViewModel portCheckerViewModel, Context context) {
        kotlin.jvm.internal.f0.p(portCheckerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(context, "$context");
        if (jVar == null) {
            portCheckerViewModel.A0(context);
            portCheckerViewModel.f39938r.n("error");
        }
        portCheckerViewModel.f39930j.lock();
        portCheckerViewModel.f39931k.clear();
        portCheckerViewModel.f39932l.clear();
        portCheckerViewModel.f39930j.unlock();
        String str = null;
        PortScanUtil.PortScanStatus n10 = jVar != null ? PortScanUtil.f39734a.n(jVar, new b(portCheckerViewModel, context)) : null;
        portCheckerViewModel.f39936p = false;
        portCheckerViewModel.x0();
        if (n10 == PortScanUtil.PortScanStatus.EMPTY_LISTENER || n10 == PortScanUtil.PortScanStatus.MULTIPLE_SCAN_ERROR) {
            portCheckerViewModel.A0(context);
            return;
        }
        portCheckerViewModel.A0(context);
        f0<String> f0Var = portCheckerViewModel.f39938r;
        if (n10 != null) {
            str = n10.getValue();
        }
        f0Var.n(str);
    }

    private final void x0() {
        Thread thread = new Thread(new s(this));
        this.f39935o = thread;
        thread.start();
    }

    /* access modifiers changed from: private */
    public static final void y0(PortCheckerViewModel portCheckerViewModel) {
        i iVar;
        kotlin.jvm.internal.f0.p(portCheckerViewModel, "this$0");
        while (true) {
            Thread thread = portCheckerViewModel.f39935o;
            boolean z10 = false;
            if (thread != null && !thread.isInterrupted()) {
                z10 = true;
            }
            if (!z10) {
                break;
            }
            try {
                Thread.sleep(300);
                portCheckerViewModel.f39930j.lock();
                if (!portCheckerViewModel.f39931k.isEmpty()) {
                    i removeFirst = portCheckerViewModel.f39931k.removeFirst();
                    kotlin.jvm.internal.f0.o(removeFirst, "openingPorts.removeFirst()");
                    iVar = removeFirst;
                } else if (!portCheckerViewModel.f39932l.isEmpty()) {
                    int random = (int) (Math.random() * ((double) portCheckerViewModel.f39932l.size()));
                    while (true) {
                        int i10 = random - 1;
                        if (random <= 0 || portCheckerViewModel.f39932l.size() <= 1) {
                            i removeLast = portCheckerViewModel.f39932l.removeLast();
                            kotlin.jvm.internal.f0.o(removeLast, "closePorts.removeLast()");
                            iVar = removeLast;
                            portCheckerViewModel.f39932l.clear();
                        } else {
                            portCheckerViewModel.f39932l.removeLast();
                            random = i10;
                        }
                    }
                    i removeLast2 = portCheckerViewModel.f39932l.removeLast();
                    kotlin.jvm.internal.f0.o(removeLast2, "closePorts.removeLast()");
                    iVar = removeLast2;
                    portCheckerViewModel.f39932l.clear();
                } else {
                    portCheckerViewModel.f39930j.unlock();
                }
                portCheckerViewModel.f39940t.n(iVar);
                portCheckerViewModel.f39930j.unlock();
            } catch (Exception unused) {
            }
        }
        if (portCheckerViewModel.f39936p || portCheckerViewModel.f39931k.isEmpty()) {
            portCheckerViewModel.f39941u.n(Boolean.TRUE);
        } else {
            portCheckerViewModel.f39945y = z.interval(300, 300, TimeUnit.MILLISECONDS).subscribe(new u(new PortCheckerViewModel$startSendEvent$1$1(portCheckerViewModel)));
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void B0(@NotNull Context context) {
        io.reactivex.disposables.b bVar;
        kotlin.jvm.internal.f0.p(context, "context");
        this.f39930j.lock();
        this.f39931k.clear();
        this.f39932l.clear();
        this.f39930j.unlock();
        Thread thread = this.f39935o;
        if (thread != null) {
            thread.interrupt();
        }
        io.reactivex.disposables.b bVar2 = this.f39945y;
        if (!(bVar2 != null && bVar2.isDisposed()) && (bVar = this.f39945y) != null) {
            bVar.dispose();
        }
        this.f39936p = true;
        A0(context);
        PortScanUtil.f39734a.q();
        onScanFinish(false);
    }

    @NotNull
    public final e C(@NotNull i iVar) {
        kotlin.jvm.internal.f0.p(iVar, "scanResult");
        String valueOf = String.valueOf(iVar.f());
        String str = this.f39946z.get(valueOf);
        if (str == null || str.length() == 0) {
            str = "--";
        }
        return new e(PortItemViewType.NORMAL, valueOf, str);
    }

    public final void D(@NotNull String str) {
        ArrayList<g> arrayList;
        T t10;
        kotlin.jvm.internal.f0.p(str, "host");
        h f10 = R().f();
        if (f10 == null || (arrayList = f10.d()) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it2.next();
            if (kotlin.jvm.internal.f0.g(((g) t10).f(), str)) {
                break;
            }
        }
        g gVar = (g) t10;
        if (gVar != null) {
            arrayList.remove(gVar);
            this.f39923c.e(new h(arrayList)).N0(io.reactivex.schedulers.b.d()).M(new t(this, arrayList)).J0();
        }
    }

    public final void H() {
        this.f39923c.c().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new z(new PortCheckerViewModel$getAllHistoryFromStore$1(this)), new a0(new PortCheckerViewModel$getAllHistoryFromStore$2(this)));
    }

    @NotNull
    public final List<ClientSampleModel> K() {
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f39924d.b()) {
            if (((ClientSampleModel) next).X()) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.p5(arrayList, com.tplink.apps.data.client.model.e.j());
    }

    @NotNull
    public final SingleLiveEvent<Boolean> L() {
        return this.f39927g;
    }

    @NotNull
    public final f0<Boolean> M() {
        return this.f39939s;
    }

    @Nullable
    public final String N() {
        return this.f39944x;
    }

    @Nullable
    public final String O() {
        return this.f39923c.b();
    }

    @NotNull
    public final SingleLiveEvent<Integer> P() {
        return this.f39925e;
    }

    @NotNull
    public final String Q(@NotNull Context context) {
        DhcpInfo dhcpInfo;
        kotlin.jvm.internal.f0.p(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
        return d0((wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) ? 0 : dhcpInfo.gateway);
    }

    @NotNull
    public final f0<h> R() {
        return this.D;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> S() {
        return this.f39929i;
    }

    public final int T() {
        return this.f39923c.a();
    }

    @NotNull
    public final ClientSampleModel U(@NotNull String str) {
        Object obj;
        String str2 = str;
        kotlin.jvm.internal.f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        Iterator it2 = K().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (kotlin.jvm.internal.f0.g(((ClientSampleModel) obj).K(), str2)) {
                break;
            }
        }
        ClientSampleModel clientSampleModel = (ClientSampleModel) obj;
        return clientSampleModel == null ? new ClientSampleModel((String) null, (String) null, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32767, (u) null) : clientSampleModel;
    }

    @NotNull
    public final g V() {
        return this.C;
    }

    @NotNull
    public final f0<i> W() {
        return this.f39940t;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> X() {
        return this.f39941u;
    }

    @NotNull
    public final f0<String> Y() {
        return this.f39938r;
    }

    @NotNull
    public final SingleLiveEvent<String> Z() {
        return this.f39937q;
    }

    @NotNull
    public final f0<String> a0() {
        return this.f39942v;
    }

    public final void b0(@NotNull i iVar) {
        Integer f10;
        kotlin.jvm.internal.f0.p(iVar, "it");
        Boolean f11 = this.f39929i.f();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.f0.g(f11, bool) && (f10 = iVar.f()) != null) {
            int intValue = f10.intValue();
            if (intValue > this.B) {
                this.B = intValue;
                PortItemViewType portItemViewType = PortItemViewType.FOOTER;
                e eVar = new e(portItemViewType, String.valueOf(intValue), "");
                if (this.A.size() > 0) {
                    if (this.A.get(0).h() == portItemViewType) {
                        this.A.remove(0);
                    }
                    this.A.add(0, eVar);
                } else {
                    this.A.add(eVar);
                }
            }
            if (kotlin.jvm.internal.f0.g(iVar.h(), bool)) {
                this.C.g().add(iVar);
                e C2 = C(iVar);
                if (this.A.size() > 0) {
                    this.A.add(1, C2);
                } else {
                    this.A.add(C2);
                }
            }
            this.f39926f.n(this.A);
            int i10 = (intValue * 100) / 65535;
            Integer f12 = this.f39928h.f();
            if (f12 == null) {
                f12 = 0;
            }
            kotlin.jvm.internal.f0.o(f12, "scanProcess.value ?: 0");
            if (f12.intValue() < i10 && kotlin.jvm.internal.f0.g(this.f39929i.f(), bool)) {
                this.f39928h.n(Integer.valueOf(i10));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f A[Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0094 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c0(@org.jetbrains.annotations.NotNull android.content.Context r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r8.f39946z
            r0.clear()
            android.content.res.AssetManager r9 = r9.getAssets()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            java.lang.String r0 = "ports_desc.xml"
            java.io.InputStream r9 = r9.open(r0)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            java.lang.String r0 = "context.assets.open(PORTS_DESC_XML)"
            kotlin.jvm.internal.f0.o(r9, r0)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            org.xmlpull.v1.XmlPullParser r0 = android.util.Xml.newPullParser()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            java.lang.String r1 = "UTF-8"
            r0.setInput(r9, r1)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            int r9 = r0.getEventType()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0029:
            r4 = 1
            if (r9 == r4) goto L_0x00a2
            r5 = 2
            java.lang.String r6 = "port"
            r7 = 0
            if (r9 == r5) goto L_0x0061
            r5 = 3
            if (r9 == r5) goto L_0x0037
            goto L_0x0094
        L_0x0037:
            java.lang.String r9 = r0.getName()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r6)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r9 == 0) goto L_0x0094
            if (r2 == 0) goto L_0x004c
            int r9 = r2.length()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r9 != 0) goto L_0x004a
            goto L_0x004c
        L_0x004a:
            r9 = r7
            goto L_0x004d
        L_0x004c:
            r9 = r4
        L_0x004d:
            if (r9 != 0) goto L_0x0094
            if (r3 == 0) goto L_0x0059
            int r9 = r3.length()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r9 != 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r4 = r7
        L_0x0059:
            if (r4 != 0) goto L_0x0094
            java.util.HashMap<java.lang.String, java.lang.String> r9 = r8.f39946z     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            r9.put(r2, r3)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            goto L_0x0094
        L_0x0061:
            java.lang.String r9 = r0.getName()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r6)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r9 == 0) goto L_0x0094
            int r9 = r0.getAttributeCount()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            int r9 = r9 - r4
            r2 = r1
            r3 = r2
            if (r9 < 0) goto L_0x0094
        L_0x0074:
            java.lang.String r4 = r0.getAttributeName(r7)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            java.lang.String r5 = r0.getAttributeValue(r7)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            java.lang.String r6 = "name"
            boolean r6 = kotlin.jvm.internal.f0.g(r4, r6)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r6 == 0) goto L_0x0086
            r2 = r5
            goto L_0x008f
        L_0x0086:
            java.lang.String r6 = "desc"
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r6)     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            if (r4 == 0) goto L_0x008f
            r3 = r5
        L_0x008f:
            if (r7 == r9) goto L_0x0094
            int r7 = r7 + 1
            goto L_0x0074
        L_0x0094:
            int r9 = r0.next()     // Catch:{ XmlPullParserException -> 0x009e, IOException -> 0x0099 }
            goto L_0x0029
        L_0x0099:
            r9 = move-exception
            r9.printStackTrace()
            goto L_0x00a2
        L_0x009e:
            r9 = move-exception
            r9.printStackTrace()
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel.c0(android.content.Context):void");
    }

    public final boolean checkHostValid() {
        return isUrlValid(this.f39943w);
    }

    public final boolean e0(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        kotlin.jvm.internal.f0.n(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        return connectionInfo != null && !TextUtils.isEmpty(connectionInfo.getBSSID()) && !kotlin.jvm.internal.f0.g(connectionInfo.getBSSID(), "00:00:00:00:00:00");
    }

    public final boolean f0() {
        return this.f39923c.d();
    }

    @NotNull
    public final f0<ArrayList<e>> getOpenPortInfoList() {
        return this.f39926f;
    }

    @NotNull
    public final f0<Integer> getScanProgress() {
        return this.f39928h;
    }

    @Nullable
    public final String getTargetHost() {
        return this.f39943w;
    }

    public final void i0() {
        PortScanUtil.f39734a.k();
    }

    public final void j0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "host");
        this.f39942v.n(str);
        this.f39943w = str;
    }

    public final void k0(@NotNull f0<Boolean> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f39939s = f0Var;
    }

    public final void l0(@Nullable String str) {
        this.f39944x = str;
    }

    public final void m0(@NotNull g gVar) {
        kotlin.jvm.internal.f0.p(gVar, "<set-?>");
        this.C = gVar;
    }

    public final void n0(@NotNull f0<i> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f39940t = f0Var;
    }

    public final void o0(@NotNull SingleLiveEvent<Boolean> singleLiveEvent) {
        kotlin.jvm.internal.f0.p(singleLiveEvent, "<set-?>");
        this.f39941u = singleLiveEvent;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0087, code lost:
        if (r6 == null) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e6, code lost:
        if (kotlin.jvm.internal.f0.g(r5.f39943w, r5.f39944x) == false) goto L_0x00e8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScanFinish(boolean r6) {
        /*
            r5 = this;
            com.tplink.apps.extensions.livedata.SingleLiveEvent<java.lang.Boolean> r0 = r5.f39929i
            java.lang.Object r0 = r0.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x000f
            return
        L_0x000f:
            androidx.lifecycle.f0<java.lang.Integer> r0 = r5.f39928h
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.n(r2)
            java.util.ArrayList<p8.e> r0 = r5.A
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0036
            java.util.ArrayList<p8.e> r0 = r5.A
            java.lang.Object r0 = r0.get(r1)
            p8.e r0 = (p8.e) r0
            com.tplink.apps.feature.security.norton.bean.PortItemViewType r0 = r0.h()
            com.tplink.apps.feature.security.norton.bean.PortItemViewType r2 = com.tplink.apps.feature.security.norton.bean.PortItemViewType.FOOTER
            if (r0 != r2) goto L_0x0036
            java.util.ArrayList<p8.e> r0 = r5.A
            r0.remove(r1)
        L_0x0036:
            androidx.lifecycle.f0<java.util.ArrayList<p8.e>> r0 = r5.f39926f
            java.util.ArrayList<p8.e> r2 = r5.A
            r0.n(r2)
            androidx.lifecycle.f0<java.lang.String> r0 = r5.f39938r
            java.lang.Object r0 = r0.f()
            java.lang.String r0 = (java.lang.String) r0
            com.tplink.apps.feature.security.norton.utils.PortScanUtil$PortScanStatus r2 = com.tplink.apps.feature.security.norton.utils.PortScanUtil.PortScanStatus.URL_INVALID
            java.lang.String r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r2 == 0) goto L_0x005e
            com.tplink.apps.extensions.livedata.SingleLiveEvent r0 = r5.P()
            r2 = -1
        L_0x0056:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.n(r2)
            goto L_0x0071
        L_0x005e:
            com.tplink.apps.feature.security.norton.utils.PortScanUtil$PortScanStatus r2 = com.tplink.apps.feature.security.norton.utils.PortScanUtil.PortScanStatus.NETWORK_ERROR
            java.lang.String r2 = r2.getValue()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0071
            com.tplink.apps.extensions.livedata.SingleLiveEvent r0 = r5.P()
            r2 = -1111(0xfffffffffffffba9, float:NaN)
            goto L_0x0056
        L_0x0071:
            if (r6 == 0) goto L_0x0124
            boolean r6 = r5.f39936p
            if (r6 != 0) goto L_0x0124
            androidx.lifecycle.f0 r6 = r5.R()
            java.lang.Object r6 = r6.f()
            com.tplink.apps.data.security.norton.model.h r6 = (com.tplink.apps.data.security.norton.model.h) r6
            if (r6 == 0) goto L_0x0089
            java.util.ArrayList r6 = r6.d()
            if (r6 != 0) goto L_0x008e
        L_0x0089:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x008e:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L_0x0096
        L_0x0094:
            r0 = r1
            goto L_0x00b3
        L_0x0096:
            java.util.Iterator r0 = r6.iterator()
        L_0x009a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0094
            java.lang.Object r2 = r0.next()
            com.tplink.apps.data.security.norton.model.g r2 = (com.tplink.apps.data.security.norton.model.g) r2
            java.lang.String r2 = r2.f()
            java.lang.String r3 = r5.f39943w
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x009a
            r0 = 1
        L_0x00b3:
            if (r0 == 0) goto L_0x00de
            java.util.Iterator r0 = r6.iterator()
        L_0x00b9:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00d3
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.apps.data.security.norton.model.g r3 = (com.tplink.apps.data.security.norton.model.g) r3
            java.lang.String r3 = r3.f()
            java.lang.String r4 = r5.f39943w
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x00b9
            goto L_0x00d4
        L_0x00d3:
            r2 = 0
        L_0x00d4:
            com.tplink.apps.data.security.norton.model.g r2 = (com.tplink.apps.data.security.norton.model.g) r2
            java.util.Collection r0 = kotlin.jvm.internal.t0.a(r6)
            r0.remove(r2)
            goto L_0x00e8
        L_0x00de:
            java.lang.String r0 = r5.f39943w
            java.lang.String r2 = r5.f39944x
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 != 0) goto L_0x00ed
        L_0x00e8:
            com.tplink.apps.data.security.norton.model.g r0 = r5.C
            r6.add(r1, r0)
        L_0x00ed:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r6.size()
            int r3 = r5.T()
            if (r2 <= r3) goto L_0x0106
            int r2 = r5.T()
            java.util.List r6 = r6.subList(r1, r2)
            java.util.Collection r6 = (java.util.Collection) r6
        L_0x0106:
            r0.addAll(r6)
            com.tplink.apps.data.security.norton.repository.d r6 = r5.f39923c
            com.tplink.apps.data.security.norton.model.h r1 = new com.tplink.apps.data.security.norton.model.h
            r1.<init>(r0)
            io.reactivex.a r6 = r6.e(r1)
            io.reactivex.h0 r1 = io.reactivex.schedulers.b.d()
            io.reactivex.a r6 = r6.N0(r1)
            com.tplink.apps.feature.security.norton.viewmodel.w r1 = new com.tplink.apps.feature.security.norton.viewmodel.w
            r1.<init>(r5, r0)
            r6.K0(r1)
        L_0x0124:
            com.tplink.apps.extensions.livedata.SingleLiveEvent<java.lang.Boolean> r6 = r5.f39929i
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel.onScanFinish(boolean):void");
    }

    public final void p0(@NotNull f0<String> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f39938r = f0Var;
    }

    public final void r0(@NotNull g gVar) {
        kotlin.jvm.internal.f0.p(gVar, "record");
        this.f39929i.n(Boolean.FALSE);
        this.A.clear();
        q0(gVar.g());
        this.f39937q.n(gVar.h());
    }

    public final void s0(@NotNull String str, @NotNull Context context) {
        kotlin.jvm.internal.f0.p(str, "host");
        kotlin.jvm.internal.f0.p(context, "context");
        this.f39943w = str;
        this.f39928h.n(0);
        this.B = 0;
        this.C = new g(str, new ArrayList(), F(context, System.currentTimeMillis()));
        this.A.clear();
        this.f39926f.n(this.A);
        u0(new j(str, getScanRange(), (Integer) null), context);
        this.f39929i.n(Boolean.TRUE);
    }

    public final void setTargetHost(@Nullable String str) {
        this.f39943w = str;
    }

    public final void w0(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        String Q2 = Q(context);
        this.f39944x = Q2;
        if (Q2.length() == 0) {
            this.f39925e.n(Integer.valueOf(F));
        } else {
            s0(Q2, context);
        }
    }

    public final void z() {
        this.f39923c.e(new h((ArrayList<g>) null)).N0(io.reactivex.schedulers.b.d()).M(new x(this)).O(new y(new PortCheckerViewModel$clearAllHistory$2(this))).J0();
    }
}
