package com.tplink.apps.extensions.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/apps/extensions/json/Base64TypeAdapter;", "Lcom/google/gson/TypeAdapter;", "", "Lcom/google/gson/stream/c;", "out", "value", "Lkotlin/d1;", "write", "Lcom/google/gson/stream/a;", "in", "read", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class Base64TypeAdapter extends TypeAdapter<String> {
    @Nullable
    public String read(@NotNull a aVar) throws IOException {
        f0.p(aVar, "in");
        String N = aVar.N();
        if (!b.i(N)) {
            f0.o(N, "raw");
            if (!new Regex("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$").matches(N)) {
                td.a.A("Attention!!! illegal base64 string");
                return N;
            }
        }
        return xd.a.a(N);
    }

    public void write(@NotNull c cVar, @Nullable String str) throws IOException {
        f0.p(cVar, "out");
        if (str != null) {
            cVar.l0(xd.a.e(str));
        }
    }
}
