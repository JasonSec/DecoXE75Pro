package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public abstract class zbob extends zbb implements zboc {
    public zbob() {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizer");
    }

    /* access modifiers changed from: protected */
    public final boolean zba(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zbc();
        } else if (i10 != 2) {
            if (i10 == 3) {
                zbc.zbb(parcel);
                zbom zbb = zbb(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zbnz) zbc.zba(parcel, zbnz.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(1);
                zbb.writeToParcel(parcel2, 1);
            } else if (i10 != 4) {
                return false;
            } else {
                zbc.zbb(parcel);
                zbf[] zbe = zbe(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zbnz) zbc.zba(parcel, zbnz.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedArray(zbe, 1);
            }
            return true;
        } else {
            zbd();
        }
        parcel2.writeNoException();
        return true;
    }
}
