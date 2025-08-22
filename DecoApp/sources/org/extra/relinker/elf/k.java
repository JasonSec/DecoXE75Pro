package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class k extends e {
    public k(i iVar, d dVar, long j10) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(dVar.f102611a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.f102613c + (j10 * ((long) dVar.f102615e));
        this.f102620a = iVar.q(allocate, j11);
        this.f102621b = iVar.l(allocate, 8 + j11);
        this.f102622c = iVar.l(allocate, 16 + j11);
        this.f102623d = iVar.l(allocate, j11 + 40);
    }
}
