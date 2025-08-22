package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.common.zzb;

public interface IFragmentWrapper extends IInterface {

    public static abstract class Stub extends zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @NonNull
        public static IFragmentWrapper asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            return queryLocalInterface instanceof IFragmentWrapper ? (IFragmentWrapper) queryLocalInterface : new zza(iBinder);
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0070, code lost:
            r3.writeNoException();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00bb, code lost:
            r3.writeNoException();
            com.google.android.gms.internal.common.zzc.zzc(r3, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d0, code lost:
            r3.writeNoException();
            r3.writeInt(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e6, code lost:
            r3.writeNoException();
            com.google.android.gms.internal.common.zzc.zzf(r3, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
            return true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean zza(int r1, @androidx.annotation.NonNull android.os.Parcel r2, @androidx.annotation.NonNull android.os.Parcel r3, int r4) throws android.os.RemoteException {
            /*
                r0 = this;
                switch(r1) {
                    case 2: goto L_0x00e2;
                    case 3: goto L_0x00d7;
                    case 4: goto L_0x00cc;
                    case 5: goto L_0x00c7;
                    case 6: goto L_0x00c2;
                    case 7: goto L_0x00b7;
                    case 8: goto L_0x00ac;
                    case 9: goto L_0x00a7;
                    case 10: goto L_0x00a2;
                    case 11: goto L_0x009d;
                    case 12: goto L_0x0098;
                    case 13: goto L_0x0093;
                    case 14: goto L_0x008e;
                    case 15: goto L_0x0089;
                    case 16: goto L_0x0084;
                    case 17: goto L_0x007f;
                    case 18: goto L_0x007a;
                    case 19: goto L_0x0075;
                    case 20: goto L_0x0062;
                    case 21: goto L_0x0057;
                    case 22: goto L_0x004c;
                    case 23: goto L_0x0041;
                    case 24: goto L_0x0036;
                    case 25: goto L_0x0027;
                    case 26: goto L_0x0014;
                    case 27: goto L_0x0005;
                    default: goto L_0x0003;
                }
            L_0x0003:
                r1 = 0
                return r1
            L_0x0005:
                android.os.IBinder r1 = r2.readStrongBinder()
                com.google.android.gms.dynamic.IObjectWrapper r1 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r1)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzr(r1)
                goto L_0x0070
            L_0x0014:
                android.os.Parcelable$Creator r1 = android.content.Intent.CREATOR
                android.os.Parcelable r1 = com.google.android.gms.internal.common.zzc.zza(r2, r1)
                android.content.Intent r1 = (android.content.Intent) r1
                int r4 = r2.readInt()
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzq(r1, r4)
                goto L_0x0070
            L_0x0027:
                android.os.Parcelable$Creator r1 = android.content.Intent.CREATOR
                android.os.Parcelable r1 = com.google.android.gms.internal.common.zzc.zza(r2, r1)
                android.content.Intent r1 = (android.content.Intent) r1
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzp(r1)
                goto L_0x0070
            L_0x0036:
                boolean r1 = com.google.android.gms.internal.common.zzc.zzg(r2)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzo(r1)
                goto L_0x0070
            L_0x0041:
                boolean r1 = com.google.android.gms.internal.common.zzc.zzg(r2)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzn(r1)
                goto L_0x0070
            L_0x004c:
                boolean r1 = com.google.android.gms.internal.common.zzc.zzg(r2)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzm(r1)
                goto L_0x0070
            L_0x0057:
                boolean r1 = com.google.android.gms.internal.common.zzc.zzg(r2)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzl(r1)
                goto L_0x0070
            L_0x0062:
                android.os.IBinder r1 = r2.readStrongBinder()
                com.google.android.gms.dynamic.IObjectWrapper r1 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r1)
                com.google.android.gms.internal.common.zzc.zzb(r2)
                r0.zzk(r1)
            L_0x0070:
                r3.writeNoException()
                goto L_0x00ec
            L_0x0075:
                boolean r1 = r0.zzA()
                goto L_0x00bb
            L_0x007a:
                boolean r1 = r0.zzz()
                goto L_0x00bb
            L_0x007f:
                boolean r1 = r0.zzy()
                goto L_0x00bb
            L_0x0084:
                boolean r1 = r0.zzx()
                goto L_0x00bb
            L_0x0089:
                boolean r1 = r0.zzw()
                goto L_0x00bb
            L_0x008e:
                boolean r1 = r0.zzv()
                goto L_0x00bb
            L_0x0093:
                boolean r1 = r0.zzu()
                goto L_0x00bb
            L_0x0098:
                com.google.android.gms.dynamic.IObjectWrapper r1 = r0.zzi()
                goto L_0x00e6
            L_0x009d:
                boolean r1 = r0.zzt()
                goto L_0x00bb
            L_0x00a2:
                int r1 = r0.zzc()
                goto L_0x00d0
            L_0x00a7:
                com.google.android.gms.dynamic.IFragmentWrapper r1 = r0.zzf()
                goto L_0x00e6
            L_0x00ac:
                java.lang.String r1 = r0.zzj()
                r3.writeNoException()
                r3.writeString(r1)
                goto L_0x00ec
            L_0x00b7:
                boolean r1 = r0.zzs()
            L_0x00bb:
                r3.writeNoException()
                com.google.android.gms.internal.common.zzc.zzc(r3, r1)
                goto L_0x00ec
            L_0x00c2:
                com.google.android.gms.dynamic.IObjectWrapper r1 = r0.zzh()
                goto L_0x00e6
            L_0x00c7:
                com.google.android.gms.dynamic.IFragmentWrapper r1 = r0.zze()
                goto L_0x00e6
            L_0x00cc:
                int r1 = r0.zzb()
            L_0x00d0:
                r3.writeNoException()
                r3.writeInt(r1)
                goto L_0x00ec
            L_0x00d7:
                android.os.Bundle r1 = r0.zzd()
                r3.writeNoException()
                com.google.android.gms.internal.common.zzc.zze(r3, r1)
                goto L_0x00ec
            L_0x00e2:
                com.google.android.gms.dynamic.IObjectWrapper r1 = r0.zzg()
            L_0x00e6:
                r3.writeNoException()
                com.google.android.gms.internal.common.zzc.zzf(r3, r1)
            L_0x00ec:
                r1 = 1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.IFragmentWrapper.Stub.zza(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    boolean zzA() throws RemoteException;

    int zzb() throws RemoteException;

    int zzc() throws RemoteException;

    @Nullable
    Bundle zzd() throws RemoteException;

    @Nullable
    IFragmentWrapper zze() throws RemoteException;

    @Nullable
    IFragmentWrapper zzf() throws RemoteException;

    @NonNull
    IObjectWrapper zzg() throws RemoteException;

    @NonNull
    IObjectWrapper zzh() throws RemoteException;

    @NonNull
    IObjectWrapper zzi() throws RemoteException;

    @Nullable
    String zzj() throws RemoteException;

    void zzk(@NonNull IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzl(boolean z10) throws RemoteException;

    void zzm(boolean z10) throws RemoteException;

    void zzn(boolean z10) throws RemoteException;

    void zzo(boolean z10) throws RemoteException;

    void zzp(@NonNull Intent intent) throws RemoteException;

    void zzq(@NonNull Intent intent, int i10) throws RemoteException;

    void zzr(@NonNull IObjectWrapper iObjectWrapper) throws RemoteException;

    boolean zzs() throws RemoteException;

    boolean zzt() throws RemoteException;

    boolean zzu() throws RemoteException;

    boolean zzv() throws RemoteException;

    boolean zzw() throws RemoteException;

    boolean zzx() throws RemoteException;

    boolean zzy() throws RemoteException;

    boolean zzz() throws RemoteException;
}
