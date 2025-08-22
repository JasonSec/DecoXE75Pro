package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrw;
import com.google.mlkit.vision.barcode.b;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final f f26633a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.mlkit.common.sdkinternal.e f26634b;

    e(f fVar, com.google.mlkit.common.sdkinternal.e eVar) {
        this.f26633a = fVar;
        this.f26634b = eVar;
    }

    public final BarcodeScannerImpl a() {
        return b(BarcodeScannerImpl.f26624i);
    }

    public final BarcodeScannerImpl b(@NonNull b bVar) {
        return new BarcodeScannerImpl(bVar, (i) this.f26633a.get(bVar), this.f26634b.a(bVar.b()), zzrw.zzb(b.d()));
    }
}
