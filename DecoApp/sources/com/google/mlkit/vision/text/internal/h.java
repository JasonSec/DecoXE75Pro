package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzh;
import com.google.android.gms.internal.mlkit_vision_text_common.zzj;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.c;
import com.google.mlkit.vision.common.internal.d;
import com.google.mlkit.vision.text.b;

final class h implements p {

    /* renamed from: a  reason: collision with root package name */
    private final Context f26768a;

    /* renamed from: b  reason: collision with root package name */
    private final zzp f26769b = new zzp((String) null);

    /* renamed from: c  reason: collision with root package name */
    private boolean f26770c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private zzh f26771d;

    h(Context context) {
        this.f26768a = context;
    }

    public final b a(InputImage inputImage) throws MlKitException {
        int i10;
        Bitmap bitmap;
        if (this.f26771d == null) {
            zzb();
        }
        if (this.f26771d != null) {
            if (inputImage.j() == -1) {
                bitmap = inputImage.g();
                i10 = c.c(inputImage.n());
            } else {
                bitmap = d.g().f(inputImage);
                i10 = 0;
            }
            try {
                return n.a(((zzh) Preconditions.checkNotNull(this.f26771d)).zze(ObjectWrapper.wrap(bitmap), new zzd(inputImage.o(), inputImage.k(), 0, 0, i10)), inputImage.i());
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to run legacy text recognizer.", 13, e10);
            }
        } else {
            throw new MlKitException("Waiting for the text recognition module to be downloaded. Please wait.", 14);
        }
    }

    public final void zzb() throws MlKitException {
        if (this.f26771d == null) {
            try {
                zzh zzd = zzj.zza(DynamiteModule.load(this.f26768a, DynamiteModule.PREFER_REMOTE, n.f26462b).instantiate("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator")).zzd(ObjectWrapper.wrap(this.f26768a), this.f26769b);
                this.f26771d = zzd;
                if (zzd == null && !this.f26770c) {
                    Log.d("LegacyTextDelegate", "Request OCR optional module download.");
                    n.c(this.f26768a, "ocr");
                    this.f26770c = true;
                }
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to create legacy text recognizer.", 13, e10);
            } catch (DynamiteModule.LoadingException e11) {
                throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e11);
            }
        }
    }

    public final void zzc() {
        zzh zzh = this.f26771d;
        if (zzh != null) {
            try {
                zzh.zzd();
            } catch (RemoteException e10) {
                Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e10);
            }
            this.f26771d = null;
        }
    }
}
