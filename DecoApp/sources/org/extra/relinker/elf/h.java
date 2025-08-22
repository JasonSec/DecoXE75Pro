package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class h extends d {

    /* renamed from: j  reason: collision with root package name */
    private final i f102626j;

    public h(boolean z10, i iVar) {
        this.f102611a = z10;
        this.f102626j = iVar;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f102612b = iVar.h(allocate, 16);
        this.f102613c = iVar.l(allocate, 32);
        this.f102614d = iVar.l(allocate, 40);
        this.f102615e = iVar.h(allocate, 54);
        this.f102616f = iVar.h(allocate, 56);
        this.f102617g = iVar.h(allocate, 58);
        this.f102618h = iVar.h(allocate, 60);
        this.f102619i = iVar.h(allocate, 62);
    }

    public c a(long j10, int i10) {
        return new b(this.f102626j, this, j10, i10);
    }

    public e b(long j10) {
        return new k(this.f102626j, this, j10);
    }

    public f c(int i10) {
        return new m(this.f102626j, this, i10);
    }
}
