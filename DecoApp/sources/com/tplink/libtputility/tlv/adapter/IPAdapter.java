package com.tplink.libtputility.tlv.adapter;

import com.tplink.libtputility.tlv.b;
import com.tplink.libtputility.tlv.stream.a;
import com.tplink.libtputility.tlv.stream.c;

public class IPAdapter extends d<String> {
    public String read(a aVar) {
        Integer k10 = aVar.k();
        if (k10 != null) {
            return b.g(k10.intValue());
        }
        return null;
    }

    public void write(c cVar, String str) {
        cVar.l(Integer.valueOf(b.h(str)));
    }
}
