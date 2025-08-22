package androidx.camera.core.impl;

import androidx.annotation.NonNull;

final class f extends w0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f4216a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4217b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4218c;

    f(String str, String str2, int i10) {
        if (str != null) {
            this.f4216a = str;
            if (str2 != null) {
                this.f4217b = str2;
                this.f4218c = i10;
                return;
            }
            throw new NullPointerException("Null model");
        }
        throw new NullPointerException("Null manufacturer");
    }

    @NonNull
    public String c() {
        return this.f4216a;
    }

    @NonNull
    public String d() {
        return this.f4217b;
    }

    public int e() {
        return this.f4218c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f4216a.equals(w0Var.c()) && this.f4217b.equals(w0Var.d()) && this.f4218c == w0Var.e();
    }

    public int hashCode() {
        return ((((this.f4216a.hashCode() ^ 1000003) * 1000003) ^ this.f4217b.hashCode()) * 1000003) ^ this.f4218c;
    }

    public String toString() {
        return "DeviceProperties{manufacturer=" + this.f4216a + ", model=" + this.f4217b + ", sdkVersion=" + this.f4218c + "}";
    }
}
