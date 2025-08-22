package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.d;
import java.util.UUID;

@KeepForSdk
public class o {
    @NonNull
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final String f26489b = "com.google.mlkit.internal";
    @NonNull
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final Component<?> f26490c = Component.builder(o.class).add(Dependency.required((Class<?>) j.class)).add(Dependency.required((Class<?>) Context.class)).factory(h0.f26376a).build();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    protected final Context f26491a;

    public o(@NonNull Context context) {
        this.f26491a = context;
    }

    @NonNull
    @KeepForSdk
    public static o g(@NonNull j jVar) {
        return (o) jVar.a(o.class);
    }

    @KeepForSdk
    public synchronized void a(@NonNull d dVar) {
        String d10 = d(dVar);
        q().edit().remove(String.format("downloading_model_id_%s", new Object[]{dVar.f()})).remove(String.format("downloading_model_hash_%s", new Object[]{dVar.f()})).remove(String.format("downloading_model_type_%s", new Object[]{d10})).remove(String.format("downloading_begin_time_%s", new Object[]{dVar.f()})).remove(String.format("model_first_use_time_%s", new Object[]{dVar.f()})).apply();
    }

    @KeepForSdk
    public synchronized void b(@NonNull d dVar) {
        q().edit().remove(String.format("bad_hash_%s", new Object[]{dVar.f()})).remove("app_version").apply();
    }

    @WorkerThread
    @KeepForSdk
    public synchronized void c(@NonNull d dVar) {
        q().edit().remove(String.format("current_model_hash_%s", new Object[]{dVar.f()})).commit();
    }

    @KeepForSdk
    @Nullable
    public synchronized String d(@NonNull d dVar) {
        return q().getString(String.format("downloading_model_hash_%s", new Object[]{dVar.f()}), (String) null);
    }

    @KeepForSdk
    @Nullable
    public synchronized Long e(@NonNull d dVar) {
        long j10 = q().getLong(String.format("downloading_model_id_%s", new Object[]{dVar.f()}), -1);
        if (j10 < 0) {
            return null;
        }
        return Long.valueOf(j10);
    }

    @KeepForSdk
    @Nullable
    public synchronized String f(@NonNull d dVar) {
        return q().getString(String.format("bad_hash_%s", new Object[]{dVar.f()}), (String) null);
    }

    @KeepForSdk
    @Nullable
    public synchronized String h(@NonNull d dVar) {
        return q().getString(String.format("current_model_hash_%s", new Object[]{dVar.f()}), (String) null);
    }

    @NonNull
    @KeepForSdk
    public synchronized String i() {
        String string = q().getString("ml_sdk_instance_id", (String) null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        q().edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }

    @KeepForSdk
    public synchronized long j(@NonNull d dVar) {
        return q().getLong(String.format("downloading_begin_time_%s", new Object[]{dVar.f()}), 0);
    }

    @KeepForSdk
    public synchronized long k(@NonNull d dVar) {
        return q().getLong(String.format("model_first_use_time_%s", new Object[]{dVar.f()}), 0);
    }

    @KeepForSdk
    @Nullable
    public synchronized String l() {
        return q().getString("app_version", (String) null);
    }

    @KeepForSdk
    public synchronized void m(long j10, @NonNull l lVar) {
        String b10 = lVar.b();
        String a10 = lVar.a();
        q().edit().putString(String.format("downloading_model_hash_%s", new Object[]{b10}), a10).putLong(String.format("downloading_model_id_%s", new Object[]{b10}), j10).putLong(String.format("downloading_begin_time_%s", new Object[]{b10}), SystemClock.elapsedRealtime()).apply();
    }

    @KeepForSdk
    public synchronized void n(@NonNull d dVar, @NonNull String str, @NonNull String str2) {
        q().edit().putString(String.format("bad_hash_%s", new Object[]{dVar.f()}), str).putString("app_version", str2).apply();
    }

    @KeepForSdk
    public synchronized void o(@NonNull d dVar, @NonNull String str) {
        q().edit().putString(String.format("current_model_hash_%s", new Object[]{dVar.f()}), str).apply();
    }

    @KeepForSdk
    public synchronized void p(@NonNull d dVar, long j10) {
        q().edit().putLong(String.format("model_first_use_time_%s", new Object[]{dVar.f()}), j10).apply();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public final SharedPreferences q() {
        return this.f26491a.getSharedPreferences(f26489b, 0);
    }

    @Nullable
    public final synchronized String r(@NonNull String str, long j10) {
        return q().getString(String.format("cached_local_model_hash_%1s_%2s", new Object[]{Preconditions.checkNotNull(str), Long.valueOf(j10)}), (String) null);
    }

    public final synchronized void s(@NonNull String str, long j10, @NonNull String str2) {
        q().edit().putString(String.format("cached_local_model_hash_%1s_%2s", new Object[]{Preconditions.checkNotNull(str), Long.valueOf(j10)}), str2).apply();
    }
}
