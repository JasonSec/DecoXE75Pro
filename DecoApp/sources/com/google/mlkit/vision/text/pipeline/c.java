package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;

final class c extends p {

    /* renamed from: a  reason: collision with root package name */
    private final q f26795a;

    /* renamed from: b  reason: collision with root package name */
    private final zbom f26796b;

    /* renamed from: c  reason: collision with root package name */
    private final zbkz f26797c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f26798d;

    c(q qVar, zbom zbom, zbkz zbkz, boolean z10) {
        this.f26795a = qVar;
        this.f26796b = zbom;
        if (zbkz != null) {
            this.f26797c = zbkz;
            this.f26798d = z10;
            return;
        }
        throw new NullPointerException("Null lineBoxParcels");
    }

    public final zbkz a() {
        return this.f26797c;
    }

    public final zbom b() {
        return this.f26796b;
    }

    public final q c() {
        return this.f26795a;
    }

    public final boolean d() {
        return this.f26798d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return this.f26795a.equals(pVar.c()) && this.f26796b.equals(pVar.b()) && this.f26797c.equals(pVar.a()) && this.f26798d == pVar.d();
        }
    }

    public final int hashCode() {
        return ((((((this.f26795a.hashCode() ^ 1000003) * 1000003) ^ this.f26796b.hashCode()) * 1000003) ^ this.f26797c.hashCode()) * 1000003) ^ (true != this.f26798d ? 1237 : 1231);
    }

    public final String toString() {
        String obj = this.f26795a.toString();
        String obj2 = this.f26796b.toString();
        String obj3 = this.f26797c.toString();
        boolean z10 = this.f26798d;
        return "VkpResults{status=" + obj + ", textParcel=" + obj2 + ", lineBoxParcels=" + obj3 + ", fromColdCall=" + z10 + "}";
    }
}
