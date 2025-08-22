package com.tplink.apps.network.tmp;

import android.net.Network;
import android.util.ArrayMap;
import bf.h;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.apps.network.tmp.bean.AppResponse;
import com.tplink.apps.network.tmp.exception.TMPClientException;
import com.tplink.libtputility.id.a;
import com.tplink.tmp.business.g;
import com.tplink.tmp.client.e;
import com.tplink.tmp.tmp.i0;
import com.tplink.tmp.transport.a;
import com.tplink.tmp.transport.ata.i;
import com.tplink.tmp.transport.ssh2.j;
import com.tplink.tmp.transport.tls.m;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\u00020\u0001:\u0003MNUBF\b\u0000\u0012\u0006\u0010P\u001a\u00020/\u0012\u0006\u0010\u001a\u00020~\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\t\u0010\u0001\u001a\u0004\u0018\u000101\u0012\b\u0010}\u001a\u0004\u0018\u00010z\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001¢\u0006\u0006\b\u0001\u0010\u0001J@\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0002J>\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0016\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0002J1\u0010\u0017\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001b\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J<\u0010\u001f\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010 \u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010#\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\u0006\u0010\u0003\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u0006\u0010\u0002\u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$J\u0006\u0010,\u001a\u00020\u0014J\u000e\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020$J\u0016\u00103\u001a\u00020\u00142\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201J\u0006\u00104\u001a\u00020\u0014J\u0010\u00105\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010/J\u0006\u00106\u001a\u00020\u0014J\u0006\u00107\u001a\u00020\u0014J\u0006\u00108\u001a\u00020\u0014J\u0010\u0010;\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u000109J\u0010\u0010>\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010<J\u0016\u0010B\u001a\u00020A2\u0006\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020/J\u0016\u0010C\u001a\u00020A2\u0006\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020/J\u0006\u0010D\u001a\u00020AJ=\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010F\u001a\u00020E2\u0006\u00102\u001a\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\bG\u0010HJE\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010F\u001a\u00020E2\u0006\u00102\u001a\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\bI\u0010JJ\u001c\u0010M\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002010L2\u0006\u0010K\u001a\u00020/H\u0016J\u0010\u0010N\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016R\u0014\u0010P\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010VR \u0010[\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002010X8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010OR\u0016\u0010_\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010\u000bR\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010e\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110X8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010ZR\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010pR.\u0010w\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020$ t*\n\u0012\u0004\u0012\u00020$\u0018\u00010s0s0r8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010y\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010\u000bR\u0014\u0010}\u001a\u00020z8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/network/tmp/AppClient;", "Lbf/h$a;", "P", "T", "Lcom/tplink/apps/network/tmp/bean/AppRequest;", "request", "Ljava/lang/Class;", "clazz", "", "timeout", "Lio/reactivex/z;", "Z", "Lcom/tplink/tmp/client/g;", "Lcom/tplink/tmp/client/h;", "a0", "t0", "cmdID", "Lcom/tplink/apps/network/tmp/AppRequestPreHandler;", "Y", "commandRemark", "Lkotlin/d1;", "H", "tmpResult", "L", "(Lcom/tplink/apps/network/tmp/bean/AppRequest;Ljava/lang/Object;)V", "", "throwable", "M", "G", "Lcom/tplink/apps/network/tmp/bean/AppResponse;", "response", "X", "N", "Lcom/tplink/apps/network/tmp/exception/TMPClientException;", "exceptionResult", "F0", "", "W", "R", "O", "U", "S", "V", "Q", "A0", "init", "C0", "", "transportType", "Lcom/tplink/tmp/transport/a;", "params", "G0", "y0", "x0", "I", "E0", "z0", "Lcom/tplink/apps/network/tmp/AppClient$c;", "localNetworkDiscoverListener", "D0", "Lcom/tplink/apps/network/tmp/AppClient$a;", "clientEventListener", "B0", "remotePath", "localPath", "Lio/reactivex/a;", "K", "J0", "w0", "Lcom/tplink/apps/network/tmp/y;", "cmd", "k0", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;)Lio/reactivex/z;", "l0", "(Lcom/tplink/apps/network/tmp/y;Ljava/lang/Object;Ljava/lang/Class;J)Lio/reactivex/z;", "transportHostId", "", "a", "b", "Ljava/lang/String;", "clientId", "Lcom/tplink/tmp/client/e;", "Lcom/tplink/tmp/client/e;", "realClient", "Lbf/h;", "c", "Lbf/h;", "transportAdapter", "", "d", "Ljava/util/Map;", "cacheTransportParams", "e", "activeTransportLayerType", "f", "ssh2AutoReconnect", "g", "Lcom/tplink/apps/network/tmp/AppClient$c;", "h", "Lcom/tplink/apps/network/tmp/AppClient$a;", "i", "commandPool", "Ljava/util/concurrent/atomic/AtomicReference;", "j", "Ljava/util/concurrent/atomic/AtomicReference;", "clientDisconnectedException", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "clientConnecting", "Ljava/util/concurrent/atomic/AtomicLong;", "l", "Ljava/util/concurrent/atomic/AtomicLong;", "postRequestCount", "Lio/reactivex/subjects/a;", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "m", "Lio/reactivex/subjects/a;", "clientSyncSubject", "n", "clientSyncFirstConnecting", "Lcom/tplink/apps/network/tmp/x;", "o", "Lcom/tplink/apps/network/tmp/x;", "appClientRetryStrategy", "Lcom/tplink/tmp/business/h;", "businessLayerFactory", "Lcom/tplink/tmp/tmp/i0;", "tmpLayerFactory", "transportParams", "Lcom/tplink/tmp/business/g$a;", "appBusinessEventListener", "<init>", "(Ljava/lang/String;Lcom/tplink/tmp/business/h;Lcom/tplink/tmp/tmp/i0;Lcom/tplink/tmp/transport/a;Lcom/tplink/apps/network/tmp/x;Lcom/tplink/tmp/business/g$a;)V", "p", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class AppClient implements h.a {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final b f44943p = new b((u) null);
    @NotNull
    @Deprecated

    /* renamed from: q  reason: collision with root package name */
    private static final String f44944q = "AppClient";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f44945a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f44946b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h f44947c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, com.tplink.tmp.transport.a> f44948d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f44949e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f44950f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private c f44951g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f44952h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Map<Long, AppRequestPreHandler<?>> f44953i = new ArrayMap();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final AtomicReference<TMPClientException> f44954j = new AtomicReference<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final AtomicBoolean f44955k = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final AtomicLong f44956l = new AtomicLong();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final io.reactivex.subjects.a<k<Boolean>> f44957m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f44958n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final x f44959o;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J.\u0010\r\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tmp/AppClient$a;", "", "Lkotlin/d1;", "i", "Lcom/tplink/apps/network/tmp/exception/TMPClientException;", "exception", "j", "Lcom/tplink/apps/network/tmp/bean/AppRequest;", "request", "Lcom/tplink/apps/network/tmp/bean/AppResponse;", "response", "", "throwable", "a", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable AppRequest<?> appRequest, @Nullable AppResponse<?> appResponse, @Nullable Throwable th2);

        void i();

        void j(@Nullable TMPClientException tMPClientException);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/network/tmp/AppClient$b;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tmp/AppClient$c;", "", "", "clientId", "ip", "e", "Landroid/net/Network;", "d", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        @Nullable
        Network d(@NotNull String str, @Nullable String str2);

        @Nullable
        String e(@NotNull String str, @NotNull String str2);
    }

    public AppClient(@NotNull String str, @NotNull com.tplink.tmp.business.h hVar, @NotNull i0 i0Var, @Nullable com.tplink.tmp.transport.a aVar, @Nullable x xVar, @Nullable g.a aVar2) {
        List list;
        f0.p(str, e.f17503d);
        f0.p(hVar, "businessLayerFactory");
        f0.p(i0Var, "tmpLayerFactory");
        this.f44945a = str;
        ArrayMap arrayMap = new ArrayMap();
        this.f44948d = arrayMap;
        io.reactivex.subjects.a<k<Boolean>> m10 = io.reactivex.subjects.a.m(k.f29754e.g(Boolean.FALSE));
        f0.o(m10, "createDefault(success(false))");
        this.f44957m = m10;
        if (aVar != null) {
            String e10 = aVar.e();
            f0.o(e10, "transportParams.transportType");
            G0(e10, aVar);
            list = u.l(aVar);
        } else {
            list = null;
        }
        h hVar2 = new h(str, list, this);
        this.f44947c = hVar2;
        e c10 = new e.b().e(hVar).g(i0Var).h(hVar2).d(aVar2).c();
        f0.o(c10, "Builder()\n            .s…ner)\n            .build()");
        this.f44946b = c10;
        this.f44959o = xVar == null ? new c0(arrayMap) : xVar;
    }

    private final void F0(TMPClientException tMPClientException) {
        if (!f0.g(this.f44954j.getAndSet(tMPClientException), tMPClientException)) {
            this.f44950f = R();
            a aVar = this.f44952h;
            if (aVar != null) {
                aVar.j(tMPClientException);
            }
        }
    }

    private final void G() {
        boolean isEmpty;
        synchronized (this.f44953i) {
            isEmpty = this.f44953i.isEmpty();
            d1 d1Var = d1.f92397a;
        }
        if (isEmpty && W()) {
            this.f44947c.V();
        }
    }

    /* access modifiers changed from: private */
    public final void H(AppRequestPreHandler<?> appRequestPreHandler) {
        if (appRequestPreHandler != null) {
            appRequestPreHandler.b();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (r6 == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean H0(com.tplink.apps.network.tmp.AppClient r6, com.tplink.tmp.transport.a r7, java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "$params"
            kotlin.jvm.internal.f0.p(r7, r0)
            com.tplink.apps.network.tmp.AppClient$c r0 = r6.f44951g
            if (r0 == 0) goto L_0x001b
            java.lang.String r6 = r6.f44945a
            java.lang.String r1 = "serverHost"
            kotlin.jvm.internal.f0.o(r8, r1)
            java.lang.String r6 = r0.e(r6, r8)
            if (r6 != 0) goto L_0x0026
        L_0x001b:
            com.tplink.tmp.transport.tls.m r7 = (com.tplink.tmp.transport.tls.m) r7
            java.lang.String r6 = r7.r()
            java.lang.String r7 = "params.serverMac"
            kotlin.jvm.internal.f0.o(r6, r7)
        L_0x0026:
            r0 = r6
            r1 = 45
            r2 = 58
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r6 = kotlin.text.u.j2(r0, r1, r2, r3, r4, r5)
            r7 = 1
            boolean r6 = kotlin.text.u.K1(r9, r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tmp.AppClient.H0(com.tplink.apps.network.tmp.AppClient, com.tplink.tmp.transport.a, java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (r6 == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean I0(com.tplink.apps.network.tmp.AppClient r6, com.tplink.tmp.transport.a r7, java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "$params"
            kotlin.jvm.internal.f0.p(r7, r0)
            com.tplink.apps.network.tmp.AppClient$c r0 = r6.f44951g
            if (r0 == 0) goto L_0x001b
            java.lang.String r6 = r6.f44945a
            java.lang.String r1 = "serverHost"
            kotlin.jvm.internal.f0.o(r8, r1)
            java.lang.String r6 = r0.e(r6, r8)
            if (r6 != 0) goto L_0x0026
        L_0x001b:
            com.tplink.tmp.transport.ssh2.j r7 = (com.tplink.tmp.transport.ssh2.j) r7
            java.lang.String r6 = r7.t()
            java.lang.String r7 = "params.sshServerMac"
            kotlin.jvm.internal.f0.o(r6, r7)
        L_0x0026:
            r0 = r6
            r1 = 45
            r2 = 58
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r6 = kotlin.text.u.j2(r0, r1, r2, r3, r4, r5)
            r7 = 1
            boolean r6 = kotlin.text.u.K1(r9, r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tmp.AppClient.I0(com.tplink.apps.network.tmp.AppClient, com.tplink.tmp.transport.a, java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public static final void J(AppClient appClient) {
        f0.p(appClient, "this$0");
        appClient.f44946b.e();
    }

    /* access modifiers changed from: private */
    public final <P, T> void L(AppRequest<P> appRequest, T t10) {
        AppRequestPreHandler<?> Y = Y(appRequest.getCmdID());
        if (Y != null) {
            Y.j(t10);
        }
    }

    /* access modifiers changed from: private */
    public final <P> void M(AppRequest<P> appRequest, Throwable th2) {
        AppRequestPreHandler<?> Y = Y(appRequest.getCmdID());
        if (Y != null) {
            Y.h(th2);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N(java.lang.Throwable r5) {
        /*
            r4 = this;
            io.reactivex.subjects.a<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r0 = r4.f44957m
            java.lang.Object r0 = r0.n()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.f44955k
            r2 = 1
            r3 = 0
            r1.compareAndSet(r2, r3)
            if (r5 != 0) goto L_0x002b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r0.c()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x002b
            io.reactivex.subjects.a<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r0 = r4.f44957m
            com.tplink.apps.extensions.resource.k$a r1 = com.tplink.apps.extensions.resource.k.f29754e
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.tplink.apps.extensions.resource.k r1 = r1.g(r2)
            goto L_0x003b
        L_0x002b:
            boolean r1 = com.tplink.tmp.exception.TPGeneralNetworkException.isConnectionFatalException(r5)
            if (r1 == 0) goto L_0x003f
            io.reactivex.subjects.a<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r0 = r4.f44957m
            com.tplink.apps.extensions.resource.k$a r1 = com.tplink.apps.extensions.resource.k.f29754e
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L_0x0037:
            com.tplink.apps.extensions.resource.k r1 = r1.b(r2, r5)
        L_0x003b:
            r0.onNext(r1)
            goto L_0x005a
        L_0x003f:
            if (r5 == 0) goto L_0x005a
            boolean r1 = r0.g()
            if (r1 == 0) goto L_0x0053
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r0.c()
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 != 0) goto L_0x005a
        L_0x0053:
            io.reactivex.subjects.a<com.tplink.apps.extensions.resource.k<java.lang.Boolean>> r0 = r4.f44957m
            com.tplink.apps.extensions.resource.k$a r1 = com.tplink.apps.extensions.resource.k.f29754e
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L_0x0037
        L_0x005a:
            boolean r0 = com.tplink.tmp.exception.TPGeneralNetworkException.isConnectionException(r5)
            if (r0 == 0) goto L_0x0095
            com.tplink.apps.network.tmp.exception.TMPClientException r0 = new com.tplink.apps.network.tmp.exception.TMPClientException
            java.lang.String r1 = r4.f44949e
            kotlin.jvm.internal.f0.m(r1)
            r2 = r5
            com.tplink.tmp.exception.TPGeneralNetworkException r2 = (com.tplink.tmp.exception.TPGeneralNetworkException) r2
            kotlin.jvm.internal.f0.m(r2)
            int r3 = r2.getErrCode()
            kotlin.jvm.internal.f0.m(r5)
            java.lang.String r5 = r2.getErrMsg()
            r0.<init>(r1, r3, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r1 = "onTMPClientDisconnected "
            r5.append(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "AppClient"
            td.a.B(r1, r5)
            r4.F0(r0)
            goto L_0x009b
        L_0x0095:
            if (r5 != 0) goto L_0x009b
            r5 = 0
            r4.F0(r5)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tmp.AppClient.N(java.lang.Throwable):void");
    }

    /* access modifiers changed from: private */
    public final <P, T> void X(AppRequest<P> appRequest, AppResponse<T> appResponse, Throwable th2) {
        com.google.gson.k kVar = new com.google.gson.k();
        long j10 = 0;
        long responseTimeMils = appResponse.getResponseTimeMils() - (appRequest != null ? appRequest.getRequestTimeMills() : 0);
        long responseTimeMils2 = appResponse.getResponseTimeMils();
        if (appRequest != null) {
            j10 = appRequest.getCmdTimeMils();
        }
        kVar.V("time usage", Long.valueOf(responseTimeMils));
        kVar.V("cmd time usage", Long.valueOf(responseTimeMils2 - j10));
        kVar.Q("request", appRequest != null ? appRequest.getJsonElement() : null);
        kVar.Q("response", appResponse.getJsonElement());
        td.a.r("AppRequestInfo", kVar.toString());
        a aVar = this.f44952h;
        if (aVar != null) {
            aVar.a(appRequest, appResponse, th2);
        }
    }

    private final AppRequestPreHandler<?> Y(long j10) {
        AppRequestPreHandler<?> remove;
        synchronized (this.f44953i) {
            remove = this.f44953i.remove(Long.valueOf(j10));
        }
        return remove;
    }

    private final <P, T> z<T> Z(AppRequest<P> appRequest, Class<T> cls, long j10) {
        z<R> doOnError = this.f44957m.filter(new h(new AppClient$postRealRequest$1(appRequest, this))).take(1).flatMap(new i(new AppClient$postRealRequest$2(this, appRequest))).map(new j(new AppClient$postRealRequest$3(appRequest, cls))).timeout(j10 + ((long) 15), TimeUnit.SECONDS).flatMap(new k(new AppClient$postRealRequest$4(this, appRequest))).doOnError(new m(new AppClient$postRealRequest$5(this, appRequest)));
        f0.o(doOnError, "private fun <P, T> postR…    )\n            }\n    }");
        return doOnError;
    }

    /* access modifiers changed from: private */
    public final z<com.tplink.tmp.client.h> a0(com.tplink.tmp.client.g gVar) {
        z<com.tplink.tmp.client.h> doOnError = this.f44946b.l(gVar).doOnSubscribe(new b(new AppClient$postRealRequest$6(this))).retry(1, this.f44959o).doOnNext(new c(new AppClient$postRealRequest$7(this))).doOnComplete(new d(gVar, this)).doOnError(new e(new AppClient$postRealRequest$9(this)));
        f0.o(doOnError, "private fun postRealRequ…equest(throwable) }\n    }");
        return doOnError;
    }

    /* access modifiers changed from: private */
    public static final boolean b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 c0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AppResponse d0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AppResponse) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 e0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i0(com.tplink.tmp.client.g gVar, AppClient appClient) {
        f0.p(appClient, "this$0");
        if (gVar == null) {
            appClient.N((Throwable) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m0(AppClient appClient, AppRequest appRequest) {
        f0.p(appClient, "this$0");
        f0.p(appRequest, "$request");
        appClient.H(appClient.Y(appRequest.getCmdID()));
    }

    /* access modifiers changed from: private */
    public static final void n0(AppClient appClient) {
        f0.p(appClient, "this$0");
        appClient.G();
    }

    /* access modifiers changed from: private */
    public static final z o0(AppClient appClient, AppRequest appRequest, Class cls, long j10) {
        f0.p(appClient, "this$0");
        f0.p(appRequest, "$request");
        f0.p(cls, "$clazz");
        return appClient.t0(appRequest, cls, j10);
    }

    /* access modifiers changed from: private */
    public static final e0 p0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r0(AppClient appClient, AppRequest appRequest) {
        f0.p(appClient, "this$0");
        f0.p(appRequest, "$request");
        appClient.L(appRequest, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void s0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final <P, T> z<T> t0(AppRequest<P> appRequest, Class<T> cls, long j10) {
        z<T> doOnSubscribe;
        String str;
        short opCode = appRequest.getOpCode();
        String cmdParamsMd5 = appRequest.getCmdParamsMd5();
        ArrayList<AppRequestPreHandler> arrayList = new ArrayList<>();
        synchronized (this.f44953i) {
            boolean z10 = true;
            for (AppRequestPreHandler next : this.f44953i.values()) {
                if (opCode != next.e() || !xd.b.a(cmdParamsMd5, next.d())) {
                    Boolean c10 = appRequest.getCmd().c(next.e());
                    if (f0.g(Boolean.TRUE, c10)) {
                        z10 = false;
                    } else if (c10 == null) {
                        arrayList.add(next);
                    }
                } else {
                    td.a.e(f44944q, "get proxy request, opcode is:" + Integer.toHexString(opCode));
                    f0.n(next, "null cannot be cast to non-null type com.tplink.apps.network.tmp.AppRequestPreHandler<T of com.tplink.apps.network.tmp.AppClient.preHandleAppRequest$lambda$23>");
                    z<T> f10 = next.f();
                    return f10;
                }
            }
            for (AppRequestPreHandler appRequestPreHandler : arrayList) {
                this.f44953i.remove(Long.valueOf(appRequestPreHandler.c()));
                H(appRequestPreHandler);
            }
            AppRequestPreHandler appRequestPreHandler2 = new AppRequestPreHandler(opCode, appRequest.getCmdID(), cmdParamsMd5);
            if (z10) {
                this.f44953i.put(Long.valueOf(appRequestPreHandler2.c()), appRequestPreHandler2);
                doOnSubscribe = Z(appRequest, cls, j10).doOnSubscribe(new f(new AppClient$preHandleAppRequest$1$1(appRequestPreHandler2)));
                str = "preHandler = AppRequestP…          }\n            }";
            } else {
                doOnSubscribe = appRequestPreHandler2.f().doOnSubscribe(new g(new AppClient$preHandleAppRequest$1$2(this, appRequestPreHandler2)));
                str = "private fun <P, T> preHa…        }\n        }\n    }";
            }
            f0.o(doOnSubscribe, str);
            return doOnSubscribe;
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void A0() {
        this.f44955k.compareAndSet(false, true);
        this.f44956l.set(0);
        this.f44957m.onNext(k.f29754e.g(Boolean.FALSE));
    }

    public final void B0(@Nullable a aVar) {
        this.f44952h = aVar;
    }

    public final void C0(boolean z10) {
        boolean z11;
        if (!z10) {
            z11 = true;
        } else if (this.f44958n) {
            z11 = false;
        } else {
            return;
        }
        this.f44958n = z11;
    }

    public final void D0(@Nullable c cVar) {
        this.f44951g = cVar;
    }

    public final void E0() {
        this.f44957m.onNext(k.f29754e.g(Boolean.FALSE));
        synchronized (this.f44953i) {
            for (Map.Entry<Long, AppRequestPreHandler<?>> value : this.f44953i.entrySet()) {
                ((AppRequestPreHandler) value.getValue()).b();
            }
            this.f44953i.clear();
            d1 d1Var = d1.f92397a;
        }
    }

    public final void G0(@NotNull String str, @NotNull com.tplink.tmp.transport.a aVar) {
        Network d10;
        f0.p(str, "transportType");
        f0.p(aVar, "params");
        this.f44948d.put(str, aVar);
        SocketFactory socketFactory = null;
        if (aVar instanceof m) {
            c cVar = this.f44951g;
            if (cVar != null) {
                ((m) aVar).J(cVar != null ? cVar.d(this.f44945a, (String) null) : null);
            }
            aVar.l(new a(this, aVar));
        }
        if (aVar instanceof j) {
            c cVar2 = this.f44951g;
            if (cVar2 != null) {
                j jVar = (j) aVar;
                if (!(cVar2 == null || (d10 = cVar2.d(this.f44945a, (String) null)) == null)) {
                    socketFactory = d10.getSocketFactory();
                }
                jVar.A(socketFactory);
            }
            aVar.l(new l(this, aVar));
        }
    }

    public final void I() {
        this.f44951g = null;
        this.f44952h = null;
        this.f44955k.set(false);
        this.f44956l.set(0);
        this.f44957m.onNext(k.f29754e.g(Boolean.FALSE));
        synchronized (this.f44953i) {
            for (Map.Entry<Long, AppRequestPreHandler<?>> value : this.f44953i.entrySet()) {
                ((AppRequestPreHandler) value.getValue()).b();
            }
            this.f44953i.clear();
            d1 d1Var = d1.f92397a;
        }
        Iterator it2 = new ArrayList(this.f44948d.values()).iterator();
        while (it2.hasNext()) {
            com.tplink.tmp.transport.a aVar = (com.tplink.tmp.transport.a) it2.next();
            if ((aVar instanceof j) || (aVar instanceof m)) {
                aVar.l((a.C0465a) null);
            }
            if (aVar instanceof i) {
                this.f44948d.remove(com.tplink.tmp.transport.ata.g.f57986n);
            }
        }
        io.reactivex.a.V(new n(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    @NotNull
    public final io.reactivex.a J0(@NotNull String str, @NotNull String str2) {
        f0.p(str, "remotePath");
        f0.p(str2, "localPath");
        io.reactivex.a N0 = this.f44946b.m(str, str2).S0(60, TimeUnit.SECONDS).N0(io.reactivex.schedulers.b.d());
        f0.o(N0, "realClient.uploadFile(re…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public final io.reactivex.a K(@NotNull String str, @NotNull String str2) {
        f0.p(str, "remotePath");
        f0.p(str2, "localPath");
        io.reactivex.a N0 = this.f44946b.f(str, str2).S0(60, TimeUnit.SECONDS).N0(io.reactivex.schedulers.b.d());
        f0.o(N0, "realClient.downloadFile(…scribeOn(Schedulers.io())");
        return N0;
    }

    public final boolean O() {
        return f0.g(com.tplink.tmp.transport.ble.e.f58000n, this.f44949e);
    }

    public final boolean P() {
        return W() && f0.g(com.tplink.tmp.transport.ble.e.f58000n, this.f44949e);
    }

    public final boolean Q() {
        return this.f44954j.get() != null;
    }

    public final boolean R() {
        return f0.g(com.tplink.tmp.transport.ssh2.h.f58044m, this.f44949e) || f0.g("TLS", this.f44949e);
    }

    public final boolean S() {
        return W() && R();
    }

    public final boolean T() {
        com.tplink.tmp.transport.a aVar = this.f44948d.get(this.f44949e);
        return R() && (aVar instanceof m) && ((m) aVar).y();
    }

    public final boolean U() {
        return f0.g(com.tplink.tmp.transport.ata.g.f57986n, this.f44949e);
    }

    public final boolean V() {
        return W() && f0.g(com.tplink.tmp.transport.ata.g.f57986n, this.f44949e);
    }

    public final boolean W() {
        return this.f44946b.g();
    }

    @NotNull
    public Map<String, com.tplink.tmp.transport.a> a(@NotNull String str) {
        Network d10;
        f0.p(str, "transportHostId");
        td.a.B(f44944q, "lookupTransport " + str);
        ArrayMap arrayMap = new ArrayMap(this.f44948d.size());
        arrayMap.putAll(this.f44948d);
        String str2 = this.f44949e;
        Network network = null;
        com.tplink.tmp.transport.a aVar = str2 != null ? (com.tplink.tmp.transport.a) arrayMap.get(str2) : null;
        if ((aVar instanceof j) && this.f44950f) {
            td.a.B(f44944q, "refreshSsh2TransportParams");
            j jVar = (j) aVar;
            c cVar = this.f44951g;
            jVar.A((cVar == null || (d10 = cVar.d(this.f44945a, jVar.q())) == null) ? null : d10.getSocketFactory());
        }
        if ((aVar instanceof m) && this.f44950f) {
            td.a.B(f44944q, "refreshTlsTransportParams");
            m mVar = (m) aVar;
            c cVar2 = this.f44951g;
            if (cVar2 != null) {
                network = cVar2.d(this.f44945a, mVar.q());
            }
            mVar.J(network);
        }
        if (aVar != null && aVar.g()) {
            td.a.B(f44944q, "TransportExpired " + this.f44949e);
            x0(this.f44949e);
        }
        return arrayMap;
    }

    public void b(@NotNull String str) {
        a aVar;
        f0.p(str, "transportType");
        td.a.B(f44944q, "notifyActiveTransportLayerType " + str);
        String str2 = this.f44949e;
        this.f44949e = str;
        if ((str2 == null || !f0.g(str2, str)) && (aVar = this.f44952h) != null) {
            aVar.i();
        }
    }

    @NotNull
    public final <P, T> z<T> k0(@NotNull y yVar, P p10, @NotNull Class<T> cls) {
        f0.p(yVar, "cmd");
        f0.p(cls, "clazz");
        return l0(yVar, p10, cls, 30);
    }

    @NotNull
    public final <P, T> z<T> l0(@NotNull y yVar, P p10, @NotNull Class<T> cls, long j10) {
        f0.p(yVar, "cmd");
        f0.p(cls, "clazz");
        AppRequest appRequest = new AppRequest(yVar, p10, a.b.a(), System.currentTimeMillis());
        z<T> subscribeOn = z.fromCallable(new o(this, appRequest, cls, j10)).flatMap(new p(AppClient$postRequest$2.f44960a)).doOnNext(new q(new AppClient$postRequest$3(this, appRequest))).doOnComplete(new r(this, appRequest)).doOnError(new s(new AppClient$postRequest$5(this, appRequest))).doOnDispose(new t(this, appRequest)).doOnTerminate(new u(this)).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "fun <P, T> postRequest(c…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public final io.reactivex.a w0() {
        io.reactivex.a ignoreElements = Z((AppRequest) null, Boolean.TYPE, 30).ignoreElements();
        f0.o(ignoreElements, "postRealRequest<Any, Boo…ava, 30).ignoreElements()");
        return ignoreElements;
    }

    public final void x0(@Nullable String str) {
        com.tplink.tmp.transport.a aVar = (com.tplink.tmp.transport.a) t0.k(this.f44948d).remove(str);
        if ((aVar instanceof j) || (aVar instanceof m)) {
            aVar.l((a.C0465a) null);
        }
    }

    public final void y0() {
        td.a.B(f44944q, "removeUnusedTransportParams");
        for (String str : new ArrayList(this.f44948d.keySet())) {
            if (!xd.b.a(str, this.f44949e)) {
                x0(str);
            }
        }
    }

    public final void z0() {
        this.f44953i.clear();
    }
}
