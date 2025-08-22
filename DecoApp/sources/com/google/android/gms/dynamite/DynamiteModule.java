package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.tplink.base.lib.c;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
public final class DynamiteModule {
    @KeepForSdk
    public static final int LOCAL = -1;
    @KeepForSdk
    public static final int NONE = 0;
    @KeepForSdk
    public static final int NO_SELECTION = 0;
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = new zzg();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = new zzf();
    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
    @KeepForSdk
    public static final int REMOTE = 1;
    @NonNull
    public static final VersionPolicy zza = new zzl();
    @GuardedBy("DynamiteModule.class")
    @Nullable
    private static Boolean zzb = null;
    @GuardedBy("DynamiteModule.class")
    @Nullable
    private static String zzc = null;
    @GuardedBy("DynamiteModule.class")
    private static boolean zzd = false;
    @GuardedBy("DynamiteModule.class")
    private static int zze = -1;
    @GuardedBy("DynamiteModule.class")
    @Nullable
    private static Boolean zzf;
    private static final ThreadLocal zzg = new ThreadLocal();
    private static final ThreadLocal zzh = new zzd();
    private static final VersionPolicy.IVersions zzi = new zze();
    @GuardedBy("DynamiteModule.class")
    @Nullable
    private static zzq zzk;
    @GuardedBy("DynamiteModule.class")
    @Nullable
    private static zzr zzl;
    private final Context zzj;

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        @Nullable
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, zzp zzp) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th2, zzp zzp) {
            super(str, th2);
        }
    }

    public interface VersionPolicy {

        @KeepForSdk
        public interface IVersions {
            int zza(@NonNull Context context, @NonNull String str);

            int zzb(@NonNull Context context, @NonNull String str, boolean z10) throws LoadingException;
        }

        @KeepForSdk
        public static class SelectionResult {
            @KeepForSdk
            public int localVersion = 0;
            @KeepForSdk
            public int remoteVersion = 0;
            @KeepForSdk
            public int selection = 0;
        }

        @NonNull
        @KeepForSdk
        SelectionResult selectModule(@NonNull Context context, @NonNull String str, @NonNull IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzj = context;
    }

    @KeepForSdk
    public static int getLocalVersion(@NonNull Context context, @NonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get((Object) null), str)) {
                return declaredField2.getInt((Object) null);
            }
            String valueOf = String.valueOf(declaredField.get((Object) null));
            Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    @KeepForSdk
    public static int getRemoteVersion(@NonNull Context context, @NonNull String str) {
        return zza(context, str, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:159:0x02e3  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02f6  */
    @androidx.annotation.NonNull
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.dynamite.DynamiteModule load(@androidx.annotation.NonNull android.content.Context r18, @androidx.annotation.NonNull com.google.android.gms.dynamite.DynamiteModule.VersionPolicy r19, @androidx.annotation.NonNull java.lang.String r20) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.ThreadLocal r0 = zzg
            java.lang.Object r4 = r0.get()
            com.google.android.gms.dynamite.zzn r4 = (com.google.android.gms.dynamite.zzn) r4
            com.google.android.gms.dynamite.zzn r5 = new com.google.android.gms.dynamite.zzn
            r6 = 0
            r5.<init>(r6)
            r0.set(r5)
            java.lang.ThreadLocal r7 = zzh
            java.lang.Object r8 = r7.get()
            java.lang.Long r8 = (java.lang.Long) r8
            long r8 = r8.longValue()
            r10 = 0
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x02dd }
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x02dd }
            r7.set(r12)     // Catch:{ all -> 0x02dd }
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$IVersions r12 = zzi     // Catch:{ all -> 0x02dd }
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$SelectionResult r12 = r2.selectModule(r1, r3, r12)     // Catch:{ all -> 0x02dd }
            int r13 = r12.localVersion     // Catch:{ all -> 0x02dd }
            int r14 = r12.remoteVersion     // Catch:{ all -> 0x02dd }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x02dd }
            r15.<init>()     // Catch:{ all -> 0x02dd }
            java.lang.String r6 = "Considering local module "
            r15.append(r6)     // Catch:{ all -> 0x02dd }
            r15.append(r3)     // Catch:{ all -> 0x02dd }
            java.lang.String r6 = ":"
            r15.append(r6)     // Catch:{ all -> 0x02dd }
            r15.append(r13)     // Catch:{ all -> 0x02dd }
            java.lang.String r6 = " and remote module "
            r15.append(r6)     // Catch:{ all -> 0x02dd }
            r15.append(r3)     // Catch:{ all -> 0x02dd }
            java.lang.String r6 = ":"
            r15.append(r6)     // Catch:{ all -> 0x02dd }
            r15.append(r14)     // Catch:{ all -> 0x02dd }
            java.lang.String r6 = "DynamiteModule"
            java.lang.String r13 = r15.toString()     // Catch:{ all -> 0x02dd }
            android.util.Log.i(r6, r13)     // Catch:{ all -> 0x02dd }
            int r6 = r12.selection     // Catch:{ all -> 0x02dd }
            if (r6 == 0) goto L_0x02a8
            r13 = -1
            if (r6 != r13) goto L_0x0074
            int r6 = r12.localVersion     // Catch:{ all -> 0x02dd }
            if (r6 == 0) goto L_0x02a8
            r6 = r13
        L_0x0074:
            r14 = 1
            if (r6 != r14) goto L_0x007b
            int r15 = r12.remoteVersion     // Catch:{ all -> 0x02dd }
            if (r15 == 0) goto L_0x02a8
        L_0x007b:
            if (r6 != r13) goto L_0x009b
            com.google.android.gms.dynamite.DynamiteModule r1 = zzc(r1, r3)     // Catch:{ all -> 0x02dd }
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x0089
            r7.remove()
            goto L_0x0090
        L_0x0089:
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r7.set(r2)
        L_0x0090:
            android.database.Cursor r2 = r5.zza
            if (r2 == 0) goto L_0x0097
            r2.close()
        L_0x0097:
            r0.set(r4)
            return r1
        L_0x009b:
            if (r6 != r14) goto L_0x0290
            int r15 = r12.remoteVersion     // Catch:{ LoadingException -> 0x0231 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r16 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r16)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            boolean r17 = zzf(r18)     // Catch:{ all -> 0x0215 }
            if (r17 == 0) goto L_0x020c
            java.lang.Boolean r17 = zzb     // Catch:{ all -> 0x0215 }
            monitor-exit(r16)     // Catch:{ all -> 0x0215 }
            if (r17 == 0) goto L_0x0203
            boolean r16 = r17.booleanValue()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r14 = 2
            if (r16 == 0) goto L_0x015c
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r13.<init>()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = "Selected remote version of "
            r13.append(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r13.append(r3)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = ", version >= "
            r13.append(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r13.append(r15)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = "DynamiteModule"
            java.lang.String r13 = r13.toString()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.util.Log.i(r6, r13)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r6 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamite.zzr r13 = zzl     // Catch:{ all -> 0x0159 }
            monitor-exit(r6)     // Catch:{ all -> 0x0159 }
            if (r13 == 0) goto L_0x0150
            java.lang.Object r6 = r0.get()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamite.zzn r6 = (com.google.android.gms.dynamite.zzn) r6     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r6 == 0) goto L_0x0147
            android.database.Cursor r10 = r6.zza     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r10 == 0) goto L_0x0147
            android.content.Context r10 = r18.getApplicationContext()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.database.Cursor r6 = r6.zza     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r11 = 0
            com.google.android.gms.dynamic.ObjectWrapper.wrap(r11)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r11 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r11)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            int r2 = zze     // Catch:{ all -> 0x0144 }
            if (r2 < r14) goto L_0x00f9
            r14 = 1
            goto L_0x00fa
        L_0x00f9:
            r14 = 0
        L_0x00fa:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r14)     // Catch:{ all -> 0x0144 }
            monitor-exit(r11)     // Catch:{ all -> 0x0144 }
            boolean r2 = r2.booleanValue()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r2 == 0) goto L_0x0119
            java.lang.String r2 = "DynamiteModule"
            java.lang.String r11 = "Dynamite loader version >= 2, using loadModule2NoCrashUtils"
            android.util.Log.v(r2, r11)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = r13.zzf(r2, r3, r15, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            goto L_0x012c
        L_0x0119:
            java.lang.String r2 = "DynamiteModule"
            java.lang.String r11 = "Dynamite loader version < 2, falling back to loadModule2"
            android.util.Log.w(r2, r11)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = r13.zze(r2, r3, r15, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x012c:
            java.lang.Object r2 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r2)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.content.Context r2 = (android.content.Context) r2     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r2 == 0) goto L_0x013b
            com.google.android.gms.dynamite.DynamiteModule r6 = new com.google.android.gms.dynamite.DynamiteModule     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r6.<init>(r2)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            goto L_0x01d5
        L_0x013b:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "Failed to get module context"
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0144:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0144 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0147:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "No result cursor"
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0150:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "DynamiteLoaderV2 was not cached."
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0159:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0159 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x015c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r2.<init>()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = "Selected remote version of "
            r2.append(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r2.append(r3)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = ", version >= "
            r2.append(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r2.append(r15)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r6 = "DynamiteModule"
            java.lang.String r2 = r2.toString()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.util.Log.i(r6, r2)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamite.zzq r2 = zzg(r18)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r2 == 0) goto L_0x01fa
            int r6 = r2.zze()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r10 = 3
            if (r6 < r10) goto L_0x01a7
            java.lang.Object r6 = r0.get()     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamite.zzn r6 = (com.google.android.gms.dynamite.zzn) r6     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r6 == 0) goto L_0x019e
            com.google.android.gms.dynamic.IObjectWrapper r10 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r18)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.database.Cursor r6 = r6.zza     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = r2.zzi(r10, r3, r15, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            goto L_0x01c8
        L_0x019e:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "No cached result cursor holder"
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x01a7:
            if (r6 != r14) goto L_0x01b9
            java.lang.String r6 = "DynamiteModule"
            java.lang.String r10 = "IDynamite loader version = 2"
            android.util.Log.w(r6, r10)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r18)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = r2.zzj(r6, r3, r15)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            goto L_0x01c8
        L_0x01b9:
            java.lang.String r6 = "DynamiteModule"
            java.lang.String r10 = "Dynamite loader version < 2, falling back to createModuleContext"
            android.util.Log.w(r6, r10)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r18)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            com.google.android.gms.dynamic.IObjectWrapper r2 = r2.zzh(r6, r3, r15)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x01c8:
            java.lang.Object r2 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r2)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            if (r2 == 0) goto L_0x01f1
            com.google.android.gms.dynamite.DynamiteModule r6 = new com.google.android.gms.dynamite.DynamiteModule     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            android.content.Context r2 = (android.content.Context) r2     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            r6.<init>(r2)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x01d5:
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x01df
            r7.remove()
            goto L_0x01e6
        L_0x01df:
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r7.set(r1)
        L_0x01e6:
            android.database.Cursor r1 = r5.zza
            if (r1 == 0) goto L_0x01ed
            r1.close()
        L_0x01ed:
            r0.set(r4)
            return r6
        L_0x01f1:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "Failed to load remote module."
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x01fa:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "Failed to create IDynamiteLoader."
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0203:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            java.lang.String r2 = "Failed to determine which loading route to use."
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x020c:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x0215 }
            java.lang.String r2 = "Remote loading disabled"
            r6 = 0
            r0.<init>(r2, r6)     // Catch:{ all -> 0x0215 }
            throw r0     // Catch:{ all -> 0x0215 }
        L_0x0215:
            r0 = move-exception
            monitor-exit(r16)     // Catch:{ all -> 0x0215 }
            throw r0     // Catch:{ RemoteException -> 0x0227, LoadingException -> 0x0225, all -> 0x0218 }
        L_0x0218:
            r0 = move-exception
            com.google.android.gms.common.util.CrashUtils.addDynamiteErrorToDropBox(r1, r0)     // Catch:{ all -> 0x02d9 }
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r2 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x02d9 }
            java.lang.String r6 = "Failed to load remote module."
            r7 = 0
            r2.<init>(r6, r0, r7)     // Catch:{ all -> 0x02d9 }
            throw r2     // Catch:{ all -> 0x02d9 }
        L_0x0225:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x02d9 }
        L_0x0227:
            r0 = move-exception
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r2 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x02d9 }
            java.lang.String r6 = "Failed to load remote module."
            r7 = 0
            r2.<init>(r6, r0, r7)     // Catch:{ all -> 0x02d9 }
            throw r2     // Catch:{ all -> 0x02d9 }
        L_0x0231:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()     // Catch:{  }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{  }
            r6.<init>()     // Catch:{  }
            java.lang.String r7 = "Failed to load remote module: "
            r6.append(r7)     // Catch:{  }
            r6.append(r2)     // Catch:{  }
            java.lang.String r2 = "DynamiteModule"
            java.lang.String r6 = r6.toString()     // Catch:{  }
            android.util.Log.w(r2, r6)     // Catch:{  }
            int r2 = r12.localVersion     // Catch:{  }
            if (r2 == 0) goto L_0x0287
            com.google.android.gms.dynamite.zzo r6 = new com.google.android.gms.dynamite.zzo     // Catch:{  }
            r7 = 0
            r6.<init>(r2, r7)     // Catch:{  }
            r2 = r19
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$SelectionResult r2 = r2.selectModule(r1, r3, r6)     // Catch:{  }
            int r2 = r2.selection     // Catch:{  }
            r6 = -1
            if (r2 != r6) goto L_0x0287
            com.google.android.gms.dynamite.DynamiteModule r0 = zzc(r1, r3)     // Catch:{  }
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0271
            java.lang.ThreadLocal r1 = zzh
            r1.remove()
            goto L_0x027a
        L_0x0271:
            java.lang.ThreadLocal r1 = zzh
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r1.set(r2)
        L_0x027a:
            android.database.Cursor r1 = r5.zza
            if (r1 == 0) goto L_0x0281
            r1.close()
        L_0x0281:
            java.lang.ThreadLocal r1 = zzg
            r1.set(r4)
            return r0
        L_0x0287:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r1 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{  }
            java.lang.String r2 = "Remote load failed. No local fallback found."
            r3 = 0
            r1.<init>(r2, r0, r3)     // Catch:{  }
            throw r1     // Catch:{  }
        L_0x0290:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{  }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{  }
            r1.<init>()     // Catch:{  }
            java.lang.String r2 = "VersionPolicy returned invalid code:"
            r1.append(r2)     // Catch:{  }
            r1.append(r6)     // Catch:{  }
            java.lang.String r1 = r1.toString()     // Catch:{  }
            r2 = 0
            r0.<init>(r1, r2)     // Catch:{  }
            throw r0     // Catch:{  }
        L_0x02a8:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r0 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{  }
            int r1 = r12.localVersion     // Catch:{  }
            int r2 = r12.remoteVersion     // Catch:{  }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{  }
            r6.<init>()     // Catch:{  }
            java.lang.String r7 = "No acceptable module "
            r6.append(r7)     // Catch:{  }
            r6.append(r3)     // Catch:{  }
            java.lang.String r3 = " found. Local version is "
            r6.append(r3)     // Catch:{  }
            r6.append(r1)     // Catch:{  }
            java.lang.String r1 = " and remote version is "
            r6.append(r1)     // Catch:{  }
            r6.append(r2)     // Catch:{  }
            java.lang.String r1 = "."
            r6.append(r1)     // Catch:{  }
            java.lang.String r1 = r6.toString()     // Catch:{  }
            r2 = 0
            r0.<init>(r1, r2)     // Catch:{  }
            throw r0     // Catch:{  }
        L_0x02d9:
            r0 = move-exception
            r1 = 0
            goto L_0x02df
        L_0x02dd:
            r0 = move-exception
            r1 = r10
        L_0x02df:
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x02e9
            java.lang.ThreadLocal r1 = zzh
            r1.remove()
            goto L_0x02f2
        L_0x02e9:
            java.lang.ThreadLocal r1 = zzh
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r1.set(r2)
        L_0x02f2:
            android.database.Cursor r1 = r5.zza
            if (r1 == 0) goto L_0x02f9
            r1.close()
        L_0x02f9:
            java.lang.ThreadLocal r1 = zzg
            r1.set(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.load(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$VersionPolicy, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:31:0x0056=Splitter:B:31:0x0056, B:50:0x009a=Splitter:B:50:0x009a, B:17:0x003b=Splitter:B:17:0x003b} */
    public static int zza(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.NonNull java.lang.String r11, boolean r12) {
        /*
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r0 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r0)     // Catch:{ all -> 0x01bf }
            java.lang.Boolean r1 = zzb     // Catch:{ all -> 0x01bc }
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x00d5
            android.content.Context r1 = r10.getApplicationContext()     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader> r4 = com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader.class
            java.lang.String r4 = r4.getName()     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.Class r1 = r1.loadClass(r4)     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.String r4 = "sClassLoader"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r4)     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.Class r4 = r1.getDeclaringClass()     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            monitor-enter(r4)     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
            java.lang.Object r5 = r1.get(r2)     // Catch:{ all -> 0x00af }
            java.lang.ClassLoader r5 = (java.lang.ClassLoader) r5     // Catch:{ all -> 0x00af }
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x00af }
            if (r5 != r6) goto L_0x0036
        L_0x0032:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00af }
            goto L_0x00ad
        L_0x0036:
            if (r5 == 0) goto L_0x003f
            zzd(r5)     // Catch:{ LoadingException -> 0x003b }
        L_0x003b:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00af }
            goto L_0x00ad
        L_0x003f:
            boolean r5 = zzf(r10)     // Catch:{ all -> 0x00af }
            if (r5 != 0) goto L_0x0048
            monitor-exit(r4)     // Catch:{ all -> 0x00af }
            monitor-exit(r0)     // Catch:{ all -> 0x01bc }
            return r3
        L_0x0048:
            boolean r5 = zzd     // Catch:{ all -> 0x00af }
            if (r5 != 0) goto L_0x00a5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00af }
            boolean r6 = r5.equals(r2)     // Catch:{ all -> 0x00af }
            if (r6 == 0) goto L_0x0055
            goto L_0x00a5
        L_0x0055:
            r6 = 1
            int r6 = zzb(r10, r11, r12, r6)     // Catch:{ LoadingException -> 0x009d }
            java.lang.String r7 = zzc     // Catch:{ LoadingException -> 0x009d }
            if (r7 == 0) goto L_0x009a
            boolean r7 = r7.isEmpty()     // Catch:{ LoadingException -> 0x009d }
            if (r7 == 0) goto L_0x0065
            goto L_0x009a
        L_0x0065:
            java.lang.ClassLoader r7 = com.google.android.gms.dynamite.zzb.zza()     // Catch:{ LoadingException -> 0x009d }
            if (r7 == 0) goto L_0x006c
            goto L_0x008f
        L_0x006c:
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ LoadingException -> 0x009d }
            r8 = 29
            if (r7 < r8) goto L_0x0081
            dalvik.system.DelegateLastClassLoader r7 = new dalvik.system.DelegateLastClassLoader     // Catch:{ LoadingException -> 0x009d }
            java.lang.String r8 = zzc     // Catch:{ LoadingException -> 0x009d }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)     // Catch:{ LoadingException -> 0x009d }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ LoadingException -> 0x009d }
            r7.<init>(r8, r9)     // Catch:{ LoadingException -> 0x009d }
            goto L_0x008f
        L_0x0081:
            com.google.android.gms.dynamite.zzc r7 = new com.google.android.gms.dynamite.zzc     // Catch:{ LoadingException -> 0x009d }
            java.lang.String r8 = zzc     // Catch:{ LoadingException -> 0x009d }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)     // Catch:{ LoadingException -> 0x009d }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ LoadingException -> 0x009d }
            r7.<init>(r8, r9)     // Catch:{ LoadingException -> 0x009d }
        L_0x008f:
            zzd(r7)     // Catch:{ LoadingException -> 0x009d }
            r1.set(r2, r7)     // Catch:{ LoadingException -> 0x009d }
            zzb = r5     // Catch:{ LoadingException -> 0x009d }
            monitor-exit(r4)     // Catch:{ all -> 0x00af }
            monitor-exit(r0)     // Catch:{ all -> 0x01bc }
            return r6
        L_0x009a:
            monitor-exit(r4)     // Catch:{ all -> 0x00af }
            monitor-exit(r0)     // Catch:{ all -> 0x01bc }
            return r6
        L_0x009d:
            java.lang.ClassLoader r5 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x00af }
            r1.set(r2, r5)     // Catch:{ all -> 0x00af }
            goto L_0x0032
        L_0x00a5:
            java.lang.ClassLoader r5 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x00af }
            r1.set(r2, r5)     // Catch:{ all -> 0x00af }
            goto L_0x0032
        L_0x00ad:
            monitor-exit(r4)     // Catch:{ all -> 0x00af }
            goto L_0x00d3
        L_0x00af:
            r1 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x00af }
            throw r1     // Catch:{ ClassNotFoundException -> 0x00b6, IllegalAccessException -> 0x00b4, NoSuchFieldException -> 0x00b2 }
        L_0x00b2:
            r1 = move-exception
            goto L_0x00b7
        L_0x00b4:
            r1 = move-exception
            goto L_0x00b7
        L_0x00b6:
            r1 = move-exception
        L_0x00b7:
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x01bc }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01bc }
            r4.<init>()     // Catch:{ all -> 0x01bc }
            java.lang.String r5 = "Failed to load module via V2: "
            r4.append(r5)     // Catch:{ all -> 0x01bc }
            r4.append(r1)     // Catch:{ all -> 0x01bc }
            java.lang.String r1 = "DynamiteModule"
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x01bc }
            android.util.Log.w(r1, r4)     // Catch:{ all -> 0x01bc }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01bc }
        L_0x00d3:
            zzb = r1     // Catch:{ all -> 0x01bc }
        L_0x00d5:
            monitor-exit(r0)     // Catch:{ all -> 0x01bc }
            boolean r0 = r1.booleanValue()     // Catch:{ all -> 0x01bf }
            if (r0 == 0) goto L_0x00fd
            int r10 = zzb(r10, r11, r12, r3)     // Catch:{ LoadingException -> 0x00e1 }
            return r10
        L_0x00e1:
            r11 = move-exception
            java.lang.String r11 = r11.getMessage()     // Catch:{ all -> 0x01bf }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x01bf }
            r12.<init>()     // Catch:{ all -> 0x01bf }
            java.lang.String r0 = "Failed to retrieve remote module version: "
            r12.append(r0)     // Catch:{ all -> 0x01bf }
            r12.append(r11)     // Catch:{ all -> 0x01bf }
            java.lang.String r11 = "DynamiteModule"
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x01bf }
            android.util.Log.w(r11, r12)     // Catch:{ all -> 0x01bf }
            return r3
        L_0x00fd:
            com.google.android.gms.dynamite.zzq r4 = zzg(r10)     // Catch:{ all -> 0x01bf }
            if (r4 != 0) goto L_0x0105
            goto L_0x01b3
        L_0x0105:
            int r0 = r4.zze()     // Catch:{ RemoteException -> 0x0192 }
            r1 = 3
            if (r0 < r1) goto L_0x016d
            java.lang.ThreadLocal r0 = zzg     // Catch:{ RemoteException -> 0x0192 }
            java.lang.Object r0 = r0.get()     // Catch:{ RemoteException -> 0x0192 }
            com.google.android.gms.dynamite.zzn r0 = (com.google.android.gms.dynamite.zzn) r0     // Catch:{ RemoteException -> 0x0192 }
            if (r0 == 0) goto L_0x0120
            android.database.Cursor r0 = r0.zza     // Catch:{ RemoteException -> 0x0192 }
            if (r0 == 0) goto L_0x0120
            int r3 = r0.getInt(r3)     // Catch:{ RemoteException -> 0x0192 }
            goto L_0x01b3
        L_0x0120:
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0192 }
            java.lang.ThreadLocal r0 = zzh     // Catch:{ RemoteException -> 0x0192 }
            java.lang.Object r0 = r0.get()     // Catch:{ RemoteException -> 0x0192 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ RemoteException -> 0x0192 }
            long r8 = r0.longValue()     // Catch:{ RemoteException -> 0x0192 }
            r6 = r11
            r7 = r12
            com.google.android.gms.dynamic.IObjectWrapper r11 = r4.zzk(r5, r6, r7, r8)     // Catch:{ RemoteException -> 0x0192 }
            java.lang.Object r11 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r11)     // Catch:{ RemoteException -> 0x0192 }
            android.database.Cursor r11 = (android.database.Cursor) r11     // Catch:{ RemoteException -> 0x0192 }
            if (r11 == 0) goto L_0x015a
            boolean r12 = r11.moveToFirst()     // Catch:{ RemoteException -> 0x016a, all -> 0x0167 }
            if (r12 != 0) goto L_0x0145
            goto L_0x015a
        L_0x0145:
            int r12 = r11.getInt(r3)     // Catch:{ RemoteException -> 0x016a, all -> 0x0167 }
            if (r12 <= 0) goto L_0x0152
            boolean r0 = zze(r11)     // Catch:{ RemoteException -> 0x016a, all -> 0x0167 }
            if (r0 == 0) goto L_0x0152
            goto L_0x0153
        L_0x0152:
            r2 = r11
        L_0x0153:
            if (r2 == 0) goto L_0x0158
            r2.close()     // Catch:{ all -> 0x01bf }
        L_0x0158:
            r3 = r12
            goto L_0x01b3
        L_0x015a:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r0 = "Failed to retrieve remote module version."
            android.util.Log.w(r12, r0)     // Catch:{ RemoteException -> 0x016a, all -> 0x0167 }
            if (r11 == 0) goto L_0x01b3
            r11.close()     // Catch:{ all -> 0x01bf }
            goto L_0x01b3
        L_0x0167:
            r12 = move-exception
            r2 = r11
            goto L_0x01b6
        L_0x016a:
            r12 = move-exception
            r2 = r11
            goto L_0x0194
        L_0x016d:
            r1 = 2
            if (r0 != r1) goto L_0x0180
            java.lang.String r0 = "DynamiteModule"
            java.lang.String r1 = "IDynamite loader version = 2, no high precision latency measurement."
            android.util.Log.w(r0, r1)     // Catch:{ RemoteException -> 0x0192 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0192 }
            int r3 = r4.zzg(r0, r11, r12)     // Catch:{ RemoteException -> 0x0192 }
            goto L_0x01b3
        L_0x0180:
            java.lang.String r0 = "DynamiteModule"
            java.lang.String r1 = "IDynamite loader version < 2, falling back to getModuleVersion2"
            android.util.Log.w(r0, r1)     // Catch:{ RemoteException -> 0x0192 }
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r10)     // Catch:{ RemoteException -> 0x0192 }
            int r3 = r4.zzf(r0, r11, r12)     // Catch:{ RemoteException -> 0x0192 }
            goto L_0x01b3
        L_0x0190:
            r12 = r11
            goto L_0x01b6
        L_0x0192:
            r11 = move-exception
            r12 = r11
        L_0x0194:
            java.lang.String r11 = r12.getMessage()     // Catch:{ all -> 0x01b4 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x01b4 }
            r12.<init>()     // Catch:{ all -> 0x01b4 }
            java.lang.String r0 = "Failed to retrieve remote module version: "
            r12.append(r0)     // Catch:{ all -> 0x01b4 }
            r12.append(r11)     // Catch:{ all -> 0x01b4 }
            java.lang.String r11 = "DynamiteModule"
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x01b4 }
            android.util.Log.w(r11, r12)     // Catch:{ all -> 0x01b4 }
            if (r2 == 0) goto L_0x01b3
            r2.close()     // Catch:{ all -> 0x01bf }
        L_0x01b3:
            return r3
        L_0x01b4:
            r11 = move-exception
            goto L_0x0190
        L_0x01b6:
            if (r2 == 0) goto L_0x01bb
            r2.close()     // Catch:{ all -> 0x01bf }
        L_0x01bb:
            throw r12     // Catch:{ all -> 0x01bf }
        L_0x01bc:
            r11 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x01bc }
            throw r11     // Catch:{ all -> 0x01bf }
        L_0x01bf:
            r11 = move-exception
            com.google.android.gms.common.util.CrashUtils.addDynamiteErrorToDropBox(r10, r11)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zza(android.content.Context, java.lang.String, boolean):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00bc A[Catch:{ all -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00bd A[Catch:{ all -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int zzb(android.content.Context r10, java.lang.String r11, boolean r12, boolean r13) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r0 = 0
            java.lang.ThreadLocal r1 = zzh     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.String r10 = "api_force_staging"
            java.lang.String r4 = "api"
            r9 = 1
            if (r9 == r12) goto L_0x0019
            r10 = r4
        L_0x0019:
            android.net.Uri$Builder r12 = new android.net.Uri$Builder     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            r12.<init>()     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.String r4 = "content"
            android.net.Uri$Builder r12 = r12.scheme(r4)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r12 = r12.authority(r4)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            android.net.Uri$Builder r10 = r12.path(r10)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            android.net.Uri$Builder r10 = r10.appendPath(r11)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            java.lang.String r11 = "requestStartTime"
            java.lang.String r12 = java.lang.String.valueOf(r1)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            android.net.Uri$Builder r10 = r10.appendQueryParameter(r11, r12)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            android.net.Uri r4 = r10.build()     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00b5, all -> 0x00b2 }
            if (r10 == 0) goto L_0x00a3
            boolean r11 = r10.moveToFirst()     // Catch:{ Exception -> 0x009b }
            if (r11 == 0) goto L_0x00a3
            r11 = 0
            int r12 = r10.getInt(r11)     // Catch:{ Exception -> 0x009b }
            if (r12 <= 0) goto L_0x008e
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r1 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r1)     // Catch:{ Exception -> 0x009b }
            r2 = 2
            java.lang.String r2 = r10.getString(r2)     // Catch:{ all -> 0x008b }
            zzc = r2     // Catch:{ all -> 0x008b }
            java.lang.String r2 = "loaderVersion"
            int r2 = r10.getColumnIndex(r2)     // Catch:{ all -> 0x008b }
            if (r2 < 0) goto L_0x006f
            int r2 = r10.getInt(r2)     // Catch:{ all -> 0x008b }
            zze = r2     // Catch:{ all -> 0x008b }
        L_0x006f:
            java.lang.String r2 = "disableStandaloneDynamiteLoader2"
            int r2 = r10.getColumnIndex(r2)     // Catch:{ all -> 0x008b }
            if (r2 < 0) goto L_0x0082
            int r2 = r10.getInt(r2)     // Catch:{ all -> 0x008b }
            if (r2 == 0) goto L_0x007e
            goto L_0x007f
        L_0x007e:
            r9 = r11
        L_0x007f:
            zzd = r9     // Catch:{ all -> 0x008b }
            r11 = r9
        L_0x0082:
            monitor-exit(r1)     // Catch:{ all -> 0x008b }
            boolean r1 = zze(r10)     // Catch:{ Exception -> 0x009b }
            if (r1 == 0) goto L_0x008e
            r10 = r0
            goto L_0x008e
        L_0x008b:
            r11 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x008b }
            throw r11     // Catch:{ Exception -> 0x009b }
        L_0x008e:
            if (r13 == 0) goto L_0x009d
            if (r11 != 0) goto L_0x0093
            goto L_0x009d
        L_0x0093:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r11 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ Exception -> 0x009b }
            java.lang.String r12 = "forcing fallback to container DynamiteLoader impl"
            r11.<init>(r12, r0)     // Catch:{ Exception -> 0x009b }
            throw r11     // Catch:{ Exception -> 0x009b }
        L_0x009b:
            r11 = move-exception
            goto L_0x00b8
        L_0x009d:
            if (r10 == 0) goto L_0x00a2
            r10.close()
        L_0x00a2:
            return r12
        L_0x00a3:
            java.lang.String r11 = "DynamiteModule"
            java.lang.String r12 = "Failed to retrieve remote module version."
            android.util.Log.w(r11, r12)     // Catch:{ Exception -> 0x009b }
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r11 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ Exception -> 0x009b }
            java.lang.String r12 = "Failed to connect to dynamite module ContentResolver."
            r11.<init>(r12, r0)     // Catch:{ Exception -> 0x009b }
            throw r11     // Catch:{ Exception -> 0x009b }
        L_0x00b2:
            r10 = move-exception
            r11 = r10
            goto L_0x00c7
        L_0x00b5:
            r10 = move-exception
            r11 = r10
            r10 = r0
        L_0x00b8:
            boolean r12 = r11 instanceof com.google.android.gms.dynamite.DynamiteModule.LoadingException     // Catch:{ all -> 0x00c5 }
            if (r12 == 0) goto L_0x00bd
            throw r11     // Catch:{ all -> 0x00c5 }
        L_0x00bd:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r12 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch:{ all -> 0x00c5 }
            java.lang.String r13 = "V2 version check failed"
            r12.<init>(r13, r11, r0)     // Catch:{ all -> 0x00c5 }
            throw r12     // Catch:{ all -> 0x00c5 }
        L_0x00c5:
            r11 = move-exception
            r0 = r10
        L_0x00c7:
            if (r0 == 0) goto L_0x00cc
            r0.close()
        L_0x00cc:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzb(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    private static DynamiteModule zzc(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context.getApplicationContext());
    }

    @GuardedBy("DynamiteModule.class")
    private static void zzd(ClassLoader classLoader) throws LoadingException {
        zzr zzr;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzr = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzr = queryLocalInterface instanceof zzr ? (zzr) queryLocalInterface : new zzr(iBinder);
            }
            zzl = zzr;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new LoadingException("Failed to instantiate dynamite loader", e10, (zzp) null);
        }
    }

    private static boolean zze(Cursor cursor) {
        zzn zzn = (zzn) zzg.get();
        if (zzn == null || zzn.zza != null) {
            return false;
        }
        zzn.zza = cursor;
        return true;
    }

    @GuardedBy("DynamiteModule.class")
    private static boolean zzf(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals((Object) null) || bool.equals(zzf)) {
            return true;
        }
        boolean z10 = false;
        if (zzf == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, c.f45056b) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z10 = true;
            }
            Boolean valueOf = Boolean.valueOf(z10);
            zzf = valueOf;
            z10 = valueOf.booleanValue();
            if (z10 && resolveContentProvider != null && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zzd = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    @Nullable
    private static zzq zzg(Context context) {
        zzq zzq;
        synchronized (DynamiteModule.class) {
            zzq zzq2 = zzk;
            if (zzq2 != null) {
                return zzq2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzq = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzq = queryLocalInterface instanceof zzq ? (zzq) queryLocalInterface : new zzq(iBinder);
                }
                if (zzq != null) {
                    zzk = zzq;
                    return zzq;
                }
            } catch (Exception e10) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e10.getMessage());
            }
        }
        return null;
    }

    @NonNull
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzj;
    }

    @NonNull
    @KeepForSdk
    public IBinder instantiate(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.zzj.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, (zzp) null);
        }
    }
}
