package com.google.android.datatransport.runtime.backends;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.j;
import java.util.Arrays;

final class a extends g {

    /* renamed from: a  reason: collision with root package name */
    private final Iterable<j> f21092a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f21093b;

    static final class b extends g.a {

        /* renamed from: a  reason: collision with root package name */
        private Iterable<j> f21094a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f21095b;

        b() {
        }

        public g a() {
            String str = "";
            if (this.f21094a == null) {
                str = str + " events";
            }
            if (str.isEmpty()) {
                return new a(this.f21094a, this.f21095b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public g.a b(Iterable<j> iterable) {
            if (iterable != null) {
                this.f21094a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        public g.a c(@Nullable byte[] bArr) {
            this.f21095b = bArr;
            return this;
        }
    }

    private a(Iterable<j> iterable, @Nullable byte[] bArr) {
        this.f21092a = iterable;
        this.f21093b = bArr;
    }

    public Iterable<j> c() {
        return this.f21092a;
    }

    @Nullable
    public byte[] d() {
        return this.f21093b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f21092a.equals(gVar.c())) {
            if (Arrays.equals(this.f21093b, gVar instanceof a ? ((a) gVar).f21093b : gVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f21092a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21093b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f21092a + ", extras=" + Arrays.toString(this.f21093b) + "}";
    }
}
