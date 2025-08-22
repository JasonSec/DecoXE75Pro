package org.bouncycastle.util.test;

import kl.a;
import org.bouncycastle.util.Strings;

public class c implements f {

    /* renamed from: d  reason: collision with root package name */
    private static final String f102443d = Strings.e();

    /* renamed from: a  reason: collision with root package name */
    private boolean f102444a;

    /* renamed from: b  reason: collision with root package name */
    private String f102445b;

    /* renamed from: c  reason: collision with root package name */
    private Throwable f102446c;

    public c(boolean z10, String str) {
        this.f102444a = z10;
        this.f102445b = str;
    }

    public c(boolean z10, String str, Throwable th2) {
        this.f102444a = z10;
        this.f102445b = str;
        this.f102446c = th2;
    }

    public static f b(d dVar, String str) {
        return new c(false, dVar.getName() + a.f87086c + str);
    }

    public static f c(d dVar, String str, Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str2 = f102443d;
        sb2.append(str2);
        sb2.append("Expected: ");
        sb2.append(obj);
        sb2.append(str2);
        sb2.append("Found   : ");
        sb2.append(obj2);
        return b(dVar, sb2.toString());
    }

    public static f d(d dVar, String str, Throwable th2) {
        return new c(false, dVar.getName() + a.f87086c + str, th2);
    }

    public static String e(String str, String str2, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(" failing ");
        stringBuffer.append(str2);
        String str5 = f102443d;
        stringBuffer.append(str5);
        stringBuffer.append("    expected: ");
        stringBuffer.append(str3);
        stringBuffer.append(str5);
        stringBuffer.append("    got     : ");
        stringBuffer.append(str4);
        return stringBuffer.toString();
    }

    public static f f(d dVar, String str) {
        return new c(true, dVar.getName() + a.f87086c + str);
    }

    public boolean a() {
        return this.f102444a;
    }

    public Throwable g() {
        return this.f102446c;
    }

    public String toString() {
        return this.f102445b;
    }
}
