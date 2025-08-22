package com.bumptech.glide.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class c extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19819c = "ContentLengthStream";

    /* renamed from: d  reason: collision with root package name */
    private static final int f19820d = -1;

    /* renamed from: a  reason: collision with root package name */
    private final long f19821a;

    /* renamed from: b  reason: collision with root package name */
    private int f19822b;

    private c(@NonNull InputStream inputStream, long j10) {
        super(inputStream);
        this.f19821a = j10;
    }

    private int a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f19822b += i10;
        } else if (this.f19821a - ((long) this.f19822b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f19821a + ", but read: " + this.f19822b);
        }
        return i10;
    }

    @NonNull
    public static InputStream c(@NonNull InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @NonNull
    public static InputStream e(@NonNull InputStream inputStream, @Nullable String str) {
        return c(inputStream, (long) g(str));
    }

    private static int g(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e10) {
                if (Log.isLoggable(f19819c, 3)) {
                    Log.d(f19819c, "failed to parse content length header: " + str, e10);
                }
            }
        }
        return -1;
    }

    public synchronized int available() throws IOException {
        return (int) Math.max(this.f19821a - ((long) this.f19822b), (long) this.in.available());
    }

    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        return a(super.read(bArr, i10, i11));
    }
}
