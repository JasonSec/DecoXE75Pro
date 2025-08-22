package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.internal.model.c;

final class a extends c.a {

    /* renamed from: a  reason: collision with root package name */
    private final String f26301a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26302b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26303c;

    a(String str, String str2, String str3) {
        if (str != null) {
            this.f26301a = str;
            if (str2 != null) {
                this.f26302b = str2;
                if (str3 != null) {
                    this.f26303c = str3;
                    return;
                }
                throw new NullPointerException("Null labelsFile");
            }
            throw new NullPointerException("Null modelFile");
        }
        throw new NullPointerException("Null modelType");
    }

    @KeepForSdk
    public String a() {
        return this.f26303c;
    }

    @KeepForSdk
    public String b() {
        return this.f26302b;
    }

    @KeepForSdk
    public String c() {
        return this.f26301a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c.a) {
            c.a aVar = (c.a) obj;
            return this.f26301a.equals(aVar.c()) && this.f26302b.equals(aVar.b()) && this.f26303c.equals(aVar.a());
        }
    }

    public final int hashCode() {
        return ((((this.f26301a.hashCode() ^ 1000003) * 1000003) ^ this.f26302b.hashCode()) * 1000003) ^ this.f26303c.hashCode();
    }

    public final String toString() {
        String str = this.f26301a;
        String str2 = this.f26302b;
        String str3 = this.f26303c;
        return "AutoMLManifest{modelType=" + str + ", modelFile=" + str2 + ", labelsFile=" + str3 + "}";
    }
}
