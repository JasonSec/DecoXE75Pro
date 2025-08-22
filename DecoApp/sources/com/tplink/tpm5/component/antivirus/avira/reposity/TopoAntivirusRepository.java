package com.tplink.tpm5.component.antivirus.avira.reposity;

import ae.g;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusSeparateSettings;
import com.tplink.apps.data.security.homeshield.model.AntivirusSettings;
import com.tplink.apps.data.security.homeshield.model.j;
import com.tplink.apps.data.security.homeshield.repository.AntivirusIntegratedCloudRepository;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.abtest.NbuAbTestIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.nbu.bean.homecare.DurationResult;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import com.tplink.tpm5.component.more.clientisolation.repository.d;
import com.tplink.tpm5.component.more.pp.repository.e;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.p;
import oj.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010L\u001a\u00020J\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0016J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u001a\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00170\tH\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0018\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020\u0010H\u0016J\b\u0010)\u001a\u00020\u0010H\u0016J\b\u0010*\u001a\u00020\u0010H\u0016J\b\u0010+\u001a\u00020\u0010H\u0016J\b\u0010,\u001a\u00020\u0010H\u0016J\b\u0010-\u001a\u00020\u0010H\u0016J\b\u0010.\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\b\u00100\u001a\u00020\u0002H\u0016J\b\u00101\u001a\u00020\u0010H\u0016J\b\u00102\u001a\u00020\u0010H\u0016J\b\u00103\u001a\u00020\u0010H\u0016J\b\u00104\u001a\u00020\u0002H\u0016J\b\u00105\u001a\u00020\u0002H\u0016J\b\u00106\u001a\u00020\u0002H\u0016J\b\u00107\u001a\u00020\u0010H\u0016J\u0010\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010908H\u0016J\u0010\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001008H\u0016J\u0010\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001008H\u0016J\u0010\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=08H\u0016J\u0010\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?08H\u0016J\u0010\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000508H\u0016J\u0010\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?08H\u0016J\u0010\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001008H\u0016J\u0012\u0010E\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0DH\u0016J\b\u0010F\u001a\u00020\u0010H\u0016J\b\u0010G\u001a\u00020\u0005H\u0016J\b\u0010I\u001a\u00020HH\u0016R\u0014\u0010L\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010KR\u0016\u0010N\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010MR#\u0010T\u001a\n P*\u0004\u0018\u00010O0O8BX\u0002¢\u0006\f\n\u0004\b,\u0010Q\u001a\u0004\bR\u0010SR#\u0010X\u001a\n P*\u0004\u0018\u00010U0U8BX\u0002¢\u0006\f\n\u0004\bB\u0010Q\u001a\u0004\bV\u0010WR#\u0010]\u001a\n P*\u0004\u0018\u00010Y0Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010Q\u001a\u0004\b[\u0010\\R#\u0010b\u001a\n P*\u0004\u0018\u00010^0^8BX\u0002¢\u0006\f\n\u0004\b_\u0010Q\u001a\u0004\b`\u0010aR#\u0010g\u001a\n P*\u0004\u0018\u00010c0c8BX\u0002¢\u0006\f\n\u0004\bd\u0010Q\u001a\u0004\be\u0010fR#\u0010k\u001a\n P*\u0004\u0018\u00010h0h8BX\u0002¢\u0006\f\n\u0004\b>\u0010Q\u001a\u0004\bi\u0010jR\u001c\u0010o\u001a\n P*\u0004\u0018\u00010l0l8\u0002X\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0002¢\u0006\f\n\u0004\bq\u0010Q\u001a\u0004\br\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0002¢\u0006\f\n\u0004\bv\u0010Q\u001a\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020z8BX\u0002¢\u0006\f\n\u0004\b{\u0010Q\u001a\u0004\b|\u0010}R\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001008\u0002X\u0004¢\u0006\u0007\n\u0005\b1\u0010\u0001R(\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010=0\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010Q\u001a\u0006\b\u0001\u0010\u0001R%\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002090\u00018BX\u0002¢\u0006\u000e\n\u0004\b+\u0010Q\u001a\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010?0\u00018BX\u0002¢\u0006\u000e\n\u0004\b\u001c\u0010Q\u001a\u0006\b\u0001\u0010\u0001R(\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010Q\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010MR\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010MR\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010MR\u0017\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010M¨\u0006\u0001"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/TopoAntivirusRepository;", "Lcom/tplink/apps/data/security/homeshield/repository/AntivirusIntegratedCloudRepository;", "Lkotlin/d1;", "T3", "R3", "", "V1", "o2", "deviceId", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/homecare/DurationResult;", "p2", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSettings;", "D2", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSeparateSettings;", "C2", "", "enable", "R2", "webProtection", "intrusionPrevention", "iotPrevention", "Q2", "Lkotlin/Pair;", "E2", "e", "k0", "b", "I", "i", "accepted", "autoClose", "U", "c0", "T", "b0", "j0", "n0", "o", "c", "i0", "f", "q0", "H", "v", "m0", "p0", "r0", "a0", "F", "v0", "s", "l0", "P", "L", "w0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "g", "u", "g0", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "A", "", "Q", "n", "w", "O", "", "r", "d", "a", "Lcom/tplink/apps/data/security/homeshield/model/j;", "t", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Z", "ppEventPost", "Lcom/tplink/tpm5/component/antivirus/avira/reposity/t;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "I3", "()Lcom/tplink/tpm5/component/antivirus/avira/reposity/t;", "meshAntivirusRepository", "Lcom/tplink/tpm5/component/more/pp/repository/e;", "N3", "()Lcom/tplink/tpm5/component/more/pp/repository/e;", "meshPrivacyPolicyRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "x", "K3", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "meshClientRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "y", "L3", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTClientRepository", "Lcom/tplink/tpm5/component/more/clientisolation/repository/d;", "z", "J3", "()Lcom/tplink/tpm5/component/more/clientisolation/repository/d;", "meshClientIsolationRepository", "Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "E3", "()Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "cameraSecurityRepository", "Loj/s;", "B", "Loj/s;", "meshScanRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "C", "D3", "()Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "billingRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository;", "D", "B3", "()Lcom/tplink/apps/network/cloud/nbu/repo/abtest/NbuAbTestIntegratedRepository;", "abTestRepository", "Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "E", "M3", "()Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "meshNetworkManager", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/f0;", "noPurchaseRecordLiveData", "Landroidx/lifecycle/d0;", "G", "H3", "()Landroidx/lifecycle/d0;", "localCacheAntivirusDetailData", "C3", "antivirusModelData", "F3", "clientIsolationData", "J", "G3", "fSecurePpEventDataProxy", "K", "Ljava/lang/Integer;", "isolatedClientSize", "isHandleExpiredEvent", "M", "isWebProtectionIgnoreStatus", "N", "isIntrusionPreventionIgnoreStatus", "isIotProtectionIgnoreStatus", "Lae/g;", "homeCareApi", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;Lae/g;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoAntivirusRepository extends AntivirusIntegratedCloudRepository {
    @NotNull
    private final p A = r.a(new TopoAntivirusRepository$cameraSecurityRepository$2(this));
    private final s B;
    @NotNull
    private final p C;
    @NotNull
    private final p D;
    @NotNull
    private final p E;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> F;
    @NotNull
    private final p G;
    @NotNull
    private final p H;
    @NotNull
    private final p I;
    @NotNull
    private final p J;
    /* access modifiers changed from: private */
    @Nullable
    public Integer K;
    private boolean L;
    /* access modifiers changed from: private */
    public boolean M;
    /* access modifiers changed from: private */
    public boolean N;
    /* access modifiers changed from: private */
    public boolean O;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final c f59703t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f59704u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f59705v = r.a(new TopoAntivirusRepository$meshAntivirusRepository$2(this));
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f59706w = r.a(new TopoAntivirusRepository$meshPrivacyPolicyRepository$2(this));
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final p f59707x = r.a(new TopoAntivirusRepository$meshClientRepository$2(this));
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final p f59708y = r.a(new TopoAntivirusRepository$meshIoTClientRepository$2(this));
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final p f59709z = r.a(new TopoAntivirusRepository$meshClientIsolationRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        public final String apply(AccessControlModeBean accessControlModeBean) {
            AccessControlModeBean accessControlModeBean2 = accessControlModeBean;
            if (accessControlModeBean2 != null) {
                return accessControlModeBean2.getAccessControlMode();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final Integer apply(k<CameraSecurityBean> kVar) {
            k kVar2 = kVar;
            if ((kVar2 != null ? (CameraSecurityBean) kVar2.c() : null) == null) {
                return null;
            }
            Object c10 = kVar2.c();
            kotlin.jvm.internal.f0.m(c10);
            CameraSecurityBean cameraSecurityBean = (CameraSecurityBean) c10;
            int i10 = 0;
            int size = (!cameraSecurityBean.isHomeModeOn() || (!cameraSecurityBean.isHomeModeSetBlockSchedule() && !cameraSecurityBean.isHomeEffective())) ? 0 : cameraSecurityBean.getHomeModeClients().size();
            if (cameraSecurityBean.isLocalOnlyOn() && cameraSecurityBean.getLocalOnlyClients() != null) {
                i10 = cameraSecurityBean.getLocalOnlyClients().size();
            }
            return Integer.valueOf(size + i10);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoAntivirusRepository(@NotNull c cVar, @NotNull g gVar) {
        super(gVar);
        kotlin.jvm.internal.f0.p(cVar, "networkContext");
        kotlin.jvm.internal.f0.p(gVar, "homeCareApi");
        this.f59703t = cVar;
        this.B = (s) t.a(cVar, s.class);
        this.C = r.a(new TopoAntivirusRepository$billingRepository$2(this));
        this.D = r.a(new TopoAntivirusRepository$abTestRepository$2(this));
        this.E = r.a(new TopoAntivirusRepository$meshNetworkManager$2(this));
        this.F = new f0<>();
        this.G = r.a(new TopoAntivirusRepository$localCacheAntivirusDetailData$2(this));
        this.H = r.a(new TopoAntivirusRepository$antivirusModelData$2(this));
        this.I = r.a(new TopoAntivirusRepository$clientIsolationData$2(this));
        this.J = r.a(new TopoAntivirusRepository$fSecurePpEventDataProxy$2(this));
        I3().m0().p1(new v(new l<DurationResult, d1>(this) {
            final /* synthetic */ TopoAntivirusRepository this$0;

            {
                this.this$0 = r1;
            }

            public final void a(DurationResult durationResult) {
                this.this$0.r2().n(Integer.valueOf(durationResult.getDuration()));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((DurationResult) obj);
                return d1.f92397a;
            }
        }));
        I3().l0().p1(new w(new l<AntivirusDetail, d1>(this) {
            final /* synthetic */ TopoAntivirusRepository this$0;

            {
                this.this$0 = r1;
            }

            public final void a(AntivirusDetail antivirusDetail) {
                if (this.this$0.O1() == null) {
                    this.this$0.N2(antivirusDetail);
                }
                this.this$0.H3().n(antivirusDetail);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((AntivirusDetail) obj);
                return d1.f92397a;
            }
        }));
        z.mergeDelayError(I3().F().doOnNext(new x(new l<Boolean, d1>(this) {
            final /* synthetic */ TopoAntivirusRepository this$0;

            {
                this.this$0 = r1;
            }

            public final void a(Boolean bool) {
                TopoAntivirusRepository topoAntivirusRepository = this.this$0;
                kotlin.jvm.internal.f0.o(bool, "it");
                topoAntivirusRepository.M = bool.booleanValue();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Boolean) obj);
                return d1.f92397a;
            }
        })).subscribeOn(io.reactivex.schedulers.b.d()), I3().B().doOnNext(new y(new l<Boolean, d1>(this) {
            final /* synthetic */ TopoAntivirusRepository this$0;

            {
                this.this$0 = r1;
            }

            public final void a(Boolean bool) {
                TopoAntivirusRepository topoAntivirusRepository = this.this$0;
                kotlin.jvm.internal.f0.o(bool, "it");
                topoAntivirusRepository.N = bool.booleanValue();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Boolean) obj);
                return d1.f92397a;
            }
        })).subscribeOn(io.reactivex.schedulers.b.d()), I3().D().doOnNext(new z(new l<Boolean, d1>(this) {
            final /* synthetic */ TopoAntivirusRepository this$0;

            {
                this.this$0 = r1;
            }

            public final void a(Boolean bool) {
                TopoAntivirusRepository topoAntivirusRepository = this.this$0;
                kotlin.jvm.internal.f0.o(bool, "it");
                topoAntivirusRepository.O = bool.booleanValue();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Boolean) obj);
                return d1.f92397a;
            }
        })).subscribeOn(io.reactivex.schedulers.b.d())).subscribe();
    }

    private final NbuAbTestIntegratedRepository B3() {
        return (NbuAbTestIntegratedRepository) this.D.getValue();
    }

    private final d0<AntivirusModel> C3() {
        return (d0) this.H.getValue();
    }

    /* access modifiers changed from: private */
    public final NbuBillingIntegratedRepository D3() {
        return (NbuBillingIntegratedRepository) this.C.getValue();
    }

    private final com.tplink.tpm5.component.more.camerasecurity.repository.g E3() {
        return (com.tplink.tpm5.component.more.camerasecurity.repository.g) this.A.getValue();
    }

    private final d0<Integer> F3() {
        return (d0) this.I.getValue();
    }

    private final d0<Boolean> G3() {
        return (d0) this.J.getValue();
    }

    /* access modifiers changed from: private */
    public final d0<AntivirusDetail> H3() {
        return (d0) this.G.getValue();
    }

    /* access modifiers changed from: private */
    public final t I3() {
        return (t) this.f59705v.getValue();
    }

    /* access modifiers changed from: private */
    public final d J3() {
        return (d) this.f59709z.getValue();
    }

    /* access modifiers changed from: private */
    public final k0 K3() {
        return (k0) this.f59707x.getValue();
    }

    /* access modifiers changed from: private */
    public final r L3() {
        return (r) this.f59708y.getValue();
    }

    private final MeshNetworkManager M3() {
        return (MeshNetworkManager) this.E.getValue();
    }

    private final e N3() {
        return (e) this.f59706w.getValue();
    }

    /* access modifiers changed from: private */
    public static final void O3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AntivirusSeparateSettings P3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AntivirusSeparateSettings) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AntivirusSettings Q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AntivirusSettings) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void R3() {
        if (!this.L && A().f() != null && !b() && k0() && !d()) {
            this.L = true;
            ((I() || i()) ? G(false, false, false) : d0(false)).J0();
        }
    }

    /* access modifiers changed from: private */
    public static final void S3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void T3() {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : K3().d0()) {
            if (next.isEnableIsolation()) {
                arrayList.add(new kg.a(next));
            }
        }
        for (IotClientBean next2 : L3().K()) {
            if (next2.isEnableIsolation()) {
                arrayList.add(new kg.a(next2));
            }
        }
        this.K = Integer.valueOf(arrayList.size());
        F3().n(J3().j() ? -1 : this.K);
    }

    /* access modifiers changed from: private */
    public static final void b3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public LiveData<AntivirusDetail> A() {
        return H3();
    }

    @NotNull
    public z<AntivirusSeparateSettings> C2() {
        z<R> map = I3().O().map(new a0(TopoAntivirusRepository$getTopoLocalAntivirusSeparateSettings$1.f59710a));
        kotlin.jvm.internal.f0.o(map, "meshAntivirusRepository.…virusSeparateSettings() }");
        return map;
    }

    @NotNull
    public z<AntivirusSettings> D2() {
        z<R> map = I3().N().map(new c0(TopoAntivirusRepository$getTopoLocalAntivirusSettings$1.f59711a));
        kotlin.jvm.internal.f0.o(map, "meshAntivirusRepository.…t.asAntivirusSettings() }");
        return map;
    }

    @NotNull
    public z<Pair<Boolean, Boolean>> E2() {
        z<Pair<Boolean, Boolean>> i10 = N3().i();
        kotlin.jvm.internal.f0.o(i10, "meshPrivacyPolicyRepository.checkFSecurePpState()");
        return i10;
    }

    public boolean F() {
        return this.M;
    }

    public boolean H() {
        return I3().G();
    }

    public boolean I() {
        return this.f59703t.g1();
    }

    public void L() {
        this.O = true;
        I3().u0();
    }

    @NotNull
    public LiveData<Boolean> O() {
        return G3();
    }

    public void P() {
        this.N = true;
        I3().s0();
    }

    @NotNull
    public LiveData<Integer> Q() {
        return F3();
    }

    @NotNull
    public z<Boolean> Q2(boolean z10, boolean z11, boolean z12) {
        z<Boolean> z02 = I3().z0(z10, z11, z12);
        kotlin.jvm.internal.f0.o(z02, "meshAntivirusRepository.…  iotPrevention\n        )");
        return z02;
    }

    @NotNull
    public z<Boolean> R2(boolean z10) {
        z<Boolean> y02 = I3().y0(z10);
        kotlin.jvm.internal.f0.o(y02, "meshAntivirusRepository.…MeshAntivirusInfo(enable)");
        return y02;
    }

    public boolean T() {
        return this.f59703t.c1();
    }

    public void U(boolean z10, boolean z11) {
        io.reactivex.a aVar;
        N3().u(z10);
        if (z10) {
            if (this.f59703t.Y6()) {
                aVar = N3().r().O(new b0(TopoAntivirusRepository$setFSecurePrivacyPolicyAccepted$1.f59712a));
            }
            P1().n(new Pair(Boolean.TRUE, Boolean.valueOf(z10)));
        }
        if (z11) {
            aVar = G(false, false, false);
        }
        P1().n(new Pair(Boolean.TRUE, Boolean.valueOf(z10)));
        aVar.J0();
        P1().n(new Pair(Boolean.TRUE, Boolean.valueOf(z10)));
    }

    @NotNull
    public String V1() {
        return id.a.f67020q;
    }

    @NotNull
    public String a() {
        return "https://www.tp-link.com/en/support/faq/3293/?app=deco";
    }

    public void a0() {
        I3().v0();
    }

    public boolean b() {
        return this.f59703t.A6();
    }

    public boolean b0() {
        return this.f59703t.d1();
    }

    public boolean c() {
        return this.f59703t.c2();
    }

    @NotNull
    public String c0() {
        return com.tplink.tpm5.b.O;
    }

    public boolean d() {
        return this.f59703t.r4();
    }

    public boolean e() {
        return this.f59703t.D7();
    }

    public boolean f() {
        return this.f59703t.N1();
    }

    @NotNull
    public LiveData<AntivirusModel> g() {
        return C3();
    }

    @NotNull
    public LiveData<Boolean> g0() {
        return new f0(Boolean.TRUE);
    }

    public boolean i() {
        return this.f59703t.G3();
    }

    public boolean i0() {
        return this.f59703t.d9();
    }

    public boolean j0() {
        return this.f59703t.p6();
    }

    public boolean k0() {
        return this.f59703t.C7();
    }

    public void l0() {
        this.M = true;
        I3().w0();
    }

    public boolean m0() {
        return I3().E();
    }

    @NotNull
    public LiveData<String> n() {
        LiveData<AccessControlModeBean> a02 = K3().a0();
        kotlin.jvm.internal.f0.o(a02, "meshClientRepository.accessControlModeData");
        LiveData<String> b10 = r0.b(a02, new a());
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean n0() {
        return this.f59703t.l9();
    }

    public boolean o() {
        return this.f59703t.k1();
    }

    @NotNull
    public String o2() {
        return this.f59703t.B();
    }

    public void p0() {
        I3().x0();
    }

    @NotNull
    public z<DurationResult> p2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<DurationResult> doOnNext = super.p2(str).doOnNext(new u(new TopoAntivirusRepository$getProtectDuration$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getProtectD…otectDuration(it) }\n    }");
        return doOnNext;
    }

    public boolean q0() {
        return this.f59703t.y2();
    }

    @NotNull
    public List<z<?>> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p2(o2()));
        if (c()) {
            z<ClientIsolationBean> h10 = J3().h();
            kotlin.jvm.internal.f0.o(h10, "meshClientIsolationRepository.clientIsolation");
            arrayList.add(h10);
        }
        if (f()) {
            z<CameraSecurityBean> s10 = E3().s();
            kotlin.jvm.internal.f0.o(s10, "cameraSecurityRepository.cameraSecurityInfo");
            arrayList.add(s10);
        }
        MeshWirelessRepository meshWirelessRepository = (MeshWirelessRepository) t.a(this.f59703t, MeshWirelessRepository.class);
        if (meshWirelessRepository.p0().f() == null) {
            z<WirelessInfoBean> n02 = meshWirelessRepository.n0();
            kotlin.jvm.internal.f0.o(n02, "meshWirelessRepository.wirelessInfo");
            arrayList.add(n02);
        }
        if (this.f59703t.b8() && meshWirelessRepository.s0().f() == null) {
            z<WirelessMloInfoBean> r02 = meshWirelessRepository.r0();
            kotlin.jvm.internal.f0.o(r02, "meshWirelessRepository.wirelessMloInfo");
            arrayList.add(r02);
        }
        return arrayList;
    }

    public void r0() {
        I3().t0();
    }

    public boolean s() {
        return this.O;
    }

    @NotNull
    public j t() {
        String p10 = B3().p();
        return new j(ExtensionsKt.h(this.f59703t), this.f59703t.f44350a.d().getCountryCode(), this.f59703t.r(), (TextUtils.isEmpty(p10) || !kotlin.jvm.internal.f0.g(this.f59703t.B(), p10)) ? null : B3().l1(), !TextUtils.isEmpty(p10) && kotlin.jvm.internal.f0.g(this.f59703t.B(), p10) && M3().V2() && this.f59703t.T2());
    }

    @NotNull
    public LiveData<Boolean> u() {
        return this.F;
    }

    public boolean v() {
        return I3().C();
    }

    public boolean v0() {
        return this.N;
    }

    @NotNull
    public LiveData<Integer> w() {
        LiveData<k<CameraSecurityBean>> r10 = E3().r();
        kotlin.jvm.internal.f0.o(r10, "cameraSecurityRepository.cameraSecurityData");
        LiveData<Integer> b10 = r0.b(r10, new b());
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean w0() {
        return this.B.E();
    }
}
