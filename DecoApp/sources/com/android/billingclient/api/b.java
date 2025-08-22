package com.android.billingclient.api;

import androidx.annotation.NonNull;

public final class b {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f18213a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f18214a;

        private a() {
        }

        /* synthetic */ a(u uVar) {
        }

        @NonNull
        public b a() {
            String str = this.f18214a;
            if (str != null) {
                b bVar = new b((t0) null);
                bVar.f18213a = str;
                return bVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f18214a = str;
            return this;
        }
    }

    private b() {
    }

    /* synthetic */ b(t0 t0Var) {
    }

    @NonNull
    public static a b() {
        return new a((u) null);
    }

    @NonNull
    public String a() {
        return this.f18213a;
    }
}
