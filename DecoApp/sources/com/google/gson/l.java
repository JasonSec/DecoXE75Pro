package com.google.gson;

import com.google.gson.internal.i;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.google.gson.stream.a;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public final class l {
    public static i d(a aVar) throws JsonIOException, JsonSyntaxException {
        boolean r10 = aVar.r();
        aVar.l0(true);
        try {
            i a10 = i.a(aVar);
            aVar.l0(r10);
            return a10;
        } catch (StackOverflowError e10) {
            throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e10);
        } catch (OutOfMemoryError e11) {
            throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e11);
        } catch (Throwable th2) {
            aVar.l0(r10);
            throw th2;
        }
    }

    public static i e(Reader reader) throws JsonIOException, JsonSyntaxException {
        try {
            a aVar = new a(reader);
            i d10 = d(aVar);
            if (!d10.J()) {
                if (aVar.P() != JsonToken.END_DOCUMENT) {
                    throw new JsonSyntaxException("Did not consume the entire document.");
                }
            }
            return d10;
        } catch (MalformedJsonException e10) {
            throw new JsonSyntaxException((Throwable) e10);
        } catch (IOException e11) {
            throw new JsonIOException((Throwable) e11);
        } catch (NumberFormatException e12) {
            throw new JsonSyntaxException((Throwable) e12);
        }
    }

    public static i f(String str) throws JsonSyntaxException {
        return e(new StringReader(str));
    }

    @Deprecated
    public i a(a aVar) throws JsonIOException, JsonSyntaxException {
        return d(aVar);
    }

    @Deprecated
    public i b(Reader reader) throws JsonIOException, JsonSyntaxException {
        return e(reader);
    }

    @Deprecated
    public i c(String str) throws JsonSyntaxException {
        return f(str);
    }
}
