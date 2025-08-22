package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.r;
import java.util.Arrays;

final class d extends r {

    /* renamed from: a  reason: collision with root package name */
    private final String f21128a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f21129b;

    /* renamed from: c  reason: collision with root package name */
    private final Priority f21130c;

    static final class b extends r.a {

        /* renamed from: a  reason: collision with root package name */
        private String f21131a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f21132b;

        /* renamed from: c  reason: collision with root package name */
        private Priority f21133c;

        b() {
        }

        public r a() {
            String str = "";
            if (this.f21131a == null) {
                str = str + " backendName";
            }
            if (this.f21133c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f21131a, this.f21132b, this.f21133c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public r.a b(String str) {
            if (str != null) {
                this.f21131a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        public r.a c(@Nullable byte[] bArr) {
            this.f21132b = bArr;
            return this;
        }

        public r.a d(Priority priority) {
            if (priority != null) {
                this.f21133c = priority;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    private d(String str, @Nullable byte[] bArr, Priority priority) {
        this.f21128a = str;
        this.f21129b = bArr;
        this.f21130c = priority;
    }

    public String b() {
        return this.f21128a;
    }

    @Nullable
    public byte[] c() {
        return this.f21129b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Priority d() {
        return this.f21130c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f21128a.equals(rVar.b())) {
            if (Arrays.equals(this.f21129b, rVar instanceof d ? ((d) rVar).f21129b : rVar.c()) && this.f21130c.equals(rVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f21128a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21129b)) * 1000003) ^ this.f21130c.hashCode();
    }
}
