package com.tplink.tpm5.component.quicksetup.viewmodel;

import com.google.mlkit.vision.barcode.b;
import com.google.mlkit.vision.barcode.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/mlkit/vision/barcode/a;", "a", "()Lcom/google/mlkit/vision/barcode/a;"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrViewModel$barcodeScanner$2 extends Lambda implements a<com.google.mlkit.vision.barcode.a> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnboardingOcrViewModel$barcodeScanner$2 f78558a = new OnboardingOcrViewModel$barcodeScanner$2();

    OnboardingOcrViewModel$barcodeScanner$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final com.google.mlkit.vision.barcode.a invoke() {
        com.google.mlkit.vision.barcode.a b10 = c.b(new b.a().c(1, 2, 4, 8, 16, 32, 64, 128, 512, 1024, 2048, 4096).a());
        f0.o(b10, "getClient(\n            B…                .build())");
        return b10;
    }
}
