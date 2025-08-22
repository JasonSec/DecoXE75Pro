package com.tplink.apps.network.manager.repo;

import android.net.Network;
import com.tplink.apps.network.cloud.nbu.repo.cvm.NbuCvmIntegratedRepository;
import com.tplink.apps.network.manager.GenericNetworkManager;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tmp.AppClient;
import com.tplink.apps.network.tmp.exception.TMPClientException;
import com.tplink.apps.network.tmp.z;
import com.tplink.tls.session.e;
import com.tplink.tmp.transport.ata.i;
import com.tplink.tmp.transport.ssh2.j;
import com.tplink.tmp.transport.tls.m;
import io.reactivex.g;
import java.util.ArrayList;
import java.util.Locale;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.codec.language.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 H*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u00027;B#\b\u0007\u0012\u0006\u00109\u001a\u00028\u0000\u0012\u0006\u0010=\u001a\u00020:\u0012\b\b\u0002\u0010@\u001a\u00020>¢\u0006\u0004\bF\u0010GJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0016J\b\u0010 \u001a\u00020\u0018H\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0012\u0010&\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\u000e\u0010(\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001bJ\u000e\u0010)\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001bJ\b\u0010*\u001a\u00020\rH\u0014J\b\u0010+\u001a\u00020\rH\u0014J\b\u0010,\u001a\u00020\u0018H\u0014J\b\u0010-\u001a\u00020\u0018H\u0014J\u0018\u00101\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0006H\u0014J\u0010\u00102\u001a\u00020\u00182\u0006\u0010%\u001a\u00020.H\u0014J\b\u00103\u001a\u00020\u0018H\u0014J\b\u00104\u001a\u00020\u0018H\u0014J\b\u00105\u001a\u00020\u0018H\u0014J\b\u00106\u001a\u00020\u0013H$R\u0014\u00109\u001a\u00028\u00008\u0004X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0004X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020>8\u0004X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010?R$\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u001b0Aj\b\u0012\u0004\u0012\u00020\u001b`B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006I"}, d2 = {"Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository;", "Lcom/tplink/apps/network/manager/context/a;", "T", "Lcom/tplink/apps/network/manager/repo/k1;", "Lcom/tplink/apps/network/tmp/AppClient$a;", "Lcom/tplink/apps/network/tmp/AppClient$c;", "", "Q", "R", "Lcom/tplink/tmp/transport/ata/i;", "z", "Lcom/tplink/tmp/transport/tls/m;", "B", "", "configKey", "N", "Lcom/tplink/tmp/transport/ssh2/j;", "A", "init", "Lio/reactivex/a;", "e0", "H", "Lcom/tplink/apps/network/manager/context/NetworkManageMode;", "manageMode", "Lkotlin/d1;", "h0", "", "Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository$b;", "G", "()[Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository$b;", "c", "g", "h", "f", "k", "i", "Lcom/tplink/apps/network/tmp/exception/TMPClientException;", "exception", "j", "callback", "d0", "g0", "P", "O", "Y", "X", "", "throwable", "local", "W", "Z", "b0", "V", "a0", "M", "a", "Lcom/tplink/apps/network/manager/context/a;", "networkContext", "Lcom/tplink/apps/network/manager/GenericNetworkManager;", "b", "Lcom/tplink/apps/network/manager/GenericNetworkManager;", "realManager", "Lcom/tplink/apps/network/tmp/AppClient;", "Lcom/tplink/apps/network/tmp/AppClient;", "appClient", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "networkActivityLifecycleCallbacks", "<init>", "(Lcom/tplink/apps/network/manager/context/a;Lcom/tplink/apps/network/manager/GenericNetworkManager;Lcom/tplink/apps/network/tmp/AppClient;)V", "e", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractNetworkActivityRepository<T extends com.tplink.apps.network.manager.context.a> implements k1, AppClient.a, AppClient.c {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f44422e = new a((u) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f44423f = "TPS";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f44424g = "GqY5o136oa4i6VprTlMW2DpVXxmfW8";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f44425h = "tp-kdf-salt-default-passcode";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f44426i = "tp-kdf-info-default-passcode";
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    protected final T f44427a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    protected final GenericNetworkManager f44428b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    protected final AppClient f44429c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<b> f44430d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository$a;", "", "", "DEFAULT_SALT", "Ljava/lang/String;", "KDF_INFO", "KDF_SALT", "TPS_BANNER_PREFIX", "<init>", "()V", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository$b;", "", "Lcom/tplink/apps/network/manager/context/a;", "networkContext", "Lkotlin/d1;", "e", "b", "", "throwable", "a", "l", "m", "j", "f", "manager_release"}, k = 1, mv = {1, 7, 1})
    public interface b {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            @Deprecated
            public static void a(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar) {
                f0.p(aVar, "networkContext");
                b.super.j(aVar);
            }

            @Deprecated
            public static void b(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar, @NotNull Throwable th2) {
                f0.p(aVar, "networkContext");
                f0.p(th2, "throwable");
                b.super.a(aVar, th2);
            }

            @Deprecated
            public static void c(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar) {
                f0.p(aVar, "networkContext");
                b.super.b(aVar);
            }

            @Deprecated
            public static void d(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar) {
                f0.p(aVar, "networkContext");
                b.super.e(aVar);
            }

            @Deprecated
            public static void e(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar, @NotNull Throwable th2) {
                f0.p(aVar, "networkContext");
                f0.p(th2, "throwable");
                b.super.l(aVar, th2);
            }

            @Deprecated
            public static void f(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar) {
                f0.p(aVar, "networkContext");
                b.super.f(aVar);
            }

            @Deprecated
            public static void g(@NotNull b bVar, @NotNull com.tplink.apps.network.manager.context.a aVar) {
                f0.p(aVar, "networkContext");
                b.super.m(aVar);
            }
        }

        void a(@NotNull com.tplink.apps.network.manager.context.a aVar, @NotNull Throwable th2) {
            f0.p(aVar, "networkContext");
            f0.p(th2, "throwable");
        }

        void b(@NotNull com.tplink.apps.network.manager.context.a aVar) {
            f0.p(aVar, "networkContext");
        }

        void e(@NotNull com.tplink.apps.network.manager.context.a aVar) {
            f0.p(aVar, "networkContext");
        }

        void f(@NotNull com.tplink.apps.network.manager.context.a aVar) {
            f0.p(aVar, "networkContext");
        }

        void j(@NotNull com.tplink.apps.network.manager.context.a aVar) {
            f0.p(aVar, "networkContext");
        }

        void l(@NotNull com.tplink.apps.network.manager.context.a aVar, @NotNull Throwable th2) {
            f0.p(aVar, "networkContext");
            f0.p(th2, "throwable");
        }

        void m(@NotNull com.tplink.apps.network.manager.context.a aVar) {
            f0.p(aVar, "networkContext");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbstractNetworkActivityRepository(@NotNull T t10, @NotNull GenericNetworkManager genericNetworkManager) {
        this(t10, genericNetworkManager, (AppClient) null, 4, (u) null);
        f0.p(t10, "networkContext");
        f0.p(genericNetworkManager, "realManager");
    }

    @JvmOverloads
    public AbstractNetworkActivityRepository(@NotNull T t10, @NotNull GenericNetworkManager genericNetworkManager, @NotNull AppClient appClient) {
        f0.p(t10, "networkContext");
        f0.p(genericNetworkManager, "realManager");
        f0.p(appClient, "appClient");
        this.f44427a = t10;
        this.f44428b = genericNetworkManager;
        this.f44429c = appClient;
        this.f44430d = new ArrayList<>();
        appClient.B0(this);
        appClient.D0(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractNetworkActivityRepository(com.tplink.apps.network.manager.context.a aVar, GenericNetworkManager genericNetworkManager, AppClient appClient, int i10, u uVar) {
        this(aVar, genericNetworkManager, (i10 & 4) != 0 ? z.c(aVar) : appClient);
    }

    private final j A() {
        TDPGenericDevice tdpDevice;
        String o10 = this.f44427a.o();
        int p10 = this.f44427a.p();
        int n10 = this.f44427a.n();
        GenericDevice j10 = this.f44427a.j();
        boolean z10 = false;
        if (!(j10 == null || (tdpDevice = j10.getTdpDevice()) == null || !tdpDevice.isFactoryDefault())) {
            z10 = true;
        }
        int i10 = z10 ? -1 : 3000;
        j jVar = new j(o10, p10, P(), O(), (String) null, -1, (SocketFactory) null);
        jVar.j(i10);
        jVar.E(n10 == 1 ? f44423f : null);
        String j22 = u.j2(this.f44427a.q(), l.f94698d, ':', false, 4, (Object) null);
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String lowerCase = j22.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        jVar.F(lowerCase);
        return jVar;
    }

    private final m B() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String o10 = this.f44427a.o();
        int p10 = this.f44427a.p();
        String j22 = u.j2(this.f44427a.q(), l.f94698d, ':', false, 4, (Object) null);
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String lowerCase = j22.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (this.f44427a.S() && this.f44427a.R()) {
            str3 = xe.a.b(u.k2(lowerCase, ":", "", false, 4, (Object) null));
            str2 = null;
            str = e.f57750h;
        } else if (this.f44427a.S()) {
            str2 = P();
            str3 = O();
            str = e.f57751i;
        } else {
            str3 = null;
            str2 = null;
            str = null;
        }
        String N = this.f44427a.Z() ? N(NbuCvmIntegratedRepository.f43943l) : null;
        if (this.f44427a.Q()) {
            String N2 = N(NbuCvmIntegratedRepository.f43944m);
            str5 = N(NbuCvmIntegratedRepository.f43945n);
            str4 = N(NbuCvmIntegratedRepository.f43948q);
            str6 = N2;
        } else {
            str6 = null;
            str5 = null;
            str4 = null;
        }
        String r10 = this.f44427a.M() ? xd.a.r(this.f44427a.f44350a.d().getCloudUserName()) : o1.a(this.f44427a.f44350a.d().getCloudUserName());
        m mVar = new m(o10, p10, lowerCase, N, (Network) null);
        boolean z10 = false;
        if (!(str3 == null || str3.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                mVar.K(r10, str2, str3, str);
            }
        }
        if (!(str6 == null || str6.length() == 0)) {
            if (!(str5 == null || str5.length() == 0)) {
                if (str4 == null || str4.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    mVar.F(r10, str6, str5, str4);
                }
            }
        }
        return mVar;
    }

    /* access modifiers changed from: private */
    public static final g C(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D(AbstractNetworkActivityRepository abstractNetworkActivityRepository) {
        f0.p(abstractNetworkActivityRepository, "this$0");
        abstractNetworkActivityRepository.X();
    }

    /* access modifiers changed from: private */
    public static final void E(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final b[] G() {
        Object[] objArr;
        synchronized (this.f44430d) {
            if (!this.f44430d.isEmpty()) {
                objArr = this.f44430d.toArray(new b[0]);
                f0.n(objArr, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            } else {
                objArr = null;
            }
            d1 d1Var = d1.f92397a;
        }
        return (b[]) objArr;
    }

    private final io.reactivex.a H() {
        io.reactivex.a R = io.reactivex.z.fromCallable(new a(this)).flatMapCompletable(new e(new AbstractNetworkActivityRepository$connectNetwork$2(this))).u0(new f(AbstractNetworkActivityRepository$connectNetwork$3.f44431a)).R(new g(new AbstractNetworkActivityRepository$connectNetwork$4(this)));
        f0.o(R, "private fun connectNetwo…lientConnecting() }\n    }");
        return R;
    }

    /* access modifiers changed from: private */
    public static final Boolean I(AbstractNetworkActivityRepository abstractNetworkActivityRepository) {
        f0.p(abstractNetworkActivityRepository, "this$0");
        return Boolean.valueOf(abstractNetworkActivityRepository.f44427a.I());
    }

    /* access modifiers changed from: private */
    public static final g J(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g K(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String N(String str) {
        Object obj = this.f44427a.f44350a.i().i().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final boolean Q() {
        return this.f44427a.f44350a.h().n();
    }

    private final boolean R() {
        if (!Q()) {
            return false;
        }
        GenericDevice j10 = this.f44427a.j();
        return j10 != null ? j10.hasCloudData() : false;
    }

    /* access modifiers changed from: private */
    public static final void S(AbstractNetworkActivityRepository abstractNetworkActivityRepository) {
        f0.p(abstractNetworkActivityRepository, "this$0");
        abstractNetworkActivityRepository.X();
    }

    /* access modifiers changed from: private */
    public static final void T(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(AbstractNetworkActivityRepository abstractNetworkActivityRepository) {
        f0.p(abstractNetworkActivityRepository, "this$0");
        abstractNetworkActivityRepository.f44427a.c0();
    }

    private final io.reactivex.a e0(boolean z10) {
        io.reactivex.a V = io.reactivex.a.V(new c(z10, this));
        f0.o(V, "fromAction {\n           …onnecting(init)\n        }");
        return V;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0083, code lost:
        if (r0 != false) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void f0(boolean r5, com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository r6) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r6, r0)
            r0 = 0
            if (r5 == 0) goto L_0x001c
            T r1 = r6.f44427a
            boolean r1 = r1.H()
            if (r1 == 0) goto L_0x001c
            T r1 = r6.f44427a
            com.tplink.apps.network.manager.model.GenericNetwork r1 = r1.f44351b
            r1.k0(r0)
            T r1 = r6.f44427a
            r1.b0()
        L_0x001c:
            T r1 = r6.f44427a
            boolean r1 = r1.Y()
            r2 = 1
            if (r1 == 0) goto L_0x004b
            com.tplink.tmp.transport.tls.m r1 = r6.B()
            java.util.List r3 = r1.u()
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L_0x003a
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r3 = r0
            goto L_0x003b
        L_0x003a:
            r3 = r2
        L_0x003b:
            if (r3 == 0) goto L_0x0043
            com.tplink.tls.session.d$c r3 = r1.p()
            if (r3 == 0) goto L_0x005e
        L_0x0043:
            com.tplink.apps.network.tmp.AppClient r3 = r6.f44429c
            java.lang.String r4 = "TLS"
            r3.G0(r4, r1)
            goto L_0x005e
        L_0x004b:
            T r1 = r6.f44427a
            boolean r1 = r1.T()
            if (r1 == 0) goto L_0x005e
            com.tplink.apps.network.tmp.AppClient r1 = r6.f44429c
            java.lang.String r3 = "SSH2"
            com.tplink.tmp.transport.ssh2.j r4 = r6.A()
            r1.G0(r3, r4)
        L_0x005e:
            boolean r1 = r6.R()
            if (r1 != 0) goto L_0x0085
            T r1 = r6.f44427a
            boolean r1 = r1.Y()
            if (r1 != 0) goto L_0x0090
            T r1 = r6.f44427a
            boolean r1 = r1.T()
            if (r1 != 0) goto L_0x0090
            T r1 = r6.f44427a
            com.tplink.apps.network.manager.model.GenericDevice r1 = r1.j()
            if (r1 == 0) goto L_0x0083
            boolean r1 = r1.hasCloudData()
            if (r1 != r2) goto L_0x0083
            r0 = r2
        L_0x0083:
            if (r0 == 0) goto L_0x0090
        L_0x0085:
            com.tplink.apps.network.tmp.AppClient r0 = r6.f44429c
            java.lang.String r1 = "ATA"
            com.tplink.tmp.transport.ata.i r2 = r6.z()
            r0.G0(r1, r2)
        L_0x0090:
            com.tplink.apps.network.tmp.AppClient r6 = r6.f44429c
            r6.C0(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository.f0(boolean, com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository):void");
    }

    private final void h0(NetworkManageMode networkManageMode) {
        this.f44427a.d0(networkManageMode);
    }

    private final i z() {
        return new i(this.f44427a.k(), this.f44427a.B(), this.f44427a.g());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract io.reactivex.a M();

    /* access modifiers changed from: protected */
    @NotNull
    public String O() {
        String password = this.f44427a.g().d().getPassword();
        f0.o(password, "networkContext.getAccoun…ontext().account.password");
        return password;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String P() {
        String cloudUserName = this.f44427a.g().d().getCloudUserName();
        f0.o(cloudUserName, "networkContext.getAccoun…t().account.cloudUserName");
        return cloudUserName;
    }

    /* access modifiers changed from: protected */
    public void V() {
        b[] G = G();
        if (G != null) {
            for (b j10 : G) {
                j10.j(this.f44427a);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void W(@NotNull Throwable th2, boolean z10) {
        f0.p(th2, "throwable");
        h0(NetworkManageMode.NONE);
        this.f44427a.j0((Q() || z10) ? NetworkConnectionResult.UNREACHABLE : NetworkConnectionResult.INTERNET_UNAVAILABLE);
        b[] G = G();
        if (G != null) {
            for (b a10 : G) {
                a10.a(this.f44427a, th2);
            }
        }
        a0();
    }

    /* access modifiers changed from: protected */
    public void X() {
        h0(this.f44429c.R() ? R() ? NetworkManageMode.LOCAL_PREFER : NetworkManageMode.LOCAL_ONLY : NetworkManageMode.CLOUD);
        this.f44427a.j0(NetworkConnectionResult.CONNECTED);
        b[] G = G();
        if (G != null) {
            for (b b10 : G) {
                b10.b(this.f44427a);
            }
        }
        V();
    }

    /* access modifiers changed from: protected */
    public void Y() {
        this.f44427a.j0(NetworkConnectionResult.RESET);
        b[] G = G();
        if (G != null) {
            for (b e10 : G) {
                e10.e(this.f44427a);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Z(@NotNull Throwable th2) {
        NetworkConnectionResult networkConnectionResult;
        f0.p(th2, "exception");
        if (!(th2 instanceof TMPClientException) || !((TMPClientException) th2).isCloudAgentForcedOffline()) {
            networkConnectionResult = Q() ? NetworkConnectionResult.UNREACHABLE : NetworkConnectionResult.INTERNET_UNAVAILABLE;
        } else {
            networkConnectionResult = null;
            this.f44427a.F((Boolean) null);
        }
        if (networkConnectionResult != null) {
            this.f44427a.j0(networkConnectionResult);
        }
        a0();
        b[] G = G();
        if (G != null) {
            for (b l10 : G) {
                l10.l(this.f44427a, th2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a0() {
        b[] G = G();
        if (G != null) {
            for (b f10 : G) {
                f10.f(this.f44427a);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void b0() {
        b[] G = G();
        if (G != null) {
            for (b m10 : G) {
                m10.m(this.f44427a);
            }
        }
    }

    @NotNull
    public io.reactivex.a c() {
        io.reactivex.a R = e0(true).l(H()).M(new h(this)).O(new i(new AbstractNetworkActivityRepository$localConnectNetwork$2(this))).R(new j(new AbstractNetworkActivityRepository$localConnectNetwork$3(this)));
        f0.o(R, "override fun localConnec…tworkConnecting() }\n    }");
        return R;
    }

    public final void d0(@NotNull b bVar) {
        f0.p(bVar, "callback");
        synchronized (this.f44430d) {
            this.f44430d.add(bVar);
        }
    }

    public void f() {
        this.f44427a.F(Boolean.TRUE);
        this.f44429c.I();
        this.f44429c.B0((AppClient.a) null);
        this.f44429c.D0((AppClient.c) null);
        z.a(this.f44427a);
        this.f44427a.j0(NetworkConnectionResult.RESET);
    }

    @NotNull
    public io.reactivex.a g() {
        io.reactivex.a R = e0(true).l(H()).u0(new k(new AbstractNetworkActivityRepository$cloudConnectNetwork$1(this))).M(new l(this)).O(new m(new AbstractNetworkActivityRepository$cloudConnectNetwork$3(this))).R(new b(new AbstractNetworkActivityRepository$cloudConnectNetwork$4(this)));
        f0.o(R, "override fun cloudConnec…tworkConnecting() }\n    }");
        return R;
    }

    public final void g0(@NotNull b bVar) {
        f0.p(bVar, "callback");
        synchronized (this.f44430d) {
            this.f44430d.remove(bVar);
        }
    }

    public void h() {
        e0(false).K0(new d(this));
    }

    public void i() {
        h0(this.f44429c.R() ? R() ? NetworkManageMode.LOCAL_PREFER : NetworkManageMode.LOCAL_ONLY : NetworkManageMode.CLOUD);
    }

    public void j(@Nullable TMPClientException tMPClientException) {
        if (tMPClientException != null) {
            Z(tMPClientException);
        }
    }

    public boolean k() {
        return this.f44429c.W();
    }
}
