package wo;

import org.bouncycastle.asn1.u1;
import org.bouncycastle.cms.d;
import org.bouncycastle.oer.OERDefinition;

public class a {
    public static final OERDefinition.a A;
    public static final OERDefinition.a B;
    public static final OERDefinition.a C;
    public static final OERDefinition.a D;
    public static final OERDefinition.a E;
    public static final OERDefinition.a F;
    public static final OERDefinition.a G;
    public static final OERDefinition.a H;
    public static final OERDefinition.a I;
    public static final OERDefinition.a J;
    public static final OERDefinition.b K;
    public static final OERDefinition.b L;

    /* renamed from: a  reason: collision with root package name */
    public static final OERDefinition.a f104409a;

    /* renamed from: b  reason: collision with root package name */
    public static final OERDefinition.a f104410b;

    /* renamed from: c  reason: collision with root package name */
    public static final OERDefinition.a f104411c;

    /* renamed from: d  reason: collision with root package name */
    public static final OERDefinition.a f104412d;

    /* renamed from: e  reason: collision with root package name */
    public static final OERDefinition.a f104413e;

    /* renamed from: f  reason: collision with root package name */
    public static final OERDefinition.a f104414f;

    /* renamed from: g  reason: collision with root package name */
    public static final OERDefinition.a f104415g;

    /* renamed from: h  reason: collision with root package name */
    public static final OERDefinition.a f104416h;

    /* renamed from: i  reason: collision with root package name */
    public static final OERDefinition.a f104417i;

    /* renamed from: j  reason: collision with root package name */
    public static final OERDefinition.a f104418j;

    /* renamed from: k  reason: collision with root package name */
    public static final OERDefinition.a f104419k;

    /* renamed from: l  reason: collision with root package name */
    public static final OERDefinition.a f104420l;

    /* renamed from: m  reason: collision with root package name */
    public static final OERDefinition.a f104421m;

    /* renamed from: n  reason: collision with root package name */
    public static final OERDefinition.a f104422n;

    /* renamed from: o  reason: collision with root package name */
    public static final OERDefinition.a f104423o;

    /* renamed from: p  reason: collision with root package name */
    public static final OERDefinition.a f104424p;

    /* renamed from: q  reason: collision with root package name */
    public static final OERDefinition.a f104425q;

    /* renamed from: r  reason: collision with root package name */
    public static final OERDefinition.a f104426r;

    /* renamed from: s  reason: collision with root package name */
    public static final OERDefinition.a f104427s;

    /* renamed from: t  reason: collision with root package name */
    public static final OERDefinition.a f104428t;

    /* renamed from: u  reason: collision with root package name */
    public static final OERDefinition.a f104429u;

    /* renamed from: v  reason: collision with root package name */
    public static final OERDefinition.a f104430v;

    /* renamed from: w  reason: collision with root package name */
    public static final OERDefinition.a f104431w;

    /* renamed from: x  reason: collision with root package name */
    public static final OERDefinition.a f104432x;

    /* renamed from: y  reason: collision with root package name */
    public static final OERDefinition.a f104433y;

    /* renamed from: z  reason: collision with root package name */
    public static final OERDefinition.a f104434z;

    static {
        OERDefinition.a k10 = OERDefinition.k(0, 255);
        f104409a = k10;
        OERDefinition.a d10 = OERDefinition.d(OERDefinition.p(32).h("sha256HashedData"), OERDefinition.h(), OERDefinition.p(48).h("sha384HashedData"), OERDefinition.p(32).h("reserved"));
        f104410b = d10;
        OERDefinition.a aVar = b.f104447g;
        OERDefinition.a aVar2 = b.V;
        OERDefinition.a v10 = OERDefinition.v(aVar.h("cracaId"), aVar2.h("crlSeries"), OERDefinition.h());
        f104411c = v10;
        OERDefinition.a k11 = OERDefinition.k(0, 255);
        f104412d = k11;
        OERDefinition.a v11 = OERDefinition.v(k11.h("id"), OERDefinition.h());
        f104413e = v11;
        OERDefinition.a v12 = OERDefinition.v(k11, OERDefinition.w(v11));
        f104414f = v12;
        OERDefinition.a aVar3 = b.f104451i;
        f104415g = aVar3;
        OERDefinition.a aVar4 = b.D;
        OERDefinition.a d11 = OERDefinition.d(aVar4.h("eciesNistP256"), aVar4.h("eciesBrainpoolP256r1"), OERDefinition.h());
        f104416h = d11;
        OERDefinition.a v13 = OERDefinition.v(aVar3.h("recipientId"), d11.h("encKey"));
        f104417i = v13;
        OERDefinition.a v14 = OERDefinition.v(OERDefinition.p(12).h("nonce"), OERDefinition.r().h("ccmCiphertext"));
        f104418j = v14;
        OERDefinition.a d12 = OERDefinition.d(v14.h("aes128ccm"), OERDefinition.h());
        f104419k = d12;
        OERDefinition.a aVar5 = d10;
        OERDefinition.a v15 = OERDefinition.v(aVar3.h("recipientId"), d12.h("encKey"));
        f104420l = v15;
        OERDefinition.a d13 = OERDefinition.d(aVar3.h("pskRecipInfo"), v15.h("symmRecipInfo"), v13.h("certRecipInfo"), v13.h("signedDataRecipInfo"), v13.h("rekRecipInfo"));
        f104421m = d13;
        OERDefinition.a w10 = OERDefinition.w(d13);
        f104422n = w10;
        OERDefinition.a v16 = OERDefinition.v(w10.h("recipients"), d12.h("ciphertext"));
        f104423o = v16;
        OERDefinition.a c10 = OERDefinition.c(8).c(new u1(new byte[]{0}, 0));
        f104424p = c10;
        OERDefinition.a h10 = OERDefinition.d(b.T, OERDefinition.n(), OERDefinition.h()).h("SubjectPermissions");
        f104425q = h10;
        OERDefinition.a h11 = OERDefinition.d(b.I, b.f104476w, OERDefinition.h()).h("VerificationKeyIndicator");
        f104426r = h11;
        OERDefinition.a h12 = OERDefinition.v(h10, OERDefinition.j(1), OERDefinition.j(0), c10).h("PsidGroupPermissions");
        f104427s = h12;
        OERDefinition.a h13 = OERDefinition.w(h12).h("SequenceOfPsidGroupPermissions");
        f104428t = h13;
        OERDefinition.a h14 = OERDefinition.v(b.f104467q, b.f104471s, OERDefinition.s(b.f104473t), OERDefinition.h()).h("LinkageData");
        f104429u = h14;
        OERDefinition.a h15 = OERDefinition.d(h14, b.f104469r, OERDefinition.q(1, 64).h("binaryId"), OERDefinition.n(), OERDefinition.h()).h("CertificateId");
        f104430v = h15;
        OERDefinition.a h16 = OERDefinition.v(h15.i("id"), aVar.i("cracaId"), aVar2.i("crlSeries"), b.f104465p.i("validityPeriod"), OERDefinition.s(b.f104472s0.i("region"), b.U.i("assuranceLevel"), b.N.i("appPermissions"), h13.i("certIssuePermissions"), h13.i("certRequestPermissions"), OERDefinition.n().i("canRequestRollover"), b.F.i("encryptionKey")), h11.i("verifyKeyIndicator"), OERDefinition.h()).h("ToBeSignedCertificate");
        f104431w = h16;
        OERDefinition.a aVar6 = b.C;
        OERDefinition.a h17 = OERDefinition.d(aVar3, aVar6, OERDefinition.h(), aVar3).h("IssuerIdentifier");
        f104432x = h17;
        OERDefinition.a h18 = OERDefinition.g(OERDefinition.e("explicit"), OERDefinition.e("implicit"), OERDefinition.h()).h("CertificateType");
        f104433y = h18;
        OERDefinition.a aVar7 = b.f104437b;
        OERDefinition.a aVar8 = b.A;
        OERDefinition.a h19 = OERDefinition.v(aVar7, h18, h17, h16, OERDefinition.s(aVar8)).h("CertificateBase");
        f104434z = h19;
        OERDefinition.a h20 = h19.b().h("Certificate(CertificateBase)");
        A = h20;
        OERDefinition.a w11 = OERDefinition.w(h20);
        B = w11;
        OERDefinition.a aVar9 = h16;
        OERDefinition.a aVar10 = b.f104461n;
        OERDefinition.a v17 = OERDefinition.v(b.J.h("psid"), OERDefinition.s(aVar10.h("generationTime"), aVar10.h("expiryTime"), b.f104456k0.h("generationLocation"), aVar.h("p2pcdLearningRequest"), v10.h("missingCrlIdentifier"), b.H.h("encryptionKey")), OERDefinition.h(), OERDefinition.s(b.f104449h.h("inlineP2pcdRequest"), h20.h("requestedCertificate"), k10.h("pduFunctionalType"), v12.h("contributedExtensions")));
        C = v17;
        OERDefinition.a d14 = OERDefinition.d(aVar3.h(d.f21843b), w11, OERDefinition.n().h("self"), OERDefinition.h());
        D = d14;
        OERDefinition.c cVar = new OERDefinition.c(OERDefinition.BaseType.SEQ);
        E = cVar;
        OERDefinition.a v18 = OERDefinition.v(aVar6.h("hashId"), cVar.h("tbsData"), d14.h("signer"), aVar8.h("signature"));
        F = v18;
        OERDefinition.a d15 = OERDefinition.d(OERDefinition.r().h("unsecuredData"), v18.h("signedData"), v16.h("encryptedData"), OERDefinition.r().h("signedCertificateRequest"), OERDefinition.h());
        G = d15;
        OERDefinition.a aVar11 = aVar7;
        H = OERDefinition.v(aVar11.h("protocolVersion"), d15.h("content"));
        OERDefinition.a v19 = OERDefinition.v(aVar11.h("protocolVersion"), d15.h("content"));
        I = v19;
        OERDefinition.a v20 = OERDefinition.v(OERDefinition.s(v19.h("data"), aVar5.h("extDataHash")), OERDefinition.h());
        J = v20;
        K = h20.a();
        L = aVar9.a();
        cVar.p(v20.h("payload"), v17.h("headerInfo"));
    }
}
