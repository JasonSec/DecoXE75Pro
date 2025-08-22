package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public final class SqlDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final q f26156b = new q() {
        public <T> TypeAdapter<T> a(Gson gson, a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f26157a = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: a */
    public synchronized Date read(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return null;
        }
        try {
            return new Date(this.f26157a.parse(aVar.N()).getTime());
        } catch (ParseException e10) {
            throw new JsonSyntaxException((Throwable) e10);
        }
    }

    /* renamed from: b */
    public synchronized void write(c cVar, Date date) throws IOException {
        cVar.l0(date == null ? null : this.f26157a.format(date));
    }
}
