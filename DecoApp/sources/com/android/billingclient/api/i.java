package com.android.billingclient.api;

import androidx.annotation.NonNull;

public final class i {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f18281a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f18282a;

        private a() {
        }

        /* synthetic */ a(n0 n0Var) {
        }

        @NonNull
        public i a() {
            String str = this.f18282a;
            if (str != null) {
                i iVar = new i((o0) null);
                iVar.f18281a = str;
                return iVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f18282a = str;
            return this;
        }
    }

    private i() {
    }

    /* synthetic */ i(o0 o0Var) {
    }

    @NonNull
    public static a b() {
        return new a((n0) null);
    }

    @NonNull
    public String a() {
        return this.f18281a;
    }
}
