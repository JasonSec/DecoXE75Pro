package com.tplink.apps.extensions.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import xd.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/extensions/json/Base64ListTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "", "", "Lcom/google/gson/stream/c;", "writer", "value", "Lkotlin/d1;", "write", "Lcom/google/gson/stream/a;", "reader", "read", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class Base64ListTypeAdapter extends TypeAdapter<List<? extends String>> {
    @NotNull
    public List<String> read(@NotNull a aVar) {
        f0.p(aVar, "reader");
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return new ArrayList();
        }
        aVar.a();
        ArrayList arrayList = new ArrayList();
        while (aVar.q()) {
            String N = aVar.N();
            if (!b.i(N)) {
                f0.o(N, "base64Str");
                if (!new Regex("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$").matches(N)) {
                    arrayList.add(N);
                }
            }
            N = xd.a.a(N);
            arrayList.add(N);
        }
        aVar.j();
        return arrayList;
    }

    public void write(@NotNull c cVar, @NotNull List<String> list) {
        f0.p(cVar, "writer");
        f0.p(list, "value");
        cVar.e();
        for (String e10 : list) {
            cVar.l0(xd.a.e(e10));
        }
        cVar.j();
    }
}
