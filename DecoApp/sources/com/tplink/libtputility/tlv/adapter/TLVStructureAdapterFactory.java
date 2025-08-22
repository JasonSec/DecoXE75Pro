package com.tplink.libtputility.tlv.adapter;

import androidx.annotation.NonNull;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import com.tplink.libtputility.tlv.stream.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TLVStructureAdapterFactory implements e {

    /* renamed from: a  reason: collision with root package name */
    private final b f57277a;

    static final class Adapter<T> extends d<T> {

        /* renamed from: a  reason: collision with root package name */
        private final c<T> f57278a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<Short, b> f57279b;

        Adapter(c<T> cVar, Map<Short, b> map) {
            this.f57278a = cVar;
            this.f57279b = map;
        }

        public T read(com.tplink.libtputility.tlv.stream.a aVar) {
            try {
                T a10 = this.f57278a.a();
                while (aVar.d()) {
                    b bVar = this.f57279b.get(Short.valueOf(aVar.p()));
                    if (bVar != null) {
                        if (bVar.f57286d) {
                            bVar.a(aVar, a10);
                        }
                    }
                    aVar.q();
                }
                return a10;
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public void write(c cVar, T t10) {
            if (t10 != null) {
                try {
                    for (b next : this.f57279b.values()) {
                        if (next.f57285c) {
                            next.b(cVar, t10);
                        }
                    }
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    class a extends b {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f57280e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Field f57281f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(short s10, boolean z10, boolean z11, boolean z12, d dVar, Field field) {
            super(s10, z10, z11, z12);
            this.f57280e = dVar;
            this.f57281f = field;
        }

        public void a(com.tplink.libtputility.tlv.stream.a aVar, Object obj) throws IllegalAccessException {
            Object obj2;
            d dVar = this.f57280e;
            if (dVar != null) {
                if (this.f57284b) {
                    obj2 = this.f57280e.read(new com.tplink.libtputility.tlv.stream.a(aVar.q()));
                } else {
                    obj2 = dVar.read(aVar);
                }
                this.f57281f.set(obj, obj2);
            }
        }

        public void b(c cVar, Object obj) throws IllegalAccessException {
            Object obj2;
            if (this.f57280e != null && (obj2 = this.f57281f.get(obj)) != null) {
                cVar.p(this.f57283a);
                if (this.f57284b) {
                    c cVar2 = new c();
                    this.f57280e.write(cVar2, obj2);
                    cVar.g(cVar2.a());
                    return;
                }
                this.f57280e.write(cVar, obj2);
            }
        }
    }

    static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final short f57283a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f57284b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f57285c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f57286d;

        b(short s10, boolean z10, boolean z11, boolean z12) {
            this.f57283a = s10;
            this.f57284b = z10;
            this.f57285c = z11;
            this.f57286d = z12;
        }

        public abstract void a(com.tplink.libtputility.tlv.stream.a aVar, Object obj) throws IllegalAccessException;

        public abstract void b(c cVar, Object obj) throws IllegalAccessException;
    }

    public TLVStructureAdapterFactory(b bVar) {
        this.f57277a = bVar;
    }

    private b b(com.tplink.libtputility.tlv.a aVar, short s10, Field field, boolean z10, boolean z11) {
        Class<?> type = field.getType();
        Class cls = TLVCustomAdapter.class;
        return new a(s10, type.isAnnotationPresent(TLVStructure.class), z10, z11, c(aVar, new f(type, field.getGenericType()), field.isAnnotationPresent(cls) ? (TLVCustomAdapter) field.getAnnotation(cls) : null), field);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.libtputility.tlv.adapter.d<?> c(com.tplink.libtputility.tlv.a r3, com.tplink.libtputility.tlv.adapter.f<?> r4, com.tplink.libtputility.tlv.annotation.TLVCustomAdapter r5) {
        /*
            r2 = this;
            if (r5 == 0) goto L_0x0027
            com.tplink.libtputility.tlv.adapter.b r0 = r2.f57277a
            com.tplink.libtputility.tlv.adapter.f r1 = new com.tplink.libtputility.tlv.adapter.f
            java.lang.Class r5 = r5.value()
            r1.<init>(r5)
            com.tplink.libtputility.tlv.adapter.c r5 = r0.b(r1)
            java.lang.Object r5 = r5.a()
            boolean r0 = r5 instanceof com.tplink.libtputility.tlv.adapter.d
            if (r0 == 0) goto L_0x001c
            com.tplink.libtputility.tlv.adapter.d r5 = (com.tplink.libtputility.tlv.adapter.d) r5
            goto L_0x0028
        L_0x001c:
            boolean r0 = r5 instanceof com.tplink.libtputility.tlv.adapter.e
            if (r0 == 0) goto L_0x0027
            com.tplink.libtputility.tlv.adapter.e r5 = (com.tplink.libtputility.tlv.adapter.e) r5
            com.tplink.libtputility.tlv.adapter.d r5 = r5.a(r3, r4)
            goto L_0x0028
        L_0x0027:
            r5 = 0
        L_0x0028:
            if (r5 != 0) goto L_0x002e
            com.tplink.libtputility.tlv.adapter.d r5 = r3.d(r4)
        L_0x002e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.tlv.adapter.TLVStructureAdapterFactory.c(com.tplink.libtputility.tlv.a, com.tplink.libtputility.tlv.adapter.f, com.tplink.libtputility.tlv.annotation.TLVCustomAdapter):com.tplink.libtputility.tlv.adapter.d");
    }

    private Map<Short, b> d(com.tplink.libtputility.tlv.a aVar, f fVar) {
        Field field;
        List<Short> list;
        int i10;
        int i11;
        HashMap hashMap = new HashMap();
        for (Class<?> a10 = fVar.a(); a10 != Object.class; a10 = g.e(a10)) {
            Field[] declaredFields = a10.getDeclaredFields();
            short[] e10 = aVar.e();
            boolean z10 = e10 != null && e10.length > 0;
            for (Field field2 : declaredFields) {
                Class cls = TLVType.class;
                if (field2.isAnnotationPresent(cls)) {
                    field2.setAccessible(true);
                    List<Short> f10 = f((TLVType) field2.getAnnotation(cls));
                    int size = f10.size();
                    int i12 = 0;
                    boolean z11 = true;
                    while (i12 < size) {
                        boolean z12 = i12 != 0 ? false : z11;
                        short shortValue = f10.get(i12).shortValue();
                        if (!z10 || !g(e10, shortValue)) {
                            short s10 = shortValue;
                            i11 = i12;
                            i10 = size;
                            list = f10;
                            field = field2;
                            hashMap.put(Short.valueOf(s10), b(aVar, s10, field2, z12, true));
                        } else {
                            i11 = i12;
                            i10 = size;
                            list = f10;
                            field = field2;
                        }
                        i12 = i11 + 1;
                        z11 = z12;
                        size = i10;
                        f10 = list;
                        field2 = field;
                    }
                }
            }
        }
        return hashMap;
    }

    private <T> d<T> e(com.tplink.libtputility.tlv.a aVar, f<T> fVar, TLVCustomAdapter tLVCustomAdapter) {
        if (tLVCustomAdapter != null) {
            Object a10 = this.f57277a.b(new f(tLVCustomAdapter.value())).a();
            if (a10 instanceof d) {
                return (d) a10;
            }
            if (a10 instanceof e) {
                return ((e) a10).a(aVar, fVar);
            }
        }
        return null;
    }

    private List<Short> f(@NonNull TLVType tLVType) {
        short value = tLVType.value();
        short[] alternate = tLVType.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(Short.valueOf(value));
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(Short.valueOf(value));
        for (short valueOf : alternate) {
            arrayList.add(Short.valueOf(valueOf));
        }
        return arrayList;
    }

    private boolean g(short[] sArr, short s10) {
        for (short s11 : sArr) {
            if (s11 == s10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
        r0 = (com.tplink.libtputility.tlv.annotation.TLVCustomAdapter) r4.a().getAnnotation(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> com.tplink.libtputility.tlv.adapter.d<T> a(com.tplink.libtputility.tlv.a r3, com.tplink.libtputility.tlv.adapter.f<T> r4) {
        /*
            r2 = this;
            java.lang.Class r0 = r4.a()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 != 0) goto L_0x000e
            r3 = 0
            return r3
        L_0x000e:
            java.lang.Class r0 = r4.a()
            java.lang.Class<com.tplink.libtputility.tlv.annotation.TLVCustomAdapter> r1 = com.tplink.libtputility.tlv.annotation.TLVCustomAdapter.class
            boolean r0 = r0.isAnnotationPresent(r1)
            if (r0 == 0) goto L_0x002b
            java.lang.Class r0 = r4.a()
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            com.tplink.libtputility.tlv.annotation.TLVCustomAdapter r0 = (com.tplink.libtputility.tlv.annotation.TLVCustomAdapter) r0
            if (r0 == 0) goto L_0x002b
            com.tplink.libtputility.tlv.adapter.d r3 = r2.e(r3, r4, r0)
            return r3
        L_0x002b:
            com.tplink.libtputility.tlv.adapter.TLVStructureAdapterFactory$Adapter r0 = new com.tplink.libtputility.tlv.adapter.TLVStructureAdapterFactory$Adapter
            com.tplink.libtputility.tlv.adapter.b r1 = r2.f57277a
            com.tplink.libtputility.tlv.adapter.c r1 = r1.b(r4)
            java.util.Map r3 = r2.d(r3, r4)
            r0.<init>(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.tlv.adapter.TLVStructureAdapterFactory.a(com.tplink.libtputility.tlv.a, com.tplink.libtputility.tlv.adapter.f):com.tplink.libtputility.tlv.adapter.d");
    }
}
