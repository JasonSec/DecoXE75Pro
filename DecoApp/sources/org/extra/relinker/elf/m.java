package org.extra.relinker.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class m extends f {
    public m(i iVar, d dVar, int i10) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(dVar.f102611a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f102624a = iVar.q(allocate, dVar.f102614d + ((long) (i10 * dVar.f102617g)) + 44);
    }
}
