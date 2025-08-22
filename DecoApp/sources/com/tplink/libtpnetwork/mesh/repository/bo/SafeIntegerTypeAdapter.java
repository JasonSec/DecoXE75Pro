package com.tplink.libtpnetwork.mesh.repository.bo;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;

public class SafeIntegerTypeAdapter extends TypeAdapter<Integer> {
    public Integer read(a aVar) throws IOException {
        try {
            return Integer.valueOf(aVar.B());
        } catch (IllegalStateException | NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            aVar.a1();
            return null;
        }
    }

    public void write(c cVar, Integer num) throws IOException {
        if (num != null) {
            cVar.d0(num);
        }
    }
}
