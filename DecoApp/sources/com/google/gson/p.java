package com.google.gson;

import com.google.gson.internal.i;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.google.gson.stream.a;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class p implements Iterator<i> {

    /* renamed from: a  reason: collision with root package name */
    private final a f26253a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f26254b;

    public p(Reader reader) {
        a aVar = new a(reader);
        this.f26253a = aVar;
        aVar.l0(true);
        this.f26254b = new Object();
    }

    public p(String str) {
        this((Reader) new StringReader(str));
    }

    /* renamed from: a */
    public i next() throws JsonParseException {
        if (hasNext()) {
            try {
                return i.a(this.f26253a);
            } catch (StackOverflowError e10) {
                throw new JsonParseException("Failed parsing JSON source to Json", e10);
            } catch (OutOfMemoryError e11) {
                throw new JsonParseException("Failed parsing JSON source to Json", e11);
            } catch (JsonParseException e12) {
                e = e12;
                if (e.getCause() instanceof EOFException) {
                    e = new NoSuchElementException();
                }
                throw e;
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    public boolean hasNext() {
        boolean z10;
        synchronized (this.f26254b) {
            try {
                z10 = this.f26253a.P() != JsonToken.END_DOCUMENT;
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            } catch (IOException e11) {
                throw new JsonIOException((Throwable) e11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
