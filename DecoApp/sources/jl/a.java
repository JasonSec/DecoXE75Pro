package jl;

import fr.bmartel.protocol.http.utils.b;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

public class a {
    public static String a(String str, String str2, b bVar, HashMap<String, String> hashMap) throws UnsupportedEncodingException {
        e eVar = new e(1, 1);
        if (!hashMap.containsKey("Content-Length") && bVar.b().length != 0) {
            hashMap.put("Content-Length", String.valueOf(bVar.b().length));
        }
        return new b(str, eVar, hashMap, str2, bVar).toString();
    }
}
