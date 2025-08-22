package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzru;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzry;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrz;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsi;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.c;
import com.google.mlkit.vision.common.internal.e;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.b;

final class g implements p {

    /* renamed from: a  reason: collision with root package name */
    private final Context f26762a;

    /* renamed from: b  reason: collision with root package name */
    private final TextRecognizerOptionsInterface f26763b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f26764c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f26765d;

    /* renamed from: e  reason: collision with root package name */
    private final zzrd f26766e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private zzrw f26767f;

    g(Context context, TextRecognizerOptionsInterface textRecognizerOptionsInterface, zzrd zzrd) {
        this.f26762a = context;
        this.f26763b = textRecognizerOptionsInterface;
        this.f26766e = zzrd;
    }

    private static zzsi b(TextRecognizerOptionsInterface textRecognizerOptionsInterface, @Nullable String str) {
        int i10;
        String c10 = textRecognizerOptionsInterface.c();
        String i11 = textRecognizerOptionsInterface.i();
        switch (textRecognizerOptionsInterface.h()) {
            case 1:
                i10 = 2;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 8;
                break;
            default:
                i10 = 1;
                break;
        }
        return new zzsi(c10, i11, str, true, i10 - 1, textRecognizerOptionsInterface.g());
    }

    @WorkerThread
    public final b a(InputImage inputImage) throws MlKitException {
        if (this.f26767f == null) {
            zzb();
        }
        zzrw zzrw = (zzrw) Preconditions.checkNotNull(this.f26767f);
        if (!this.f26764c) {
            try {
                zzrw.zze();
                this.f26764c = true;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init text recognizer ".concat(String.valueOf(this.f26763b.b())), 13, e10);
            }
        }
        try {
            return new b(zzrw.zzd(e.b().a(inputImage), new zzrr(inputImage.j(), inputImage.o(), inputImage.k(), c.c(inputImage.n()), SystemClock.elapsedRealtime())), inputImage.i());
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to run text recognizer ".concat(String.valueOf(this.f26763b.b())), 13, e11);
        }
    }

    @WorkerThread
    public final void zzb() throws MlKitException {
        zzrw zzrw;
        zzrz zza;
        IObjectWrapper wrap;
        zzsi b10;
        if (this.f26767f == null) {
            try {
                TextRecognizerOptionsInterface textRecognizerOptionsInterface = this.f26763b;
                boolean z10 = textRecognizerOptionsInterface instanceof f;
                String zza2 = z10 ? ((f) textRecognizerOptionsInterface).zza() : null;
                if (this.f26763b.d()) {
                    zza = zzry.zza(DynamiteModule.load(this.f26762a, DynamiteModule.PREFER_LOCAL, this.f26763b.f()).instantiate("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator"));
                    wrap = ObjectWrapper.wrap(this.f26762a);
                    b10 = b(this.f26763b, zza2);
                } else {
                    if (z10) {
                        zzrw = zzru.zza(DynamiteModule.load(this.f26762a, DynamiteModule.PREFER_REMOTE, this.f26763b.f()).instantiate("com.google.android.gms.vision.text.mlkit.CommonTextRecognizerCreator")).zzd(ObjectWrapper.wrap(this.f26762a), (IObjectWrapper) null, b(this.f26763b, zza2));
                    } else {
                        zza = zzry.zza(DynamiteModule.load(this.f26762a, DynamiteModule.PREFER_REMOTE, this.f26763b.f()).instantiate("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator"));
                        if (this.f26763b.h() == 1) {
                            zzrw = zza.zzd(ObjectWrapper.wrap(this.f26762a));
                        } else {
                            wrap = ObjectWrapper.wrap(this.f26762a);
                            b10 = b(this.f26763b, zza2);
                        }
                    }
                    this.f26767f = zzrw;
                    a.b(this.f26766e, this.f26763b.d(), zzmv.NO_ERROR);
                }
                zzrw = zza.zze(wrap, b10);
                this.f26767f = zzrw;
                a.b(this.f26766e, this.f26763b.d(), zzmv.NO_ERROR);
            } catch (DynamiteModule.LoadingException e10) {
                a.b(this.f26766e, this.f26763b.d(), zzmv.OPTIONAL_MODULE_NOT_AVAILABLE);
                if (!this.f26763b.d()) {
                    if (!this.f26765d) {
                        n.e(this.f26762a, b.a(this.f26763b));
                        this.f26765d = true;
                    }
                    throw new MlKitException("Waiting for the text optional module to be downloaded. Please wait.", 14);
                }
                throw new MlKitException(String.format("Failed to load text module %s. %s", new Object[]{this.f26763b.b(), e10.getMessage()}), 13, e10);
            } catch (RemoteException e11) {
                a.b(this.f26766e, this.f26763b.d(), zzmv.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create text recognizer ".concat(String.valueOf(this.f26763b.b())), 13, e11);
            }
        }
    }

    @WorkerThread
    public final void zzc() {
        zzrw zzrw = this.f26767f;
        if (zzrw != null) {
            try {
                zzrw.zzf();
            } catch (RemoteException e10) {
                Log.e("DecoupledTextDelegate", "Failed to release text recognizer ".concat(String.valueOf(this.f26763b.b())), e10);
            }
            this.f26767f = null;
        }
        this.f26764c = false;
    }
}
