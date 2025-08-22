package com.google.mlkit.vision.text.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_text_common.zzro;
import com.google.mlkit.common.sdkinternal.e;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.d;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    private final r f26781a;

    /* renamed from: b  reason: collision with root package name */
    private final e f26782b;

    q(@NonNull r rVar, @NonNull e eVar) {
        this.f26781a = rVar;
        this.f26782b = eVar;
    }

    @NonNull
    public final d a(@NonNull TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        return new TextRecognizerImpl((d) this.f26781a.get(textRecognizerOptionsInterface), this.f26782b.a(textRecognizerOptionsInterface.a()), zzro.zzb(textRecognizerOptionsInterface.b()), textRecognizerOptionsInterface);
    }
}
