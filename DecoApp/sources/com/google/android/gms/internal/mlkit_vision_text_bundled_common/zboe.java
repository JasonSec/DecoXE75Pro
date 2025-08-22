package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public abstract class zboe extends zbb implements zbof {
    public zboe() {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
    }

    public static zbof asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
        return queryLocalInterface instanceof zbof ? (zbof) queryLocalInterface : new zbod(iBinder);
    }

    /* access modifiers changed from: protected */
    public final boolean zba(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        zboc zboc;
        if (i10 == 1) {
            IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zbc.zbb(parcel);
            zboc = newTextRecognizer(asInterface);
        } else if (i10 != 2) {
            return false;
        } else {
            zbc.zbb(parcel);
            zboc = newTextRecognizerWithOptions(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zboo) zbc.zba(parcel, zboo.CREATOR));
        }
        parcel2.writeNoException();
        zbc.zbc(parcel2, zboc);
        return true;
    }
}
