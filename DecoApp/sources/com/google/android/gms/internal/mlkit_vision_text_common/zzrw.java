package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzrw extends zza implements IInterface {
    zzrw(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.text.aidls.ITextRecognizer");
    }

    public final zzsg zzd(IObjectWrapper iObjectWrapper, zzrr zzrr) throws RemoteException {
        Parcel zza = zza();
        zzc.zzb(zza, iObjectWrapper);
        zzc.zza(zza, zzrr);
        Parcel zzb = zzb(3, zza);
        zzsg zzsg = (zzsg) (zzb.readInt() == 0 ? null : zzsg.CREATOR.createFromParcel(zzb));
        zzb.recycle();
        return zzsg;
    }

    public final void zze() throws RemoteException {
        zzc(1, zza());
    }

    public final void zzf() throws RemoteException {
        zzc(2, zza());
    }
}
