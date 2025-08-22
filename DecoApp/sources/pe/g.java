package pe;

import android.util.Pair;
import com.tplink.tdp.codec.c;
import com.tplink.tdp.packet.b;
import java.net.InetSocketAddress;
import pe.i;

public class g<T extends i> {

    /* renamed from: a  reason: collision with root package name */
    private final byte f67807a;

    /* renamed from: b  reason: collision with root package name */
    private final short f67808b;

    /* renamed from: c  reason: collision with root package name */
    private final byte f67809c;

    /* renamed from: d  reason: collision with root package name */
    private final InetSocketAddress f67810d;

    /* renamed from: e  reason: collision with root package name */
    private final c<T> f67811e;

    public g(byte b10, short s10, byte b11, c<T> cVar) {
        this(b10, s10, b11, "255.255.255.255", cVar);
    }

    public g(byte b10, short s10, byte b11, String str, int i10, c<T> cVar) {
        this.f67807a = b10;
        this.f67808b = s10;
        this.f67809c = b11;
        this.f67810d = new InetSocketAddress(str, i10);
        this.f67811e = cVar;
    }

    public g(byte b10, short s10, byte b11, String str, c<T> cVar) {
        this(b10, s10, b11, str, h.f67816e, cVar);
    }

    public g(c<T> cVar) {
        this("255.255.255.255", cVar);
    }

    public g(String str, c<T> cVar) {
        this((byte) 2, 1, (byte) 0, str, cVar);
    }

    public T a(byte[] bArr) {
        c<T> cVar = this.f67811e;
        if (cVar == null) {
            return null;
        }
        return cVar.decode(this, bArr);
    }

    public Pair<String, byte[]> b(boolean z10) {
        int i10 = z10 ? 16 : 32;
        byte b10 = this.f67807a;
        short s10 = this.f67808b;
        byte b11 = (byte) (i10 | 1);
        c<T> cVar = this.f67811e;
        b bVar = new b(b10, s10, b11, cVar == null ? null : cVar.encode(this), this.f67809c);
        return new Pair<>(String.valueOf(bVar.k()) + this.f67807a, bVar.e());
    }

    public InetSocketAddress c() {
        return this.f67810d;
    }
}
