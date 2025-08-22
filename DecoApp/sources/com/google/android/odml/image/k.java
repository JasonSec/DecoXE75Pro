package com.google.android.odml.image;

final class k extends e {

    /* renamed from: a  reason: collision with root package name */
    private final int f25823a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25824b;

    /* synthetic */ k(int i10, int i11, i iVar) {
        this.f25823a = i10;
        this.f25824b = i11;
    }

    public final int a() {
        return this.f25823a;
    }

    public final int b() {
        return this.f25824b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f25823a == eVar.a() && this.f25824b == eVar.b();
        }
    }

    public final int hashCode() {
        return ((this.f25823a ^ 1000003) * 1000003) ^ this.f25824b;
    }

    public final String toString() {
        int i10 = this.f25823a;
        int i11 = this.f25824b;
        StringBuilder sb2 = new StringBuilder(65);
        sb2.append("ImageProperties{imageFormat=");
        sb2.append(i10);
        sb2.append(", storageType=");
        sb2.append(i11);
        sb2.append("}");
        return sb2.toString();
    }
}
