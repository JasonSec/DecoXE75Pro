package org.bouncycastle.mime;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.k;

public class e implements k<String> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List> f100439a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f100440b;

    /* renamed from: c  reason: collision with root package name */
    private final String f100441c;

    /* renamed from: d  reason: collision with root package name */
    private String f100442d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f100443e;

    /* renamed from: f  reason: collision with root package name */
    private String f100444f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f100445g;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f100446a;

        /* renamed from: b  reason: collision with root package name */
        public final String f100447b;

        public a(String str, String str2) {
            this.f100446a = str;
            this.f100447b = str2;
        }

        public a(a aVar) {
            this.f100446a = aVar.f100446a;
            this.f100447b = aVar.f100447b;
        }
    }

    public e(InputStream inputStream, String str) throws IOException {
        this(s(inputStream), str);
    }

    public e(List<String> list, String str) {
        Map<String, String> map;
        this.f100439a = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.f100440b = list;
        String str2 = "";
        for (String next : list) {
            if (next.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || next.startsWith("\t")) {
                str2 = str2 + next.trim();
            } else {
                if (str2.length() != 0) {
                    t(str2.substring(0, str2.indexOf(58)).trim(), str2.substring(str2.indexOf(58) + 1).trim());
                }
                str2 = next;
            }
        }
        if (str2.trim().length() != 0) {
            t(str2.substring(0, str2.indexOf(58)).trim(), str2.substring(str2.indexOf(58) + 1).trim());
        }
        String str3 = o("Content-Type") == null ? "text/plain" : o("Content-Type")[0];
        int indexOf = str3.indexOf(59);
        if (indexOf < 0) {
            this.f100444f = str3;
            map = Collections.EMPTY_MAP;
        } else {
            this.f100444f = str3.substring(0, indexOf);
            map = c(str3.substring(indexOf + 1).trim());
        }
        this.f100445g = map;
        this.f100441c = o(HttpHeaders.Names.CONTENT_TRANSFER_ENCODING) != null ? o(HttpHeaders.Names.CONTENT_TRANSFER_ENCODING)[0] : str;
        if (this.f100444f.indexOf("multipart") >= 0) {
            this.f100443e = true;
            String str4 = this.f100445g.get(HttpHeaders.Values.BOUNDARY);
            this.f100442d = str4.substring(1, str4.length() - 1);
            return;
        }
        this.f100442d = null;
        this.f100443e = false;
    }

    private Map<String, String> c(String str) {
        String[] split = str.split(";");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        while (i10 != split.length) {
            String str2 = split[i10];
            int indexOf = str2.indexOf(61);
            if (indexOf >= 0) {
                linkedHashMap.put(str2.substring(0, indexOf).trim(), str2.substring(indexOf + 1).trim());
                i10++;
            } else {
                throw new IllegalArgumentException("malformed Content-Type header");
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static List<String> s(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        f fVar = new f(inputStream);
        while (true) {
            String a10 = fVar.a();
            if (a10 == null || a10.length() == 0) {
                return arrayList;
            }
            arrayList.add(a10);
        }
        return arrayList;
    }

    private void t(String str, String str2) {
        synchronized (this) {
            a aVar = new a(str, str2);
            List list = this.f100439a.get(str);
            if (list == null) {
                list = new ArrayList();
                this.f100439a.put(str, list);
            }
            list.add(aVar);
        }
    }

    public boolean b(String str) {
        return this.f100439a.containsKey(str);
    }

    public void d(OutputStream outputStream) throws IOException {
        for (String obj : this.f100440b) {
            outputStream.write(Strings.m(obj.toString()));
            outputStream.write(13);
            outputStream.write(10);
        }
    }

    public String f() {
        return this.f100442d;
    }

    public String i() {
        return this.f100441c;
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this) {
            isEmpty = this.f100439a.isEmpty();
        }
        return isEmpty;
    }

    public Iterator<String> iterator() {
        return this.f100439a.keySet().iterator();
    }

    public String k() {
        return this.f100444f;
    }

    public Map<String, String> m() {
        return this.f100445g;
    }

    public Iterator<String> n() {
        return this.f100439a.keySet().iterator();
    }

    public String[] o(String str) {
        synchronized (this) {
            List list = this.f100439a.get(str);
            if (list == null) {
                return null;
            }
            String[] strArr = new String[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                strArr[i10] = ((a) list.get(i10)).f100447b;
            }
            return strArr;
        }
    }

    public boolean p() {
        return this.f100443e;
    }
}
