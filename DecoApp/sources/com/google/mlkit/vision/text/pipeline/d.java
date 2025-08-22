package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;

final class d extends q {

    /* renamed from: a  reason: collision with root package name */
    private final int f26799a;

    /* renamed from: b  reason: collision with root package name */
    private final zbkk f26800b;

    d(int i10, zbkk zbkk) {
        this.f26799a = i10;
        this.f26800b = zbkk;
    }

    public final int a() {
        return this.f26799a;
    }

    public final zbkk b() {
        return this.f26800b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            return this.f26799a == qVar.a() && this.f26800b.equals(qVar.b());
        }
    }

    public final int hashCode() {
        return ((this.f26799a ^ 1000003) * 1000003) ^ this.f26800b.hashCode();
    }

    public final String toString() {
        int i10 = this.f26799a;
        String obj = this.f26800b.toString();
        return "VkpStatus{exceptionType=" + i10 + ", remoteException=" + obj + "}";
    }
}
