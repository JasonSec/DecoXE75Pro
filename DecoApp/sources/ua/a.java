package ua;

import chip.devicecontroller.KeypairDelegate;
import com.tplink.apps.network.matter.utils.b;
import java.security.PublicKey;
import java.security.Signature;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lua/a;", "Lchip/devicecontroller/KeypairDelegate;", "Lkotlin/d1;", "generatePrivateKey", "", "createCertificateSigningRequest", "getPublicKey", "messages", "ecdsaSignMessage", "", "a", "Ljava/lang/String;", "TAG", "<init>", "()V", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class a implements KeypairDelegate {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f52081a = n0.d(a.class).t();

    @NotNull
    public byte[] createCertificateSigningRequest() {
        return new byte[0];
    }

    @NotNull
    public byte[] ecdsaSignMessage(@Nullable byte[] bArr) {
        td.a.l(this.f52081a, "app noc ecdsaSignMessage enter");
        if (bArr != null) {
            Signature instance = Signature.getInstance("SHA256withECDSA");
            instance.initSign(b.a.f44633a.a());
            instance.update(bArr);
            byte[] sign = instance.sign();
            f0.o(sign, "signature.sign()");
            return sign;
        }
        td.a.l(this.f52081a, "app noc ecdsaSignMessage:empty");
        return new byte[0];
    }

    public void generatePrivateKey() {
    }

    @NotNull
    public byte[] getPublicKey() {
        td.a.l(this.f52081a, "get appNode publicKey");
        PublicKey b10 = b.a.f44633a.b();
        if (b10 != null) {
            byte[] d10 = b.f44625a.d(b10);
            f0.m(d10);
            return d10;
        }
        td.a.l(this.f52081a, "get appNode publicKey:appNode:empty");
        return new byte[0];
    }
}
