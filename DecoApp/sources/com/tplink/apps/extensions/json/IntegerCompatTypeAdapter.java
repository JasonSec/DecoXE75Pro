package com.tplink.apps.extensions.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/apps/extensions/json/IntegerCompatTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "", "Lcom/google/gson/stream/c;", "out", "value", "Lkotlin/d1;", "b", "Lcom/google/gson/stream/a;", "in", "a", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class IntegerCompatTypeAdapter extends TypeAdapter<Number> {
    @Nullable
    /* renamed from: a */
    public Number read(@NotNull a aVar) throws IOException {
        f0.p(aVar, "in");
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return null;
        }
        try {
            return Integer.valueOf(aVar.B());
        } catch (NumberFormatException unused) {
            aVar.a1();
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: b */
    public void write(@NotNull c cVar, @Nullable Number number) throws IOException {
        f0.p(cVar, "out");
        cVar.d0(number);
    }
}
