package com.bumptech.glide.util;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public final class e extends InputStream {
    @GuardedBy("POOL")

    /* renamed from: c  reason: collision with root package name */
    private static final Queue<e> f19826c = n.f(0);

    /* renamed from: a  reason: collision with root package name */
    private InputStream f19827a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f19828b;

    e() {
    }

    static void a() {
        synchronized (f19826c) {
            while (true) {
                Queue<e> queue = f19826c;
                if (!queue.isEmpty()) {
                    queue.remove();
                }
            }
        }
    }

    @NonNull
    public static e e(@NonNull InputStream inputStream) {
        e poll;
        Queue<e> queue = f19826c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new e();
        }
        poll.g(inputStream);
        return poll;
    }

    public int available() throws IOException {
        return this.f19827a.available();
    }

    @Nullable
    public IOException c() {
        return this.f19828b;
    }

    public void close() throws IOException {
        this.f19827a.close();
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull InputStream inputStream) {
        this.f19827a = inputStream;
    }

    public void mark(int i10) {
        this.f19827a.mark(i10);
    }

    public boolean markSupported() {
        return this.f19827a.markSupported();
    }

    public int read() throws IOException {
        try {
            return this.f19827a.read();
        } catch (IOException e10) {
            this.f19828b = e10;
            throw e10;
        }
    }

    public int read(byte[] bArr) throws IOException {
        try {
            return this.f19827a.read(bArr);
        } catch (IOException e10) {
            this.f19828b = e10;
            throw e10;
        }
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f19827a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f19828b = e10;
            throw e10;
        }
    }

    public void release() {
        this.f19828b = null;
        this.f19827a = null;
        Queue<e> queue = f19826c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public synchronized void reset() throws IOException {
        this.f19827a.reset();
    }

    public long skip(long j10) throws IOException {
        try {
            return this.f19827a.skip(j10);
        } catch (IOException e10) {
            this.f19828b = e10;
            throw e10;
        }
    }
}
