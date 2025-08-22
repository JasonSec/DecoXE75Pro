package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.d;
import com.google.gson.internal.g;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final q f26127b = new q() {
        public <T> TypeAdapter<T> a(Gson gson, a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f26128a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f26128a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (d.e()) {
            arrayList.add(g.e(2, 2));
        }
    }

    private synchronized Date a(String str) {
        for (DateFormat parse : this.f26128a) {
            try {
                return parse.parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return h3.a.g(str, new ParsePosition(0));
        } catch (ParseException e10) {
            throw new JsonSyntaxException(str, e10);
        }
    }

    /* renamed from: b */
    public Date read(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.P() != JsonToken.NULL) {
            return a(aVar.N());
        }
        aVar.I();
        return null;
    }

    /* renamed from: c */
    public synchronized void write(c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.A();
        } else {
            cVar.l0(this.f26128a.get(0).format(date));
        }
    }
}
