package com.tplink.libtpnetwork.vpn.repository;

import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import com.tplink.libtpnetwork.vpn.api.a;
import com.tplink.libtpnetwork.vpn.api.b;
import com.tplink.libtpnetwork.vpn.api.c;
import com.tplink.libtpnetwork.vpn.api.d;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginParams;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishConfigParams;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishServerResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVPNTokenResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnCountryResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnServerResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnAccessTokenResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnCountryListResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerParams;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnUserInfoResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginParams;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkOpenVPNResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkPublicKeyRegisterParams;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkServerBean;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurkSharkMfaParams;
import io.reactivex.z;
import java.util.List;
import okhttp3.e0;
import retrofit2.s;

public class ThirdPartyVpnRepository extends AbstractStoreCloudRepository {

    /* renamed from: i  reason: collision with root package name */
    private static final String f57051i = "c166eb1babf44b6387334975f6166b45";

    /* renamed from: j  reason: collision with root package name */
    private static final String f57052j = "authorization_code";

    /* renamed from: k  reason: collision with root package name */
    private static final String f57053k = "70047852-b9a9-4cba-9545-886d71804307";

    /* renamed from: e  reason: collision with root package name */
    private final b f57054e;

    /* renamed from: f  reason: collision with root package name */
    private final d f57055f;

    /* renamed from: g  reason: collision with root package name */
    private final a f57056g;

    /* renamed from: h  reason: collision with root package name */
    private final c f57057h;

    public ThirdPartyVpnRepository(mb.d dVar) {
        super(dVar);
        this.f57055f = (d) dVar.h().m(d.class);
        this.f57054e = (b) dVar.h().m(b.class);
        this.f57056g = (a) dVar.h().m(a.class);
        this.f57057h = (c) dVar.h().m(c.class);
    }

    private String B2(String str) {
        return "Basic " + xd.a.e("token:" + str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String I2(s sVar) throws Exception {
        return sVar.a() != null ? ((e0) sVar.a()).y() : "";
    }

    private String w2(String str) {
        return "Bearer " + str;
    }

    public z<List<NordVpnServerResult>> A2(long j10, long j11) {
        return this.f57054e.a("online", 35, j10, j11);
    }

    public z<PureVpnAccessTokenResult> C2(String str, String str2, String str3) {
        return this.f57057h.b(f57052j, "70047852-b9a9-4cba-9545-886d71804307", str2, str3, str);
    }

    public z<PureVpnResult<PureVpnCountryListResult>> D2(String str, String str2) {
        return this.f57057h.d(w2(str), str2);
    }

    public z<PureVpnResult<PureVpnServerResult>> E2(String str, PureVpnServerParams pureVpnServerParams) {
        return this.f57057h.a(w2(str), pureVpnServerParams);
    }

    public z<PureVpnResult<PureVpnUserInfoResult>> F2(String str) {
        return this.f57057h.c(w2(str));
    }

    public z<List<SurfSharkServerBean>> G2(String str, String str2) {
        return this.f57055f.e(str, str2);
    }

    public z<String> H2(String str, long j10) {
        return this.f57054e.c(B2(str), j10).map(new nd.a());
    }

    public z<SurfSharkAccountLoginResult> K2(String str, String str2, String str3, String str4) {
        return this.f57055f.b(str3, str4, new SurfSharkAccountLoginParams(str, str2));
    }

    public z<IPVanishAccountLoginResult> L2(String str, String str2) {
        return this.f57056g.a(new IPVanishAccountLoginParams(f57051i, str, str2));
    }

    public z<Boolean> M2(String str, String str2, String str3, String str4, String str5) {
        return this.f57055f.c(str4, str5, w2(str), new SurfSharkPublicKeyRegisterParams(str2, str3, true)).map(new nd.b());
    }

    public z<NordVPNTokenResult> N2(String str) {
        return this.f57054e.b(B2(str));
    }

    public io.reactivex.a u2(String str, String str2, String str3, String str4) {
        return this.f57055f.a(str3, str4, w2(str), new SurkSharkMfaParams(str2));
    }

    public z<SurfSharkOpenVPNResult> v2(String str, String str2, String str3) {
        return this.f57055f.d(str2, str3, w2(str));
    }

    public z<List<NordVpnCountryResult>> x2() {
        return this.f57054e.d();
    }

    public z<IPVanishServerResult> y2(String str) {
        return this.f57056g.b(w2(str));
    }

    public z<IPVanishWireGuardResult> z2(String str, String str2, String str3, String str4) {
        return this.f57056g.c(w2(str), new IPVanishConfigParams(str3, str2, str4));
    }
}
