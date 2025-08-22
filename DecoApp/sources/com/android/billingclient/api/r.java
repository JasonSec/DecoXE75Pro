package com.android.billingclient.api;

import androidx.annotation.NonNull;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final String f18330a;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f18331a;

        private a() {
        }

        /* synthetic */ a(m1 m1Var) {
        }

        @NonNull
        public r a() {
            if (this.f18331a != null) {
                return new r(this, (n1) null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f18331a = str;
            return this;
        }
    }

    /* synthetic */ r(a aVar, n1 n1Var) {
        this.f18330a = aVar.f18331a;
    }

    @NonNull
    public static a a() {
        return new a((m1) null);
    }

    @NonNull
    public final String b() {
        return this.f18330a;
    }
}
