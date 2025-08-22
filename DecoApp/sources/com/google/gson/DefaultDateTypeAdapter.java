package com.google.gson;

import com.google.gson.internal.d;
import com.google.gson.internal.g;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import h3.a;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

final class DefaultDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f25990c = "DefaultDateTypeAdapter";

    /* renamed from: a  reason: collision with root package name */
    private final Class<? extends Date> f25991a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f25992b;

    public DefaultDateTypeAdapter(int i10, int i11) {
        this(Date.class, i10, i11);
    }

    DefaultDateTypeAdapter(Class<? extends Date> cls) {
        ArrayList arrayList = new ArrayList();
        this.f25992b = arrayList;
        this.f25991a = c(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (d.e()) {
            arrayList.add(g.e(2, 2));
        }
    }

    DefaultDateTypeAdapter(Class<? extends Date> cls, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f25992b = arrayList;
        this.f25991a = c(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateInstance(i10, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateInstance(i10));
        }
        if (d.e()) {
            arrayList.add(g.d(i10));
        }
    }

    public DefaultDateTypeAdapter(Class<? extends Date> cls, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f25992b = arrayList;
        this.f25991a = c(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (d.e()) {
            arrayList.add(g.e(i10, i11));
        }
    }

    DefaultDateTypeAdapter(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f25992b = arrayList;
        this.f25991a = c(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    private Date a(String str) {
        synchronized (this.f25992b) {
            for (DateFormat parse : this.f25992b) {
                try {
                    Date parse2 = parse.parse(str);
                    return parse2;
                } catch (ParseException unused) {
                }
            }
            try {
                Date g10 = a.g(str, new ParsePosition(0));
                return g10;
            } catch (ParseException e10) {
                throw new JsonSyntaxException(str, e10);
            }
        }
    }

    private static Class<? extends Date> c(Class<? extends Date> cls) {
        Class cls2;
        Class cls3;
        Class<Date> cls4 = Date.class;
        if (cls == cls4 || cls == (cls2 = java.sql.Date.class) || cls == (cls3 = Timestamp.class)) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + cls4 + ", " + cls3 + ", or " + cls2 + " but was " + cls);
    }

    /* renamed from: b */
    public Date read(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return null;
        }
        Date a10 = a(aVar.N());
        Class<? extends Date> cls = this.f25991a;
        if (cls == Date.class) {
            return a10;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(a10.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(a10.getTime());
        }
        throw new AssertionError();
    }

    /* renamed from: d */
    public void write(c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.A();
            return;
        }
        synchronized (this.f25992b) {
            cVar.l0(this.f25992b.get(0).format(date));
        }
    }

    public String toString() {
        StringBuilder sb2;
        String simpleName;
        DateFormat dateFormat = this.f25992b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            sb2 = new StringBuilder();
            sb2.append("DefaultDateTypeAdapter(");
            simpleName = ((SimpleDateFormat) dateFormat).toPattern();
        } else {
            sb2 = new StringBuilder();
            sb2.append("DefaultDateTypeAdapter(");
            simpleName = dateFormat.getClass().getSimpleName();
        }
        sb2.append(simpleName);
        sb2.append(')');
        return sb2.toString();
    }
}
