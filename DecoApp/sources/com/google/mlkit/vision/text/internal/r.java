package com.google.mlkit.vision.text.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzro;
import com.google.mlkit.common.sdkinternal.f;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;

public final class r extends f {

    /* renamed from: a  reason: collision with root package name */
    private final j f26783a;

    public r(j jVar) {
        this.f26783a = jVar;
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        TextRecognizerOptionsInterface textRecognizerOptionsInterface = (TextRecognizerOptionsInterface) obj;
        zzrd zzb = zzro.zzb(textRecognizerOptionsInterface.b());
        Context b10 = this.f26783a.b();
        return new d(zzb, (GoogleApiAvailabilityLight.getInstance().getApkVersion(b10) >= 204700000 || textRecognizerOptionsInterface.d()) ? new g(b10, textRecognizerOptionsInterface, zzb) : new h(b10), textRecognizerOptionsInterface);
    }
}
