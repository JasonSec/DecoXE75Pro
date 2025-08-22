package org.jsoup.nodes;

import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestModeType;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;

public class a implements Map.Entry<String, String>, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f103002d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", CellularWanResult.CellularWanStatus.DISABLED, "formnovalidate", "hidden", "inert", "ismap", "itemscope", SpeedTestModeType.MULTIPLE, "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* renamed from: a  reason: collision with root package name */
    private String f103003a;

    /* renamed from: b  reason: collision with root package name */
    private String f103004b;

    /* renamed from: c  reason: collision with root package name */
    b f103005c;

    public a(String str, String str2) {
        this(str, str2, (b) null);
    }

    public a(String str, String str2, b bVar) {
        c.j(str);
        String trim = str.trim();
        c.h(trim);
        this.f103003a = trim;
        this.f103004b = str2;
        this.f103005c = bVar;
    }

    public static a b(String str, String str2) {
        return new a(str, Entities.n(str2, true), (b) null);
    }

    protected static void h(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(str);
        if (!p(str, str2, outputSettings)) {
            appendable.append("=\"");
            Entities.g(appendable, b.p(str2), outputSettings, true, false, false);
            appendable.append('\"');
        }
    }

    protected static boolean j(String str) {
        return Arrays.binarySearch(f103002d, str) >= 0;
    }

    protected static boolean l(String str) {
        return str.startsWith("data-") && str.length() > 5;
    }

    protected static boolean p(String str, String str2, Document.OutputSettings outputSettings) {
        return outputSettings.q() == Document.OutputSettings.Syntax.html && (str2 == null || (("".equals(str2) || str2.equalsIgnoreCase(str)) && j(str)));
    }

    /* renamed from: a */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: d */
    public String getKey() {
        return this.f103003a;
    }

    /* renamed from: e */
    public String getValue() {
        return b.p(this.f103004b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f103003a;
        if (str == null ? aVar.f103003a != null : !str.equals(aVar.f103003a)) {
            return false;
        }
        String str2 = this.f103004b;
        String str3 = aVar.f103004b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public String f() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        try {
            g(b10, new Document("").z2());
            return org.jsoup.internal.c.o(b10);
        } catch (IOException e10) {
            throw new SerializationException((Throwable) e10);
        }
    }

    /* access modifiers changed from: protected */
    public void g(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        h(this.f103003a, this.f103004b, appendable, outputSettings);
    }

    public int hashCode() {
        String str = this.f103003a;
        int i10 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f103004b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    /* access modifiers changed from: protected */
    public boolean i() {
        return Arrays.binarySearch(f103002d, this.f103003a) >= 0 || this.f103004b == null;
    }

    /* access modifiers changed from: protected */
    public boolean k() {
        return l(this.f103003a);
    }

    public void n(String str) {
        int L;
        c.j(str);
        String trim = str.trim();
        c.h(trim);
        b bVar = this.f103005c;
        if (!(bVar == null || (L = bVar.L(this.f103003a)) == -1)) {
            this.f103005c.f103013b[L] = trim;
        }
        this.f103003a = trim;
    }

    /* renamed from: o */
    public String setValue(String str) {
        String str2 = this.f103004b;
        b bVar = this.f103005c;
        if (bVar != null) {
            str2 = bVar.w(this.f103003a);
            int L = this.f103005c.L(this.f103003a);
            if (L != -1) {
                this.f103005c.f103014c[L] = str;
            }
        }
        this.f103004b = str;
        return b.p(str2);
    }

    /* access modifiers changed from: protected */
    public final boolean q(Document.OutputSettings outputSettings) {
        return p(this.f103003a, this.f103004b, outputSettings);
    }

    public String toString() {
        return f();
    }
}
