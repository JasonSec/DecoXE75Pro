package jl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import kl.a;
import ll.b;

public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private f f87021a;

    /* renamed from: b  reason: collision with root package name */
    private e f87022b;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, String> f87023c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f87024d;

    public d(f fVar, e eVar, HashMap<String, String> hashMap, byte[] bArr) {
        new HashMap();
        this.f87021a = fVar;
        this.f87022b = eVar;
        this.f87023c = hashMap;
        this.f87024d = bArr;
    }

    public HashMap<String, String> a() {
        return this.f87023c;
    }

    public f b() {
        return this.f87021a;
    }

    public byte[] c() {
        return this.f87024d;
    }

    public e d() {
        return this.f87022b;
    }

    public String toString() {
        String str;
        StringBuilder sb2;
        String str2 = this.f87022b.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f87021a.toString() + "\r\n";
        if (!this.f87023c.containsKey("Content-Length")) {
            byte[] bArr = this.f87024d;
            if (bArr.length > 0) {
                this.f87023c.put("Content-Length", String.valueOf(bArr.length));
            }
        }
        for (String next : this.f87023c.keySet()) {
            String str3 = this.f87023c.get(next);
            str2 = str + next.toString() + a.f87086c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3.toString() + "\r\n";
        }
        if (this.f87024d.length > 0) {
            str = str + "\r\n";
            try {
                str = str + new String(this.f87024d, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append(str);
        sb2.append("\r\n");
        return sb2.toString();
    }
}
