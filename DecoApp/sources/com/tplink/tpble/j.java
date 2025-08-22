package com.tplink.tpble;

import android.app.Application;

class j {

    /* renamed from: a  reason: collision with root package name */
    private Application f58172a;

    private static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final j f58173a = new j();

        private a() {
        }
    }

    j() {
    }

    public static j b() {
        return a.f58173a;
    }

    /* access modifiers changed from: package-private */
    public Application a() {
        return this.f58172a;
    }

    /* access modifiers changed from: package-private */
    public void c(Application application) {
        this.f58172a = application;
    }
}
