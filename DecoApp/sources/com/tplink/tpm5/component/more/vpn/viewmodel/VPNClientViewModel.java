package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import gm.l;
import gm.p;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B(\u0012\u0006\u0010~\u001a\u00020}\u0012\t\u0010\u0001\u001a\u0004\u0018\u00010\u0012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eJ\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000eJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000eJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u000e\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001aJ\u0016\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0002J\u000e\u0010'\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001aJ\u0006\u0010(\u001a\u00020\u0006J\u0016\u0010)\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0002J\u000e\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001eJ\u000e\u0010,\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001eJ\"\u00101\u001a\u00020\u00062\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\b0-J\"\u00103\u001a\u00020\u00062\f\u00102\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\b0-J\u000e\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204J\u0016\u00109\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u00105\u001a\u000204J\u0006\u0010:\u001a\u00020\u0002J\u0006\u0010;\u001a\u00020\u0002J\u0006\u0010<\u001a\u00020\u0002J\u0006\u0010=\u001a\u00020\u0002J\u0006\u0010>\u001a\u00020\u0002J\u0006\u0010?\u001a\u00020\u0002J\b\u0010@\u001a\u00020\u0006H\u0014J\u0006\u0010A\u001a\u00020\u0002J\u0006\u0010B\u001a\u00020\u0006J\u0006\u0010C\u001a\u00020\u0002J\u0006\u0010D\u001a\u00020\u0006J\u000e\u0010F\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\bJ\u000e\u0010G\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010I\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\bJ\u000e\u0010K\u001a\u00020\u00022\u0006\u0010J\u001a\u00020\bJ\u000e\u0010M\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\bJ\u0006\u0010N\u001a\u00020\u0002J\u0006\u0010O\u001a\u00020\u0002J\u0006\u0010P\u001a\u00020\u0002J\u000e\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u0002R\u001a\u0010X\u001a\u00020S8\u0004X\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001c\u0010]\u001a\n Z*\u0004\u0018\u00010Y0Y8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0j8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000f0j8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00020j8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010lR\u001c\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020j8\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010lR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u000f0j8\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010lR\u0016\u0010x\u001a\u00020\u00188\u0002@\u0002X.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010\u0019R\u0016\u0010|\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010\u0019¨\u0006\u0001"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "Lcom/tplink/tpm5/component/core/h;", "", "r0", "", "delay", "Lkotlin/d1;", "F0", "", "addServerId", "N0", "ips", "q0", "b0", "Landroidx/lifecycle/LiveData;", "", "W", "d0", "f0", "j0", "X", "show", "R0", "e0", "", "Z", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "k0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "i0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "Y", "X0", "Y0", "bean", "S0", "Z0", "startDataRefresh", "L", "J0", "g0", "N", "param", "K0", "C0", "", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "selectedClientList", "clientList", "S", "unselectedClientList", "U", "Landroid/net/Uri;", "uri", "f1", "Landroid/content/Context;", "context", "a0", "z0", "A0", "y0", "B0", "s0", "t0", "onCleared", "o0", "setCameraPermissionApply", "isFirstTimeApplyCameraPermission", "W0", "key", "x0", "p0", "dnsServer", "m0", "allowedIps", "l0", "domain", "n0", "u0", "w0", "v0", "isVPNDisconnectedTipShown", "V0", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "e", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "c0", "()Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "meshVPNClientRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "kotlin.jvm.PlatformType", "f", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lq4/a;", "g", "Lq4/a;", "topoClientRepository", "Lio/reactivex/disposables/b;", "h", "Lio/reactivex/disposables/b;", "disposable", "Lio/reactivex/disposables/a;", "i", "Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/tplink/base/lib/b;", "j", "Lcom/tplink/base/lib/b;", "addServerEvent", "k", "modifyServerEvent", "l", "removeServerEvent", "m", "switchServerEvent", "n", "browseFileEvent", "o", "[B", "fileData", "p", "addFirstServer", "q", "needShowWidgetGuide", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "r", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public class VPNClientViewModel extends h {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f70111r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final long f70112s = 5;

    /* renamed from: t  reason: collision with root package name */
    public static final int f70113t = 20;

    /* renamed from: u  reason: collision with root package name */
    public static final int f70114u = 0;

    /* renamed from: v  reason: collision with root package name */
    public static final int f70115v = 1;

    /* renamed from: w  reason: collision with root package name */
    public static final int f70116w = 2;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private static final String f70117x = "127.0.0.1";
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private static final ArrayList<String> f70118y = CollectionsKt__CollectionsKt.s("128.0.0.0", "192.0.0.0", "224.0.0.0", "240.0.0.0", "248.0.0.0", "252.0.0.0", "254.0.0.0", SubnetMaskFragment.f32177y, "255.128.0.0", "255.192.0.0", "255.224.0.0", "255.240.0.0", "255.248.0.0", "255.252.0.0", "255.254.0.0", SubnetMaskFragment.f32176x, "255.255.128.0", "255.255.192.0", "255.255.224.0", "255.255.240.0", "255.255.248.0", SubnetMaskFragment.f32175w, "255.255.254.0", SubnetMaskFragment.f32174v, "255.255.255.128", "255.255.255.192", "255.255.255.224", "255.255.255.240", "255.255.255.248", "255.255.255.252", "255.255.255.254", "255.255.255.255");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final MeshVPNClientRepository f70119e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f70120f = ((k0) t.a(this.f60585c, k0.class));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final q4.a f70121g;

    /* renamed from: h  reason: collision with root package name */
    private io.reactivex.disposables.b f70122h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final io.reactivex.disposables.a f70123i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final com.tplink.base.lib.b<Integer> f70124j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final com.tplink.base.lib.b<Integer> f70125k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final com.tplink.base.lib.b<Boolean> f70126l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final com.tplink.base.lib.b<Boolean> f70127m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final com.tplink.base.lib.b<Integer> f70128n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f70129o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70130p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f70131q;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\rj\b\u0012\u0004\u0012\u00020\n`\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel$a;", "", "", "DELAY_FRESH", "J", "", "ERROR_CODE_OUT_OF_SIZE", "I", "ERROR_CODE_SUCCESS", "ERROR_CODE_UPLOAD_FAILED", "", "LOOP_BACK_ADDRESS", "Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "MASK_ARRAY", "Ljava/util/ArrayList;", "VALID_FILE_SIZE", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel$b", "Lcom/tplink/libtpnetwork/resource/lifecycle/d;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends d<VPNClientInfoBean> {
        b(VPNClientInfoBean vPNClientInfoBean, Bundle bundle) {
            super(vPNClientInfoBean, bundle);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VPNClientViewModel(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
        com.tplink.libtpnetwork.mesh.context.base.d a10 = t.a(this.f60585c, MeshVPNClientRepository.class);
        f0.o(a10, "create(\n        mMeshNet…ository::class.java\n    )");
        this.f70119e = (MeshVPNClientRepository) a10;
        ClientModule clientModule = ClientModule.f72455a;
        c cVar2 = this.f60585c;
        f0.o(cVar2, "mMeshNetworkContext");
        this.f70121g = clientModule.a(cVar2);
        this.f70123i = new io.reactivex.disposables.a();
        this.f70124j = new com.tplink.base.lib.b<>();
        this.f70125k = new com.tplink.base.lib.b<>();
        this.f70126l = new com.tplink.base.lib.b<>();
        this.f70127m = new com.tplink.base.lib.b<>();
        this.f70128n = new com.tplink.base.lib.b<>();
    }

    /* access modifiers changed from: private */
    public static final void D0(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.f70125k.n(0);
    }

    /* access modifiers changed from: private */
    public static final void E0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void F0(long j10) {
        this.f70123i.b(z.timer(j10, TimeUnit.SECONDS).flatMap(new n2(new VPNClientViewModel$pollingGetVPNClientInfo$1(this))).flatMap(new o2(this)).repeatWhen(new p1(new VPNClientViewModel$pollingGetVPNClientInfo$3(j10))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    /* access modifiers changed from: private */
    public static final e0 G0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 H0(VPNClientViewModel vPNClientViewModel, VPNClientInfoBean vPNClientInfoBean) {
        f0.p(vPNClientViewModel, "this$0");
        f0.p(vPNClientInfoBean, "info");
        if (vPNClientViewModel.f70130p) {
            vPNClientViewModel.f70130p = false;
            vPNClientViewModel.f70124j.n(0);
        }
        ServerSettingBean serverSetting = vPNClientInfoBean.getServerSetting();
        String str = null;
        if (f0.g(serverSetting != null ? serverSetting.getStatus() : null, "connected")) {
            ServerSettingBean serverSetting2 = vPNClientInfoBean.getServerSetting();
            if (serverSetting2 != null) {
                str = serverSetting2.getServerDNS();
            }
            if (!TextUtils.isEmpty(str)) {
                return z.error((Throwable) new AppException());
            }
        }
        return z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final e0 I0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L0(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.f70126l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void M(boolean z10, VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        if (z10) {
            vPNClientViewModel.X0(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r1 = r1.getServerSetting();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N0(java.lang.String r41) {
        /*
            r40 = this;
            r0 = r40
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository r1 = r0.f70119e
            androidx.lifecycle.LiveData r1 = r1.Y()
            java.lang.Object r1 = r1.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r1
            if (r1 == 0) goto L_0x001b
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = r1.getServerSetting()
            if (r1 == 0) goto L_0x001b
            java.lang.String r1 = r1.getId()
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            java.lang.String r2 = ""
            boolean r2 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r2 != 0) goto L_0x0032
            if (r1 != 0) goto L_0x0027
            goto L_0x0032
        L_0x0027:
            com.tplink.base.lib.b<java.lang.Integer> r1 = r0.f70124j
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.n(r2)
            goto L_0x00a5
        L_0x0032:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository r1 = r0.f70119e
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r9 = new com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = 0
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r10 = r5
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
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 134217726(0x7fffffe, float:3.8518594E-34)
            r39 = 0
            r11 = r41
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            r6 = 0
            r7 = 10
            r8 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            io.reactivex.a r1 = r1.x0(r9)
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel$selectServer$1 r2 = new com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel$selectServer$1
            r2.<init>(r0)
            com.tplink.tpm5.component.more.vpn.viewmodel.j2 r3 = new com.tplink.tpm5.component.more.vpn.viewmodel.j2
            r3.<init>(r2)
            io.reactivex.a r1 = r1.R(r3)
            com.tplink.tpm5.component.more.vpn.viewmodel.k2 r2 = new com.tplink.tpm5.component.more.vpn.viewmodel.k2
            r2.<init>(r0)
            io.reactivex.a r1 = r1.M(r2)
            com.tplink.tpm5.component.more.vpn.viewmodel.l2 r2 = new com.tplink.tpm5.component.more.vpn.viewmodel.l2
            r2.<init>(r0)
            io.reactivex.a r1 = r1.L(r2)
            r1.J0()
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel.N0(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void O(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P(boolean z10, VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        if (z10) {
            vPNClientViewModel.X0(5);
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.f70130p = true;
        vPNClientViewModel.f70131q = true;
    }

    /* access modifiers changed from: private */
    public static final void Q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q0(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.X0(5);
    }

    /* access modifiers changed from: private */
    public static final void R(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final int T(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* access modifiers changed from: private */
    public static final void T0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U0(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.X0(0);
    }

    /* access modifiers changed from: private */
    public static final int V(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* access modifiers changed from: private */
    public static final void a1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 b1(VPNClientViewModel vPNClientViewModel, VPNClientInfoBean vPNClientInfoBean, Long l10) {
        f0.p(vPNClientViewModel, "this$0");
        f0.p(vPNClientInfoBean, "$bean");
        f0.p(l10, "it");
        return vPNClientViewModel.f70119e.x0(vPNClientInfoBean).M(new w1(vPNClientViewModel)).O(new x1(new VPNClientViewModel$switchServer$2$2(vPNClientViewModel))).d1();
    }

    /* access modifiers changed from: private */
    public static final void c1(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.f70127m.n(null);
    }

    /* access modifiers changed from: private */
    public static final void d1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e1(VPNClientViewModel vPNClientViewModel) {
        f0.p(vPNClientViewModel, "this$0");
        vPNClientViewModel.f70127m.n(null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0061, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        kotlin.io.b.a(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0068, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0069, code lost:
        kotlin.io.b.a(r6, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006c, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void g1(com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r5, android.net.Uri r6) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "$uri"
            kotlin.jvm.internal.f0.p(r6, r0)
            android.app.Application r0 = r5.getApplication()
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.io.InputStream r6 = r0.openInputStream(r6)
            if (r6 == 0) goto L_0x006d
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x0066 }
            r0.<init>()     // Catch:{ all -> 0x0066 }
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch:{ all -> 0x005f }
        L_0x0021:
            int r2 = r6.read(r1)     // Catch:{ all -> 0x005f }
            r3 = -1
            r4 = 0
            if (r2 == r3) goto L_0x002d
            r0.write(r1, r4, r2)     // Catch:{ all -> 0x005f }
            goto L_0x0021
        L_0x002d:
            byte[] r1 = r0.toByteArray()     // Catch:{ all -> 0x005f }
            int r2 = r1.length     // Catch:{ all -> 0x005f }
            r3 = 20480(0x5000, float:2.8699E-41)
            if (r2 <= r3) goto L_0x0041
            com.tplink.base.lib.b<java.lang.Integer> r5 = r5.f70128n     // Catch:{ all -> 0x005f }
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x005f }
        L_0x003d:
            r5.n(r1)     // Catch:{ all -> 0x005f }
            goto L_0x004f
        L_0x0041:
            java.lang.String r2 = "data"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x005f }
            r5.f70129o = r1     // Catch:{ all -> 0x005f }
            com.tplink.base.lib.b<java.lang.Integer> r5 = r5.f70128n     // Catch:{ all -> 0x005f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x005f }
            goto L_0x003d
        L_0x004f:
            r0.close()     // Catch:{ all -> 0x005f }
            kotlin.d1 r5 = kotlin.d1.f92397a     // Catch:{ all -> 0x005f }
            r5 = 0
            kotlin.io.b.a(r0, r5)     // Catch:{ all -> 0x0066 }
            r6.close()     // Catch:{ all -> 0x0066 }
            kotlin.io.b.a(r6, r5)
            goto L_0x006d
        L_0x005f:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0061 }
        L_0x0061:
            r1 = move-exception
            kotlin.io.b.a(r0, r5)     // Catch:{ all -> 0x0066 }
            throw r1     // Catch:{ all -> 0x0066 }
        L_0x0066:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0068 }
        L_0x0068:
            r0 = move-exception
            kotlin.io.b.a(r6, r5)
            throw r0
        L_0x006d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel.g1(com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel, android.net.Uri):void");
    }

    /* access modifiers changed from: private */
    public static final void h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean q0(String str) {
        Integer X0;
        if ((str.length() > 0) && !StringsKt__StringsKt.V2(str, com.tplink.tpm5.component.more.wan.b.K, false, 2, (Object) null)) {
            return false;
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{com.tplink.tpm5.component.more.wan.b.K}, false, 0, 6, (Object) null);
        if (T4.size() != 2) {
            return false;
        }
        String str2 = (String) T4.get(0);
        if (!vd.b.j(str2) || (X0 = t.X0((String) T4.get(1))) == null) {
            return false;
        }
        int intValue = X0.intValue();
        if (intValue == 0) {
            return f0.g(str2, "0.0.0.0");
        }
        int i10 = intValue - 1;
        ArrayList<String> arrayList = f70118y;
        if (i10 >= arrayList.size()) {
            return false;
        }
        try {
            int a10 = vd.b.a(str2);
            String str3 = arrayList.get(i10);
            f0.o(str3, "MASK_ARRAY[it - 1]");
            return f0.g(str2, vd.b.b(vd.b.a(str3) & a10));
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public final boolean r0() {
        return this.f60585c.w6() && this.f60585c.d8();
    }

    public final boolean A0() {
        return this.f60585c.M8();
    }

    public final boolean B0() {
        return this.f60585c.f9();
    }

    public final void C0(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "bean");
        this.f70119e.l0(serverSettingBean).L0(new s1(this), new t1(new VPNClientViewModel$modifyServer$2(this)));
    }

    public final void J0(@NotNull VPNClientInfoBean vPNClientInfoBean) {
        f0.p(vPNClientInfoBean, "bean");
        this.f70119e.x0(vPNClientInfoBean).J0();
    }

    public final void K0(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "param");
        this.f70119e.r0(serverSettingBean).L0(new d2(this), new e2(new VPNClientViewModel$removeServer$2(this)));
    }

    public final void L(@NotNull VPNClientInfoBean vPNClientInfoBean, boolean z10) {
        f0.p(vPNClientInfoBean, "bean");
        this.f70119e.x0(vPNClientInfoBean).O(new b(vPNClientInfoBean, com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.common_save_failed), getApplication().getString(R.string.common_go_to_settings), VPNClientActivity.class))).L(new y1(z10, this)).J0();
    }

    public final void N(@NotNull ServerSettingBean serverSettingBean, boolean z10) {
        f0.p(serverSettingBean, "bean");
        this.f70119e.F(serverSettingBean).doOnSubscribe(new o1(new VPNClientViewModel$addServer$1(this))).doFinally(new z1(z10, this)).subscribe(new h2(new VPNClientViewModel$addServer$3(this, serverSettingBean)), new i2(new VPNClientViewModel$addServer$4(this)));
    }

    public final void R0(boolean z10) {
        this.f70131q = z10;
    }

    public final void S(@NotNull List<com.tplink.tpm5.component.more.vpn.bean.a> list, @NotNull List<String> list2) {
        f0.p(list, "selectedClientList");
        f0.p(list2, v6.a.f35153u);
        List<ClientBean> d02 = this.f70120f.d0();
        list.clear();
        for (ClientBean next : d02) {
            if (list2.contains(next.getMac())) {
                f0.o(next, com.tplink.tpm5.component.quicksetup.view.common.c.N);
                com.tplink.tpm5.component.more.vpn.bean.a aVar = new com.tplink.tpm5.component.more.vpn.bean.a(next);
                aVar.l(this.f70121g.m(next.getMac()));
                list.add(aVar);
            }
        }
        y.n0(list, new q1(VPNClientViewModel$filterSelectedClientList$1.f70132a));
    }

    public final void S0(@NotNull VPNClientInfoBean vPNClientInfoBean) {
        f0.p(vPNClientInfoBean, "bean");
        this.f70119e.x0(vPNClientInfoBean).R(new u1(new VPNClientViewModel$setVPNClientInfo$1(this))).L(new v1(this)).J0();
    }

    public final void U(@NotNull List<com.tplink.tpm5.component.more.vpn.bean.a> list, @NotNull List<String> list2) {
        f0.p(list, "unselectedClientList");
        f0.p(list2, v6.a.f35153u);
        List<ClientBean> d02 = this.f70120f.d0();
        list.clear();
        for (ClientBean next : d02) {
            String mac = next.getMac();
            if (!(mac == null || mac.length() == 0) && !list2.contains(next.getMac())) {
                f0.o(next, com.tplink.tpm5.component.quicksetup.view.common.c.N);
                com.tplink.tpm5.component.more.vpn.bean.a aVar = new com.tplink.tpm5.component.more.vpn.bean.a(next);
                aVar.l(this.f70121g.m(next.getMac()));
                list.add(aVar);
            }
        }
        y.n0(list, new r1(VPNClientViewModel$filterUnselectedClientList$1.f70133a));
    }

    public final void V0(boolean z10) {
        this.f70119e.B0(z10);
    }

    @NotNull
    public final LiveData<Integer> W() {
        return this.f70124j;
    }

    public final void W0() {
        this.f70119e.E0();
    }

    @NotNull
    public final LiveData<Integer> X() {
        return this.f70128n;
    }

    public final void X0(long j10) {
        Y0();
        F0(j10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean Y() {
        /*
            r33 = this;
            androidx.lifecycle.LiveData r0 = r33.i0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r0
            if (r0 == 0) goto L_0x004b
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x004b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x0047
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean) r3
            java.lang.String r3 = r3.getId()
            androidx.lifecycle.LiveData r4 = r33.k0()
            java.lang.Object r4 = r4.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r4 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean) r4
            if (r4 == 0) goto L_0x0040
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r4 = r4.getServerSetting()
            if (r4 == 0) goto L_0x0040
            java.lang.String r2 = r4.getId()
        L_0x0040:
            boolean r2 = kotlin.jvm.internal.f0.g(r3, r2)
            if (r2 == 0) goto L_0x0018
            r2 = r1
        L_0x0047:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean) r2
            if (r2 != 0) goto L_0x0080
        L_0x004b:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r3 = r2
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
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 134217727(0x7ffffff, float:3.8518597E-34)
            r32 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
        L_0x0080:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel.Y():com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean");
    }

    public final void Y0() {
        this.f70123i.e();
    }

    @NotNull
    public final byte[] Z() {
        byte[] bArr = this.f70129o;
        if (bArr != null) {
            return bArr;
        }
        f0.S("fileData");
        return null;
    }

    public final void Z0(@NotNull VPNClientInfoBean vPNClientInfoBean, long j10) {
        f0.p(vPNClientInfoBean, "bean");
        io.reactivex.disposables.b subscribe = z.timer(j10, TimeUnit.SECONDS).doOnSubscribe(new a2(new VPNClientViewModel$switchServer$1(this))).flatMap(new b2(this, vPNClientInfoBean)).doFinally(new c2(this)).subscribe();
        f0.o(subscribe, "fun switchServer(bean: V…       .subscribe()\n    }");
        this.f70122h = subscribe;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0041, code lost:
        kotlin.io.b.a(r0, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0044, code lost:
        throw r11;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a0(@org.jetbrains.annotations.NotNull android.content.Context r10, @org.jetbrains.annotations.NotNull android.net.Uri r11) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.f0.p(r11, r0)
            java.lang.String r0 = r11.getScheme()
            java.lang.String r1 = "content"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r1 = 0
            if (r0 == 0) goto L_0x0045
            android.content.ContentResolver r2 = r10.getContentResolver()
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r11
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L_0x0037
            boolean r2 = r0.moveToFirst()     // Catch:{ all -> 0x003e }
            if (r2 == 0) goto L_0x0037
            java.lang.String r2 = "_display_name"
            int r2 = r0.getColumnIndex(r2)     // Catch:{ all -> 0x003e }
            java.lang.String r2 = r0.getString(r2)     // Catch:{ all -> 0x003e }
            goto L_0x0038
        L_0x0037:
            r2 = r1
        L_0x0038:
            kotlin.d1 r3 = kotlin.d1.f92397a     // Catch:{ all -> 0x003e }
            kotlin.io.b.a(r0, r1)
            goto L_0x0046
        L_0x003e:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x0040 }
        L_0x0040:
            r11 = move-exception
            kotlin.io.b.a(r0, r10)
            throw r11
        L_0x0045:
            r2 = r1
        L_0x0046:
            if (r2 != 0) goto L_0x007a
            java.lang.String r2 = r11.getPath()
            if (r2 == 0) goto L_0x005e
            r4 = 47
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            r3 = r2
            int r11 = kotlin.text.StringsKt__StringsKt.E3(r3, r4, r5, r6, r7, r8)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L_0x005f
        L_0x005e:
            r11 = r1
        L_0x005f:
            if (r11 == 0) goto L_0x007a
            r0 = -1
            int r3 = r11.intValue()
            if (r3 == r0) goto L_0x007a
            if (r2 == 0) goto L_0x0079
            int r11 = r11.intValue()
            int r11 = r11 + 1
            java.lang.String r1 = r2.substring(r11)
            java.lang.String r11 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.f0.o(r1, r11)
        L_0x0079:
            r2 = r1
        L_0x007a:
            if (r2 != 0) goto L_0x0088
            r11 = 2131953343(0x7f1306bf, float:1.9543154E38)
            java.lang.String r2 = r10.getString(r11)
            java.lang.String r10 = "context.getString(R.string.common_unknown)"
            kotlin.jvm.internal.f0.o(r2, r10)
        L_0x0088:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel.a0(android.content.Context, android.net.Uri):java.lang.String");
    }

    @NotNull
    public final String b0() {
        return this.f60585c.r();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final MeshVPNClientRepository c0() {
        return this.f70119e;
    }

    @NotNull
    public final LiveData<Integer> d0() {
        return this.f70125k;
    }

    public final boolean e0() {
        return this.f70131q;
    }

    @NotNull
    public final LiveData<Boolean> f0() {
        return this.f70126l;
    }

    public final void f1(@NotNull Uri uri) {
        f0.p(uri, "uri");
        io.reactivex.a.V(new f2(this, uri)).N0(io.reactivex.schedulers.b.d()).O(new g2(new VPNClientViewModel$uploadFile$2(this))).J0();
    }

    public final void g0() {
        this.f70119e.S().subscribe(new m2(new VPNClientViewModel$getServerListInfo$1(this)));
    }

    @NotNull
    public final LiveData<ServerListBean> i0() {
        return this.f70119e.U();
    }

    public final boolean isFirstTimeApplyCameraPermission() {
        return this.f70119e.b0();
    }

    @NotNull
    public final LiveData<Boolean> j0() {
        return this.f70127m;
    }

    @NotNull
    public final LiveData<VPNClientInfoBean> k0() {
        return this.f70119e.Y();
    }

    public final boolean l0(@NotNull String str) {
        f0.p(str, "allowedIps");
        if (!StringsKt__StringsKt.V2(str, AppInfo.f17638o, false, 2, (Object) null)) {
            return q0(str);
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{AppInfo.f17638o}, false, 0, 6, (Object) null);
        if (T4.size() > 8) {
            return false;
        }
        Iterable iterable = T4;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        boolean z10 = true;
        int i10 = 0;
        for (Object next : iterable) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            z10 = z10 && q0(StringsKt__StringsKt.E5((String) next).toString());
            arrayList.add(d1.f92397a);
            i10 = i11;
        }
        return z10;
    }

    public final boolean m0(@NotNull String str) {
        f0.p(str, "dnsServer");
        if (!vd.b.j(str) || f0.g(str, f70117x)) {
            return false;
        }
        int parseInt = Integer.parseInt((String) CollectionsKt___CollectionsKt.w2(StringsKt__StringsKt.T4(str, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
        int parseInt2 = Integer.parseInt((String) CollectionsKt___CollectionsKt.k3(StringsKt__StringsKt.T4(str, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
        return (!(1 <= parseInt && parseInt < 224) || parseInt2 == 0 || parseInt2 == 255) ? false : true;
    }

    public final boolean n0(@NotNull String str) {
        f0.p(str, "domain");
        return Pattern.compile("^([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,26}$").matcher(str).matches();
    }

    public final boolean o0() {
        return this.f70119e.c0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f70123i.e();
        io.reactivex.disposables.b bVar = this.f70122h;
        if (bVar != null) {
            io.reactivex.disposables.b bVar2 = null;
            if (bVar == null) {
                f0.S("disposable");
                bVar = null;
            }
            if (!bVar.isDisposed()) {
                io.reactivex.disposables.b bVar3 = this.f70122h;
                if (bVar3 == null) {
                    f0.S("disposable");
                } else {
                    bVar2 = bVar3;
                }
                bVar2.dispose();
            }
        }
    }

    public final boolean p0(@NotNull String str) {
        Integer X0;
        f0.p(str, "ips");
        if ((str.length() > 0) && !StringsKt__StringsKt.V2(str, com.tplink.tpm5.component.more.wan.b.K, false, 2, (Object) null)) {
            return false;
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{com.tplink.tpm5.component.more.wan.b.K}, false, 0, 6, (Object) null);
        if (T4.size() != 2) {
            return false;
        }
        String str2 = (String) T4.get(0);
        if (vd.b.j(str2) && !f0.g(str2, f70117x)) {
            int parseInt = Integer.parseInt((String) CollectionsKt___CollectionsKt.w2(StringsKt__StringsKt.T4(str2, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
            int parseInt2 = Integer.parseInt((String) CollectionsKt___CollectionsKt.k3(StringsKt__StringsKt.T4(str2, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
            if (!(!(1 <= parseInt && parseInt < 224) || parseInt2 == 0 || parseInt2 == 255 || (X0 = t.X0((String) T4.get(1))) == null)) {
                int intValue = X0.intValue();
                return intValue >= 0 && intValue < 33;
            }
        }
        return false;
    }

    public final boolean s0() {
        return r0() && t0();
    }

    public final void setCameraPermissionApply() {
        this.f70119e.w0();
    }

    public final boolean t0() {
        MeshVPNClientRepository meshVPNClientRepository = this.f70119e;
        Application application = getApplication();
        f0.o(application, "getApplication()");
        if (meshVPNClientRepository.d0(application)) {
            return false;
        }
        return z0() || B0();
    }

    public final boolean u0() {
        return this.f60585c.N8();
    }

    public final boolean v0() {
        return this.f70119e.g0();
    }

    public final boolean w0() {
        return this.f70119e.h0();
    }

    public final boolean x0(@NotNull String str) {
        f0.p(str, "key");
        if (str.length() != 44) {
            return false;
        }
        return Pattern.compile("^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:?@]+$").matcher(str).matches();
    }

    public final boolean y0() {
        return this.f60585c.K8();
    }

    public final boolean z0() {
        return this.f60585c.L8();
    }
}
