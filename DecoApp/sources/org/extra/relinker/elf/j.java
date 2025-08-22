package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class j extends e {
    public j(i iVar, d dVar, long j10) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(dVar.f102611a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.f102613c + (j10 * ((long) dVar.f102615e));
        this.f102620a = iVar.q(allocate, j11);
        this.f102621b = iVar.q(allocate, 4 + j11);
        this.f102622c = iVar.q(allocate, 8 + j11);
        this.f102623d = iVar.q(allocate, j11 + 20);
    }
}
