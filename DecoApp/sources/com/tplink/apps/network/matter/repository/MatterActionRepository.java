package com.tplink.apps.network.matter.repository;

import android.content.Context;
import android.text.TextUtils;
import chip.devicecontroller.AttestationInfo;
import chip.devicecontroller.CSRInfo;
import chip.devicecontroller.ChipDeviceController;
import chip.devicecontroller.ControllerParams;
import chip.devicecontroller.DeviceAttestationDelegate;
import chip.devicecontroller.KeypairDelegate;
import chip.devicecontroller.NetworkCredentials;
import chip.devicecontroller.OperationalKeyConfig;
import chip.setuppayload.SetupPayload;
import chip.setuppayload.SetupPayloadParser;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.apps.network.matter.utils.MatterBluetoothManager;
import com.tplink.apps.network.matter.utils.b;
import com.tplink.matter.b;
import com.tplink.tpm5.component.analysis.a;
import gm.l;
import gm.p;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.z;
import java.security.PublicKey;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import ol.f;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.c;
import va.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u0002-1B\u0007¢\u0006\u0004\b4\u00105J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J(\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\u001d\u001a\u00020\u001cJ\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tJ\b\u0010 \u001a\u0004\u0018\u00010\tJ\u0010\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\tJ\u0010\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\tJ\u001e\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/tplink/apps/network/matter/repository/MatterActionRepository;", "", "Landroid/content/Context;", "context", "", "hasShortDiscriminator", "", "expectedDiscriminator", "Lio/reactivex/z;", "", "u", "discriminator", "mContext", "Lva/a;", "o", "Lva/d;", "s", "Lva/b;", "initBean", "", "", "paaList", "Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "C", "devicePtr", "Lio/reactivex/a;", "m", "Lkotlin/d1;", "B", "pemStr", "A", "x", "manualCode", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "y", "qrcode", "z", "Lchip/devicecontroller/OperationalKeyConfig;", "responseConfig", "decoNodeId", "", "availableVendorId", "k", "Lchip/setuppayload/SetupPayloadParser;", "a", "Lchip/setuppayload/SetupPayloadParser;", "mSetupCodeParser", "Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager;", "b", "Lcom/tplink/apps/network/matter/utils/MatterBluetoothManager;", "mMatterBluetoothManager", "<init>", "()V", "c", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class MatterActionRepository {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f44555c = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public static final String f44556d = n0.d(MatterActionRepository.class).t();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f44557e = "matter_account";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f44558f = "matter_paa_info";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f44559g = "matter_paa_list";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f44560h = "module_tag_icac_info";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f44561i = "extra_tag_icac_info";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f44562j = "module_tag_node_id_list";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f44563k = "extra_tag_node_id_list";

    /* renamed from: l  reason: collision with root package name */
    private static final int f44564l = 9;

    /* renamed from: m  reason: collision with root package name */
    private static final long f44565m = 10;

    /* renamed from: n  reason: collision with root package name */
    private static final long f44566n = 3840;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SetupPayloadParser f44567a = new SetupPayloadParser();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public MatterBluetoothManager f44568b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\r\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/network/matter/repository/MatterActionRepository$a;", "", "", "DELAY_TIME_FOR_SEARCH_NODES", "J", "", "EXTRA_TAG_ICAC", "Ljava/lang/String;", "EXTRA_TAG_NODE_ID_LIST", "KEY_MATTER_ACCOUNT", "KEY_MATTER_PAA_INFO", "KEY_MATTER_PAA_LIST", "", "MAX_DISCOVERED_DEVICE_INDEX", "I", "MODULE_TAG_ICAC", "MODULE_TAG_NODE_ID_LIST", "SHORT_DISCRIMINATOR_MASK", "TAG", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001W\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u00020\u00042\u00020\u00052\u00020\u0006B\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0004\b[\u0010\\J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J \u0010\u000e\u001a\u00020\u00072\u0016\u0010\r\u001a\u0012\u0012\f\b\u0000\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\fH\u0014J&\u0010\u0014\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\"\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u0004\u0018\u00010#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00188\u0002XD¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00188\u0002XD¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010,\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0016\u0010-\u001a\u0004\u0018\u00010#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0016\u0010.\u001a\u0004\u0018\u00010#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010D\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010<R\u0016\u0010F\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010?R\u0014\u0010H\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010<R\u0014\u0010J\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010<R&\u0010M\u001a\u0012\u0012\f\b\u0000\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u0014\u0010Z\u001a\u00020W8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lcom/tplink/apps/network/matter/repository/MatterActionRepository$b;", "Lio/reactivex/z;", "Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "Lol/f;", "Lchip/devicecontroller/ChipDeviceController$NOCChainIssuer;", "Lchip/devicecontroller/DeviceAttestationDelegate;", "Lkotlin/d1;", "h", "g", "", "f", "Lio/reactivex/g0;", "observer", "subscribeActual", "Lchip/devicecontroller/CSRInfo;", "csrInfo", "Lchip/devicecontroller/AttestationInfo;", "attestationInfo", "nocPublicKey", "onNOCChainGenerationNeeded", "cancel", "", "devicePtr", "", "errorCode", "onDeviceAttestationCompleted", "Lva/b;", "a", "Lva/b;", "initBean", "", "b", "Ljava/util/List;", "paaList", "", "c", "Ljava/lang/String;", "TAG", "d", "I", "FAIL_SAFE_EXPIRY_TIMEOUT_SECS", "e", "PORT_IP_CONNECT", "mBluetoothConnectionId", "mSsid", "mPassword", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "i", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "mDeviceInfo", "Landroid/content/Context;", "j", "Landroid/content/Context;", "mContext", "", "k", "Z", "mSkipDAC", "l", "J", "mIotNodeId", "m", "[B", "mRcac", "n", "mIcac", "o", "mFabricId", "p", "mIpk", "q", "mAppNodeId", "r", "mDecoNodeId", "s", "Lio/reactivex/g0;", "mObserver", "t", "Ljava/lang/Long;", "mDevicePtr", "Lchip/devicecontroller/KeypairDelegate;", "u", "Lchip/devicecontroller/KeypairDelegate;", "mAppNocKeypairDelegate", "v", "mIcacKeypairDelegate", "com/tplink/apps/network/matter/repository/MatterActionRepository$b$a", "w", "Lcom/tplink/apps/network/matter/repository/MatterActionRepository$b$a;", "mLogger", "<init>", "(Lva/b;Ljava/util/List;)V", "matter_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends z<k<c>> implements f, ChipDeviceController.NOCChainIssuer, DeviceAttestationDelegate {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final va.b f44569a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<byte[]> f44570b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f44571c = n0.d(b.class).t();

        /* renamed from: d  reason: collision with root package name */
        private final int f44572d = 600;

        /* renamed from: e  reason: collision with root package name */
        private final int f44573e = 5540;

        /* renamed from: f  reason: collision with root package name */
        private final int f44574f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final String f44575g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final String f44576h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final IotMatterInfoBean f44577i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final Context f44578j;

        /* renamed from: k  reason: collision with root package name */
        private final boolean f44579k;

        /* renamed from: l  reason: collision with root package name */
        private final long f44580l;
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        private final byte[] f44581m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private final byte[] f44582n;

        /* renamed from: o  reason: collision with root package name */
        private final long f44583o;
        @Nullable

        /* renamed from: p  reason: collision with root package name */
        private final byte[] f44584p;

        /* renamed from: q  reason: collision with root package name */
        private final long f44585q;

        /* renamed from: r  reason: collision with root package name */
        private final long f44586r;
        @Nullable

        /* renamed from: s  reason: collision with root package name */
        private g0<? super k<c>> f44587s;
        @Nullable

        /* renamed from: t  reason: collision with root package name */
        private Long f44588t;
        @NotNull

        /* renamed from: u  reason: collision with root package name */
        private final KeypairDelegate f44589u;
        @NotNull

        /* renamed from: v  reason: collision with root package name */
        private final KeypairDelegate f44590v;
        @NotNull

        /* renamed from: w  reason: collision with root package name */
        private final a f44591w;

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/network/matter/repository/MatterActionRepository$b$a", "Lcom/tplink/matter/b$c;", "", "tag", "text", "Lkotlin/d1;", "g", "a", "b", "matter_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements b.c {
            a() {
            }

            public void a(@NotNull String str, @NotNull String str2) {
                f0.p(str, "tag");
                f0.p(str2, e.f16351i);
                td.a.g(str, str2);
            }

            public void b(@NotNull String str, @NotNull String str2) {
                f0.p(str, "tag");
                f0.p(str2, e.f16351i);
                td.a.e(str, str2);
            }

            public void g(@NotNull String str, @NotNull String str2) {
                f0.p(str, "tag");
                f0.p(str2, e.f16351i);
                td.a.l(str, str2);
            }
        }

        public b(@NotNull va.b bVar, @NotNull List<byte[]> list) {
            f0.p(bVar, "initBean");
            f0.p(list, "paaList");
            this.f44569a = bVar;
            this.f44570b = list;
            this.f44574f = bVar.b();
            this.f44575g = bVar.m();
            this.f44576h = bVar.j();
            this.f44577i = bVar.e();
            this.f44578j = bVar.d();
            this.f44579k = bVar.l();
            this.f44580l = bVar.h();
            this.f44581m = bVar.k();
            this.f44582n = bVar.g();
            this.f44583o = bVar.f();
            this.f44584p = bVar.i();
            this.f44585q = bVar.a();
            this.f44586r = bVar.c();
            this.f44589u = new ua.a();
            this.f44590v = new ua.c();
            this.f44591w = new a();
        }

        private final byte[] f() {
            ChipDeviceController chipDeviceController = new ChipDeviceController(ControllerParams.newBuilder().setControllerVendorId(this.f44577i.getVendorId() == 0 ? com.tplink.matter.b.f57341k : this.f44577i.getVendorId()).setSkipCommissioningComplete(true).setRootCertificate(this.f44581m).setIntermediateCertificate(this.f44582n).setFabricId(this.f44583o).setKeypairDelegate(this.f44589u).setIpk(this.f44584p).setPaaList(this.f44570b).build());
            long j10 = this.f44585q;
            long j11 = this.f44583o;
            byte[] bArr = this.f44582n;
            KeypairDelegate keypairDelegate = this.f44590v;
            com.tplink.apps.network.matter.utils.b bVar = com.tplink.apps.network.matter.utils.b.f44625a;
            PublicKey b10 = b.a.f44633a.b();
            f0.m(b10);
            byte[] d10 = bVar.d(b10);
            com.tplink.matter.b bVar2 = com.tplink.matter.b.f57331a;
            return chipDeviceController.generateNOCByICAC(j10, j11, bArr, keypairDelegate, d10, bVar2.i(), bVar2.g());
        }

        private final void g() {
            g0<? super k<c>> g0Var = this.f44587s;
            if (g0Var != null) {
                com.tplink.matter.b bVar = com.tplink.matter.b.f57331a;
                bVar.u(new wa.a(g0Var));
                bVar.w(this.f44591w);
                byte[] f10 = f();
                int vendorId = this.f44577i.getVendorId() == 0 ? com.tplink.matter.b.f57341k : this.f44577i.getVendorId();
                Context context = this.f44578j;
                byte[] bArr = this.f44582n;
                f0.m(bArr);
                byte[] bArr2 = this.f44581m;
                f0.m(bArr2);
                long j10 = this.f44583o;
                f0.m(f10);
                KeypairDelegate keypairDelegate = this.f44589u;
                byte[] bArr3 = this.f44584p;
                f0.m(bArr3);
                bVar.o(context, vendorId, true, bArr, bArr2, j10, f10, keypairDelegate, bArr3, this.f44586r, this.f44579k, this.f44570b);
                com.tplink.matter.b bVar2 = bVar;
                bVar2.x(this);
                bVar2.v(this.f44572d, this);
            }
        }

        private final void h() {
            try {
                NetworkCredentials forWiFi = NetworkCredentials.forWiFi(new NetworkCredentials.WiFiCredentials(this.f44575g, this.f44576h));
                f0.o(forWiFi, "forWiFi(NetworkCredentia…ntials(mSsid, mPassword))");
                g();
                if (TextUtils.isEmpty(this.f44577i.getIpAddress())) {
                    com.tplink.matter.b bVar = com.tplink.matter.b.f57331a;
                    bVar.r(bVar.k(), this.f44574f, this.f44580l, this.f44577i.getSetupPinCode(), forWiFi);
                    return;
                }
                com.tplink.matter.b bVar2 = com.tplink.matter.b.f57331a;
                String ipAddress = this.f44577i.getIpAddress();
                f0.m(ipAddress);
                bVar2.s(ipAddress, this.f44573e, this.f44580l, this.f44577i.getDiscriminator(), this.f44577i.getSetupPinCode());
            } catch (Throwable th2) {
                g0<? super k<c>> g0Var = this.f44587s;
                if (g0Var != null) {
                    g0Var.onError(new MatterActionException(1005, "commission fail", th2));
                }
            }
        }

        public void cancel() {
        }

        public void onDeviceAttestationCompleted(long j10, @Nullable AttestationInfo attestationInfo, int i10) {
            String str = this.f44571c;
            td.a.l(str, "onDeviceAttestationCompleted: errorCode: " + i10 + " , devicePtr: " + j10);
            this.f44588t = Long.valueOf(j10);
            if (i10 == com.tplink.matter.b.f57331a.l()) {
                g0<? super k<c>> g0Var = this.f44587s;
                if (g0Var != null) {
                    g0Var.onNext(k.f29754e.e(new c(1002, this.f44588t)));
                    return;
                }
                return;
            }
            td.a.g(this.f44571c, "onDeviceAttestationCompleted: fail");
            g0<? super k<c>> g0Var2 = this.f44587s;
            if (g0Var2 != null) {
                g0Var2.onNext(k.f29754e.e(new c(1000, this.f44588t)));
            }
        }

        public void onNOCChainGenerationNeeded(@Nullable CSRInfo cSRInfo, @Nullable AttestationInfo attestationInfo, @Nullable byte[] bArr) {
            td.a.l(this.f44571c, "onNOCChainGenerationNeeded: enter}");
            if (bArr != null) {
                com.tplink.matter.b bVar = com.tplink.matter.b.f57331a;
                long j10 = this.f44580l;
                long j11 = this.f44583o;
                byte[] bArr2 = this.f44582n;
                f0.m(bArr2);
                byte[] h10 = bVar.h(j10, j11, bArr2, this.f44590v, bArr, bVar.i(), bVar.g());
                if (h10 == null) {
                    g0<? super k<c>> g0Var = this.f44587s;
                    if (g0Var != null) {
                        g0Var.onError(new MatterActionException(1007, "generate empty noc"));
                        return;
                    }
                    return;
                }
                OperationalKeyConfig operationalKeyConfig = new OperationalKeyConfig(this.f44590v, this.f44581m, this.f44582n, h10, this.f44584p);
                td.a.l(this.f44571c, "Matter.onNOCChainGeneration");
                int vendorId = this.f44577i.getVendorId() == 0 ? com.tplink.matter.b.f57341k : this.f44577i.getVendorId();
                g0<? super k<c>> g0Var2 = this.f44587s;
                if (g0Var2 != null) {
                    g0Var2.onNext(k.f29754e.e(new c(1001, operationalKeyConfig, this.f44586r, vendorId)));
                }
            }
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(@Nullable g0<? super k<c>> g0Var) {
            this.f44587s = g0Var;
            h();
        }
    }

    /* access modifiers changed from: private */
    public static final void l(OperationalKeyConfig operationalKeyConfig, long j10, int i10) {
        f0.p(operationalKeyConfig, "$responseConfig");
        com.tplink.matter.b.f57331a.p(operationalKeyConfig, j10, i10, true);
    }

    /* access modifiers changed from: private */
    public static final void n(long j10) {
        com.tplink.matter.b.f57331a.e(j10, true);
    }

    private final z<va.a> o(long j10, Context context, boolean z10) {
        MatterBluetoothManager matterBluetoothManager = new MatterBluetoothManager();
        this.f44568b = matterBluetoothManager;
        f0.m(matterBluetoothManager);
        z<R> subscribeOn = matterBluetoothManager.g(context, j10, z10).flatMap(new a(new MatterActionRepository$findConnectionId$1(this, context))).map(new b(new MatterActionRepository$findConnectionId$2(this))).onErrorReturn(new c(MatterActionRepository$findConnectionId$3.f44592a)).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "private fun findConnecti…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e0 p(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final va.a q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (va.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final va.a r(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (va.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d t(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (d) pVar.invoke(obj, obj2);
    }

    private final z<String> u(Context context, boolean z10, long j10) {
        String str = f44556d;
        td.a.e(str, "findIPFromDiscriminator: " + j10);
        ChipDeviceController n10 = com.tplink.matter.b.f57331a.n(context);
        td.a.e(str, "findIPFromDiscriminator start");
        n10.discoverCommissionableNodes();
        z<R> onErrorReturn = z.timer(f44565m, TimeUnit.SECONDS).map(new e(new MatterActionRepository$findIPFromDiscriminator$1(n10, z10, j10))).subscribeOn(io.reactivex.schedulers.b.d()).onErrorReturn(new f(MatterActionRepository$findIPFromDiscriminator$2.f44594a));
        f0.o(onErrorReturn, "hasShortDiscriminator: B…orReturn \"\"\n            }");
        return onErrorReturn;
    }

    /* access modifiers changed from: private */
    public static final String v(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String w(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    @NotNull
    public final String A(@NotNull String str) {
        f0.p(str, "pemStr");
        return com.tplink.matter.b.f57331a.t(str);
    }

    public final void B() {
        com.tplink.matter.b.f57331a.y();
    }

    @NotNull
    public final z<k<c>> C(@NotNull va.b bVar, @NotNull List<byte[]> list) {
        f0.p(bVar, "initBean");
        f0.p(list, "paaList");
        return new b(bVar, list);
    }

    @NotNull
    public final io.reactivex.a k(@NotNull OperationalKeyConfig operationalKeyConfig, long j10, int i10) {
        f0.p(operationalKeyConfig, "responseConfig");
        io.reactivex.a N0 = io.reactivex.a.V(new d(operationalKeyConfig, j10, i10)).N0(io.reactivex.schedulers.b.d());
        f0.o(N0, "fromAction {\n           …scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public final io.reactivex.a m(long j10) {
        io.reactivex.a N0 = io.reactivex.a.V(new h(j10)).N0(io.reactivex.schedulers.b.d());
        f0.o(N0, "fromAction {\n           …scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public final z<d> s(long j10, @NotNull Context context, boolean z10) {
        f0.p(context, "context");
        z<R> subscribeOn = z.zip(o(j10, context, z10), u(context, z10, j10), new g(MatterActionRepository$findDeviceInfo$1.f44593a)).subscribeOn(io.reactivex.schedulers.b.d());
        f0.o(subscribeOn, "zip(\n            findCon…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @Nullable
    public final String x() {
        PublicKey b10 = b.C0380b.f44635a.b();
        return xd.a.f(b10 == null ? null : com.tplink.apps.network.matter.utils.b.f44625a.d(b10));
    }

    @Nullable
    public final IotMatterInfoBean y(@NotNull String str) {
        f0.p(str, "manualCode");
        try {
            SetupPayload parseManualEntryCode = this.f44567a.parseManualEntryCode(str, true);
            IotMatterInfoBean.a aVar = IotMatterInfoBean.Companion;
            f0.o(parseManualEntryCode, "payload");
            return aVar.a(parseManualEntryCode);
        } catch (Throwable th2) {
            String str2 = f44556d;
            td.a.g(str2, "Unrecognized manual code " + th2);
            return null;
        }
    }

    @Nullable
    public final IotMatterInfoBean z(@NotNull String str) {
        f0.p(str, a.c.F3);
        try {
            SetupPayload parseQrCode = this.f44567a.parseQrCode(str);
            IotMatterInfoBean.a aVar = IotMatterInfoBean.Companion;
            f0.o(parseQrCode, "payload");
            return aVar.a(parseQrCode);
        } catch (Throwable th2) {
            String str2 = f44556d;
            td.a.g(str2, "Unrecognized qr code " + th2);
            return null;
        }
    }
}
