package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.vision.barcode.internal.e;

public class c {
    private c() {
    }

    @NonNull
    public static a a() {
        return ((e) j.c().a(e.class)).a();
    }

    @NonNull
    public static a b(@NonNull b bVar) {
        Preconditions.checkNotNull(bVar, "You must provide a valid BarcodeScannerOptions.");
        return ((e) j.c().a(e.class)).b(bVar);
    }
}
