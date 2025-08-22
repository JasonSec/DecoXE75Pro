package org.extra.relinker.elf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.z0;

public class i implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final int f102627a = 1179403647;

    /* renamed from: b  reason: collision with root package name */
    private final FileChannel f102628b;

    public i(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f102628b = new FileInputStream(file).getChannel();
    }

    private long a(d dVar, long j10, long j11) {
        for (long j12 = 0; j12 < j10; j12++) {
            e b10 = dVar.b(j12);
            if (b10.f102620a == 1) {
                long j13 = b10.f102622c;
                if (j13 <= j11 && j11 <= b10.f102623d + j13) {
                    return (j11 - j13) + b10.f102621b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public d c() {
        this.f102628b.position(0);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (q(allocate, 0) == 1179403647) {
            short e10 = e(allocate, 4);
            boolean z10 = e(allocate, 5) == 2;
            if (e10 == 1) {
                return new g(z10, this);
            }
            if (e10 == 2) {
                return new h(z10, this);
            }
            throw new IllegalStateException("Invalid class type!");
        }
        throw new IllegalArgumentException("Invalid ELF Magic!");
    }

    public void close() {
        this.f102628b.close();
    }

    /* access modifiers changed from: protected */
    public short e(ByteBuffer byteBuffer, long j10) {
        g(byteBuffer, j10, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* access modifiers changed from: protected */
    public void g(ByteBuffer byteBuffer, long j10, int i10) {
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        long j11 = 0;
        while (j11 < ((long) i10)) {
            int read = this.f102628b.read(byteBuffer, j10 + j11);
            if (read != -1) {
                j11 += (long) read;
            } else {
                throw new EOFException();
            }
        }
        byteBuffer.position(0);
    }

    /* access modifiers changed from: protected */
    public int h(ByteBuffer byteBuffer, long j10) {
        g(byteBuffer, j10, 2);
        return byteBuffer.getShort() & z0.f92958d;
    }

    public List j() {
        long j10;
        this.f102628b.position(0);
        ArrayList arrayList = new ArrayList();
        d c10 = c();
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(c10.f102611a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = (long) c10.f102616f;
        int i10 = 0;
        if (j11 == 65535) {
            j11 = c10.c(0).f102624a;
        }
        long j12 = 0;
        while (true) {
            if (j12 >= j11) {
                j10 = 0;
                break;
            }
            e b10 = c10.b(j12);
            if (b10.f102620a == 2) {
                j10 = b10.f102621b;
                break;
            }
            j12++;
        }
        if (j10 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList<Long> arrayList2 = new ArrayList<>();
        long j13 = 0;
        while (true) {
            c a10 = c10.a(j10, i10);
            long j14 = a10.f102609a;
            if (j14 == 1) {
                arrayList2.add(Long.valueOf(a10.f102610b));
            } else if (j14 == 5) {
                j13 = a10.f102610b;
            }
            i10++;
            if (a10.f102609a == 0) {
                break;
            }
        }
        if (j13 != 0) {
            long a11 = a(c10, j11, j13);
            for (Long longValue : arrayList2) {
                arrayList.add(m(allocate, longValue.longValue() + a11));
            }
            return arrayList;
        }
        throw new IllegalStateException("String table offset not found!");
    }

    /* access modifiers changed from: protected */
    public long l(ByteBuffer byteBuffer, long j10) {
        g(byteBuffer, j10, 8);
        return byteBuffer.getLong();
    }

    /* access modifiers changed from: protected */
    public String m(ByteBuffer byteBuffer, long j10) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short e10 = e(byteBuffer, j10);
            if (e10 == 0) {
                return sb2.toString();
            }
            sb2.append((char) e10);
            j10 = j11;
        }
    }

    /* access modifiers changed from: protected */
    public long q(ByteBuffer byteBuffer, long j10) {
        g(byteBuffer, j10, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }
}
