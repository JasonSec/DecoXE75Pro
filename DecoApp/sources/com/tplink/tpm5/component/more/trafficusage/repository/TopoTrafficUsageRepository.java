package com.tplink.tpm5.component.more.trafficusage.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.network.cloud.nbu.repo.trafficusage.NbuTrafficUsageIntegratedRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import com.tplink.tpm5.component.network.client.repository.bo.FingClientType;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import ol.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\u0018\u0000 r2\u00020\u0001:\u0001-B\u001b\b\u0007\u0012\b\b\u0001\u0010G\u001a\u00020E\u0012\u0006\u0010J\u001a\u00020H¢\u0006\u0004\bp\u0010qJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J7\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u0013J7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010!J\b\u0010#\u001a\u00020\nH\u0002J\b\u0010$\u001a\u00020\nH\u0002J\b\u0010%\u001a\u00020\nH\u0002J/\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b'\u0010\u0016J7\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010\u0013J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016J\b\u0010+\u001a\u00020\nH\u0016J7\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010\u0013J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016J\u0010\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\nH\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\n02H\u0016J\b\u00104\u001a\u00020\u0002H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\u0010\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u0007H\u0016J\b\u00109\u001a\u00020\u0007H\u0016J\u0018\u0010=\u001a\u00020\n2\u0006\u0010:\u001a\u00020(2\u0006\u0010<\u001a\u00020;H\u0016J\b\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020\nH\u0016J\b\u0010@\u001a\u00020\nH\u0016J\b\u0010A\u001a\u00020\nH\u0016J\b\u0010B\u001a\u00020\u0002H\u0016J\b\u0010C\u001a\u00020\nH\u0016J\b\u0010D\u001a\u00020\u0002H\u0016R\u0014\u0010G\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010IR#\u0010P\u001a\n L*\u0004\u0018\u00010K0K8BX\u0002¢\u0006\f\n\u0004\b1\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020Q8BX\u0002¢\u0006\f\n\u0004\b@\u0010M\u001a\u0004\bR\u0010SR#\u0010X\u001a\n L*\u0004\u0018\u00010U0U8BX\u0002¢\u0006\f\n\u0004\b)\u0010M\u001a\u0004\bV\u0010WR#\u0010]\u001a\n L*\u0004\u0018\u00010Y0Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010M\u001a\u0004\b[\u0010\\R#\u0010a\u001a\n L*\u0004\u0018\u00010^0^8BX\u0002¢\u0006\f\n\u0004\b+\u0010M\u001a\u0004\b_\u0010`R$\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u00020bj\b\u0012\u0004\u0012\u00020\u0002`c8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010gR\"\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010kR\"\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010kR\"\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010kR\"\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010k¨\u0006s"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/TopoTrafficUsageRepository;", "Lw6/a;", "", "appId", "", "L0", "periodMode", "", "startDate", "endDate", "", "isFromCloud", "Lio/reactivex/z;", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "H1", "(Ljava/lang/String;JLjava/lang/Long;Z)Lio/reactivex/z;", "clientMac", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;", "j1", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;)Lio/reactivex/z;", "h1", "D1", "(Ljava/lang/String;JLjava/lang/Long;)Lio/reactivex/z;", "l1", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Z)Lio/reactivex/z;", "mac", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "M0", "Z0", "U0", "r1", "(JLjava/lang/Long;)Lio/reactivex/z;", "p1", "(JLjava/lang/Long;Ljava/lang/String;)Lio/reactivex/z;", "n1", "K1", "M1", "L1", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "b", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "e", "n", "g", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "a", "y", "enable", "Lio/reactivex/a;", "c", "Landroidx/lifecycle/LiveData;", "I", "m", "A", "time", "Lkotlin/d1;", "q", "p", "clientBean", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "appCategoryBean", "E", "s", "l", "d", "j", "i", "L", "k", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/trafficusage/repository/r;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "J1", "()Lcom/tplink/tpm5/component/more/trafficusage/repository/r;", "trafficUsageRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository;", "w1", "()Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository;", "trafficUsageCloudRepository", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "t1", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "familyCareRepository", "Lcom/tplink/tpm5/component/parentalcontrol/tm/repository/u0;", "f", "v1", "()Lcom/tplink/tpm5/component/parentalcontrol/tm/repository/u0;", "parentControlRepository", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/n0;", "u1", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/n0;", "homeCareRepository", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "Ljava/util/ArrayList;", "mediaClientTypeList", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "mDayTrafficUsageResult", "mWeekTrafficUsageResult", "", "Ljava/util/Map;", "mDayClientTrafficUsageBeanMap", "mWeekClientTrafficUsageBeanMap", "mDayTrafficUsageClientInfoResultMap", "mWeekTrafficUsageClientInfoResultMap", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "o", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoTrafficUsageRepository implements w6.a {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f65446o = new a((u) null);

    /* renamed from: p  reason: collision with root package name */
    private static final int f65447p = 16;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final AtomicInteger f65448q = new AtomicInteger(0);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f65449a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c f65450b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f65451c = r.a(new TopoTrafficUsageRepository$trafficUsageRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f65452d = r.a(new TopoTrafficUsageRepository$trafficUsageCloudRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f65453e = r.a(new TopoTrafficUsageRepository$familyCareRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f65454f = r.a(new TopoTrafficUsageRepository$parentControlRepository$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f65455g = r.a(new TopoTrafficUsageRepository$homeCareRepository$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ArrayList<String> f65456h = CollectionsKt__CollectionsKt.s("phone", "Mobile", "tablet", "Tablet", "laptop", "Laptop", "pc", "Computer", "Desktop", "Game Console", FingClientType.FING_STREAMING_DONGLE, FingClientType.FING_MEDIA_PLAYER, FingClientType.FING_AUDIO_PLAYER);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public TrafficUsageInfoResult f65457i;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public TrafficUsageInfoResult f65458j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public Map<String, ClientTrafficUsageBean> f65459k = new HashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public Map<String, ClientTrafficUsageBean> f65460l = new HashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public Map<String, TrafficUsageClientInfoResult> f65461m = new HashMap();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public Map<String, TrafficUsageClientInfoResult> f65462n = new HashMap();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/TopoTrafficUsageRepository$a;", "", "", "CLOUD_TRAFFIC_USAGE_PAGE_SIZE", "I", "Ljava/util/concurrent/atomic/AtomicInteger;", "initFlag", "Ljava/util/concurrent/atomic/AtomicInteger;", "getInitFlag$annotations", "()V", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }
    }

    @Inject
    public TopoTrafficUsageRepository(@ApplicationContext @NotNull Context context, @NotNull c cVar) {
        z G0;
        Context context2 = context;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(cVar2, "networkContext");
        this.f65449a = context2;
        this.f65450b = cVar2;
        if (cVar.m1() && f65448q.getAndIncrement() == 0) {
            t1().b3(context2, true).J0();
        }
        if (K1()) {
            G0 = t1().Z0();
        } else if (M1()) {
            G0 = v1().J0();
        } else if (L1()) {
            G0 = u1().G0();
        } else {
            return;
        }
        G0.subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final void A1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B1(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10, Ref.ObjectRef objectRef) {
        f0.p(topoTrafficUsageRepository, "this$0");
        f0.p(str, "$periodMode");
        f0.p(objectRef, "$cacheResult");
        topoTrafficUsageRepository.J1().g0(str, Long.valueOf(j10), l10, (TrafficUsageInfoResult) objectRef.element);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageBean C1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<TrafficUsageInfoResult> D1(String str, long j10, Long l10) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicInteger atomicInteger = new AtomicInteger();
        TrafficUsageInfoResult trafficUsageInfoResult = new TrafficUsageInfoResult();
        NbuTrafficUsageIntegratedRepository w12 = w1();
        String str2 = f0.g("day", str) ? "daily" : "weekly";
        String r02 = this.f65450b.r0();
        f0.o(r02, "networkContext.controllerDeviceId");
        z<R> repeatUntil = w12.Z1(str2, j10, l10, r02, this.f65450b.x(), "total", atomicInteger.get(), 16, true).map(new j0(TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$1.f65469a)).map(new k0(new TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$2(trafficUsageInfoResult, atomicInteger, atomicBoolean))).repeatUntil(new l0(atomicBoolean));
        f0.o(repeatUntil, "isGetMore = AtomicBoolea…ntil { !isGetMore.get() }");
        return repeatUntil;
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageInfoResult E1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageInfoResult F1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean G1(AtomicBoolean atomicBoolean) {
        f0.p(atomicBoolean, "$isGetMore");
        return !atomicBoolean.get();
    }

    /* access modifiers changed from: private */
    public final z<TrafficUsageInfoResult> H1(String str, long j10, Long l10, boolean z10) {
        z<TrafficUsageInfoResult> flatMap = z.just(Boolean.valueOf(z10)).flatMap(new f0(new TopoTrafficUsageRepository$getTrafficUsageInfoRemote$1(this, str, j10, l10)));
        f0.o(flatMap, "private fun getTrafficUs…        }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final r J1() {
        return (r) this.f65451c.getValue();
    }

    private final boolean K1() {
        return this.f65450b.q1() || this.f65450b.p1();
    }

    private final int L0(String str) {
        Object obj;
        List<DpiAppBlockBean> E0 = t1().E0();
        f0.o(E0, "familyCareRepository.dpiAppList");
        Iterator it2 = E0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            DpiAppBlockBean dpiAppBlockBean = (DpiAppBlockBean) obj;
            boolean z10 = false;
            if (str != null) {
                int appId = dpiAppBlockBean.getAppId();
                Integer X0 = t.X0(str);
                if (X0 != null && appId == X0.intValue()) {
                    z10 = true;
                    continue;
                }
            }
            if (z10) {
                break;
            }
        }
        DpiAppBlockBean dpiAppBlockBean2 = (DpiAppBlockBean) obj;
        if (dpiAppBlockBean2 != null) {
            return dpiAppBlockBean2.getCategoryId();
        }
        return -1;
    }

    private final boolean L1() {
        return this.f65450b.e4() || this.f65450b.d4();
    }

    /* access modifiers changed from: private */
    public final z<TrafficUsageClientInfoResult> M0(String str, long j10, Long l10, String str2, boolean z10) {
        z<TrafficUsageClientInfoResult> flatMap = z.just(Boolean.valueOf(z10)).flatMap(new w0(new TopoTrafficUsageRepository$getClientAPPTrafficUsageInfoRemote$1(this, str, j10, l10, str2)));
        f0.o(flatMap, "private fun getClientAPP…    }\n            }\n    }");
        return flatMap;
    }

    private final boolean M1() {
        return this.f65450b.N6();
    }

    /* access modifiers changed from: private */
    public static final e0 N0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Q0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S0(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10, Ref.ObjectRef objectRef, String str2) {
        f0.p(topoTrafficUsageRepository, "this$0");
        f0.p(str, "$periodMode");
        f0.p(objectRef, "$cacheResult");
        f0.p(str2, "$mac");
        topoTrafficUsageRepository.J1().d0(str, Long.valueOf(j10), l10, (TrafficUsageClientInfoResult) objectRef.element, str2);
    }

    /* access modifiers changed from: private */
    public static final DetailTrafficUsageBean T0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (DetailTrafficUsageBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<TrafficUsageClientInfoResult> U0(String str, long j10, Long l10, String str2) {
        String str3 = str;
        TrafficUsageClientInfoResult trafficUsageClientInfoResult = new TrafficUsageClientInfoResult();
        NbuTrafficUsageIntegratedRepository w12 = w1();
        String str4 = f0.g("day", str3) ? "daily" : "weekly";
        String r02 = this.f65450b.r0();
        f0.o(r02, "networkContext.controllerDeviceId");
        z<R> map = w12.u0(str4, j10, l10, r02, this.f65450b.x(), "app", str2).map(new y0(TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromCloud$1.f65464a)).map(new z0(new TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromCloud$2(trafficUsageClientInfoResult)));
        NbuTrafficUsageIntegratedRepository w13 = w1();
        String str5 = f0.g("day", str3) ? "daily" : "weekly";
        String r03 = this.f65450b.r0();
        f0.o(r03, "networkContext.controllerDeviceId");
        z<TrafficUsageClientInfoResult> concat = z.concat(map, w13.u0(str5, j10, l10, r03, this.f65450b.x(), "category", str2).map(new t(TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromCloud$3.f65465a)).map(new u(new TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromCloud$4(trafficUsageClientInfoResult))));
        f0.o(concat, "cacheResult = TrafficUsa…t\n            }\n        )");
        return concat;
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientInfoResult V0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientInfoResult W0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientInfoResult X0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientInfoResult Y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<TrafficUsageClientInfoResult> Z0(String str, long j10, Long l10, String str2) {
        z<R> map = z.concat(J1().w(str, Long.valueOf(j10), l10, str2), J1().y(str, Long.valueOf(j10), l10, str2)).map(new i0(new TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromDevice$1(new TrafficUsageClientInfoResult())));
        f0.o(map, "cacheResult = TrafficUsa…    cacheResult\n        }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientInfoResult a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b1(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10, Ref.ObjectRef objectRef, String str2) {
        f0.p(topoTrafficUsageRepository, "this$0");
        f0.p(str, "$periodMode");
        f0.p(objectRef, "$cacheClientBean");
        f0.p(str2, "$clientMac");
        topoTrafficUsageRepository.J1().e0(str, Long.valueOf(j10), l10, (ClientTrafficUsageBean) objectRef.element, str2);
    }

    /* access modifiers changed from: private */
    public static final TrafficUsageClientBean c1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TrafficUsageClientBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 f1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<ClientTrafficUsageBean> h1(String str, long j10, Long l10, String str2) {
        NbuTrafficUsageIntegratedRepository w12 = w1();
        String str3 = f0.g("day", str) ? "daily" : "weekly";
        String r02 = this.f65450b.r0();
        f0.o(r02, "networkContext.controllerDeviceId");
        z<R> map = w12.u0(str3, j10, l10, r02, this.f65450b.x(), "app", str2).map(new x0(new TopoTrafficUsageRepository$getClientTrafficUsageInfoFromCloud$1(str2)));
        f0.o(map, "clientMac: String\n    ):…ficUsageBean(clientMac) }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final ClientTrafficUsageBean i1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ClientTrafficUsageBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<ClientTrafficUsageBean> j1(String str, long j10, Long l10, String str2) {
        z<R> map = J1().E(str, Long.valueOf(j10), l10).map(new c0(new TopoTrafficUsageRepository$getClientTrafficUsageInfoFromDevice$1(str2)));
        f0.o(map, "clientMac: String\n    ):…eturn@map empty\n        }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final ClientTrafficUsageBean k1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ClientTrafficUsageBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<ClientTrafficUsageBean> l1(String str, long j10, Long l10, String str2, boolean z10) {
        z<ClientTrafficUsageBean> flatMap = z.just(Boolean.valueOf(z10)).flatMap(new g0(new TopoTrafficUsageRepository$getClientTrafficUsageInfoRemote$1(this, str, j10, l10, str2)));
        f0.o(flatMap, "private fun getClientTra…    }\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 m1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<TrafficUsageClientInfoResult> n1(long j10, Long l10, String str) {
        z<R> flatMap = M0("week", j10, l10, str, true).flatMap(new b0(new TopoTrafficUsageRepository$getCurWeekClientAppTrafficUsageInfo$1(this, str)));
        f0.o(flatMap, "private fun getCurWeekCl…        }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 o1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<ClientTrafficUsageBean> p1(long j10, Long l10, String str) {
        z<R> flatMap = l1("week", j10, l10, str, true).flatMap(new h0(new TopoTrafficUsageRepository$getCurWeekClientTrafficUsageInfo$1(this, str)));
        f0.o(flatMap, "private fun getCurWeekCl…        }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 q1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<TrafficUsageInfoResult> r1(long j10, Long l10) {
        z<R> flatMap = H1("week", j10, l10, true).flatMap(new e0(new TopoTrafficUsageRepository$getCurWeekTrafficUsageInfo$1(this)));
        f0.o(flatMap, "private fun getCurWeekTr…    }\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 s1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final u0 t1() {
        return (u0) this.f65453e.getValue();
    }

    private final n0 u1() {
        return (n0) this.f65455g.getValue();
    }

    private final com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 v1() {
        return (com.tplink.tpm5.component.parentalcontrol.tm.repository.u0) this.f65454f.getValue();
    }

    private final NbuTrafficUsageIntegratedRepository w1() {
        return (NbuTrafficUsageIntegratedRepository) this.f65452d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void x1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    public int A() {
        return R.mipmap.ic_deco_welcome;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0013, code lost:
        r0 = kotlin.text.t.X0(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ce, code lost:
        if (((java.util.List) r4).contains(r9.getClientMac()) == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0174, code lost:
        if (r0.contains(r9.getClientMac()) == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01f2, code lost:
        if (((java.util.List) r4).contains(r9.getClientMac()) == false) goto L_0x00d7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean E(@org.jetbrains.annotations.NotNull com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean r9, @org.jetbrains.annotations.NotNull com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "clientBean"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "appCategoryBean"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = r10.getCategoryId()
            r1 = 6
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0022
            java.lang.Integer r0 = kotlin.text.t.X0(r0)
            if (r0 != 0) goto L_0x001a
            goto L_0x0022
        L_0x001a:
            int r0 = r0.intValue()
            if (r0 != r1) goto L_0x0022
            r0 = r2
            goto L_0x0023
        L_0x0022:
            r0 = r3
        L_0x0023:
            if (r0 != 0) goto L_0x002f
            java.lang.String r0 = r10.getAppId()
            int r0 = r8.L0(r0)
            if (r0 != r1) goto L_0x0053
        L_0x002f:
            java.util.List r0 = r10.getTrafficUsedDownloadList()
            int r0 = r0.size()
            r1 = 12
            if (r0 >= r1) goto L_0x0045
            java.util.List r10 = r10.getTrafficUsedUploadList()
            int r10 = r10.size()
            if (r10 < r1) goto L_0x0053
        L_0x0045:
            java.util.ArrayList<java.lang.String> r10 = r8.f65456h
            java.lang.String r0 = r9.getClientType()
            boolean r10 = r10.contains(r0)
            if (r10 == 0) goto L_0x0053
            r10 = r2
            goto L_0x0054
        L_0x0053:
            r10 = r3
        L_0x0054:
            boolean r0 = r8.K1()
            java.lang.String r1 = "list1"
            java.lang.String r4 = "Empty collection can't be reduced."
            r5 = 10
            if (r0 == 0) goto L_0x00da
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 r0 = r8.t1()
            java.util.List r0 = r0.X0()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00d7
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 r0 = r8.t1()
            java.util.List r0 = r0.X0()
            java.lang.String r6 = "familyCareRepository.ownerList"
            kotlin.jvm.internal.f0.o(r0, r6)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r5 = kotlin.collections.v.Z(r0, r5)
            r6.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x008a:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x009e
            java.lang.Object r5 = r0.next()
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean r5 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean) r5
            java.util.List r5 = r5.getClientList()
            r6.add(r5)
            goto L_0x008a
        L_0x009e:
            java.util.Iterator r0 = r6.iterator()
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x00d1
            java.lang.Object r4 = r0.next()
        L_0x00ac:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x00c4
            java.lang.Object r5 = r0.next()
            java.util.List r5 = (java.util.List) r5
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.f0.o(r4, r1)
            java.util.Collection r4 = (java.util.Collection) r4
            r5.addAll(r4)
            r4 = r5
            goto L_0x00ac
        L_0x00c4:
            java.util.List r4 = (java.util.List) r4
            java.lang.String r9 = r9.getClientMac()
            boolean r9 = r4.contains(r9)
            if (r9 != 0) goto L_0x01fc
            goto L_0x00d7
        L_0x00d1:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            r9.<init>(r4)
            throw r9
        L_0x00d7:
            r9 = r2
            goto L_0x01fd
        L_0x00da:
            boolean r0 = r8.M1()
            if (r0 == 0) goto L_0x017e
            com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 r0 = r8.v1()
            java.util.List r0 = r0.y0()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00d7
            com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 r0 = r8.v1()
            java.util.List r0 = r0.y0()
            java.lang.String r6 = "parentControlRepository.localOwnerBeanList"
            kotlin.jvm.internal.f0.o(r0, r6)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = kotlin.collections.v.Z(r0, r5)
            r6.<init>(r7)
            java.util.Iterator r0 = r0.iterator()
        L_0x010a:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L_0x011e
            java.lang.Object r7 = r0.next()
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r7 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) r7
            java.util.List r7 = r7.getClientBean()
            r6.add(r7)
            goto L_0x010a
        L_0x011e:
            java.util.Iterator r0 = r6.iterator()
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0178
            java.lang.Object r4 = r0.next()
        L_0x012c:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0144
            java.lang.Object r6 = r0.next()
            java.util.List r6 = (java.util.List) r6
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.f0.o(r4, r1)
            java.util.Collection r4 = (java.util.Collection) r4
            r6.addAll(r4)
            r4 = r6
            goto L_0x012c
        L_0x0144:
            java.lang.String r0 = "parentControlRepository.…  list2\n                }"
            kotlin.jvm.internal.f0.o(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = kotlin.collections.v.Z(r4, r5)
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        L_0x0158:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x016c
            java.lang.Object r4 = r1.next()
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean r4 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean) r4
            java.lang.String r4 = r4.getMacAddress()
            r0.add(r4)
            goto L_0x0158
        L_0x016c:
            java.lang.String r9 = r9.getClientMac()
            boolean r9 = r0.contains(r9)
            if (r9 != 0) goto L_0x01fc
            goto L_0x00d7
        L_0x0178:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            r9.<init>(r4)
            throw r9
        L_0x017e:
            boolean r0 = r8.L1()
            if (r0 == 0) goto L_0x01fc
            com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0 r0 = r8.u1()
            java.util.List r0 = r0.E0()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00d7
            com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0 r0 = r8.u1()
            java.util.List r0 = r0.E0()
            java.lang.String r6 = "homeCareRepository.ownerList"
            kotlin.jvm.internal.f0.o(r0, r6)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r5 = kotlin.collections.v.Z(r0, r5)
            r6.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x01ae:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x01c2
            java.lang.Object r5 = r0.next()
            com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean r5 = (com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean) r5
            java.util.List r5 = r5.getClientList()
            r6.add(r5)
            goto L_0x01ae
        L_0x01c2:
            java.util.Iterator r0 = r6.iterator()
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x01f6
            java.lang.Object r4 = r0.next()
        L_0x01d0:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x01e8
            java.lang.Object r5 = r0.next()
            java.util.List r5 = (java.util.List) r5
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.f0.o(r4, r1)
            java.util.Collection r4 = (java.util.Collection) r4
            r5.addAll(r4)
            r4 = r5
            goto L_0x01d0
        L_0x01e8:
            java.util.List r4 = (java.util.List) r4
            java.lang.String r9 = r9.getClientMac()
            boolean r9 = r4.contains(r9)
            if (r9 != 0) goto L_0x01fc
            goto L_0x00d7
        L_0x01f6:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            r9.<init>(r4)
            throw r9
        L_0x01fc:
            r9 = r3
        L_0x01fd:
            if (r10 == 0) goto L_0x0202
            if (r9 == 0) goto L_0x0202
            goto L_0x0203
        L_0x0202:
            r2 = r3
        L_0x0203:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.trafficusage.repository.TopoTrafficUsageRepository.E(com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean, com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean):boolean");
    }

    @NotNull
    public LiveData<Boolean> I() {
        LiveData<Boolean> D = J1().D();
        f0.o(D, "trafficUsageRepository.t…UsageDetailEnableLiveData");
        return D;
    }

    public boolean L() {
        if (K1()) {
            List<OwnerBean> X0 = t1().X0();
            f0.o(X0, "familyCareRepository.ownerList");
            if (!X0.isEmpty()) {
                return true;
            }
        } else if (M1()) {
            List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> y02 = v1().y0();
            f0.o(y02, "parentControlRepository.localOwnerBeanList");
            if (!y02.isEmpty()) {
                return true;
            }
        } else if (L1()) {
            List<HomeCareOwnerBean> E0 = u1().E0();
            f0.o(E0, "homeCareRepository.ownerList");
            if (!E0.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public z<DetailTrafficUsageBean> a(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
        z<TrafficUsageClientInfoResult> zVar;
        String str3 = str;
        Long l11 = l10;
        String str4 = str2;
        f0.p(str3, "periodMode");
        f0.p(str4, "mac");
        if (mi.a.h(str3, Long.valueOf(j10))) {
            TrafficUsageClientInfoResult trafficUsageClientInfoResult = this.f65461m.get(str4);
            if (trafficUsageClientInfoResult == null) {
                trafficUsageClientInfoResult = new TrafficUsageClientInfoResult();
            }
            zVar = z.concat(z.just(trafficUsageClientInfoResult), (z) M0("day", j10, l10, str2, false).doOnNext(new s(new TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$1(this, str4))));
        } else if (mi.a.i(str3, Long.valueOf(j10), l11)) {
            TrafficUsageClientInfoResult trafficUsageClientInfoResult2 = this.f65462n.get(str4);
            if (trafficUsageClientInfoResult2 == null) {
                trafficUsageClientInfoResult2 = new TrafficUsageClientInfoResult();
            }
            zVar = z.concat(z.just(trafficUsageClientInfoResult2), (z) n1(j10, l11, str4).doOnNext(new d0(new TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$2(this, str4))));
        } else {
            long j11 = j10;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new TrafficUsageClientInfoResult();
            z<TrafficUsageClientInfoResult> Y = J1().Y(str3, Long.valueOf(j10), l11, str4);
            String str5 = str;
            long j12 = j10;
            z M0 = M0(str5, j12, l10, str2, true);
            Long l12 = l10;
            TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$3 topoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$3 = r0;
            TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$3 topoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$32 = new TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$3(str5, j12, this, l12, str2);
            z doOnNext = M0.flatMap(new o0(topoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$3)).startWith(new TrafficUsageClientInfoResult()).doOnNext(new t0(new TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$4(objectRef)));
            u0 u0Var = r0;
            u0 u0Var2 = new u0(this, str, j10, l12, objectRef, str2);
            zVar = Y.switchIfEmpty(doOnNext.doOnComplete(u0Var));
        }
        z<R> map = zVar.map(new v0(new TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$1(this)));
        f0.o(map, "override fun getClientAp…        )\n        }\n    }");
        return map;
    }

    @NotNull
    public z<TrafficUsageBean> b(@NotNull String str, long j10, @Nullable Long l10) {
        z<TrafficUsageInfoResult> zVar;
        String str2 = str;
        Long l11 = l10;
        f0.p(str2, "periodMode");
        if (mi.a.h(str2, Long.valueOf(j10))) {
            TrafficUsageInfoResult trafficUsageInfoResult = this.f65457i;
            if (trafficUsageInfoResult == null) {
                trafficUsageInfoResult = new TrafficUsageInfoResult();
            }
            zVar = z.concat(z.just(trafficUsageInfoResult), (z) H1(str, j10, l10, false).doOnNext(new v(new TopoTrafficUsageRepository$getTrafficUsageInfo$observable$1(this))));
        } else if (mi.a.i(str2, Long.valueOf(j10), l11)) {
            TrafficUsageInfoResult trafficUsageInfoResult2 = this.f65458j;
            if (trafficUsageInfoResult2 == null) {
                trafficUsageInfoResult2 = new TrafficUsageInfoResult();
            }
            zVar = z.concat(z.just(trafficUsageInfoResult2), (z) r1(j10, l11).doOnNext(new w(new TopoTrafficUsageRepository$getTrafficUsageInfo$observable$2(this))));
        } else {
            long j11 = j10;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new TrafficUsageInfoResult();
            long j12 = j10;
            Long l12 = l10;
            zVar = J1().a0(str2, Long.valueOf(j10), l11).switchIfEmpty(H1(str, j10, l10, true).flatMap(new x(new TopoTrafficUsageRepository$getTrafficUsageInfo$observable$3(this, str, j12, l12))).startWith(new TrafficUsageInfoResult()).doOnNext(new y(new TopoTrafficUsageRepository$getTrafficUsageInfo$observable$4(objectRef))).doOnComplete(new z(this, str, j12, l12, objectRef)));
        }
        z<R> map = zVar.map(new a0(TopoTrafficUsageRepository$getTrafficUsageInfo$1.f65468a));
        f0.o(map, "observable.map { it.asTrafficUsageBean() }");
        return map;
    }

    @NotNull
    public io.reactivex.a c(boolean z10) {
        io.reactivex.a h02 = J1().h0(z10);
        f0.o(h02, "trafficUsageRepository.s…UsageDetailEnable(enable)");
        return h02;
    }

    public boolean d() {
        return !this.f65450b.P();
    }

    @NotNull
    public z<TrafficUsageClientBean> e(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2) {
        z<ClientTrafficUsageBean> zVar;
        z just;
        z<ClientTrafficUsageBean> p12;
        g n0Var;
        String str3 = str;
        Long l11 = l10;
        String str4 = str2;
        f0.p(str3, "periodMode");
        f0.p(str4, "clientMac");
        if (mi.a.h(str3, Long.valueOf(j10))) {
            ClientTrafficUsageBean clientTrafficUsageBean = this.f65459k.get(str4);
            if (clientTrafficUsageBean == null) {
                clientTrafficUsageBean = new ClientTrafficUsageBean();
            }
            just = z.just(clientTrafficUsageBean);
            p12 = j1(str, j10, l10, str2);
            n0Var = new m0(new TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$1(this, str4));
        } else if (mi.a.i(str3, Long.valueOf(j10), l11)) {
            ClientTrafficUsageBean clientTrafficUsageBean2 = this.f65460l.get(str4);
            if (clientTrafficUsageBean2 == null) {
                clientTrafficUsageBean2 = new ClientTrafficUsageBean();
            }
            just = z.just(clientTrafficUsageBean2);
            p12 = p1(j10, l11, str4);
            n0Var = new n0(new TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$2(this, str4));
        } else {
            long j11 = j10;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ClientTrafficUsageBean();
            z<ClientTrafficUsageBean> Z = J1().Z(str3, Long.valueOf(j10), l11, str4);
            z l12 = l1(str, j10, l10, str2, true);
            long j12 = j10;
            Long l13 = l10;
            TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$3 topoTrafficUsageRepository$getClientTrafficUsageInfo$observable$3 = r0;
            TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$3 topoTrafficUsageRepository$getClientTrafficUsageInfo$observable$32 = new TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$3(this, str, j12, l13, str2);
            z doOnNext = l12.flatMap(new p0(topoTrafficUsageRepository$getClientTrafficUsageInfo$observable$3)).startWith(new ClientTrafficUsageBean()).doOnNext(new q0(new TopoTrafficUsageRepository$getClientTrafficUsageInfo$observable$4(objectRef)));
            r0 r0Var = r0;
            r0 r0Var2 = new r0(this, str, j12, l13, objectRef, str2);
            zVar = Z.switchIfEmpty(doOnNext.doOnComplete(r0Var));
            z<R> map = zVar.map(new s0(TopoTrafficUsageRepository$getClientTrafficUsageInfo$1.f65466a));
            f0.o(map, "observable.map { it.asTrafficUsageClientBean() }");
            return map;
        }
        zVar = z.concat(just, (z) p12.doOnNext(n0Var));
        z<R> map2 = zVar.map(new s0(TopoTrafficUsageRepository$getClientTrafficUsageInfo$1.f65466a));
        f0.o(map2, "observable.map { it.asTrafficUsageClientBean() }");
        return map2;
    }

    public boolean g() {
        return this.f65450b.t8();
    }

    @NotNull
    public String i() {
        return (K1() || L1()) ? "tplink://modular.platform/feature/parental_controls/at_home/profile_create" : "tplink://modular.platform/feature/parental_controls/tm/profile_create";
    }

    public boolean j() {
        if (K1()) {
            if (t1().X0().size() < t1().b1()) {
                return true;
            }
        } else if (M1()) {
            if (v1().y0().size() < (this.f65450b.G7() ? 15 : 16)) {
                return true;
            }
        } else if (L1() && u1().E0().size() < u1().I0()) {
            return true;
        }
        return false;
    }

    @NotNull
    public String k() {
        return K1() ? "tplink://modular.platform/feature/network/client/client_owner_avira" : L1() ? "tplink://modular.platform/feature/network/client/client_owner_home_care" : "tplink://modular.platform/feature/parent_control/tm/client_owner";
    }

    public boolean l() {
        return J1().G();
    }

    @NotNull
    public String m() {
        return this.f65450b.f44351b.L();
    }

    @NotNull
    public z<Long> n() {
        z<Long> just = z.just(Long.valueOf(System.currentTimeMillis()));
        f0.o(just, "just(System.currentTimeMillis())");
        return just;
    }

    public long p() {
        return J1().B();
    }

    public void q(long j10) {
        J1().f0(j10);
    }

    public boolean s() {
        return this.f65450b.m1() && this.f65450b.t8();
    }

    @NotNull
    public z<Boolean> y() {
        z<Boolean> C = J1().C();
        f0.o(C, "trafficUsageRepository.trafficUsageDetailEnable");
        return C;
    }
}
