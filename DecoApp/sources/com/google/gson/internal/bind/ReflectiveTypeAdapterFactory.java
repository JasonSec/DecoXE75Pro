package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.c;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.f;
import com.google.gson.internal.h;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReflectiveTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.gson.internal.b f26139a;

    /* renamed from: b  reason: collision with root package name */
    private final c f26140b;

    /* renamed from: c  reason: collision with root package name */
    private final Excluder f26141c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f26142d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.gson.internal.reflect.b f26143e = com.google.gson.internal.reflect.b.a();

    public static final class Adapter<T> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private final f<T> f26144a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, b> f26145b;

        Adapter(f<T> fVar, Map<String, b> map) {
            this.f26144a = fVar;
            this.f26145b = map;
        }

        public T read(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.P() == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            T a10 = this.f26144a.a();
            try {
                aVar.c();
                while (aVar.q()) {
                    b bVar = this.f26145b.get(aVar.D());
                    if (bVar != null) {
                        if (bVar.f26155c) {
                            bVar.a(aVar, a10);
                        }
                    }
                    aVar.a1();
                }
                aVar.l();
                return a10;
            } catch (IllegalStateException e10) {
                throw new JsonSyntaxException((Throwable) e10);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        }

        public void write(com.google.gson.stream.c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.A();
                return;
            }
            cVar.g();
            try {
                for (b next : this.f26145b.values()) {
                    if (next.c(t10)) {
                        cVar.y(next.f26153a);
                        next.b(cVar, t10);
                    }
                }
                cVar.l();
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    class a extends b {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Field f26146d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f26147e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ TypeAdapter f26148f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Gson f26149g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f26150h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ boolean f26151i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, boolean z10, boolean z11, Field field, boolean z12, TypeAdapter typeAdapter, Gson gson, com.google.gson.reflect.a aVar, boolean z13) {
            super(str, z10, z11);
            this.f26146d = field;
            this.f26147e = z12;
            this.f26148f = typeAdapter;
            this.f26149g = gson;
            this.f26150h = aVar;
            this.f26151i = z13;
        }

        /* access modifiers changed from: package-private */
        public void a(com.google.gson.stream.a aVar, Object obj) throws IOException, IllegalAccessException {
            Object read = this.f26148f.read(aVar);
            if (read != null || !this.f26151i) {
                this.f26146d.set(obj, read);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(com.google.gson.stream.c cVar, Object obj) throws IOException, IllegalAccessException {
            (this.f26147e ? this.f26148f : new TypeAdapterRuntimeTypeWrapper(this.f26149g, this.f26148f, this.f26150h.getType())).write(cVar, this.f26146d.get(obj));
        }

        public boolean c(Object obj) throws IOException, IllegalAccessException {
            return this.f26154b && this.f26146d.get(obj) != obj;
        }
    }

    static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final String f26153a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f26154b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f26155c;

        protected b(String str, boolean z10, boolean z11) {
            this.f26153a = str;
            this.f26154b = z10;
            this.f26155c = z11;
        }

        /* access modifiers changed from: package-private */
        public abstract void a(com.google.gson.stream.a aVar, Object obj) throws IOException, IllegalAccessException;

        /* access modifiers changed from: package-private */
        public abstract void b(com.google.gson.stream.c cVar, Object obj) throws IOException, IllegalAccessException;

        /* access modifiers changed from: package-private */
        public abstract boolean c(Object obj) throws IOException, IllegalAccessException;
    }

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.b bVar, c cVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f26139a = bVar;
        this.f26140b = cVar;
        this.f26141c = excluder;
        this.f26142d = jsonAdapterAnnotationTypeAdapterFactory;
    }

    private b b(Gson gson, Field field, String str, com.google.gson.reflect.a<?> aVar, boolean z10, boolean z11) {
        Gson gson2 = gson;
        com.google.gson.reflect.a<?> aVar2 = aVar;
        boolean a10 = h.a(aVar.getRawType());
        Field field2 = field;
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter<?> b10 = jsonAdapter != null ? this.f26142d.b(this.f26139a, gson, aVar2, jsonAdapter) : null;
        boolean z12 = b10 != null;
        if (b10 == null) {
            b10 = gson.p(aVar2);
        }
        return new a(str, z10, z11, field, z12, b10, gson, aVar, a10);
    }

    static boolean d(Field field, boolean z10, Excluder excluder) {
        return !excluder.e(field.getType(), z10) && !excluder.h(field, z10);
    }

    private Map<String, b> e(Gson gson, com.google.gson.reflect.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = aVar.getType();
        com.google.gson.reflect.a<?> aVar2 = aVar;
        Class<? super Object> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z10 = false;
            int i10 = 0;
            while (i10 < length) {
                Field field = declaredFields[i10];
                boolean c10 = c(field, true);
                boolean c11 = c(field, z10);
                if (c10 || c11) {
                    this.f26143e.b(field);
                    Type p10 = C$Gson$Types.p(aVar2.getType(), cls2, field.getGenericType());
                    List<String> f10 = f(field);
                    int size = f10.size();
                    b bVar = null;
                    int i11 = z10;
                    while (i11 < size) {
                        String str = f10.get(i11);
                        boolean z11 = i11 != 0 ? z10 : c10;
                        String str2 = str;
                        int i12 = i11;
                        b bVar2 = bVar;
                        int i13 = size;
                        List<String> list = f10;
                        Field field2 = field;
                        bVar = bVar2 == null ? (b) linkedHashMap.put(str2, b(gson, field, str2, com.google.gson.reflect.a.get(p10), z11, c11)) : bVar2;
                        i11 = i12 + 1;
                        c10 = z11;
                        f10 = list;
                        size = i13;
                        field = field2;
                        z10 = false;
                    }
                    b bVar3 = bVar;
                    if (bVar3 != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar3.f26153a);
                    }
                }
                i10++;
                z10 = false;
            }
            aVar2 = com.google.gson.reflect.a.get(C$Gson$Types.p(aVar2.getType(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.getRawType();
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f26140b.translateName(field));
        }
        String value = serializedName.value();
        String[] alternate = serializedName.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String add : alternate) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        return new Adapter(this.f26139a.a(aVar), e(gson, aVar, rawType));
    }

    public boolean c(Field field, boolean z10) {
        return d(field, z10, this.f26141c);
    }
}
