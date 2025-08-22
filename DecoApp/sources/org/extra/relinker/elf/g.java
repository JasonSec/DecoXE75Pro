package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class g extends d {

    /* renamed from: j  reason: collision with root package name */
    private final i f102625j;

    public g(boolean z10, i iVar) {
        this.f102611a = z10;
        this.f102625j = iVar;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f102612b = iVar.h(allocate, 16);
        this.f102613c = iVar.q(allocate, 28);
        this.f102614d = iVar.q(allocate, 32);
        this.f102615e = iVar.h(allocate, 42);
        this.f102616f = iVar.h(allocate, 44);
        this.f102617g = iVar.h(allocate, 46);
        this.f102618h = iVar.h(allocate, 48);
        this.f102619i = iVar.h(allocate, 50);
    }

    public c a(long j10, int i10) {
        return new a(this.f102625j, this, j10, i10);
    }

    public e b(long j10) {
        return new j(this.f102625j, this, j10);
    }

    public f c(int i10) {
        return new l(this.f102625j, this, i10);
    }
}
