package com.tplink.tpm5.component.quicksetup.viewmodel;

import com.google.mlkit.vision.text.c;
import com.google.mlkit.vision.text.d;
import com.google.mlkit.vision.text.latin.b;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/mlkit/vision/text/d;", "a", "()Lcom/google/mlkit/vision/text/d;"}, k = 3, mv = {1, 7, 1})
final class OnboardingOcrViewModel$textRecognizer$2 extends Lambda implements a<d> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnboardingOcrViewModel$textRecognizer$2 f78560a = new OnboardingOcrViewModel$textRecognizer$2();

    OnboardingOcrViewModel$textRecognizer$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final d invoke() {
        d a10 = c.a(b.f26791j);
        f0.o(a10, "getClient(TextRecognizerOptions.DEFAULT_OPTIONS)");
        return a10;
    }
}
