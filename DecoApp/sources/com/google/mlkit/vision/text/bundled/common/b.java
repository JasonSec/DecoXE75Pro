package com.google.mlkit.vision.text.bundled.common;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbob;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.mlkit.vision.text.pipeline.k;
import com.google.mlkit.vision.text.pipeline.p;
import com.google.mlkit.vision.text.pipeline.q;

final class b extends zbob {

    /* renamed from: a  reason: collision with root package name */
    private final Context f26744a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26745b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f26746c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f26747d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private k f26748e;

    b(Context context, String str, @Nullable String str2, @Nullable String str3) {
        this.f26744a = context;
        this.f26745b = str;
        this.f26746c = str2;
        this.f26747d = str3;
    }

    public final zbom zbb(IObjectWrapper iObjectWrapper, zbnz zbnz) throws RemoteException {
        k kVar = this.f26748e;
        if (kVar != null) {
            p b10 = ((k) Preconditions.checkNotNull(kVar)).b(iObjectWrapper, zbnz, true);
            q c10 = b10.c();
            if (c10.e()) {
                return b10.b();
            }
            throw ((Throwable) c10.b().zba());
        }
        throw new RemoteException("Process is started without initiation.");
    }

    public final void zbc() throws RemoteException {
        if (this.f26748e == null) {
            System.loadLibrary("mlkit_google_ocr_pipeline");
            String str = this.f26747d;
            k a10 = k.a(this.f26744a, com.google.mlkit.vision.text.pipeline.b.a(this.f26745b, this.f26746c, (str == null || str.isEmpty()) ? "" : this.f26747d).a());
            this.f26748e = a10;
            q c10 = a10.c();
            if (!c10.e()) {
                throw ((Throwable) c10.b().zba());
            }
        }
    }

    public final void zbd() {
        k kVar = this.f26748e;
        if (kVar != null) {
            kVar.d();
            this.f26748e = null;
        }
    }

    public final zbf[] zbe(IObjectWrapper iObjectWrapper, zbnz zbnz) throws RemoteException {
        throw new RemoteException("#recognizeBitmap should not be triggered from text thick client.");
    }
}
