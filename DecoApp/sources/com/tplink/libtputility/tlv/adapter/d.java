package com.tplink.libtputility.tlv.adapter;

import com.tplink.libtputility.tlv.stream.a;
import com.tplink.libtputility.tlv.stream.c;

public abstract class d<T> {
    public abstract T read(a aVar);

    public abstract void write(c cVar, T t10);
}
