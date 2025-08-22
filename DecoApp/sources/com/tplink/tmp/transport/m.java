package com.tplink.tmp.transport;

import android.os.Build;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tmp.transport.a;
import it.alessangiorgi.ipneigh30.ArpNDK;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import vd.b;

public class m implements a.C0465a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f58034b = "TransportParamsObserverProxy";

    /* renamed from: a  reason: collision with root package name */
    private final a.C0465a f58035a;

    public m(a.C0465a aVar) {
        this.f58035a = aVar;
    }

    private static Map<String, String> b() {
        BufferedReader bufferedReader;
        HashMap hashMap = new HashMap();
        try {
            bufferedReader = new BufferedReader(new StringReader(ArpNDK.a()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                com.tplink.tmp.util.a.b(1, f58034b, readLine);
                String[] split = readLine.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (split.length > 5 && b.j(split[0])) {
                    if (!"STALE".equals(split[5])) {
                        hashMap.put(split[0], split[4]);
                    }
                }
            }
            bufferedReader.close();
        } catch (IOException e10) {
            com.tplink.tmp.util.a.b(1, f58034b, e10.getMessage());
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return hashMap;
        throw th;
    }

    public boolean a(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 33) {
            a.C0465a aVar = this.f58035a;
            if (aVar != null) {
                return aVar.a(str, str2);
            }
            return true;
        }
        String str3 = b().get(str);
        if (str2.equalsIgnoreCase(str3)) {
            return true;
        }
        return str3 != null && str2.startsWith(str3.substring(0, str3.lastIndexOf(58) + 2));
    }
}
