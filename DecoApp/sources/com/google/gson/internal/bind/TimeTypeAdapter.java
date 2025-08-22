package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public final class TimeTypeAdapter extends TypeAdapter<Time> {

    /* renamed from: b  reason: collision with root package name */
    public static final q f26158b = new q() {
        public <T> TypeAdapter<T> a(Gson gson, a<T> aVar) {
            if (aVar.getRawType() == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f26159a = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: a */
    public synchronized Time read(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return null;
        }
        try {
            return new Time(this.f26159a.parse(aVar.N()).getTime());
        } catch (ParseException e10) {
            throw new JsonSyntaxException((Throwable) e10);
        }
    }

    /* renamed from: b */
    public synchronized void write(c cVar, Time time) throws IOException {
        cVar.l0(time == null ? null : this.f26159a.format(time));
    }
}
