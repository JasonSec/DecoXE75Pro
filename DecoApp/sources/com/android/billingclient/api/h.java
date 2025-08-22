package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzb;

public final class h {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f18273a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f18274b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f18275a;

        /* renamed from: b  reason: collision with root package name */
        private String f18276b = "";

        private a() {
        }

        /* synthetic */ a(l0 l0Var) {
        }

        @NonNull
        public h a() {
            h hVar = new h();
            hVar.f18273a = this.f18275a;
            hVar.f18274b = this.f18276b;
            return hVar;
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f18276b = str;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f18275a = i10;
            return this;
        }
    }

    @NonNull
    public static a c() {
        return new a((l0) null);
    }

    @NonNull
    public String a() {
        return this.f18274b;
    }

    public int b() {
        return this.f18273a;
    }

    @NonNull
    public String toString() {
        String zzg = zzb.zzg(this.f18273a);
        String str = this.f18274b;
        return "Response Code: " + zzg + ", Debug Message: " + str;
    }
}
