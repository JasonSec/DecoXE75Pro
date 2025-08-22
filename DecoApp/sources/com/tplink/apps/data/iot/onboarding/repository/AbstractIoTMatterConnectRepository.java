package com.tplink.apps.data.iot.onboarding.repository;

import ae.j;
import android.text.TextUtils;
import chip.devicecontroller.OperationalKeyConfig;
import com.tplink.apps.data.iot.client.util.b;
import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.apps.data.iot.onboarding.model.h;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.apps.network.matter.repository.MatterActionRepository;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.nbu.bean.matter.MatterICACParams;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdParams;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterPaaListResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.c;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 ]2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b[\u0010\\J\"\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0002J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00052\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J$\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0002J\n\u0010%\u001a\u0004\u0018\u00010\u0012H\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020(H\u0016J\b\u0010-\u001a\u00020(H\u0016J\b\u0010.\u001a\u00020\u0012H$J\u0018\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u001eH$J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u001e022\u0006\u0010/\u001a\u00020\u0012H$J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u0015022\u0006\u0010/\u001a\u00020\u0012H$J\u0018\u00105\u001a\u0002002\u0006\u0010/\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0015H$J\u0016\u00107\u001a\b\u0012\u0004\u0012\u000206022\u0006\u0010/\u001a\u00020\u0012H$J\u0018\u00108\u001a\u0002002\u0006\u0010/\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u000206H$J&\u0010;\u001a\b\u0012\u0004\u0012\u00020\"0\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\"H$J\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010!\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H$J\n\u0010=\u001a\u0004\u0018\u00010\u0012H$J\b\u0010>\u001a\u00020\u0012H$J\b\u0010?\u001a\u00020\u0012H$J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H$J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0006\u0010\u0013\u001a\u00020\u0012H$R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010BR\u0014\u0010D\u001a\u00020\u000b8\u0002XD¢\u0006\u0006\n\u0004\b,\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010SR\u0014\u0010V\u001a\u00020\u000b8\u0002XD¢\u0006\u0006\n\u0004\bU\u0010CR\u0014\u0010X\u001a\u00020\u000b8\u0002XD¢\u0006\u0006\n\u0004\bW\u0010CR\u0014\u0010Z\u001a\u00020\u000b8\u0002XD¢\u0006\u0006\n\u0004\bY\u0010C¨\u0006^"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/AbstractIoTMatterConnectRepository;", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "result", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "L0", "completeResultRes", "", "iotNodeId", "", "M0", "Lva/b;", "initBean", "o0", "j0", "m0", "", "publicKey", "c0", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "g0", "Lae/j;", "matterApi", "", "", "O0", "mMatterApi", "u0", "Lcom/tplink/nbu/bean/matter/MatterPaaListResult;", "N0", "I0", "matterIotNodeId", "", "replaceIotProtocol", "z0", "w0", "h", "i", "Lio/reactivex/a;", "d", "Lcom/tplink/apps/data/iot/onboarding/model/h;", "a", "b", "f", "t0", "cacheKey", "Lkotlin/d1;", "T0", "Lio/reactivex/q;", "H0", "G0", "S0", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "F0", "R0", "state", "appSkipCommissionComplete", "U0", "b0", "x0", "s0", "y0", "r0", "i0", "Lae/j;", "I", "MAX_LOOP_COMPLETE_COUNT", "c", "Lva/c;", "mCommissionResult", "J", "mCommissionNodeId", "e", "Ljava/lang/String;", "mVendorName", "mProductName", "g", "mPartNumber", "Ljava/util/List;", "mPaaList", "Lcom/tplink/apps/network/matter/repository/MatterActionRepository;", "Lcom/tplink/apps/network/matter/repository/MatterActionRepository;", "mMatterActionRepository", "j", "TMP_ERROR_MATTER_UNSUPPORTED_DEVICE_TYPE", "k", "TMP_ERROR_MATTER_OPERATION_TIME_OUT", "l", "TMP_ERROR_MATTER_DUPLICATE_DEVICE", "<init>", "(Lae/j;)V", "m", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractIoTMatterConnectRepository implements d0 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f28466m = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final String f28467n = AbstractIoTMatterConnectRepository.class.getSimpleName();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final String f28468o = "matter_paa_list";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f28469p = "extra_tag_icac_info";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f28470q = "extra_tag_node_id_list";

    /* renamed from: r  reason: collision with root package name */
    private static final int f28471r = 10;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j f28472a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f28473b = 60;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private c f28474c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public long f28475d = -1;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f28476e = "";
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f28477f = "";
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f28478g = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public List<byte[]> f28479h = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final MatterActionRepository f28480i = new MatterActionRepository();

    /* renamed from: j  reason: collision with root package name */
    private final int f28481j = s.a.O1;

    /* renamed from: k  reason: collision with root package name */
    private final int f28482k = s.a.P1;

    /* renamed from: l  reason: collision with root package name */
    private final int f28483l = s.a.Q1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XD¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/AbstractIoTMatterConnectRepository$a;", "", "", "EXTRA_TAG_ICAC", "Ljava/lang/String;", "EXTRA_TAG_NODE_ID_LIST", "KEY_MATTER_PAA_LIST", "", "NODE_ID_BATCH_SIZE", "I", "kotlin.jvm.PlatformType", "TAG", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public AbstractIoTMatterConnectRepository(@NotNull j jVar) {
        f0.p(jVar, "matterApi");
        this.f28472a = jVar;
    }

    /* access modifiers changed from: private */
    public static final void A0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean B0(Ref.ObjectRef objectRef, Ref.IntRef intRef, AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        f0.p(objectRef, "$tempResult");
        f0.p(intRef, "$requestTimes");
        f0.p(abstractIoTMatterConnectRepository, "this$0");
        f fVar = (f) objectRef.element;
        if (fVar == null || (f0.g(fVar.d(), "waiting") && intRef.element < abstractIoTMatterConnectRepository.f28473b)) {
            td.a.e(f28467n, "fetchCommissionResult need repeat");
            return false;
        }
        td.a.e(f28467n, "fetchCommissionResult do not need repeat");
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean C0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final z D0(Throwable th2) {
        f0.p(th2, "throwable");
        String str = f28467n;
        td.a.g(str, "fetchCommissionResult fail: " + th2);
        return z.error((Throwable) new MatterActionException(1009, "fetchCommissionResult fail", th2));
    }

    /* access modifiers changed from: private */
    public static final e0 E0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<k<f>> I0(long j10) {
        String g10 = b.g(j10);
        f0.o(g10, "toUnsignedString(iotNodeId)");
        z<R> onErrorResumeNext = U0(g10, "success", true).defaultIfEmpty(Boolean.TRUE).flatMap(new d(new AbstractIoTMatterConnectRepository$notifyCompleteCommand$1(this, j10))).onErrorResumeNext(new e());
        f0.o(onErrorResumeNext, "private fun notifyComple…   )\n            })\n    }");
        return onErrorResumeNext;
    }

    /* access modifiers changed from: private */
    public static final e0 J0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final z K0(Throwable th2) {
        f0.p(th2, "throwable");
        String str = f28467n;
        td.a.g(str, "notifyCompleteCommand fail: " + th2);
        return z.error((Throwable) new MatterActionException(1008, "notifyCompleteCommand fail", th2));
    }

    /* access modifiers changed from: private */
    public final z<k<f>> L0(k<c> kVar) {
        if (kVar.h()) {
            c c10 = kVar.c();
            if (c10 != null) {
                String str = f28467n;
                td.a.l(str, "commission loading " + c10.g());
                switch (c10.g()) {
                    case 1000:
                        this.f28474c = kVar.c();
                        z<k<f>> just = z.just(k.f29754e.b(null, new MatterActionException(c10.g(), "dac verify fail")));
                        f0.o(just, "just(\n                  …                        )");
                        return just;
                    case 1001:
                        this.f28474c = kVar.c();
                        z<k<f>> just2 = z.just(k.f29754e.b(null, new MatterActionException(c10.g(), "continue noc flow")));
                        f0.o(just2, "just(\n                  …                        )");
                        return just2;
                    case 1002:
                        this.f28474c = kVar.c();
                        z<k<f>> just3 = z.just(k.f29754e.b(null, new MatterActionException(c10.g(), "continue after dac")));
                        f0.o(just3, "just(\n                  …                        )");
                        return just3;
                    case 1003:
                        this.f28476e = c10.h();
                        this.f28477f = c10.e();
                        this.f28478g = c10.d();
                        z<k<f>> empty = z.empty();
                        f0.o(empty, "empty()");
                        return empty;
                    default:
                        z<k<f>> error = z.error((Throwable) new MatterActionException(1005, "unknown loading status:" + c10.g()));
                        f0.o(error, "error(\n                 …                        )");
                        return error;
                }
            } else {
                z<k<f>> error2 = z.error((Throwable) new MatterActionException(1005, "unknown loading status : parseCommissionUnsuccessResult is empty"));
                f0.o(error2, "error(\n                M…          )\n            )");
                return error2;
            }
        } else {
            td.a.l(f28467n, "commission error");
            z<k<f>> error3 = z.error((Throwable) new MatterActionException(1005, "unknown status"));
            f0.o(error3, "error(\n                M…          )\n            )");
            return error3;
        }
    }

    /* access modifiers changed from: private */
    public final z<Integer> M0(k<f> kVar, long j10) {
        z<Integer> error;
        String str;
        z<Integer> error2;
        MatterActionException matterActionException;
        String str2;
        z<Integer> zVar;
        if (kVar.g()) {
            String str3 = f28467n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("matterFetchCompleteResult: continue : ");
            Throwable d10 = kVar.d();
            f0.m(d10);
            sb2.append(d10.getMessage());
            td.a.l(str3, sb2.toString());
            if (kVar.d() instanceof MatterActionException) {
                Throwable d11 = kVar.d();
                f0.n(d11, "null cannot be cast to non-null type com.tplink.apps.network.matter.exception.MatterActionException");
                zVar = z.just(Integer.valueOf(((MatterActionException) d11).getCode()));
                str2 = "{\n                Observ…tion).code)\n            }";
            } else {
                zVar = z.error((Throwable) new MatterActionException(1005, "parseCompleteResult fail " + kVar.d()));
                str2 = "{\n                Observ…          )\n            }";
            }
            f0.o(zVar, str2);
            return zVar;
        }
        f c10 = kVar.c();
        f0.m(c10);
        if (b.c(c10.c()) != j10) {
            td.a.g(f28467n, "matterFetchCompleteResult: iotNodeId doesn't match");
            error = z.error((Throwable) new MatterActionException(1009, "nodeId does not match"));
            str = "error(\n                M…          )\n            )";
        } else {
            String d12 = c10.d();
            if (f0.g(d12, "success")) {
                String str4 = f28467n;
                td.a.l(str4, "matterFetchCompleteResult: success " + c10.c());
                this.f28475d = b.c(c10.c());
                error = z.just(0);
                str = "just(MatterDefine.Action…TATUS_COMMISSION_SUCCESS)";
            } else if (f0.g(d12, "fail")) {
                String str5 = f28467n;
                td.a.l(str5, "matterFetchCompleteResult: fail " + c10.c() + "  inner error code : completeResult.innerErrorCode");
                if (this.f28481j == c10.a()) {
                    matterActionException = new MatterActionException(1010, "deco device does not support this type");
                } else if (this.f28483l == c10.a()) {
                    this.f28475d = b.c(c10.c());
                    matterActionException = new MatterActionException(1011, "this device has already been added.");
                } else {
                    error2 = z.error((Throwable) new MatterActionException(1009, "fetch commission result fail : " + c10.a()));
                    f0.o(error2, "{\n                    //…      )\n                }");
                    return error2;
                }
                error2 = z.error((Throwable) matterActionException);
                f0.o(error2, "{\n                    //…      )\n                }");
                return error2;
            } else {
                error = z.error((Throwable) new MatterActionException(1009, "unknown error"));
                str = "error(\n            Matte…\"\n            )\n        )";
            }
        }
        f0.o(error, str);
        return error;
    }

    /* access modifiers changed from: private */
    public final List<byte[]> N0(MatterPaaListResult matterPaaListResult) {
        td.a.e(f28467n, "parsePaaList start");
        if (matterPaaListResult == null || matterPaaListResult.getApprovedCertificates() == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (MatterPaaListResult.ApprovedCertificates next : matterPaaListResult.getApprovedCertificates()) {
            if (!(next == null || next.getCerts() == null)) {
                for (MatterPaaListResult.CertInfo next2 : next.getCerts()) {
                    if (next2.isRoot() && next2.getPemCert() != null) {
                        com.tplink.matter.b bVar = com.tplink.matter.b.f57331a;
                        String pemCert = next2.getPemCert();
                        f0.o(pemCert, "certificate.pemCert");
                        byte[] c10 = xd.a.c(bVar.t(pemCert));
                        if (c10 != null) {
                            td.a.e(f28467n, "parsePaaList: add paa");
                            arrayList.add(c10);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final z<List<byte[]>> O0(j jVar) {
        z<R> flatMap = H0(f28468o).N1().defaultIfEmpty(new MatterPaaListResult()).map(new k(new AbstractIoTMatterConnectRepository$requestPAAList$1(this))).flatMap(new m(new AbstractIoTMatterConnectRepository$requestPAAList$2(this, jVar)));
        f0.o(flatMap, "private fun requestPAALi…rApi)\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final List P0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Q0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List V0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 W0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 X0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Z0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 a0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<va.b> c0(String str, va.b bVar) {
        z<va.b> onErrorResumeNext = z.just(Boolean.valueOf(TextUtils.isEmpty(x0()))).flatMap(new a(new AbstractIoTMatterConnectRepository$fetchICACInfo$1(this, str))).map(new l(new AbstractIoTMatterConnectRepository$fetchICACInfo$2(bVar))).onErrorResumeNext(new t());
        f0.o(onErrorResumeNext, "private fun fetchICACInf…   )\n            })\n    }");
        return onErrorResumeNext;
    }

    /* access modifiers changed from: private */
    public static final e0 d0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final va.b e0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (va.b) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final z f0(Throwable th2) {
        f0.p(th2, "throwable");
        String str = f28467n;
        td.a.g(str, "fetchICACInfo fail : " + th2);
        return z.error((Throwable) new MatterActionException(1012, "fetch icac fail", th2));
    }

    /* access modifiers changed from: private */
    public final z<MatterICACResult> g0(String str) {
        z<R> subscribeOn = this.f28472a.b(t0(), new MatterICACParams(x0(), s0(), y0(), str)).subscribeOn(io.reactivex.schedulers.b.d()).flatMap(new j(new AbstractIoTMatterConnectRepository$fetchICACInfoFromNet$1(this))).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "private fun fetchICACInf…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e0 h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<Long> j0() {
        z<R> flatMap;
        String str;
        if (TextUtils.isEmpty(x0())) {
            flatMap = r0().map(new b(AbstractIoTMatterConnectRepository$fetchIoTNodeId$1.f28484a));
            str = "fetchNodeIdListFromMesh(…eIdStr)\n                }";
        } else {
            flatMap = F0(f28470q).N1().defaultIfEmpty(new MatterNodeIdResult()).flatMap(new c(new AbstractIoTMatterConnectRepository$fetchIoTNodeId$2(this)));
            str = "private fun fetchIoTNode…        }\n        }\n    }";
        }
        f0.o(flatMap, str);
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final Long k0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Long) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 l0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<Long> m0() {
        z<R> subscribeOn = this.f28472a.a(t0(), new MatterNodeIdParams(x0(), s0(), y0(), f28471r)).subscribeOn(io.reactivex.schedulers.b.d()).flatMap(new n(new AbstractIoTMatterConnectRepository$fetchIoTNodeIdFromNet$1(this))).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "private fun fetchIoTNode…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e0 n0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<va.b> o0(va.b bVar) {
        z<R> map = j0().onErrorResumeNext(new g()).map(new h(new AbstractIoTMatterConnectRepository$fetchMatterIotInfo$2(bVar)));
        f0.o(map, "initBean: MatterCommissi…ap initBean\n            }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final z p0(Throwable th2) {
        f0.p(th2, "throwable");
        String str = f28467n;
        td.a.g(str, "fetchMatterIotInfoFromDeco fail : " + th2);
        return z.error((Throwable) new MatterActionException(1013, "fetch nodeId fail", th2));
    }

    /* access modifiers changed from: private */
    public static final va.b q0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (va.b) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<List<byte[]>> u0(j jVar) {
        td.a.l(f28467n, "getPaaFromNetwork : go fetch network");
        z<R> subscribeOn = jVar.c(j.f53526a).map(new f(new AbstractIoTMatterConnectRepository$getPaaFromNetwork$1(this))).timeout(10, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "private fun getPaaFromNe…访问dcl服务器，时间不固定，设置超时\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final List v0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    private final String w0() {
        String str = this.f28478g;
        if (str != null) {
            return str;
        }
        String str2 = this.f28477f;
        return str2 != null ? str2 : "";
    }

    /* access modifiers changed from: private */
    public final z<k<f>> z0(String str, boolean z10) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        z<R> flatMap = b0(str, z10).delay(2, TimeUnit.SECONDS).doOnNext(new o(new AbstractIoTMatterConnectRepository$getchCommissionResult$1(objectRef, intRef))).repeatUntil(new p(objectRef, intRef, this)).filter(new q(new AbstractIoTMatterConnectRepository$getchCommissionResult$3(intRef, this))).onErrorResumeNext(new r()).flatMap(new s(new AbstractIoTMatterConnectRepository$getchCommissionResult$5(intRef, this)));
        f0.o(flatMap, "private fun getchCommiss…ult))\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<MatterNodeIdResult> F0(@NotNull String str);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<MatterICACResult> G0(@NotNull String str);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<MatterPaaListResult> H0(@NotNull String str);

    /* access modifiers changed from: protected */
    public abstract void R0(@NotNull String str, @NotNull MatterNodeIdResult matterNodeIdResult);

    /* access modifiers changed from: protected */
    public abstract void S0(@NotNull String str, @NotNull MatterICACResult matterICACResult);

    /* access modifiers changed from: protected */
    public abstract void T0(@NotNull String str, @NotNull MatterPaaListResult matterPaaListResult);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<Boolean> U0(@NotNull String str, @NotNull String str2, boolean z10);

    @NotNull
    public h a() {
        return new h(this.f28476e, w0(), this.f28475d);
    }

    @NotNull
    public io.reactivex.a b() {
        c cVar = this.f28474c;
        if (cVar == null) {
            io.reactivex.a w10 = io.reactivex.a.w();
            f0.o(w10, "{\n            Completable.complete()\n        }");
            return w10;
        }
        MatterActionRepository matterActionRepository = this.f28480i;
        Integer num = null;
        OperationalKeyConfig f10 = cVar != null ? cVar.f() : null;
        f0.m(f10);
        c cVar2 = this.f28474c;
        Long valueOf = cVar2 != null ? Long.valueOf(cVar2.b()) : null;
        f0.m(valueOf);
        long longValue = valueOf.longValue();
        c cVar3 = this.f28474c;
        if (cVar3 != null) {
            num = Integer.valueOf(cVar3.a());
        }
        f0.m(num);
        return matterActionRepository.k(f10, longValue, num.intValue());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<f> b0(@NotNull String str, boolean z10);

    @NotNull
    public io.reactivex.a d() {
        io.reactivex.a ignoreElements = u0(this.f28472a).ignoreElements();
        f0.o(ignoreElements, "getPaaFromNetwork(matterApi).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a f() {
        c cVar = this.f28474c;
        if (cVar == null) {
            io.reactivex.a w10 = io.reactivex.a.w();
            f0.o(w10, "{\n            Completable.complete()\n        }");
            return w10;
        }
        MatterActionRepository matterActionRepository = this.f28480i;
        Long c10 = cVar != null ? cVar.c() : null;
        f0.m(c10);
        return matterActionRepository.m(c10.longValue());
    }

    @NotNull
    public z<Integer> h(@NotNull va.b bVar) {
        f0.p(bVar, "initBean");
        z<R> doOnNext = O0(this.f28472a).onErrorReturn(new u(AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$1.f28485a)).flatMap(new v(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$2(this, bVar))).flatMap(new w(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$3(this))).flatMap(new x(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$4(this))).flatMap(new y(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$5(this, bVar))).flatMap(new z(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$6(this, bVar))).doOnNext(new a0(new AbstractIoTMatterConnectRepository$startMatterCommissionWithObservable$7(this)));
        f0.o(doOnNext, "override fun startMatter…   }\n            }\n\n    }");
        return doOnNext;
    }

    @NotNull
    public z<Integer> i() {
        String g10 = b.g(this.f28475d);
        f0.o(g10, "toUnsignedString(mCommissionNodeId)");
        z<R> flatMap = z0(g10, true).flatMap(new i(new AbstractIoTMatterConnectRepository$continueAddMatterDevice$1(this)));
        f0.o(flatMap, "override fun continueAdd…deId)\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<MatterICACResult> i0(@NotNull String str);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<String> r0();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String s0();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String t0();

    /* access modifiers changed from: protected */
    @Nullable
    public abstract String x0();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String y0();
}
