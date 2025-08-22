package com.tplink.libtpnetwork.mesh.repository.bo;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import xd.b;

public class LocationBase64TypeAdapter extends TypeAdapter<String> {
    private static final String BASE64_ENCODE_FORMAT = "^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$";
    private static final String NEW_NICKNAME_PREFIX = (String.valueOf(12) + ' ' + 12 + ' ');

    private boolean isMatchBase64EncodeFormat(String str) {
        return str.matches(BASE64_ENCODE_FORMAT) && !EnumDeviceNicknameType.BASEMENT.getName().equals(str);
    }

    public String read(a aVar) throws IOException {
        String N = aVar.N();
        if (b.i(N) || isMatchBase64EncodeFormat(N)) {
            return xd.a.a(N);
        }
        td.a.A("Attention!!! illegal base64 string");
        return NEW_NICKNAME_PREFIX + N;
    }

    public void write(c cVar, String str) throws IOException {
        if (str != null) {
            String str2 = NEW_NICKNAME_PREFIX;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            cVar.l0(xd.a.e(str));
        }
    }
}
