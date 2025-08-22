package com.tplink.apps.data.tss.model;

import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0014J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/tss/model/EccKeyPairBean;", "", "publicKey", "Ljava/security/interfaces/ECPublicKey;", "privateKey", "Ljava/security/interfaces/ECPrivateKey;", "(Ljava/security/interfaces/ECPublicKey;Ljava/security/interfaces/ECPrivateKey;)V", "getPrivateKey", "()Ljava/security/interfaces/ECPrivateKey;", "getPublicKey", "()Ljava/security/interfaces/ECPublicKey;", "component1", "component2", "copy", "equals", "", "other", "getPrivateKeyBytes", "", "getPrivateKeyString", "", "getPublicKeyBytes", "getPublicKeyString", "hashCode", "", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EccKeyPairBean {
    @Nullable
    private final ECPrivateKey privateKey;
    @Nullable
    private final ECPublicKey publicKey;

    public EccKeyPairBean(@Nullable ECPublicKey eCPublicKey, @Nullable ECPrivateKey eCPrivateKey) {
        this.publicKey = eCPublicKey;
        this.privateKey = eCPrivateKey;
    }

    public static /* synthetic */ EccKeyPairBean copy$default(EccKeyPairBean eccKeyPairBean, ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eCPublicKey = eccKeyPairBean.publicKey;
        }
        if ((i10 & 2) != 0) {
            eCPrivateKey = eccKeyPairBean.privateKey;
        }
        return eccKeyPairBean.copy(eCPublicKey, eCPrivateKey);
    }

    @Nullable
    public final ECPublicKey component1() {
        return this.publicKey;
    }

    @Nullable
    public final ECPrivateKey component2() {
        return this.privateKey;
    }

    @NotNull
    public final EccKeyPairBean copy(@Nullable ECPublicKey eCPublicKey, @Nullable ECPrivateKey eCPrivateKey) {
        return new EccKeyPairBean(eCPublicKey, eCPrivateKey);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EccKeyPairBean)) {
            return false;
        }
        EccKeyPairBean eccKeyPairBean = (EccKeyPairBean) obj;
        return f0.g(this.publicKey, eccKeyPairBean.publicKey) && f0.g(this.privateKey, eccKeyPairBean.privateKey);
    }

    @Nullable
    public final ECPrivateKey getPrivateKey() {
        return this.privateKey;
    }

    @NotNull
    public final byte[] getPrivateKeyBytes() {
        ECPrivateKey eCPrivateKey = this.privateKey;
        byte[] encoded = eCPrivateKey != null ? eCPrivateKey.getEncoded() : null;
        if (encoded != null) {
            return encoded;
        }
        byte[] bytes = "".getBytes(d.f92868b);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getEncoded();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getPrivateKeyString() {
        /*
            r3 = this;
            java.security.interfaces.ECPrivateKey r0 = r3.privateKey
            if (r0 == 0) goto L_0x0012
            byte[] r0 = r0.getEncoded()
            if (r0 == 0) goto L_0x0012
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = kotlin.text.d.f92868b
            r1.<init>(r0, r2)
            goto L_0x0014
        L_0x0012:
            java.lang.String r1 = ""
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.EccKeyPairBean.getPrivateKeyString():java.lang.String");
    }

    @Nullable
    public final ECPublicKey getPublicKey() {
        return this.publicKey;
    }

    @NotNull
    public final byte[] getPublicKeyBytes() {
        ECPublicKey eCPublicKey = this.publicKey;
        byte[] encoded = eCPublicKey != null ? eCPublicKey.getEncoded() : null;
        if (encoded != null) {
            return encoded;
        }
        byte[] bytes = "".getBytes(d.f92868b);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getEncoded();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getPublicKeyString() {
        /*
            r3 = this;
            java.security.interfaces.ECPublicKey r0 = r3.publicKey
            if (r0 == 0) goto L_0x0012
            byte[] r0 = r0.getEncoded()
            if (r0 == 0) goto L_0x0012
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = kotlin.text.d.f92868b
            r1.<init>(r0, r2)
            goto L_0x0014
        L_0x0012:
            java.lang.String r1 = ""
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.EccKeyPairBean.getPublicKeyString():java.lang.String");
    }

    public int hashCode() {
        ECPublicKey eCPublicKey = this.publicKey;
        int i10 = 0;
        int hashCode = (eCPublicKey == null ? 0 : eCPublicKey.hashCode()) * 31;
        ECPrivateKey eCPrivateKey = this.privateKey;
        if (eCPrivateKey != null) {
            i10 = eCPrivateKey.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "EccKeyPairBean(publicKey=" + this.publicKey + ", privateKey=" + this.privateKey + ')';
    }
}
