package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzad;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.b;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.c;
import com.google.mlkit.vision.common.internal.d;
import java.util.ArrayList;
import java.util.List;

final class n implements j {

    /* renamed from: a  reason: collision with root package name */
    private boolean f26661a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f26662b;

    /* renamed from: c  reason: collision with root package name */
    private final zzad f26663c;

    /* renamed from: d  reason: collision with root package name */
    private final zzrl f26664d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private zzaf f26665e;

    n(Context context, b bVar, zzrl zzrl) {
        zzad zzad = new zzad();
        this.f26663c = zzad;
        this.f26662b = context;
        zzad.zza = bVar.a();
        this.f26664d = zzrl;
    }

    @WorkerThread
    public final List a(InputImage inputImage) throws MlKitException {
        zzq[] zzqArr;
        IObjectWrapper wrap;
        if (this.f26665e == null) {
            zzc();
        }
        zzaf zzaf = this.f26665e;
        if (zzaf != null) {
            zzaf zzaf2 = (zzaf) Preconditions.checkNotNull(zzaf);
            zzaj zzaj = new zzaj(inputImage.o(), inputImage.k(), 0, 0, c.c(inputImage.n()));
            try {
                int j10 = inputImage.j();
                if (j10 != -1) {
                    if (j10 == 17) {
                        wrap = ObjectWrapper.wrap(inputImage.h());
                    } else if (j10 == 35) {
                        Image.Plane[] planeArr = (Image.Plane[]) Preconditions.checkNotNull(inputImage.m());
                        zzaj.zza = planeArr[0].getRowStride();
                        wrap = ObjectWrapper.wrap(planeArr[0].getBuffer());
                    } else if (j10 == 842094169) {
                        wrap = ObjectWrapper.wrap(d.g().e(inputImage, false));
                    } else {
                        throw new MlKitException("Unsupported image format: " + inputImage.j(), 3);
                    }
                    zzqArr = zzaf2.zze(wrap, zzaj);
                } else {
                    zzqArr = zzaf2.zzf(ObjectWrapper.wrap(inputImage.g()), zzaj);
                }
                ArrayList arrayList = new ArrayList();
                for (zzq mVar : zzqArr) {
                    arrayList.add(new Barcode(new m(mVar), inputImage.i()));
                }
                return arrayList;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to detect with legacy barcode detector", 13, e10);
            }
        } else {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
    }

    @WorkerThread
    public final void zzb() {
        zzaf zzaf = this.f26665e;
        if (zzaf != null) {
            try {
                zzaf.zzd();
            } catch (RemoteException e10) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e10);
            }
            this.f26665e = null;
        }
    }

    @WorkerThread
    public final boolean zzc() throws MlKitException {
        if (this.f26665e != null) {
            return false;
        }
        try {
            zzaf zzd = zzah.zza(DynamiteModule.load(this.f26662b, DynamiteModule.PREFER_REMOTE, com.google.mlkit.common.sdkinternal.n.f26462b).instantiate("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).zzd(ObjectWrapper.wrap(this.f26662b), this.f26663c);
            this.f26665e = zzd;
            if (zzd == null) {
                if (!this.f26661a) {
                    Log.d("LegacyBarcodeScanner", "Request optional module download.");
                    com.google.mlkit.common.sdkinternal.n.c(this.f26662b, "barcode");
                    this.f26661a = true;
                    b.e(this.f26664d, zznd.OPTIONAL_MODULE_NOT_AVAILABLE);
                    throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
                }
            }
            b.e(this.f26664d, zznd.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.LoadingException e11) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }
}
