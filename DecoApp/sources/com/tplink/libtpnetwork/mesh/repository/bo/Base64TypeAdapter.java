package com.tplink.libtpnetwork.mesh.repository.bo;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import xd.b;

public class Base64TypeAdapter extends TypeAdapter<String> {
    public String read(a aVar) throws IOException {
        String N = aVar.N();
        if (b.i(N) || N.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$")) {
            return xd.a.a(N);
        }
        td.a.A("Attention!!! illegal base64 string");
        return N;
    }

    public void write(c cVar, String str) throws IOException {
        if (str != null) {
            cVar.l0(xd.a.e(str));
        }
    }
}
