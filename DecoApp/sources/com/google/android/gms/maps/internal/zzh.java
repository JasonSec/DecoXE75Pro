package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.internal.maps.zzb;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzz;

public abstract class zzh extends zzb implements zzi {
    public zzh() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    /* access modifiers changed from: protected */
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        IObjectWrapper iObjectWrapper;
        if (i10 == 1) {
            zzaa zzb = zzz.zzb(parcel.readStrongBinder());
            zzc.zzc(parcel);
            iObjectWrapper = zzc(zzb);
        } else if (i10 != 2) {
            return false;
        } else {
            zzaa zzb2 = zzz.zzb(parcel.readStrongBinder());
            zzc.zzc(parcel);
            iObjectWrapper = zzb(zzb2);
        }
        parcel2.writeNoException();
        zzc.zzg(parcel2, iObjectWrapper);
        return true;
    }
}
