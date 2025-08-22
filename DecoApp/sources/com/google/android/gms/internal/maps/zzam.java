package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.Tile;
import javax.annotation.Nullable;

public interface zzam extends IInterface {
    @Nullable
    Tile zzb(int i10, int i11, int i12) throws RemoteException;
}
