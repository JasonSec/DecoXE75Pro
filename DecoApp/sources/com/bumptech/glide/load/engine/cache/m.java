package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.core.util.q;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.j;
import com.bumptech.glide.util.n;
import com.bumptech.glide.util.pool.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final j<c, String> f18880a = new j<>(1000);

    /* renamed from: b  reason: collision with root package name */
    private final q.a<b> f18881b = com.bumptech.glide.util.pool.a.e(10, new a());

    class a implements a.d<b> {
        a() {
        }

        /* renamed from: a */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private static final class b implements a.f {

        /* renamed from: a  reason: collision with root package name */
        final MessageDigest f18883a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.util.pool.c f18884b = com.bumptech.glide.util.pool.c.a();

        b(MessageDigest messageDigest) {
            this.f18883a = messageDigest;
        }

        @NonNull
        public com.bumptech.glide.util.pool.c e() {
            return this.f18884b;
        }
    }

    private String a(c cVar) {
        b bVar = (b) com.bumptech.glide.util.m.d(this.f18881b.acquire());
        try {
            cVar.b(bVar.f18883a);
            return n.z(bVar.f18883a.digest());
        } finally {
            this.f18881b.a(bVar);
        }
    }

    public String b(c cVar) {
        String j10;
        synchronized (this.f18880a) {
            j10 = this.f18880a.j(cVar);
        }
        if (j10 == null) {
            j10 = a(cVar);
        }
        synchronized (this.f18880a) {
            this.f18880a.n(cVar, j10);
        }
        return j10;
    }
}
