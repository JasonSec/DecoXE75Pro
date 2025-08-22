package com.tplink.libtputility.tlv.adapter;

import com.tplink.libtputility.tlv.a;
import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.stream.c;
import java.lang.reflect.Type;
import java.util.Collection;

public class CollectionAdapterFactory implements e {

    /* renamed from: a  reason: collision with root package name */
    private final b f57248a;

    static final class Adapter<E> extends d<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final c<? extends Collection> f57249a;

        /* renamed from: b  reason: collision with root package name */
        private final d<E> f57250b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f57251c;

        Adapter(c<? extends Collection> cVar, d<E> dVar, boolean z10) {
            this.f57249a = cVar;
            this.f57250b = dVar;
            this.f57251c = z10;
        }

        /* JADX WARNING: Removed duplicated region for block: B:3:0x000c  */
        /* JADX WARNING: Removed duplicated region for block: B:4:0x001c  */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.util.Collection<E> read(com.tplink.libtputility.tlv.stream.a r4) {
            /*
                r3 = this;
                com.tplink.libtputility.tlv.adapter.c<? extends java.util.Collection> r0 = r3.f57249a
                java.lang.Object r0 = r0.a()
                java.util.Collection r0 = (java.util.Collection) r0
            L_0x0008:
                boolean r1 = r3.f57251c
                if (r1 == 0) goto L_0x001c
                com.tplink.libtputility.tlv.stream.a r1 = new com.tplink.libtputility.tlv.stream.a
                byte[] r2 = r4.q()
                r1.<init>(r2)
                com.tplink.libtputility.tlv.adapter.d<E> r2 = r3.f57250b
                java.lang.Object r1 = r2.read(r1)
                goto L_0x0022
            L_0x001c:
                com.tplink.libtputility.tlv.adapter.d<E> r1 = r3.f57250b
                java.lang.Object r1 = r1.read(r4)
            L_0x0022:
                r0.add(r1)
                boolean r1 = r4.d()
                if (r1 == 0) goto L_0x0035
                short r1 = r4.c()
                short r2 = r4.e()
                if (r1 == r2) goto L_0x0008
            L_0x0035:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.tlv.adapter.CollectionAdapterFactory.Adapter.read(com.tplink.libtputility.tlv.stream.a):java.util.Collection");
        }

        /* renamed from: b */
        public void write(c cVar, Collection<E> collection) {
            if (collection != null) {
                for (E next : collection) {
                    if (this.f57251c) {
                        c cVar2 = new c();
                        this.f57250b.write(cVar2, next);
                        cVar.g(cVar2.a());
                    } else {
                        this.f57250b.write(cVar, next);
                    }
                }
            }
        }
    }

    public CollectionAdapterFactory(b bVar) {
        this.f57248a = bVar;
    }

    public <T> d<T> a(a aVar, f<T> fVar) {
        Type[] b10;
        if (!Collection.class.isAssignableFrom(fVar.a()) || (b10 = fVar.b()) == null || b10.length < 1) {
            return null;
        }
        Type type = b10[0];
        if (!(type instanceof Class)) {
            return null;
        }
        return new Adapter(this.f57248a.b(fVar), aVar.d(new f(type)), ((Class) type).isAnnotationPresent(TLVStructure.class));
    }
}
