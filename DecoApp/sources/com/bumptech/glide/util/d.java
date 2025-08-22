package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

@Deprecated
public class d extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final Queue<d> f19823c = n.f(0);

    /* renamed from: a  reason: collision with root package name */
    private InputStream f19824a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f19825b;

    d() {
    }

    static void a() {
        while (true) {
            Queue<d> queue = f19823c;
            if (!queue.isEmpty()) {
                queue.remove();
            } else {
                return;
            }
        }
    }

    @NonNull
    public static d e(@NonNull InputStream inputStream) {
        d poll;
        Queue<d> queue = f19823c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.g(inputStream);
        return poll;
    }

    public int available() throws IOException {
        return this.f19824a.available();
    }

    @Nullable
    public IOException c() {
        return this.f19825b;
    }

    public void close() throws IOException {
        this.f19824a.close();
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull InputStream inputStream) {
        this.f19824a = inputStream;
    }

    public void mark(int i10) {
        this.f19824a.mark(i10);
    }

    public boolean markSupported() {
        return this.f19824a.markSupported();
    }

    public int read() {
        try {
            return this.f19824a.read();
        } catch (IOException e10) {
            this.f19825b = e10;
            return -1;
        }
    }

    public int read(byte[] bArr) {
        try {
            return this.f19824a.read(bArr);
        } catch (IOException e10) {
            this.f19825b = e10;
            return -1;
        }
    }

    public int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f19824a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f19825b = e10;
            return -1;
        }
    }

    public void release() {
        this.f19825b = null;
        this.f19824a = null;
        Queue<d> queue = f19823c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public synchronized void reset() throws IOException {
        this.f19824a.reset();
    }

    public long skip(long j10) {
        try {
            return this.f19824a.skip(j10);
        } catch (IOException e10) {
            this.f19825b = e10;
            return 0;
        }
    }
}
