package com.google.gson;

import com.google.gson.internal.bind.b;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

public abstract class TypeAdapter<T> {
    public final T fromJson(Reader reader) throws IOException {
        return read(new a(reader));
    }

    public final T fromJson(String str) throws IOException {
        return fromJson((Reader) new StringReader(str));
    }

    public final T fromJsonTree(i iVar) {
        try {
            return read(new com.google.gson.internal.bind.a(iVar));
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        }
    }

    public final TypeAdapter<T> nullSafe() {
        return new TypeAdapter<T>() {
            public T read(a aVar) throws IOException {
                if (aVar.P() != JsonToken.NULL) {
                    return TypeAdapter.this.read(aVar);
                }
                aVar.I();
                return null;
            }

            public void write(c cVar, T t10) throws IOException {
                if (t10 == null) {
                    cVar.A();
                } else {
                    TypeAdapter.this.write(cVar, t10);
                }
            }
        };
    }

    public abstract T read(a aVar) throws IOException;

    public final String toJson(T t10) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, t10);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void toJson(Writer writer, T t10) throws IOException {
        write(new c(writer), t10);
    }

    public final i toJsonTree(T t10) {
        try {
            b bVar = new b();
            write(bVar, t10);
            return bVar.E0();
        } catch (IOException e10) {
            throw new JsonIOException((Throwable) e10);
        }
    }

    public abstract void write(c cVar, T t10) throws IOException;
}
