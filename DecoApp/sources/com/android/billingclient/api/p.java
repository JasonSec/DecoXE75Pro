package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.HashSet;
import java.util.List;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private final zzu f18319a;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public zzu f18320a;

        private a() {
        }

        /* synthetic */ a(g1 g1Var) {
        }

        @NonNull
        public p a() {
            return new p(this, (j1) null);
        }

        @NonNull
        public a b(@NonNull List<b> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (b next : list) {
                if (!"play_pass_subs".equals(next.c())) {
                    hashSet.add(next.c());
                }
            }
            if (hashSet.size() <= 1) {
                this.f18320a = zzu.zzj(list);
                return this;
            }
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f18321a;

        /* renamed from: b  reason: collision with root package name */
        private final String f18322b;

        public static class a {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public String f18323a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public String f18324b;

            private a() {
            }

            /* synthetic */ a(h1 h1Var) {
            }

            @NonNull
            public b a() {
                if ("first_party".equals(this.f18324b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                } else if (this.f18323a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                } else if (this.f18324b != null) {
                    return new b(this, (i1) null);
                } else {
                    throw new IllegalArgumentException("Product type must be provided.");
                }
            }

            @NonNull
            public a b(@NonNull String str) {
                this.f18323a = str;
                return this;
            }

            @NonNull
            public a c(@NonNull String str) {
                this.f18324b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, i1 i1Var) {
            this.f18321a = aVar.f18323a;
            this.f18322b = aVar.f18324b;
        }

        @NonNull
        public static a a() {
            return new a((h1) null);
        }

        @NonNull
        public final String b() {
            return this.f18321a;
        }

        @NonNull
        public final String c() {
            return this.f18322b;
        }
    }

    /* synthetic */ p(a aVar, j1 j1Var) {
        this.f18319a = aVar.f18320a;
    }

    @NonNull
    public static a a() {
        return new a((g1) null);
    }

    public final zzu b() {
        return this.f18319a;
    }

    @NonNull
    public final String c() {
        return ((b) this.f18319a.get(0)).c();
    }
}
