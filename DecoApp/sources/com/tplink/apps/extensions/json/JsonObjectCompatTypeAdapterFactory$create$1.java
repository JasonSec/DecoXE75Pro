package com.tplink.apps.extensions.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/tplink/apps/extensions/json/JsonObjectCompatTypeAdapterFactory$create$1", "Lcom/google/gson/TypeAdapter;", "Lcom/google/gson/stream/c;", "out", "value", "Lkotlin/d1;", "write", "(Lcom/google/gson/stream/c;Ljava/lang/Object;)V", "Lcom/google/gson/stream/a;", "in", "read", "(Lcom/google/gson/stream/a;)Ljava/lang/Object;", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class JsonObjectCompatTypeAdapterFactory$create$1 extends TypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TypeAdapter<T> f29723a;

    JsonObjectCompatTypeAdapterFactory$create$1(TypeAdapter<T> typeAdapter) {
        this.f29723a = typeAdapter;
    }

    @Nullable
    public T read(@NotNull a aVar) {
        f0.p(aVar, "in");
        try {
            return this.f29723a.read(aVar);
        } catch (IllegalStateException unused) {
            aVar.a1();
            return null;
        }
    }

    public void write(@NotNull c cVar, T t10) {
        f0.p(cVar, "out");
        this.f29723a.write(cVar, t10);
    }
}
