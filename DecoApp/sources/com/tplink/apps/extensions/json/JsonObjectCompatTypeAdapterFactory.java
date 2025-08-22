package com.tplink.apps.extensions.json;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.reflect.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/extensions/json/JsonObjectCompatTypeAdapterFactory;", "Lcom/google/gson/q;", "T", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/reflect/a;", "type", "Lcom/google/gson/TypeAdapter;", "a", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class JsonObjectCompatTypeAdapterFactory implements q {
    @NotNull
    public <T> TypeAdapter<T> a(@NotNull Gson gson, @NotNull a<T> aVar) {
        f0.p(gson, "gson");
        f0.p(aVar, "type");
        TypeAdapter<T> r10 = gson.r(this, aVar);
        f0.o(r10, "gson.getDelegateAdapter(this, type)");
        return new JsonObjectCompatTypeAdapterFactory$create$1(r10);
    }
}
