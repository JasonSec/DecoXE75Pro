package com.tplink.apps.data.security.homeshield.repository;

import ae.g;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import com.tplink.apps.data.security.homeshield.model.AntivirusSettings;
import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.l;
import com.tplink.apps.data.security.homeshield.model.m;
import com.tplink.apps.data.security.homeshield.model.n;
import com.tplink.nbu.bean.homecare.AntivirusModelEnableBean;
import com.tplink.nbu.bean.homecare.AntivirusStateBean;
import com.tplink.nbu.bean.homecare.AntivirusStateModifyParams;
import com.tplink.nbu.bean.homecare.DateFilterBean;
import com.tplink.nbu.bean.homecare.DurationResult;
import com.tplink.nbu.bean.homecare.FirmwareInfoBean;
import com.tplink.nbu.bean.homecare.FirmwareProviderInfoBean;
import com.tplink.nbu.bean.homecare.MaliciousContentParams;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import com.tplink.nbu.bean.homecare.PaginatorParams;
import com.tplink.nbu.bean.homecare.PaginatorTotalParams;
import com.tplink.nbu.bean.homecare.PurchaseQualificationBean;
import com.tplink.nbu.bean.homecare.PurchaseQualificationResult;
import com.tplink.nbu.bean.homecare.SecurityEventsParams;
import com.tplink.nbu.bean.homecare.SecurityEventsResult;
import com.tplink.nbu.define.HomeShieldProviders;
import gm.p;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.u;
import ol.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\b&\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\u0011\u0012\u0006\u0010f\u001a\u00020c¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J(\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002J*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b \u0010\u001dJ.\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00132\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00132\u0006\u0010!\u001a\u00020\tH\u0002J.\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00132\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J6\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u001c\u0010,\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010&H\u0002J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\tH\u0002J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J.\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0002J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u00104\u001a\u00020\tH\u0002J\u0012\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u000106H\u0002J\b\u00109\u001a\u00020\tH\u0016J\b\u0010:\u001a\u00020\tH\u0016J\b\u0010;\u001a\u00020\u0019H\u0016J\u0010\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190<H\u0016J\n\u0010?\u001a\u0004\u0018\u00010>H\u0016J\u0010\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0<H\u0016J\u0010\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140<H\u0016J\u0010\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0<H\u0016J\u0010\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0<H\u0016J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0016J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0016J\u000e\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020$0\u0013H\u0016J\b\u0010J\u001a\u00020IH\u0016J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020$0\u0013H\u0016J\b\u0010L\u001a\u00020IH\u0016J\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u00132\u0006\u0010!\u001a\u00020\tH\u0016J\u0018\u0010R\u001a\u00020I2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\tH\u0016J \u0010S\u001a\u00020I2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0016J\u0010\u0010U\u001a\u00020I2\u0006\u0010T\u001a\u00020\tH\u0016J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010X\u001a\u00020IH\u0016J\u000e\u0010Y\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H\u0016J\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010[\u001a\u00020\u0011H&J\b\u0010\\\u001a\u00020\u0011H&J\u000e\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H&J\u000e\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H&J\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010T\u001a\u00020\tH&J&\u0010`\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH&J\u001a\u0010b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0a0\u0013H&R\u0014\u0010f\u001a\u00020c8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\"\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0g8\u0004X\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190g8\u0004X\u0004¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bn\u0010kR\"\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140g8\u0004X\u0004¢\u0006\f\n\u0004\bp\u0010i\u001a\u0004\bq\u0010kR\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0g8\u0004X\u0004¢\u0006\f\n\u0004\bs\u0010i\u001a\u0004\bt\u0010kR\"\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0g8\u0004X\u0004¢\u0006\f\n\u0004\b9\u0010i\u001a\u0004\bv\u0010kR0\u0010z\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010a0g8\u0004X\u0004¢\u0006\f\n\u0004\bx\u0010i\u001a\u0004\by\u0010kR%\u0010\u0001\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bX\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bJ\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b;\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/AntivirusIntegratedCloudRepository;", "Lcom/tplink/apps/data/security/homeshield/repository/l0;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "antivirusSeparateSettings", "Lkotlin/d1;", "H1", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;", "antivirusSettings", "I1", "", "deviceWebProtectionEnable", "deviceIntrusionPrevention", "deviceIotPrevention", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "antivirusDetailResult", "D1", "G1", "", "deviceId", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/homeshield/model/e;", "b2", "", "le", "ge", "", "page", "total", "g2", "(Ljava/lang/String;JJILjava/lang/Integer;)Lio/reactivex/z;", "pageIndex", "Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "c2", "isIntrusion", "currentTime", "lastYearTime", "Lcom/tplink/apps/data/security/homeshield/model/l;", "s2", "Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "m2", "j2", "lastTime", "A2", "securityEventsResult", "F2", "isChecked", "O2", "K1", "webProtection", "intrusionPrevention", "iotPrevention", "H2", "checkPurchase", "Q1", "Lcom/tplink/nbu/bean/homecare/PurchaseQualificationResult;", "result", "G2", "h", "h0", "m", "Landroidx/lifecycle/LiveData;", "B", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "N", "A", "D", "p", "E", "V", "S", "t0", "s0", "J", "Lio/reactivex/a;", "l", "Y", "q", "Lcom/tplink/apps/data/security/homeshield/model/m;", "e0", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSecurityType;", "type", "isEnable", "k", "G", "enable", "d0", "Lcom/tplink/nbu/bean/homecare/DurationResult;", "p2", "j", "Z", "x", "V1", "o2", "D2", "C2", "R2", "Q2", "Lkotlin/Pair;", "E2", "Lae/g;", "c", "Lae/g;", "homeCareApi", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "J1", "()Landroidx/lifecycle/f0;", "antivirusDetailData", "e", "r2", "protectDurationData", "f", "a2", "maliciousContentData", "g", "W1", "intrusionEventData", "Y1", "ioTEventData", "i", "P1", "fSecurePpEventData", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "O1", "()Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "N2", "(Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;)V", "cacheAntivirusDetail", "Lcom/tplink/nbu/bean/homecare/MaliciousContentResult;", "cacheAllMaliciousContent", "cachePageMaliciousContent", "Lcom/tplink/nbu/bean/homecare/SecurityEventsResult;", "cacheIntrusionInfo", "n", "cacheIotInfo", "o", "Lcom/tplink/apps/data/security/homeshield/model/m;", "countBean", "I", "currentPage", "Ljava/lang/Boolean;", "cacheFSecurePurchaseSupport", "<init>", "(Lae/g;)V", "r", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public abstract class AntivirusIntegratedCloudRepository implements l0 {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f29099r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final long f29100s = 31536000000L;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final g f29101c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f0<AntivirusDetail> f29102d = new f0<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<Integer> f29103e = new f0<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<e> f29104f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final f0<l> f29105g = new f0<>();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<l> f29106h = new f0<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<Pair<Boolean, Boolean>> f29107i = new f0<>();
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private AntivirusDetail f29108j;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public MaliciousContentResult f29109k;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    public MaliciousContentResult f29110l;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public SecurityEventsResult f29111m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public SecurityEventsResult f29112n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public m f29113o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f29114p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public Boolean f29115q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/repository/AntivirusIntegratedCloudRepository$a;", "", "", "TIME_YEAR_MILLISECOND", "J", "getTIME_YEAR_MILLISECOND$annotations", "()V", "<init>", "homeshield_release"}, k = 1, mv = {1, 7, 1})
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

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29116a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f29116a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.b.<clinit>():void");
        }
    }

    public AntivirusIntegratedCloudRepository(@NotNull g gVar) {
        kotlin.jvm.internal.f0.p(gVar, "homeCareApi");
        this.f29101c = gVar;
    }

    /* access modifiers changed from: private */
    public final z<SecurityEventsResult> A2(String str, boolean z10, long j10, long j11, int i10) {
        DateFilterBean dateFilterBean = new DateFilterBean();
        dateFilterBean.setLe(j10);
        dateFilterBean.setGe(j11);
        z<R> map = this.f29101c.n(V1(), new SecurityEventsParams(str, z10 ? SecurityEventsParams.SecurityEventsType.INTRUSION_PREVENTION_EVENT : SecurityEventsParams.SecurityEventsType.IOT_PROTECTION_EVENT, dateFilterBean, new PaginatorParams(i10, 50))).subscribeOn(io.reactivex.schedulers.b.d()).map(new a(AntivirusIntegratedCloudRepository$getSecurityEventsInfo$1.f29121a));
        kotlin.jvm.internal.f0.o(map, "homeCareApi.getSecurityE…entsResult> -> obj.data }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final SecurityEventsResult B2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (SecurityEventsResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r0.getWebProtection();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D1(boolean r5, boolean r6, boolean r7, com.tplink.apps.data.security.homeshield.model.AntivirusDetail r8) {
        /*
            r4 = this;
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r8.getModulesStatus()
            r1 = 0
            if (r0 == 0) goto L_0x0016
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getWebProtection()
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.getEnabled()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r2 = r8.getModulesStatus()
            if (r2 == 0) goto L_0x002c
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r2.getIntrusionPrevention()
            if (r2 == 0) goto L_0x002c
            boolean r2 = r2.getEnabled()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x002d
        L_0x002c:
            r2 = r1
        L_0x002d:
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = r8.getModulesStatus()
            if (r3 == 0) goto L_0x0041
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r3 = r3.getIotPrevention()
            if (r3 == 0) goto L_0x0041
            boolean r1 = r3.getEnabled()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
        L_0x0041:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            boolean r0 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r0 == 0) goto L_0x0062
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0062
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r0 = 0
            goto L_0x0063
        L_0x0062:
            r0 = 1
        L_0x0063:
            if (r0 == 0) goto L_0x0073
            java.lang.String r0 = r4.o2()
            io.reactivex.z r0 = r4.H2(r0, r5, r6, r7)
            r0.subscribe()
            r4.G1(r5, r6, r7, r8)
        L_0x0073:
            r4.f29108j = r8
            androidx.lifecycle.f0<com.tplink.apps.data.security.homeshield.model.AntivirusDetail> r5 = r4.f29102d
            r5.n(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.D1(boolean, boolean, boolean, com.tplink.apps.data.security.homeshield.model.AntivirusDetail):void");
    }

    /* access modifiers changed from: private */
    public static final Boolean E1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean F1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final l F2(boolean z10, SecurityEventsResult securityEventsResult) {
        l lVar;
        f0<l> f0Var;
        if (securityEventsResult != null) {
            this.f29114p = securityEventsResult.getPaginator().getPage();
        }
        if (securityEventsResult != null) {
            boolean z11 = true;
            if (this.f29114p - 1 < 0) {
                z11 = false;
            }
            lVar = n.b(securityEventsResult, z11);
        } else {
            lVar = null;
        }
        if (z10) {
            this.f29111m = securityEventsResult;
            f0Var = this.f29105g;
        } else {
            this.f29112n = securityEventsResult;
            f0Var = this.f29106h;
        }
        f0Var.n(lVar);
        return lVar;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r6.getModulesStatus();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G1(boolean r3, boolean r4, boolean r5, com.tplink.apps.data.security.homeshield.model.AntivirusDetail r6) {
        /*
            r2 = this;
            r0 = 0
            if (r6 == 0) goto L_0x000e
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r6.getModulesStatus()
            if (r1 == 0) goto L_0x000e
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getWebProtection()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            if (r1 != 0) goto L_0x0012
            goto L_0x0015
        L_0x0012:
            r1.setEnabled(r3)
        L_0x0015:
            if (r6 == 0) goto L_0x0022
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = r6.getModulesStatus()
            if (r3 == 0) goto L_0x0022
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r3 = r3.getIntrusionPrevention()
            goto L_0x0023
        L_0x0022:
            r3 = r0
        L_0x0023:
            if (r3 != 0) goto L_0x0026
            goto L_0x0029
        L_0x0026:
            r3.setEnabled(r4)
        L_0x0029:
            if (r6 == 0) goto L_0x0035
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = r6.getModulesStatus()
            if (r3 == 0) goto L_0x0035
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r3.getIotPrevention()
        L_0x0035:
            if (r0 != 0) goto L_0x0038
            goto L_0x003b
        L_0x0038:
            r0.setEnabled(r5)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.G1(boolean, boolean, boolean, com.tplink.apps.data.security.homeshield.model.AntivirusDetail):void");
    }

    /* access modifiers changed from: private */
    public final boolean G2(PurchaseQualificationResult purchaseQualificationResult) {
        if (!(purchaseQualificationResult == null || purchaseQualificationResult.getProviderQualifications() == null || purchaseQualificationResult.getProviderQualifications().isEmpty())) {
            for (PurchaseQualificationBean next : purchaseQualificationResult.getProviderQualifications()) {
                if (kotlin.jvm.internal.f0.g(HomeShieldProviders.F_SECURE, next.getProvider())) {
                    return next.isHasQualification();
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0046, code lost:
        r1 = r1.getModulesStatus();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H1(com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings r17) {
        /*
            r16 = this;
            r0 = r16
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r0.f29108j
            if (r1 != 0) goto L_0x0043
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = new com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail
            boolean r3 = r17.getWebProtection()
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 14
            r8 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = new com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail
            boolean r10 = r17.getIntrusionPrevention()
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 14
            r15 = 0
            r9 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15)
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r10 = new com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail
            boolean r4 = r17.getIotPrevention()
            r6 = 0
            r7 = 0
            r8 = 14
            r9 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = new com.tplink.apps.data.security.homeshield.model.AntivirusModel
            r3.<init>(r1, r2, r10)
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = new com.tplink.apps.data.security.homeshield.model.AntivirusDetail
            r2 = 1
            r1.<init>(r2, r3)
            r0.f29108j = r1
            goto L_0x008e
        L_0x0043:
            r2 = 0
            if (r1 == 0) goto L_0x0051
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x0051
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getWebProtection()
            goto L_0x0052
        L_0x0051:
            r1 = r2
        L_0x0052:
            if (r1 != 0) goto L_0x0055
            goto L_0x005c
        L_0x0055:
            boolean r3 = r17.getWebProtection()
            r1.setEnabled(r3)
        L_0x005c:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r0.f29108j
            if (r1 == 0) goto L_0x006b
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x006b
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r1.getIntrusionPrevention()
            goto L_0x006c
        L_0x006b:
            r1 = r2
        L_0x006c:
            if (r1 != 0) goto L_0x006f
            goto L_0x0076
        L_0x006f:
            boolean r3 = r17.getIntrusionPrevention()
            r1.setEnabled(r3)
        L_0x0076:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r1 = r0.f29108j
            if (r1 == 0) goto L_0x0084
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r1 = r1.getModulesStatus()
            if (r1 == 0) goto L_0x0084
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r1.getIotPrevention()
        L_0x0084:
            if (r2 != 0) goto L_0x0087
            goto L_0x008e
        L_0x0087:
            boolean r1 = r17.getIotPrevention()
            r2.setEnabled(r1)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.H1(com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings):void");
    }

    /* access modifiers changed from: private */
    public final z<Boolean> H2(String str, boolean z10, boolean z11, boolean z12) {
        AntivirusModelEnableBean antivirusModelEnableBean = new AntivirusModelEnableBean();
        antivirusModelEnableBean.setWebProtection(z10);
        antivirusModelEnableBean.setIntrusionPrevention(z11);
        antivirusModelEnableBean.setIotPrevention(z12);
        z<R> subscribeOn = this.f29101c.c(V1(), new AntivirusStateModifyParams(str, antivirusModelEnableBean)).map(new a0(AntivirusIntegratedCloudRepository$setAntivirusDetailService$1.f29122a)).onErrorReturnItem(Boolean.FALSE).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "homeCareApi.setAntivirus…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0025, code lost:
        r0 = r0.getModulesStatus();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I1(com.tplink.apps.data.security.homeshield.model.AntivirusSettings r9) {
        /*
            r8 = this;
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r8.f29108j
            if (r0 != 0) goto L_0x0022
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = new com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail
            boolean r2 = r9.getEnable()
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 14
            r7 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r9 = new com.tplink.apps.data.security.homeshield.model.AntivirusModel
            r9.<init>(r0, r0, r0)
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = new com.tplink.apps.data.security.homeshield.model.AntivirusDetail
            r1 = 1
            r0.<init>(r1, r9)
            r8.f29108j = r0
            goto L_0x006d
        L_0x0022:
            r1 = 0
            if (r0 == 0) goto L_0x0030
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x0030
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getWebProtection()
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            if (r0 != 0) goto L_0x0034
            goto L_0x003b
        L_0x0034:
            boolean r2 = r9.getEnable()
            r0.setEnabled(r2)
        L_0x003b:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r8.f29108j
            if (r0 == 0) goto L_0x004a
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x004a
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getIntrusionPrevention()
            goto L_0x004b
        L_0x004a:
            r0 = r1
        L_0x004b:
            if (r0 != 0) goto L_0x004e
            goto L_0x0055
        L_0x004e:
            boolean r2 = r9.getEnable()
            r0.setEnabled(r2)
        L_0x0055:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r8.f29108j
            if (r0 == 0) goto L_0x0063
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x0063
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r1 = r0.getIotPrevention()
        L_0x0063:
            if (r1 != 0) goto L_0x0066
            goto L_0x006d
        L_0x0066:
            boolean r9 = r9.getEnable()
            r1.setEnabled(r9)
        L_0x006d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.I1(com.tplink.apps.data.security.homeshield.model.AntivirusSettings):void");
    }

    /* access modifiers changed from: private */
    public static final Boolean I2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean J2(p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.f0.p(pVar, "$tmp0");
        return (Boolean) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public final z<AntivirusDetail> K1(String str) {
        z<R> map = this.f29101c.k(V1(), str).map(new f0(AntivirusIntegratedCloudRepository$getAntivirusDetailState$1.f29118a));
        kotlin.jvm.internal.f0.o(map, "homeCareApi.getAntivirus…          }\n            }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final void K2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AntivirusDetail L1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AntivirusDetail) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean L2(p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.f0.p(pVar, "$tmp0");
        return (Boolean) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final void M1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<Boolean> O2(String str, boolean z10) {
        z<R> onErrorReturnItem = this.f29101c.t(V1(), new AntivirusStateBean(str, z10 ? 1 : 0)).map(new e(new AntivirusIntegratedCloudRepository$setCloudAntivirusInfo$1(z10))).onErrorReturnItem(Boolean.FALSE);
        kotlin.jvm.internal.f0.o(onErrorReturnItem, "isChecked: Boolean): Obs….onErrorReturnItem(false)");
        return onErrorReturnItem;
    }

    /* access modifiers changed from: private */
    public static final Boolean P2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    private final z<Boolean> Q1(boolean z10) {
        z<Boolean> subscribeOn = z.fromCallable(new g0(this, z10)).flatMap(new h0(new AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$2(this))).map(new b(new AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$3(this))).doOnError(new c(new AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$4(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getFSecurePu…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final Boolean R1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10) {
        kotlin.jvm.internal.f0.p(antivirusIntegratedCloudRepository, "this$0");
        return Boolean.valueOf(antivirusIntegratedCloudRepository.f29115q == null && z10);
    }

    /* access modifiers changed from: private */
    public static final e0 S1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean T1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 X1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Z1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<e> b2(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = currentTimeMillis - f29100s;
        z<R> subscribeOn = c2(str, currentTimeMillis, j10, 0, (Integer) null).map(new d0(new AntivirusIntegratedCloudRepository$getMaliciousContentInfo$1(j10, this))).doOnError(new e0(new AntivirusIntegratedCloudRepository$getMaliciousContentInfo$2(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getMalicious…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    private final z<MaliciousContentResult> c2(String str, long j10, long j11, int i10, Integer num) {
        DateFilterBean dateFilterBean = new DateFilterBean();
        dateFilterBean.setLe(j10);
        dateFilterBean.setGe(j11);
        z<R> map = this.f29101c.a(V1(), new MaliciousContentParams(str, dateFilterBean, new PaginatorTotalParams(i10, 15, num))).map(new t(AntivirusIntegratedCloudRepository$getMaliciousContentInfo$3.f29119a));
        kotlin.jvm.internal.f0.o(map, "homeCareApi.getMalicious…tentResult> -> obj.data }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final e d2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final MaliciousContentResult f2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (MaliciousContentResult) lVar.invoke(obj);
    }

    private final z<e> g2(String str, long j10, long j11, int i10, Integer num) {
        z<R> subscribeOn = c2(str, j10, j11, i10, num).map(new w(new AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$1(this, j11))).doOnError(new b0(new AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$2(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getMoreMalic…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e h2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<SecurityEventsResult> j2(boolean z10, long j10, long j11, int i10) {
        z<SecurityEventsResult> doOnError = A2(o2(), z10, j10, j11, i10).doOnNext(new q(new AntivirusIntegratedCloudRepository$getMoreSecurityEventInfo$1(this, z10, i10))).doOnError(new r(new AntivirusIntegratedCloudRepository$getMoreSecurityEventInfo$2(z10, this)));
        kotlin.jvm.internal.f0.o(doOnError, "private fun getMoreSecur…    }\n            }\n    }");
        return doOnError;
    }

    /* access modifiers changed from: private */
    public static final void k2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<SecurityEventsResult> m2(boolean z10) {
        z<R> flatMap;
        String str;
        if (this.f29114p - 1 < 0) {
            flatMap = z.empty();
            str = "empty()";
        } else {
            m mVar = this.f29113o;
            kotlin.jvm.internal.f0.m(mVar);
            long g10 = mVar.g();
            m mVar2 = this.f29113o;
            kotlin.jvm.internal.f0.m(mVar2);
            flatMap = j2(z10, g10, mVar2.h(), this.f29114p - 1).flatMap(new c0(new AntivirusIntegratedCloudRepository$getMoreSecurityEventsInfo$1(this, z10)));
            str = "private fun getMoreSecur…    }\n            }\n    }";
        }
        kotlin.jvm.internal.f0.o(flatMap, str);
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 n2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<l> s2(boolean z10, long j10, long j11, int i10) {
        boolean z11 = z10;
        int i11 = i10;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i11;
        z<l> subscribeOn = z.fromCallable(new f(intRef)).flatMap(new g(new AntivirusIntegratedCloudRepository$getSecurityEvents$2(this, z10, j10, j11, intRef))).retry((r<? super Throwable>) new h(AntivirusIntegratedCloudRepository$getSecurityEvents$3.f29120a)).map(new i(new AntivirusIntegratedCloudRepository$getSecurityEvents$4(i11, this, z10))).doOnError(new j(new AntivirusIntegratedCloudRepository$getSecurityEvents$5(this, z10))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getSecurityE…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final Integer t2(Ref.IntRef intRef) {
        kotlin.jvm.internal.f0.p(intRef, "$tempPage");
        return Integer.valueOf(intRef.element);
    }

    /* access modifiers changed from: private */
    public static final e0 u2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean v2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final l w2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (l) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final m y2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (m) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z2(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public LiveData<AntivirusDetail> A() {
        return this.f29102d;
    }

    @NotNull
    public LiveData<Integer> B() {
        return this.f29103e;
    }

    @NotNull
    public abstract z<AntivirusSeparateSettings> C2();

    @NotNull
    public LiveData<e> D() {
        return this.f29104f;
    }

    @NotNull
    public abstract z<AntivirusSettings> D2();

    @NotNull
    public LiveData<l> E() {
        return this.f29106h;
    }

    @NotNull
    public abstract z<Pair<Boolean, Boolean>> E2();

    @NotNull
    public io.reactivex.a G(boolean z10, boolean z11, boolean z12) {
        io.reactivex.a N0 = z.zip(Q2(z10, z11, z12), H2(o2(), z10, z11, z12), new k(new AntivirusIntegratedCloudRepository$setAntivirusSettings$1(this))).doOnNext(new m(new AntivirusIntegratedCloudRepository$setAntivirusSettings$2(this, z10, z11, z12))).ignoreElements().N0(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(N0, "override fun setAntiviru…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public z<l> J() {
        z<R> flatMap = e0(true).flatMap(new p(new AntivirusIntegratedCloudRepository$getIntrusionEventsInfo$1(this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getIntrusio…    )\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<AntivirusDetail> J1() {
        return this.f29102d;
    }

    @Nullable
    public AntivirusModel N() {
        AntivirusDetail antivirusDetail = this.f29108j;
        if (antivirusDetail != null) {
            return antivirusDetail.getModulesStatus();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final void N2(@Nullable AntivirusDetail antivirusDetail) {
        this.f29108j = antivirusDetail;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AntivirusDetail O1() {
        return this.f29108j;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<Pair<Boolean, Boolean>> P1() {
        return this.f29107i;
    }

    @NotNull
    public abstract z<Boolean> Q2(boolean z10, boolean z11, boolean z12);

    @NotNull
    public abstract z<Boolean> R2(boolean z10);

    @NotNull
    public z<AntivirusSettings> S() {
        z<AntivirusSettings> doOnNext = D2().doOnNext(new z(new AntivirusIntegratedCloudRepository$getAntivirusSettings$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getAntiviru…ibe()\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public z<AntivirusSeparateSettings> V() {
        z<AntivirusSeparateSettings> doOnNext = C2().doOnNext(new u(new AntivirusIntegratedCloudRepository$getAntivirusSeparateSettings$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getAntiviru…ibe()\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public abstract String V1();

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<l> W1() {
        return this.f29105g;
    }

    @NotNull
    public z<l> Y() {
        z<R> flatMap = e0(false).flatMap(new s(new AntivirusIntegratedCloudRepository$getIoTEventsInfo$1(this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getIoTEvent…    )\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<l> Y1() {
        return this.f29106h;
    }

    @NotNull
    public z<Boolean> Z() {
        z<R> map = E2().map(new d(new AntivirusIntegratedCloudRepository$checkFSecurePpState$1(this)));
        kotlin.jvm.internal.f0.o(map, "override fun checkFSecur… it.first\n        }\n    }");
        return map;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<e> a2() {
        return this.f29104f;
    }

    @NotNull
    public io.reactivex.a d0(boolean z10) {
        io.reactivex.a N0 = z.zip(R2(z10), H2(o2(), z10, z10, z10), new n(new AntivirusIntegratedCloudRepository$setAntivirusSettings$3(this, z10))).doOnNext(new o(new AntivirusIntegratedCloudRepository$setAntivirusSettings$4(this, z10))).ignoreElements().N0(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(N0, "override fun setAntiviru…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public z<m> e0(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = currentTimeMillis - f29100s;
        z<R> subscribeOn = A2(o2(), z10, currentTimeMillis, j10, 0).map(new v(new AntivirusIntegratedCloudRepository$getSecurityEventsCount$1(currentTimeMillis, j10))).doOnError(new x(new AntivirusIntegratedCloudRepository$getSecurityEventsCount$2(this, z10))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getSecurity…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    public boolean h() {
        Boolean bool = this.f29115q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean h0() {
        if (e() && i()) {
            Pair f10 = this.f29107i.f();
            return f10 != null ? kotlin.jvm.internal.f0.g(f10.getSecond(), Boolean.TRUE) : false;
        }
    }

    @NotNull
    public io.reactivex.a j() {
        io.reactivex.a ignoreElements = Q1(i() && !e()).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "getFSecurePurchaseQualif…cePro()).ignoreElements()");
        return ignoreElements;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r0 = (r0 = r0.getModulesStatus()).getWebProtection();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.reactivex.a k(@org.jetbrains.annotations.NotNull com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r0 = r4.f29108j
            r1 = 0
            if (r0 == 0) goto L_0x001b
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r0 = r0.getModulesStatus()
            if (r0 == 0) goto L_0x001b
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r0 = r0.getWebProtection()
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.getEnabled()
            goto L_0x001c
        L_0x001b:
            r0 = r1
        L_0x001c:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r2 = r4.f29108j
            if (r2 == 0) goto L_0x0031
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r2 = r2.getModulesStatus()
            if (r2 == 0) goto L_0x0031
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r2 = r2.getIntrusionPrevention()
            if (r2 == 0) goto L_0x0031
            boolean r2 = r2.getEnabled()
            goto L_0x0032
        L_0x0031:
            r2 = r1
        L_0x0032:
            com.tplink.apps.data.security.homeshield.model.AntivirusDetail r3 = r4.f29108j
            if (r3 == 0) goto L_0x0046
            com.tplink.apps.data.security.homeshield.model.AntivirusModel r3 = r3.getModulesStatus()
            if (r3 == 0) goto L_0x0046
            com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail r3 = r3.getIotPrevention()
            if (r3 == 0) goto L_0x0046
            boolean r1 = r3.getEnabled()
        L_0x0046:
            int[] r3 = com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.b.f29116a
            int r5 = r5.ordinal()
            r5 = r3[r5]
            r3 = 1
            if (r5 == r3) goto L_0x005d
            r3 = 2
            if (r5 == r3) goto L_0x005b
            r3 = 3
            if (r5 == r3) goto L_0x0059
        L_0x0057:
            r6 = r0
            goto L_0x005d
        L_0x0059:
            r1 = r6
            goto L_0x0057
        L_0x005b:
            r2 = r6
            goto L_0x0057
        L_0x005d:
            io.reactivex.a r5 = r4.G(r6, r2, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository.k(com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType, boolean):io.reactivex.a");
    }

    @NotNull
    public io.reactivex.a l() {
        io.reactivex.a ignoreElements = m2(true).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "getMoreSecurityEventsInfo(true).ignoreElements()");
        return ignoreElements;
    }

    public int m() {
        Integer f10 = this.f29103e.f();
        if (f10 == null) {
            return 0;
        }
        return f10.intValue();
    }

    @NotNull
    public abstract String o2();

    @NotNull
    public LiveData<l> p() {
        return this.f29105g;
    }

    @NotNull
    public z<DurationResult> p2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<DurationResult> subscribeOn = this.f29101c.D(V1(), str).doOnNext(new y(new AntivirusIntegratedCloudRepository$getProtectDuration$1(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "open fun getProtectDurat…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public io.reactivex.a q() {
        io.reactivex.a ignoreElements = m2(false).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "getMoreSecurityEventsInfo(false).ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<Integer> r2() {
        return this.f29103e;
    }

    @NotNull
    public z<e> s0() {
        MaliciousContentResult maliciousContentResult = this.f29110l;
        if (maliciousContentResult != null) {
            kotlin.jvm.internal.f0.m(maliciousContentResult);
            if (maliciousContentResult.getPaginator().isHasNext()) {
                MaliciousContentResult maliciousContentResult2 = this.f29110l;
                kotlin.jvm.internal.f0.m(maliciousContentResult2);
                long le2 = maliciousContentResult2.getDateFilter().getLe();
                MaliciousContentResult maliciousContentResult3 = this.f29110l;
                kotlin.jvm.internal.f0.m(maliciousContentResult3);
                long ge2 = maliciousContentResult3.getDateFilter().getGe();
                MaliciousContentResult maliciousContentResult4 = this.f29110l;
                kotlin.jvm.internal.f0.m(maliciousContentResult4);
                int page = maliciousContentResult4.getPaginator().getPage();
                MaliciousContentResult maliciousContentResult5 = this.f29110l;
                kotlin.jvm.internal.f0.m(maliciousContentResult5);
                return g2(o2(), le2, ge2, page, Integer.valueOf(maliciousContentResult5.getPaginator().getTotal()));
            }
        }
        z<e> empty = z.empty();
        kotlin.jvm.internal.f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<e> t0() {
        return b2(o2());
    }

    @NotNull
    public z<Boolean> x(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> onErrorReturnItem = this.f29101c.v(V1(), new FirmwareProviderInfoBean(CollectionsKt__CollectionsKt.s(new FirmwareInfoBean(str)))).map(new l(AntivirusIntegratedCloudRepository$checkNewFirmwareFSecureSupport$1.f29117a)).onErrorReturnItem(Boolean.FALSE);
        kotlin.jvm.internal.f0.o(onErrorReturnItem, "homeCareApi.getSupported….onErrorReturnItem(false)");
        return onErrorReturnItem;
    }
}
