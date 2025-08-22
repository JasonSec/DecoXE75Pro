package okhttp3.internal.http2;

import okhttp3.internal.c;
import okhttp3.u;
import okio.ByteString;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static final ByteString f93716d = ByteString.encodeUtf8(":");

    /* renamed from: e  reason: collision with root package name */
    public static final String f93717e = ":status";

    /* renamed from: f  reason: collision with root package name */
    public static final String f93718f = ":method";

    /* renamed from: g  reason: collision with root package name */
    public static final String f93719g = ":path";

    /* renamed from: h  reason: collision with root package name */
    public static final String f93720h = ":scheme";

    /* renamed from: i  reason: collision with root package name */
    public static final String f93721i = ":authority";

    /* renamed from: j  reason: collision with root package name */
    public static final ByteString f93722j = ByteString.encodeUtf8(f93717e);

    /* renamed from: k  reason: collision with root package name */
    public static final ByteString f93723k = ByteString.encodeUtf8(f93718f);

    /* renamed from: l  reason: collision with root package name */
    public static final ByteString f93724l = ByteString.encodeUtf8(f93719g);

    /* renamed from: m  reason: collision with root package name */
    public static final ByteString f93725m = ByteString.encodeUtf8(f93720h);

    /* renamed from: n  reason: collision with root package name */
    public static final ByteString f93726n = ByteString.encodeUtf8(f93721i);

    /* renamed from: a  reason: collision with root package name */
    public final ByteString f93727a;

    /* renamed from: b  reason: collision with root package name */
    public final ByteString f93728b;

    /* renamed from: c  reason: collision with root package name */
    final int f93729c;

    /* renamed from: okhttp3.internal.http2.a$a  reason: collision with other inner class name */
    interface C0594a {
        void a(u uVar);
    }

    public a(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public a(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public a(ByteString byteString, ByteString byteString2) {
        this.f93727a = byteString;
        this.f93728b = byteString2;
        this.f93729c = byteString.size() + 32 + byteString2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f93727a.equals(aVar.f93727a) && this.f93728b.equals(aVar.f93728b);
    }

    public int hashCode() {
        return ((527 + this.f93727a.hashCode()) * 31) + this.f93728b.hashCode();
    }

    public String toString() {
        return c.s("%s: %s", this.f93727a.utf8(), this.f93728b.utf8());
    }
}
