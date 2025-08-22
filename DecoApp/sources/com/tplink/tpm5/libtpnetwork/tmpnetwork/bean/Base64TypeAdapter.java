package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;

public class Base64TypeAdapter extends TypeAdapter<String> {
    public String read(a aVar) throws IOException {
        return xd.a.a(aVar.N());
    }

    public void write(c cVar, String str) throws IOException {
        if (str != null) {
            cVar.l0(xd.a.e(str));
        }
    }
}
