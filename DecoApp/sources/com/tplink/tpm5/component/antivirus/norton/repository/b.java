package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\nJ\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\u0006J\b\u0010\u0015\u001a\u00020\bH\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/b;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "i", "result", "Lkotlin/d1;", "j", "", "networkId", "", "g", "type", "f", "", "e", "key", "time", "l", "h", "k", "getModuleTag", "Lcom/tplink/libtpnetwork/mesh/context/c;", "context", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f59838a = new a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f59839b = "NORTON_SECURITY_MODULE";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f59840c = "EXTRA_TAG_NORTON_SECURITY_SCAN_RESULT";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/b$a;", "", "", "EXTRA_TAG_NORTON_SECURITY_SCAN_RESULT", "Ljava/lang/String;", "MODULE_TAG", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "context");
    }

    @NotNull
    public final z<Boolean> e() {
        z<Boolean> k02 = this.mAppDataStoreDAO.k0();
        f0.o(k02, "mAppDataStoreDAO.isFirstTimeLocationPermission");
        return k02;
    }

    @NotNull
    public final z<Long> f(@NotNull String str, @NotNull String str2) {
        f0.p(str, "networkId");
        f0.p(str2, "type");
        z<Long> K = this.mAppDataStoreDAO.K(str, str2);
        f0.o(K, "mAppDataStoreDAO.getNort…eTipTime(networkId, type)");
        return K;
    }

    @NotNull
    public final z<Long> g(@NotNull String str) {
        f0.p(str, "networkId");
        z<Long> L = this.mAppDataStoreDAO.L(str);
        f0.o(L, "mAppDataStoreDAO.getNort…curityScanTime(networkId)");
        return L;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String getModuleTag() {
        return f59839b;
    }

    public final void h(@NotNull String str, @NotNull String str2, long j10) {
        f0.p(str, "key");
        f0.p(str2, "type");
        this.mAppDataStoreDAO.Z(str, str2, Long.valueOf(j10));
    }

    @NotNull
    public final z<NortonSecurityScanInfo> i() {
        z<ResultType> N1 = loadFromDatabase(f59840c, NortonSecurityScanInfo.class).F(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null)).X0(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null)).N1();
        f0.o(N1, "loadFromDatabase(\n      …          .toObservable()");
        return N1;
    }

    public final void j(@NotNull NortonSecurityScanInfo nortonSecurityScanInfo) {
        f0.p(nortonSecurityScanInfo, "result");
        saveToDatabase(f59840c, nortonSecurityScanInfo);
    }

    public final void k() {
        this.mAppDataStoreDAO.k1();
    }

    public final void l(@NotNull String str, long j10) {
        f0.p(str, "key");
        this.mAppDataStoreDAO.u1(str, Long.valueOf(j10));
    }
}
