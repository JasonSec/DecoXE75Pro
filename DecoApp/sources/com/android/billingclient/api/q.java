package com.android.billingclient.api;

import androidx.annotation.NonNull;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final String f18327a;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f18328a;

        private a() {
        }

        /* synthetic */ a(k1 k1Var) {
        }

        @NonNull
        public q a() {
            if (this.f18328a != null) {
                return new q(this, (l1) null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f18328a = str;
            return this;
        }
    }

    /* synthetic */ q(a aVar, l1 l1Var) {
        this.f18327a = aVar.f18328a;
    }

    @NonNull
    public static a a() {
        return new a((k1) null);
    }

    @NonNull
    public final String b() {
        return this.f18327a;
    }
}
