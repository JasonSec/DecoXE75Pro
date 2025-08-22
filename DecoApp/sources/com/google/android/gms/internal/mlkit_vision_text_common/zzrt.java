package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzrt extends zza implements zzrv {
    zzrt(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.text.aidls.ICommonTextRecognizerCreator");
    }

    public final zzrw zzd(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, zzsi zzsi) throws RemoteException {
        Parcel zza = zza();
        zzc.zzb(zza, iObjectWrapper);
        zzrw zzrw = null;
        zzc.zzb(zza, (IInterface) null);
        zzc.zza(zza, zzsi);
        Parcel zzb = zzb(1, zza);
        IBinder readStrongBinder = zzb.readStrongBinder();
        if (readStrongBinder != null) {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            zzrw = queryLocalInterface instanceof zzrw ? (zzrw) queryLocalInterface : new zzrw(readStrongBinder);
        }
        zzb.recycle();
        return zzrw;
    }
}
