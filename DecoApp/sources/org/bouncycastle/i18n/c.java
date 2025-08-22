package org.bouncycastle.i18n;

import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.Format;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.TimeZone;
import org.bouncycastle.i18n.filter.d;
import org.bouncycastle.i18n.filter.e;
import org.bouncycastle.i18n.filter.f;

public class c {

    /* renamed from: h  reason: collision with root package name */
    public static final String f16332h = "ISO-8859-1";

    /* renamed from: a  reason: collision with root package name */
    protected final String f16333a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f16334b;

    /* renamed from: c  reason: collision with root package name */
    protected String f16335c = "ISO-8859-1";

    /* renamed from: d  reason: collision with root package name */
    protected a f16336d;

    /* renamed from: e  reason: collision with root package name */
    protected a f16337e = null;

    /* renamed from: f  reason: collision with root package name */
    protected org.bouncycastle.i18n.filter.a f16338f = null;

    /* renamed from: g  reason: collision with root package name */
    protected ClassLoader f16339g = null;

    protected class a {

        /* renamed from: h  reason: collision with root package name */
        protected static final int f16340h = 0;

        /* renamed from: i  reason: collision with root package name */
        protected static final int f16341i = 1;

        /* renamed from: j  reason: collision with root package name */
        protected static final int f16342j = 2;

        /* renamed from: a  reason: collision with root package name */
        protected org.bouncycastle.i18n.filter.a f16343a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean[] f16344b;

        /* renamed from: c  reason: collision with root package name */
        protected int[] f16345c;

        /* renamed from: d  reason: collision with root package name */
        protected Object[] f16346d;

        /* renamed from: e  reason: collision with root package name */
        protected Object[] f16347e;

        /* renamed from: f  reason: collision with root package name */
        protected Object[] f16348f;

        a(c cVar) {
            this(new Object[0]);
        }

        a(Object[] objArr) {
            this.f16343a = null;
            this.f16346d = objArr;
            this.f16347e = new Object[objArr.length];
            this.f16348f = new Object[objArr.length];
            this.f16344b = new boolean[objArr.length];
            this.f16345c = new int[objArr.length];
            for (int i10 = 0; i10 < objArr.length; i10++) {
                d dVar = objArr[i10];
                if (dVar instanceof d) {
                    this.f16347e[i10] = dVar.a();
                    this.f16345c[i10] = 0;
                } else if (dVar instanceof e) {
                    this.f16347e[i10] = ((e) dVar).a();
                    if (objArr[i10] instanceof f) {
                        this.f16345c[i10] = 2;
                    } else {
                        this.f16345c[i10] = 1;
                    }
                } else {
                    this.f16347e[i10] = dVar;
                    this.f16345c[i10] = 1;
                }
                this.f16344b[i10] = this.f16347e[i10] instanceof b;
            }
        }

        private Object a(int i10, Object obj) {
            org.bouncycastle.i18n.filter.a aVar = this.f16343a;
            if (aVar != null) {
                if (obj == null) {
                    obj = "null";
                }
                if (i10 != 0) {
                    if (i10 == 1) {
                        return aVar.a(obj.toString());
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return aVar.b(obj.toString());
                }
            }
            return obj;
        }

        public Object[] b() {
            return this.f16346d;
        }

        public org.bouncycastle.i18n.filter.a c() {
            return this.f16343a;
        }

        public Object[] d(Locale locale) {
            Object[] objArr = new Object[this.f16347e.length];
            int i10 = 0;
            while (true) {
                Object[] objArr2 = this.f16347e;
                if (i10 >= objArr2.length) {
                    return objArr;
                }
                Object obj = this.f16348f[i10];
                if (obj == null) {
                    Object obj2 = objArr2[i10];
                    if (this.f16344b[i10]) {
                        obj = a(this.f16345c[i10], ((b) obj2).n(locale));
                    } else {
                        obj = a(this.f16345c[i10], obj2);
                        this.f16348f[i10] = obj;
                    }
                }
                objArr[i10] = obj;
                i10++;
            }
        }

        public boolean e() {
            return this.f16347e.length == 0;
        }

        public void f(org.bouncycastle.i18n.filter.a aVar) {
            if (aVar != this.f16343a) {
                for (int i10 = 0; i10 < this.f16347e.length; i10++) {
                    this.f16348f[i10] = null;
                }
            }
            this.f16343a = aVar;
        }
    }

    public c(String str, String str2) throws NullPointerException {
        if (str == null || str2 == null) {
            throw null;
        }
        this.f16333a = str2;
        this.f16334b = str;
        this.f16336d = new a(this);
    }

    public c(String str, String str2, String str3) throws NullPointerException, UnsupportedEncodingException {
        if (str == null || str2 == null) {
            throw null;
        }
        this.f16333a = str2;
        this.f16334b = str;
        this.f16336d = new a(this);
        if (Charset.isSupported(str3)) {
            this.f16335c = str3;
            return;
        }
        throw new UnsupportedEncodingException("The encoding \"" + str3 + "\" is not supported.");
    }

    public c(String str, String str2, String str3, Object[] objArr) throws NullPointerException, UnsupportedEncodingException {
        if (str == null || str2 == null || objArr == null) {
            throw null;
        }
        this.f16333a = str2;
        this.f16334b = str;
        this.f16336d = new a(objArr);
        if (Charset.isSupported(str3)) {
            this.f16335c = str3;
            return;
        }
        throw new UnsupportedEncodingException("The encoding \"" + str3 + "\" is not supported.");
    }

    public c(String str, String str2, Object[] objArr) throws NullPointerException {
        if (str == null || str2 == null || objArr == null) {
            throw null;
        }
        this.f16333a = str2;
        this.f16334b = str;
        this.f16336d = new a(objArr);
    }

    /* access modifiers changed from: protected */
    public String a(String str, Locale locale) {
        if (this.f16337e == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        Object[] d10 = this.f16337e.d(locale);
        for (Object append : d10) {
            stringBuffer.append(append);
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: protected */
    public String b(String str, Object[] objArr, Locale locale, TimeZone timeZone) {
        MessageFormat messageFormat = new MessageFormat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        messageFormat.setLocale(locale);
        messageFormat.applyPattern(str);
        if (!timeZone.equals(TimeZone.getDefault())) {
            Format[] formats = messageFormat.getFormats();
            for (int i10 = 0; i10 < formats.length; i10++) {
                Format format = formats[i10];
                if (format instanceof DateFormat) {
                    DateFormat dateFormat = (DateFormat) format;
                    dateFormat.setTimeZone(timeZone);
                    messageFormat.setFormat(i10, dateFormat);
                }
            }
        }
        return messageFormat.format(objArr);
    }

    public Object[] c() {
        return this.f16336d.b();
    }

    public ClassLoader d() {
        return this.f16339g;
    }

    public String e(String str, Locale locale, TimeZone timeZone) throws MissingEntryException {
        String str2 = this.f16333a;
        if (str != null) {
            str2 = str2 + b.f17338h + str;
        }
        String str3 = str2;
        try {
            ClassLoader classLoader = this.f16339g;
            String string = (classLoader == null ? ResourceBundle.getBundle(this.f16334b, locale) : ResourceBundle.getBundle(this.f16334b, locale, classLoader)).getString(str3);
            if (!this.f16335c.equals("ISO-8859-1")) {
                string = new String(string.getBytes("ISO-8859-1"), this.f16335c);
            }
            if (!this.f16336d.e()) {
                string = b(string, this.f16336d.d(locale), locale, timeZone);
            }
            return a(string, locale);
        } catch (MissingResourceException unused) {
            String str4 = "Can't find entry " + str3 + " in resource file " + this.f16334b + b.f17338h;
            String str5 = this.f16334b;
            ClassLoader classLoader2 = this.f16339g;
            if (classLoader2 == null) {
                classLoader2 = d();
            }
            throw new MissingEntryException(str4, str5, str3, locale, classLoader2);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Object[] f() {
        a aVar = this.f16337e;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public org.bouncycastle.i18n.filter.a g() {
        return this.f16338f;
    }

    public String h() {
        return this.f16333a;
    }

    public String i() {
        return this.f16334b;
    }

    public void j(ClassLoader classLoader) {
        this.f16339g = classLoader;
    }

    public void k(Object obj) {
        l(new Object[]{obj});
    }

    public void l(Object[] objArr) {
        if (objArr != null) {
            a aVar = new a(objArr);
            this.f16337e = aVar;
            aVar.f(this.f16338f);
            return;
        }
        this.f16337e = null;
    }

    public void m(org.bouncycastle.i18n.filter.a aVar) {
        this.f16336d.f(aVar);
        a aVar2 = this.f16337e;
        if (aVar2 != null) {
            aVar2.f(aVar);
        }
        this.f16338f = aVar;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Resource: \"");
        stringBuffer.append(this.f16334b);
        stringBuffer.append("\" Id: \"");
        stringBuffer.append(this.f16333a);
        stringBuffer.append("\"");
        stringBuffer.append(" Arguments: ");
        stringBuffer.append(this.f16336d.b().length);
        stringBuffer.append(" normal");
        a aVar = this.f16337e;
        if (aVar != null && aVar.b().length > 0) {
            stringBuffer.append(", ");
            stringBuffer.append(this.f16337e.b().length);
            stringBuffer.append(" extra");
        }
        stringBuffer.append(" Encoding: ");
        stringBuffer.append(this.f16335c);
        stringBuffer.append(" ClassLoader: ");
        stringBuffer.append(this.f16339g);
        return stringBuffer.toString();
    }
}
