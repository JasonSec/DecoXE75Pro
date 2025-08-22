package we;

import com.tplink.apps.network.tapo.b;
import com.tplink.security.cipher.SecEncryptor;
import com.tplink.security.spake2p.b;
import com.tplink.security.spake2p.cipher.l;
import com.tplink.tls.codec.spake2p.bo.Spake2pBean;
import com.tplink.tls.codec.spake2p.bo.Spake2pDiscoverBean;
import com.tplink.tls.codec.spake2p.bo.Spake2pRegisterParams;
import com.tplink.tls.codec.spake2p.bo.Spake2pRegisterResult;
import com.tplink.tls.codec.spake2p.bo.Spake2pShareParams;
import com.tplink.tls.codec.spake2p.bo.Spake2pShareResult;
import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.exception.TlaException;
import com.tplink.tls.session.d;
import com.tplink.tls.session.e;
import com.tplink.tls.session.g;
import com.tplink.tls.session.h;
import com.tplink.tls.session.k;
import java.io.Serializable;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.util.encoders.c;

public class a extends k {

    /* renamed from: p  reason: collision with root package name */
    private static final String f68250p = "Spake2pAuthContext";

    /* renamed from: g  reason: collision with root package name */
    private final List<d.C0463d> f68251g;

    /* renamed from: h  reason: collision with root package name */
    private int f68252h = 0;

    /* renamed from: i  reason: collision with root package name */
    private b f68253i;

    /* renamed from: j  reason: collision with root package name */
    private com.tplink.security.spake2p.d f68254j;

    /* renamed from: k  reason: collision with root package name */
    private Spake2pRegisterParams f68255k;

    /* renamed from: l  reason: collision with root package name */
    private Spake2pRegisterResult f68256l;

    /* renamed from: m  reason: collision with root package name */
    private Spake2pDiscoverBean f68257m;

    /* renamed from: n  reason: collision with root package name */
    private String f68258n;

    /* renamed from: o  reason: collision with root package name */
    private final String f68259o;

    public a(h hVar, String str, List<String> list, List<d.C0463d> list2) {
        super(hVar, str, list);
        ArrayList arrayList = new ArrayList();
        this.f68251g = arrayList;
        arrayList.addAll(list2);
        this.f68259o = e.a();
    }

    private l f(Spake2pRegisterResult spake2pRegisterResult) {
        byte[] bytes = Spake2pBean.SPAKE2P_CONTEXT_TAG.getBytes();
        byte[] c10 = c.c(this.f68255k.getUserRandom());
        byte[] c11 = c.c(spake2pRegisterResult.getDevRandom());
        byte[] bArr = new byte[(bytes.length + c10.length + c11.length)];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        int length = bytes.length + 0;
        System.arraycopy(c10, 0, bArr, length, c10.length);
        System.arraycopy(c11, 0, bArr, length + c10.length, c11.length);
        return new b(bArr, spake2pRegisterResult.getCipherSuites());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r3.f68258n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        r0 = r3.f68257m.getTpap();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean g() {
        /*
            r3 = this;
            com.tplink.tls.codec.spake2p.bo.Spake2pDiscoverBean r0 = r3.f68257m
            r1 = 0
            if (r0 == 0) goto L_0x0026
            java.lang.String r0 = r3.f68258n
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0010
            goto L_0x0026
        L_0x0010:
            com.tplink.tls.codec.spake2p.bo.Spake2pDiscoverBean r0 = r3.f68257m
            com.tplink.tls.codec.spake2p.bo.Spake2pTpapInfo r0 = r0.getTpap()
            if (r0 == 0) goto L_0x0026
            int r2 = r0.getTlsValue()
            if (r2 != 0) goto L_0x0026
            int r0 = r0.getDacValue()
            r2 = 1
            if (r0 != r2) goto L_0x0026
            r1 = r2
        L_0x0026:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: we.a.g():boolean");
    }

    private String h(Spake2pRegisterResult spake2pRegisterResult, String str, String str2) {
        Spake2pDiscoverBean spake2pDiscoverBean = this.f68257m;
        return spake2pDiscoverBean == null ? spake2pRegisterResult.getSpake2pCredentials(str, str2) : (spake2pDiscoverBean.getPake().isEmpty() || this.f68257m.getPake().contains(0)) ? xe.a.b(this.f68257m.getMac()) : spake2pRegisterResult.getSpake2pCredentials(str, str2);
    }

    private TslpAuthRequest i(d.C0463d dVar, TslpAuthResponse tslpAuthResponse) {
        String str = null;
        if (tslpAuthResponse == null || tslpAuthResponse.getErrorCode() == 0) {
            String g10 = dVar.g();
            this.f68258n = g10;
            if (g10 != null && !g10.isEmpty() && (tslpAuthResponse == null || this.f68257m == null)) {
                Spake2pDiscoverBean spake2pDiscoverBean = new Spake2pDiscoverBean();
                this.f68257m = spake2pDiscoverBean;
                return new TslpAuthRequest("login", (Object) spake2pDiscoverBean);
            } else if (tslpAuthResponse == null || this.f68255k == null) {
                if (tslpAuthResponse != null) {
                    this.f68257m = (Spake2pDiscoverBean) tslpAuthResponse.fromResult(Spake2pDiscoverBean.class);
                }
                String e10 = dVar.e();
                String a10 = e.a();
                List<Integer> b10 = dVar.b();
                List<String> list = this.f57777b;
                String d10 = dVar.d();
                if (this.f57779d.a() != null) {
                    str = this.f57779d.c();
                }
                Spake2pRegisterParams spake2pRegisterParams = new Spake2pRegisterParams(e10, a10, b10, list, d10, str);
                this.f68255k = spake2pRegisterParams;
                return new TslpAuthRequest("login", (Object) spake2pRegisterParams);
            } else if (this.f68254j == null) {
                Spake2pRegisterResult spake2pRegisterResult = (Spake2pRegisterResult) tslpAuthResponse.fromResult(Spake2pRegisterResult.class);
                this.f68254j = new com.tplink.security.spake2p.d(f(spake2pRegisterResult), "", "", h(spake2pRegisterResult, dVar.f(), dVar.c()), c.c(spake2pRegisterResult.getDevSalt()), spake2pRegisterResult.getIterations());
                this.f57779d.g((long) spake2pRegisterResult.getSessionExpired());
                this.f68256l = spake2pRegisterResult;
                if (spake2pRegisterResult.getSessionExpired() <= 0) {
                    this.f68253i = this.f68254j.i(c.c(spake2pRegisterResult.getDevShare()));
                    Spake2pShareParams spake2pShareParams = new Spake2pShareParams(c.i(this.f68254j.k().l(false)), c.i(this.f68253i.a()));
                    if (g()) {
                        spake2pShareParams.setDacNonce(this.f68259o);
                    }
                    return new TslpAuthRequest("login", (Object) spake2pShareParams);
                }
                g.b(1, f68250p, "session token reuse");
                return null;
            } else {
                Spake2pShareResult spake2pShareResult = (Spake2pShareResult) tslpAuthResponse.fromResult(Spake2pShareResult.class);
                if (c.i(this.f68253i.b()).equals(spake2pShareResult.getDevConfirm())) {
                    boolean g11 = g();
                    g.b(1, f68250p, "DAC certification: " + g11);
                    if (g11) {
                        j(spake2pShareResult);
                    }
                    this.f57779d.h(spake2pShareResult.getSessionId());
                    this.f57779d.g((long) spake2pShareResult.getSessionExpired());
                    this.f57779d.i(h.f57764f);
                    this.f57779d.j(spake2pShareResult.getStartSeq());
                    g.b(1, f68250p, "Spake2pConfirmResult expired at:" + this.f57779d.b());
                    this.f57779d.f(new com.tplink.security.cipher.a(SecEncryptor.fromEncryptionType(this.f68256l.getEncryption()), this.f68253i.c()));
                    return null;
                }
                g.b(1, f68250p, "different confirmV");
                throw new TlaException(-2203);
            }
        } else {
            int errorCode = tslpAuthResponse.getErrorCode();
            String msg = tslpAuthResponse.getMsg();
            if (tslpAuthResponse.getErrorInfo() != null) {
                str = tslpAuthResponse.getErrorInfo().toString();
            }
            TlaException tlaException = new TlaException(errorCode, msg, (Serializable) str);
            g.b(3, f68250p, b.C0382b.N + tlaException.getMessage());
            throw tlaException;
        }
    }

    private void j(Spake2pShareResult spake2pShareResult) {
        Certificate b10 = e.b(this.f68258n);
        Certificate b11 = e.b(xe.a.a(spake2pShareResult.getDacCa()));
        xe.a.f((X509Certificate) b10, (X509Certificate) b11, (X509Certificate) e.b(xe.a.a(spake2pShareResult.getDacIca())), TlaException.ERR_CODE_TLA_SPAKE2P_DAC_AUTH_CERT_ILLEGAL);
        g.b(1, f68250p, "verifyCertificateChain: Succeed!");
        try {
            if (xe.a.g(b11.getPublicKey(), this.f68253i.c(), c.c(this.f68259o), c.c(spake2pShareResult.getDacProof()))) {
                g.b(1, f68250p, "verifyDacProofSignature: Succeed!");
                return;
            }
            throw new TlaException((int) TlaException.ERR_CODE_TLA_SPAKE2P_DAC_AUTH_SIGNATURE_ILLEGAL);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e10) {
            throw new TlaException((int) TlaException.ERR_CODE_TLA_SPAKE2P_DAC_AUTH_SIGNATURE_ILLEGAL, e10);
        }
    }

    public void clear() {
        this.f68253i = null;
        this.f68255k = null;
        this.f68256l = null;
        this.f68254j = null;
        this.f68252h = 0;
    }

    public TslpAuthRequest d(TslpAuthResponse tslpAuthResponse) throws TlaException {
        TlaException e10 = null;
        while (this.f68252h < this.f68251g.size()) {
            try {
                return i(this.f68251g.get(this.f68252h), tslpAuthResponse);
            } catch (TlaException e11) {
                e10 = e11;
                this.f68253i = null;
                this.f68255k = null;
                this.f68256l = null;
                this.f68254j = null;
                this.f68252h++;
            }
        }
        if (e10 == null) {
            e10 = new TlaException(-2203);
        }
        throw e10;
    }
}
