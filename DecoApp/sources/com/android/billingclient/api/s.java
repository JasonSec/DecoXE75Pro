package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class s {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f18334a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List f18335b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f18336a;

        /* renamed from: b  reason: collision with root package name */
        private List f18337b;

        private a() {
        }

        /* synthetic */ a(o1 o1Var) {
        }

        @NonNull
        public s a() {
            String str = this.f18336a;
            if (str == null) {
                throw new IllegalArgumentException("SKU type must be set");
            } else if (this.f18337b != null) {
                s sVar = new s();
                sVar.f18334a = str;
                sVar.f18335b = this.f18337b;
                return sVar;
            } else {
                throw new IllegalArgumentException("SKU list must be set");
            }
        }

        @NonNull
        public a b(@NonNull List<String> list) {
            this.f18337b = new ArrayList(list);
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            this.f18336a = str;
            return this;
        }
    }

    @NonNull
    public static a c() {
        return new a((o1) null);
    }

    @NonNull
    public String a() {
        return this.f18334a;
    }

    @NonNull
    public List<String> b() {
        return this.f18335b;
    }
}
