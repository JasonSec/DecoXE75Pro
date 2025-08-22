package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcd;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzso;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsy;
import com.google.android.gms.internal.mlkit_vision_barcode.zztf;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.barcode.b;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.c;
import com.google.mlkit.vision.common.internal.e;
import java.util.ArrayList;
import java.util.List;

final class l implements j {

    /* renamed from: h  reason: collision with root package name */
    private static final zzcd f26652h = zzcd.zzh(n.f26464c, n.f26477o);

    /* renamed from: a  reason: collision with root package name */
    private boolean f26653a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f26654b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f26655c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f26656d;

    /* renamed from: e  reason: collision with root package name */
    private final b f26657e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrl f26658f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private zzsw f26659g;

    l(Context context, b bVar, zzrl zzrl) {
        this.f26656d = context;
        this.f26657e = bVar;
        this.f26658f = zzrl;
    }

    static boolean b(Context context) {
        return DynamiteModule.getLocalVersion(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @WorkerThread
    public final List a(InputImage inputImage) throws MlKitException {
        if (this.f26659g == null) {
            zzc();
        }
        zzsw zzsw = (zzsw) Preconditions.checkNotNull(this.f26659g);
        if (!this.f26653a) {
            try {
                zzsw.zze();
                this.f26653a = true;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e10);
            }
        }
        int o10 = inputImage.o();
        if (inputImage.j() == 35) {
            o10 = ((Image.Plane[]) Preconditions.checkNotNull(inputImage.m()))[0].getRowStride();
        }
        try {
            List<zzsm> zzd = zzsw.zzd(e.b().a(inputImage), new zztf(inputImage.j(), o10, inputImage.k(), c.c(inputImage.n()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            for (zzsm kVar : zzd) {
                arrayList.add(new Barcode(new k(kVar), inputImage.i()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e11);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final zzsw c(DynamiteModule.VersionPolicy versionPolicy, String str, String str2) throws DynamiteModule.LoadingException, RemoteException {
        return zzsy.zza(DynamiteModule.load(this.f26656d, versionPolicy, str).instantiate(str2)).zzd(ObjectWrapper.wrap(this.f26656d), new zzso(this.f26657e.a(), this.f26657e.c()));
    }

    @WorkerThread
    public final void zzb() {
        zzsw zzsw = this.f26659g;
        if (zzsw != null) {
            try {
                zzsw.zzf();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.f26659g = null;
            this.f26653a = false;
        }
    }

    @WorkerThread
    public final boolean zzc() throws MlKitException {
        if (this.f26659g != null) {
            return this.f26654b;
        }
        if (b(this.f26656d)) {
            this.f26654b = true;
            try {
                this.f26659g = c(DynamiteModule.PREFER_LOCAL, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (DynamiteModule.LoadingException e10) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e10);
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e11);
            }
        } else {
            this.f26654b = false;
            if (!n.a(this.f26656d, f26652h)) {
                if (!this.f26655c) {
                    n.d(this.f26656d, zzcd.zzh("barcode", n.D));
                    this.f26655c = true;
                }
                b.e(this.f26658f, zznd.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f26659g = c(DynamiteModule.PREFER_REMOTE, n.f26464c, "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e12) {
                b.e(this.f26658f, zznd.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        b.e(this.f26658f, zznd.NO_ERROR);
        return this.f26654b;
    }
}
