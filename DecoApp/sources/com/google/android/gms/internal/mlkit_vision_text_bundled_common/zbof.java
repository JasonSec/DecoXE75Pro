package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public interface zbof extends IInterface {
    zboc newTextRecognizer(IObjectWrapper iObjectWrapper) throws RemoteException;

    zboc newTextRecognizerWithOptions(IObjectWrapper iObjectWrapper, zboo zboo) throws RemoteException;
}
