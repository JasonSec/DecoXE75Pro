package com.tplink.tdp.codec;

import pe.g;
import pe.i;

public interface c<T extends i> {
    T decode(g<T> gVar, byte[] bArr);

    byte[] encode(g<T> gVar);
}
