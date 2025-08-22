package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.c;
import okio.d;

public final class s extends c0 {

    /* renamed from: c  reason: collision with root package name */
    private static final x f94138c = x.c("application/x-www-form-urlencoded");

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f94139a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f94140b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f94141a;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f94142b;

        /* renamed from: c  reason: collision with root package name */
        private final Charset f94143c;

        public a() {
            this((Charset) null);
        }

        public a(Charset charset) {
            this.f94141a = new ArrayList();
            this.f94142b = new ArrayList();
            this.f94143c = charset;
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f94141a.add(v.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f94143c));
                this.f94142b.add(v.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f94143c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f94141a.add(v.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f94143c));
                this.f94142b.add(v.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f94143c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public s c() {
            return new s(this.f94141a, this.f94142b);
        }
    }

    s(List<String> list, List<String> list2) {
        this.f94139a = c.u(list);
        this.f94140b = c.u(list2);
    }

    private long n(@Nullable d dVar, boolean z10) {
        okio.c cVar = z10 ? new okio.c() : dVar.buffer();
        int size = this.f94139a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                cVar.writeByte(38);
            }
            cVar.M0(this.f94139a.get(i10));
            cVar.writeByte(61);
            cVar.M0(this.f94140b.get(i10));
        }
        if (!z10) {
            return 0;
        }
        long x12 = cVar.x1();
        cVar.a();
        return x12;
    }

    public long a() {
        return n((d) null, true);
    }

    public x b() {
        return f94138c;
    }

    public void h(d dVar) throws IOException {
        n(dVar, false);
    }

    public String i(int i10) {
        return this.f94139a.get(i10);
    }

    public String j(int i10) {
        return this.f94140b.get(i10);
    }

    public String k(int i10) {
        return v.A(i(i10), true);
    }

    public int l() {
        return this.f94139a.size();
    }

    public String m(int i10) {
        return v.A(j(i10), true);
    }
}
