package com.google.android.odml.image;

final class j extends p {

    /* renamed from: a  reason: collision with root package name */
    private Integer f25821a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f25822b;

    j() {
    }

    /* access modifiers changed from: package-private */
    public final p a(int i10) {
        this.f25821a = Integer.valueOf(i10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public final p b(int i10) {
        this.f25822b = Integer.valueOf(i10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public final e c() {
        Integer num = this.f25821a;
        if (num != null && this.f25822b != null) {
            return new k(num.intValue(), this.f25822b.intValue(), (i) null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25821a == null) {
            sb2.append(" imageFormat");
        }
        if (this.f25822b == null) {
            sb2.append(" storageType");
        }
        String valueOf = String.valueOf(sb2);
        StringBuilder sb3 = new StringBuilder(valueOf.length() + 28);
        sb3.append("Missing required properties:");
        sb3.append(valueOf);
        throw new IllegalStateException(sb3.toString());
    }
}
