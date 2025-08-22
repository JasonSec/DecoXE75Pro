package com.tplink.apps.network.matter.utils;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.jcajce.provider.asymmetric.ec.f;
import org.bouncycastle.jcajce.provider.asymmetric.ec.g;
import org.bouncycastle.jce.j;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.x509.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001e\u000fB\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00168\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/network/matter/utils/b;", "", "", "entryKey", "Ljava/security/KeyPair;", "c", "keyPair", "Lkotlin/d1;", "e", "", "value", "f", "Ljava/security/PublicKey;", "publicKey", "d", "b", "Ljava/lang/String;", "TAG", "ANDROID_KEY_STORE", "KEY_MATTER_ICAC", "KEY_MATTER_APP_NODE", "KEY_ALGORITHMS_EC", "", "g", "I", "PUBLIC_KEY_PREFIX", "h", "ECC_LENGTH", "<init>", "()V", "a", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f44625a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f44626b = "NewMatterKeyPair";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f44627c = "AndroidKeyStore";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f44628d = "matter_icac_release";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f44629e = "matter_app_node_release";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f44630f = "EC";

    /* renamed from: g  reason: collision with root package name */
    private static final int f44631g = 4;

    /* renamed from: h  reason: collision with root package name */
    private static final int f44632h = 256;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/network/matter/utils/b$a;", "", "Ljava/security/PublicKey;", "b", "Ljava/security/PrivateKey;", "a", "Ljava/security/KeyPair;", "c", "Ljava/security/KeyPair;", "keyPair", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f44633a = new a();
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private static KeyPair f44634b;

        private a() {
        }

        @Nullable
        public final PrivateKey a() {
            KeyPair c10 = c();
            if (c10 != null) {
                return c10.getPrivate();
            }
            return null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
            r3 = r0.getPublic();
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.security.PublicKey b() {
            /*
                r4 = this;
                java.security.KeyPair r0 = r4.c()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getPublicKey app node format:"
                r1.append(r2)
                r2 = 0
                if (r0 == 0) goto L_0x001c
                java.security.PublicKey r3 = r0.getPublic()
                if (r3 == 0) goto L_0x001c
                java.lang.String r3 = r3.getFormat()
                goto L_0x001d
            L_0x001c:
                r3 = r2
            L_0x001d:
                r1.append(r3)
                java.lang.String r3 = " al:"
                r1.append(r3)
                if (r0 == 0) goto L_0x0032
                java.security.PublicKey r3 = r0.getPublic()
                if (r3 == 0) goto L_0x0032
                java.lang.String r3 = r3.getAlgorithm()
                goto L_0x0033
            L_0x0032:
                r3 = r2
            L_0x0033:
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                java.lang.String r3 = "NewMatterKeyPair"
                td.a.l(r3, r1)
                if (r0 == 0) goto L_0x0045
                java.security.PublicKey r2 = r0.getPublic()
            L_0x0045:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.matter.utils.b.a.b():java.security.PublicKey");
        }

        @Nullable
        public final KeyPair c() {
            try {
                if (f44634b != null) {
                    td.a.l(b.f44626b, "app node:loadOrGenerateKeyPair load from memory");
                    return f44634b;
                }
                b bVar = b.f44625a;
                KeyPair a10 = bVar.c(b.f44629e);
                f44634b = a10;
                if (a10 != null) {
                    td.a.l(b.f44626b, "app node:loadOrGenerateKeyPair load from data store");
                    return f44634b;
                }
                g.a aVar = new g.a();
                aVar.initialize(256, new SecureRandom());
                KeyPair generateKeyPair = aVar.generateKeyPair();
                f44634b = generateKeyPair;
                bVar.e(b.f44629e, generateKeyPair);
                td.a.l(b.f44626b, "app node: loadOrGenerateKeyPair generate keypair");
                return f44634b;
            } catch (Exception e10) {
                td.a.g(b.f44626b, "app node: loadOrGenerateKeyPair fail: " + e10);
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/network/matter/utils/b$b;", "", "Ljava/security/PublicKey;", "b", "Ljava/security/PrivateKey;", "a", "Ljava/security/KeyPair;", "c", "Ljava/security/KeyPair;", "keyPair", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.network.matter.utils.b$b  reason: collision with other inner class name */
    public static final class C0380b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0380b f44635a = new C0380b();
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private static KeyPair f44636b;

        private C0380b() {
        }

        @Nullable
        public final PrivateKey a() {
            KeyPair c10 = c();
            if (c10 != null) {
                return c10.getPrivate();
            }
            return null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
            r3 = r0.getPublic();
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.security.PublicKey b() {
            /*
                r4 = this;
                java.security.KeyPair r0 = r4.c()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getPublicKey icac node format:"
                r1.append(r2)
                r2 = 0
                if (r0 == 0) goto L_0x001c
                java.security.PublicKey r3 = r0.getPublic()
                if (r3 == 0) goto L_0x001c
                java.lang.String r3 = r3.getFormat()
                goto L_0x001d
            L_0x001c:
                r3 = r2
            L_0x001d:
                r1.append(r3)
                java.lang.String r3 = " al:"
                r1.append(r3)
                if (r0 == 0) goto L_0x0032
                java.security.PublicKey r3 = r0.getPublic()
                if (r3 == 0) goto L_0x0032
                java.lang.String r3 = r3.getAlgorithm()
                goto L_0x0033
            L_0x0032:
                r3 = r2
            L_0x0033:
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                java.lang.String r3 = "NewMatterKeyPair"
                td.a.l(r3, r1)
                if (r0 == 0) goto L_0x0045
                java.security.PublicKey r2 = r0.getPublic()
            L_0x0045:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.matter.utils.b.C0380b.b():java.security.PublicKey");
        }

        @Nullable
        public final KeyPair c() {
            try {
                if (f44636b != null) {
                    td.a.l(b.f44626b, "icac node:loadOrGenerateKeyPair load from memory");
                    return f44636b;
                }
                b bVar = b.f44625a;
                KeyPair a10 = bVar.c(b.f44628d);
                f44636b = a10;
                if (a10 != null) {
                    td.a.l(b.f44626b, "icac node:loadOrGenerateKeyPair load from data store");
                    return f44636b;
                }
                g.a aVar = new g.a();
                aVar.initialize(256, new SecureRandom());
                KeyPair generateKeyPair = aVar.generateKeyPair();
                f44636b = generateKeyPair;
                bVar.e(b.f44628d, generateKeyPair);
                td.a.l(b.f44626b, "icac: loadOrGenerateKeyPair generate keypair");
                return f44636b;
            } catch (Exception e10) {
                td.a.g(b.f44626b, "icac:loadOrGenerateKeyPair fail: " + e10);
                return null;
            }
        }
    }

    private b() {
    }

    /* access modifiers changed from: private */
    public final KeyPair c(String str) {
        try {
            KeyStore instance = KeyStore.getInstance(f44627c);
            f0.o(instance, "getInstance(ANDROID_KEY_STORE)");
            instance.load((KeyStore.LoadStoreParameter) null);
            if (instance.getEntry(str, (KeyStore.ProtectionParameter) null) == null) {
                return null;
            }
            KeyStore.Entry entry = instance.getEntry(str, (KeyStore.ProtectionParameter) null);
            f0.n(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
            PublicKey publicKey = privateKeyEntry.getCertificate().getPublicKey();
            f0.o(publicKey, "privateKeyEntry.certificate.publicKey");
            td.a.l(f44626b, "loadFromKeyStore private key: " + xd.a.f(privateKeyEntry.getPrivateKey().getEncoded()));
            return new KeyPair(publicKey, privateKeyEntry.getPrivateKey());
        } catch (Throwable unused) {
            td.a.g(f44626b, "loadFromKeyStore fail: " + str + " \n %t");
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final void e(String str, KeyPair keyPair) {
        if (keyPair != null) {
            try {
                PrivateKey privateKey = keyPair.getPrivate();
                if (privateKey != null) {
                    z zVar = new z();
                    zVar.y(keyPair.getPublic());
                    zVar.A("SHA256withECDSA");
                    zVar.z(BigInteger.ONE);
                    j jVar = new j("CN=" + str);
                    zVar.u(jVar);
                    zVar.C(jVar);
                    zVar.x(new Date());
                    Calendar instance = Calendar.getInstance();
                    f0.o(instance, "getInstance()");
                    instance.add(5, 36500);
                    zVar.w(instance.getTime());
                    zVar.y(keyPair.getPublic());
                    X509Certificate h10 = zVar.h(privateKey);
                    f0.o(h10, "cerGenerator.generate(privateKey)");
                    new BouncyCastleProvider().addKeyInfoConverter(r.U8, new f.a());
                    td.a.e(f44626b, "generate cer public key: " + xd.a.f(h10.getPublicKey().getEncoded()));
                    td.a.e(f44626b, "generate keypair public key: " + xd.a.f(keyPair.getPublic().getEncoded()));
                    KeyStore.PrivateKeyEntry privateKeyEntry = new KeyStore.PrivateKeyEntry(privateKey, new Certificate[]{h10});
                    KeyStore instance2 = KeyStore.getInstance(f44627c);
                    f0.o(instance2, "getInstance(ANDROID_KEY_STORE)");
                    instance2.load((KeyStore.LoadStoreParameter) null);
                    instance2.setEntry(str, privateKeyEntry, (KeyStore.ProtectionParameter) null);
                }
            } catch (Throwable th2) {
                td.a.g(f44626b, "saveToAndroidKeyStore: " + th2);
            }
        }
    }

    private final byte[] f(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        while (i11 < bArr.length && bArr[i11] == 0) {
            i11++;
        }
        byte[] bArr2 = new byte[(bArr.length - i11)];
        while (i11 < bArr.length) {
            bArr2[i10] = bArr[i11];
            i10++;
            i11++;
        }
        return bArr2;
    }

    @Nullable
    public final byte[] d(@NotNull PublicKey publicKey) {
        f0.p(publicKey, "publicKey");
        if (publicKey instanceof ECPublicKey) {
            ECPoint w10 = ((ECPublicKey) publicKey).getW();
            byte[] byteArray = w10.getAffineX().toByteArray();
            f0.o(byteArray, "w.affineX.toByteArray()");
            byte[] f10 = f(byteArray);
            byte[] byteArray2 = w10.getAffineY().toByteArray();
            f0.o(byteArray2, "w.affineY.toByteArray()");
            byte[] f11 = f(byteArray2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(4);
                byteArrayOutputStream.write(f10);
                byteArrayOutputStream.write(f11);
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                td.a.g(f44626b, "publicKeyEncodeUncompressedForm: " + th2 + ' ');
            } finally {
                byteArrayOutputStream.close();
            }
        }
        return null;
    }
}
