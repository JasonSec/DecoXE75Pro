package com.google.mlkit.vision.text.pipeline;

final class g extends b {

    /* renamed from: a  reason: collision with root package name */
    private final String f26804a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26805b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26806c;

    /* synthetic */ g(String str, String str2, String str3, f fVar) {
        this.f26804a = str;
        this.f26805b = str2;
        this.f26806c = str3;
    }

    /* access modifiers changed from: package-private */
    public final String b() {
        return this.f26804a;
    }

    /* access modifiers changed from: package-private */
    public final String c() {
        return this.f26806c;
    }

    /* access modifiers changed from: package-private */
    public final String d() {
        return this.f26805b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f26804a.equals(bVar.b()) && this.f26805b.equals(bVar.d()) && this.f26806c.equals(bVar.c());
        }
    }

    public final int hashCode() {
        return ((((this.f26804a.hashCode() ^ 1000003) * 1000003) ^ this.f26805b.hashCode()) * 1000003) ^ this.f26806c.hashCode();
    }

    public final String toString() {
        String str = this.f26804a;
        String str2 = this.f26805b;
        String str3 = this.f26806c;
        return "VkpTextRecognizerOptions{configLabel=" + str + ", modelDir=" + str2 + ", languageHint=" + str3 + "}";
    }
}
