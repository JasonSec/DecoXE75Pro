package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;

final class e extends s1 {

    /* renamed from: a  reason: collision with root package name */
    private final String f3156a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3157b;

    /* renamed from: c  reason: collision with root package name */
    private final String f3158c;

    /* renamed from: d  reason: collision with root package name */
    private final String f3159d;

    e(String str, String str2, String str3, String str4) {
        if (str != null) {
            this.f3156a = str;
            if (str2 != null) {
                this.f3157b = str2;
                if (str3 != null) {
                    this.f3158c = str3;
                    if (str4 != null) {
                        this.f3159d = str4;
                        return;
                    }
                    throw new NullPointerException("Null cameraId");
                }
                throw new NullPointerException("Null model");
            }
            throw new NullPointerException("Null device");
        }
        throw new NullPointerException("Null brand");
    }

    @NonNull
    public String b() {
        return this.f3156a;
    }

    @NonNull
    public String c() {
        return this.f3159d;
    }

    @NonNull
    public String d() {
        return this.f3157b;
    }

    @NonNull
    public String e() {
        return this.f3158c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.f3156a.equals(s1Var.b()) && this.f3157b.equals(s1Var.d()) && this.f3158c.equals(s1Var.e()) && this.f3159d.equals(s1Var.c());
    }

    public int hashCode() {
        return ((((((this.f3156a.hashCode() ^ 1000003) * 1000003) ^ this.f3157b.hashCode()) * 1000003) ^ this.f3158c.hashCode()) * 1000003) ^ this.f3159d.hashCode();
    }

    public String toString() {
        return "CameraDeviceId{brand=" + this.f3156a + ", device=" + this.f3157b + ", model=" + this.f3158c + ", cameraId=" + this.f3159d + "}";
    }
}
