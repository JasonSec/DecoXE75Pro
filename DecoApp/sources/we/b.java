package we;

import com.tplink.security.spake2p.cipher.a;
import com.tplink.security.spake2p.cipher.c;
import com.tplink.security.spake2p.cipher.d;
import com.tplink.security.spake2p.cipher.e;
import com.tplink.security.spake2p.cipher.f;
import com.tplink.security.spake2p.cipher.h;
import com.tplink.security.spake2p.cipher.i;
import com.tplink.security.spake2p.cipher.j;
import com.tplink.security.spake2p.cipher.l;
import com.tplink.security.spake2p.cipher.m;
import com.tplink.security.spake2p.cipher.n;
import com.tplink.security.spake2p.cipher.o;
import com.tplink.tls.codec.spake2p.Spake2pCipherSuiteType;
import org.bouncycastle.crypto.s;

public class b implements l {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f68260a;

    /* renamed from: b  reason: collision with root package name */
    private final a f68261b;

    /* renamed from: c  reason: collision with root package name */
    private final m f68262c;

    /* renamed from: d  reason: collision with root package name */
    private final n f68263d;

    /* renamed from: e  reason: collision with root package name */
    private final o f68264e;

    public b(byte[] bArr, int i10) {
        a aVar;
        Spake2pCipherSuiteType typeOf = Spake2pCipherSuiteType.typeOf(i10);
        if (typeOf != null) {
            if (1 == typeOf.getType() || 2 == typeOf.getType() || 8 == typeOf.getType() || 9 == typeOf.getType()) {
                aVar = new d();
            } else if (3 == typeOf.getType() || 4 == typeOf.getType()) {
                aVar = new e();
            } else if (5 == typeOf.getType()) {
                aVar = new f();
            } else if (6 == typeOf.getType()) {
                aVar = new com.tplink.security.spake2p.cipher.b();
            } else if (7 == typeOf.getType()) {
                aVar = new c();
            } else {
                throw new UnsupportedOperationException(String.valueOf(i10));
            }
            this.f68261b = aVar;
            h hVar = new h(typeOf.getHashName());
            this.f68262c = hVar;
            this.f68263d = new i(typeOf.getKdfName(), typeOf.getKdfHashName());
            this.f68264e = new j(typeOf.getMacName(), typeOf.getMacCipherName());
            s a10 = hVar.a();
            a10.update(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[a10.e()];
            a10.doFinal(bArr2, 0);
            this.f68260a = bArr2;
            return;
        }
        throw new UnsupportedOperationException(String.valueOf(i10));
    }

    public m a() {
        return this.f68262c;
    }

    public o b() {
        return this.f68264e;
    }

    public a c() {
        return this.f68261b;
    }

    public n d() {
        return this.f68263d;
    }

    public byte[] getContext() {
        return this.f68260a;
    }
}
