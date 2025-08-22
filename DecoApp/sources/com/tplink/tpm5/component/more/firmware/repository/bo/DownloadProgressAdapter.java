package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.n;
import com.google.gson.o;
import java.lang.reflect.Type;

public class DownloadProgressAdapter implements o<Integer>, h<Integer> {
    public Integer deserialize(i iVar, Type type, g gVar) throws JsonParseException {
        if (iVar != null && !iVar.J()) {
            try {
                return Integer.valueOf(iVar.w().intValue());
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public i serialize(Integer num, Type type, n nVar) {
        return nVar.a(num, type);
    }
}
