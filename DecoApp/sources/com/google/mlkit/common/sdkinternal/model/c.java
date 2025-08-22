package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzj;
import com.google.mlkit.common.MlKitException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

@KeepForSdk
public class c {

    /* renamed from: a  reason: collision with root package name */
    private MappedByteBuffer f26415a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f26416b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.mlkit.common.model.c f26417c;

    @KeepForSdk
    public c(@NonNull Context context, @NonNull com.google.mlkit.common.model.c cVar) {
        this.f26416b = context;
        this.f26417c = cVar;
    }

    @NonNull
    @KeepForSdk
    public com.google.mlkit.common.model.c a() {
        return this.f26417c;
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public MappedByteBuffer b() throws MlKitException {
        FileChannel channel;
        FileChannel channel2;
        FileChannel channel3;
        Preconditions.checkNotNull(this.f26416b, "Context can not be null");
        Preconditions.checkNotNull(this.f26417c, "Model source can not be null");
        MappedByteBuffer mappedByteBuffer = this.f26415a;
        if (mappedByteBuffer != null) {
            return mappedByteBuffer;
        }
        String a10 = this.f26417c.a();
        String b10 = this.f26417c.b();
        Uri c10 = this.f26417c.c();
        if (a10 != null) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(a10, "r");
                try {
                    channel3 = randomAccessFile.getChannel();
                    this.f26415a = channel3.map(FileChannel.MapMode.READ_ONLY, 0, channel3.size());
                    channel3.close();
                    randomAccessFile.close();
                    return this.f26415a;
                } catch (Throwable th2) {
                    randomAccessFile.close();
                    throw th2;
                }
            } catch (IOException e10) {
                throw new MlKitException("Can not open the local file: ".concat(String.valueOf(this.f26417c.a())), 14, e10);
            } catch (Throwable th3) {
                n.a(th2, th3);
            }
        } else if (b10 != null) {
            try {
                AssetFileDescriptor openFd = this.f26416b.getAssets().openFd(b10);
                try {
                    channel2 = new FileInputStream(openFd.getFileDescriptor()).getChannel();
                    FileChannel fileChannel = channel2;
                    this.f26415a = fileChannel.map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
                    channel2.close();
                    openFd.close();
                    return this.f26415a;
                } catch (Throwable th4) {
                    if (openFd != null) {
                        openFd.close();
                    }
                    throw th4;
                }
            } catch (IOException e11) {
                throw new MlKitException("Can not load the file from asset: " + b10 + ". Please double check your asset file name and ensure it's not compressed. See documentation for details how to use aaptOptions to skip file compression", 14, e11);
            } catch (Throwable th5) {
                n.a(th4, th5);
            }
        } else if (c10 != null) {
            try {
                AssetFileDescriptor zza = zzj.zza(this.f26416b, c10, "r");
                try {
                    channel = zza.createInputStream().getChannel();
                    FileChannel fileChannel2 = channel;
                    this.f26415a = fileChannel2.map(FileChannel.MapMode.READ_ONLY, zza.getStartOffset(), zza.getLength());
                    channel.close();
                    zza.close();
                    return this.f26415a;
                } catch (Throwable th6) {
                    if (zza != null) {
                        zza.close();
                    }
                    throw th6;
                }
            } catch (IOException e12) {
                throw new MlKitException("Can not load the file from URI: ".concat(c10.toString()), 14, e12);
            } catch (Throwable th7) {
                n.a(th6, th7);
            }
        } else {
            throw new MlKitException("Can not load the model. One of filePath, assetFilePath or URI must be set for the model.", 14);
        }
        throw th;
        throw th;
        throw th;
    }
}
