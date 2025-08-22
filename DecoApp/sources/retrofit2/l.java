package retrofit2;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.u;
import okhttp3.y;

abstract class l<T> {

    class a extends l<Iterable<T>> {
        a() {
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable Iterable<T> iterable) throws IOException {
            if (iterable != null) {
                for (T a10 : iterable) {
                    l.this.a(qVar, a10);
                }
            }
        }
    }

    class b extends l<Object> {
        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable Object obj) throws IOException {
            if (obj != null) {
                int length = Array.getLength(obj);
                for (int i10 = 0; i10 < length; i10++) {
                    l.this.a(qVar, Array.get(obj, i10));
                }
            }
        }
    }

    static final class c<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103762a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103763b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, c0> f103764c;

        c(Method method, int i10, f<T, c0> fVar) {
            this.f103762a = method;
            this.f103763b = i10;
            this.f103764c = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) {
            if (t10 != null) {
                try {
                    qVar.l(this.f103764c.convert(t10));
                } catch (IOException e10) {
                    Method method = this.f103762a;
                    int i10 = this.f103763b;
                    throw v.q(method, e10, i10, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
                }
            } else {
                throw v.p(this.f103762a, this.f103763b, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    static final class d<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f103765a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f103766b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f103767c;

        d(String str, f<T, String> fVar, boolean z10) {
            this.f103765a = (String) v.b(str, "name == null");
            this.f103766b = fVar;
            this.f103767c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f103766b.convert(t10)) != null) {
                qVar.a(this.f103765a, convert, this.f103767c);
            }
        }
    }

    static final class e<T> extends l<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103768a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103769b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f103770c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f103771d;

        e(Method method, int i10, f<T, String> fVar, boolean z10) {
            this.f103768a = method;
            this.f103769b = i10;
            this.f103770c = fVar;
            this.f103771d = z10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            String convert = this.f103770c.convert(value);
                            if (convert != null) {
                                qVar.a(str, convert, this.f103771d);
                            } else {
                                Method method = this.f103768a;
                                int i10 = this.f103769b;
                                throw v.p(method, i10, "Field map value '" + value + "' converted to null by " + this.f103770c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f103768a;
                            int i11 = this.f103769b;
                            throw v.p(method2, i11, "Field map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw v.p(this.f103768a, this.f103769b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw v.p(this.f103768a, this.f103769b, "Field map was null.", new Object[0]);
        }
    }

    static final class f<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f103772a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f103773b;

        f(String str, f<T, String> fVar) {
            this.f103772a = (String) v.b(str, "name == null");
            this.f103773b = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f103773b.convert(t10)) != null) {
                qVar.b(this.f103772a, convert);
            }
        }
    }

    static final class g<T> extends l<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103774a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103775b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f103776c;

        g(Method method, int i10, f<T, String> fVar) {
            this.f103774a = method;
            this.f103775b = i10;
            this.f103776c = fVar;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            qVar.b(str, this.f103776c.convert(value));
                        } else {
                            Method method = this.f103774a;
                            int i10 = this.f103775b;
                            throw v.p(method, i10, "Header map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw v.p(this.f103774a, this.f103775b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw v.p(this.f103774a, this.f103775b, "Header map was null.", new Object[0]);
        }
    }

    static final class h extends l<u> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103777a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103778b;

        h(Method method, int i10) {
            this.f103777a = method;
            this.f103778b = i10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable u uVar) {
            if (uVar != null) {
                qVar.c(uVar);
                return;
            }
            throw v.p(this.f103777a, this.f103778b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    static final class i<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103779a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103780b;

        /* renamed from: c  reason: collision with root package name */
        private final u f103781c;

        /* renamed from: d  reason: collision with root package name */
        private final f<T, c0> f103782d;

        i(Method method, int i10, u uVar, f<T, c0> fVar) {
            this.f103779a = method;
            this.f103780b = i10;
            this.f103781c = uVar;
            this.f103782d = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) {
            if (t10 != null) {
                try {
                    qVar.d(this.f103781c, this.f103782d.convert(t10));
                } catch (IOException e10) {
                    Method method = this.f103779a;
                    int i10 = this.f103780b;
                    throw v.p(method, i10, "Unable to convert " + t10 + " to RequestBody", e10);
                }
            }
        }
    }

    static final class j<T> extends l<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103783a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103784b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, c0> f103785c;

        /* renamed from: d  reason: collision with root package name */
        private final String f103786d;

        j(Method method, int i10, f<T, c0> fVar, String str) {
            this.f103783a = method;
            this.f103784b = i10;
            this.f103785c = fVar;
            this.f103786d = str;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            qVar.d(u.k("Content-Disposition", "form-data; name=\"" + str + "\"", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, this.f103786d), this.f103785c.convert(value));
                        } else {
                            Method method = this.f103783a;
                            int i10 = this.f103784b;
                            throw v.p(method, i10, "Part map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw v.p(this.f103783a, this.f103784b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw v.p(this.f103783a, this.f103784b, "Part map was null.", new Object[0]);
        }
    }

    static final class k<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103787a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103788b;

        /* renamed from: c  reason: collision with root package name */
        private final String f103789c;

        /* renamed from: d  reason: collision with root package name */
        private final f<T, String> f103790d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f103791e;

        k(Method method, int i10, String str, f<T, String> fVar, boolean z10) {
            this.f103787a = method;
            this.f103788b = i10;
            this.f103789c = (String) v.b(str, "name == null");
            this.f103790d = fVar;
            this.f103791e = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) throws IOException {
            if (t10 != null) {
                qVar.f(this.f103789c, this.f103790d.convert(t10), this.f103791e);
                return;
            }
            Method method = this.f103787a;
            int i10 = this.f103788b;
            throw v.p(method, i10, "Path parameter \"" + this.f103789c + "\" value must not be null.", new Object[0]);
        }
    }

    /* renamed from: retrofit2.l$l  reason: collision with other inner class name */
    static final class C0738l<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f103792a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f103793b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f103794c;

        C0738l(String str, f<T, String> fVar, boolean z10) {
            this.f103792a = (String) v.b(str, "name == null");
            this.f103793b = fVar;
            this.f103794c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f103793b.convert(t10)) != null) {
                qVar.g(this.f103792a, convert, this.f103794c);
            }
        }
    }

    static final class m<T> extends l<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103795a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103796b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f103797c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f103798d;

        m(Method method, int i10, f<T, String> fVar, boolean z10) {
            this.f103795a = method;
            this.f103796b = i10;
            this.f103797c = fVar;
            this.f103798d = z10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            String convert = this.f103797c.convert(value);
                            if (convert != null) {
                                qVar.g(str, convert, this.f103798d);
                            } else {
                                Method method = this.f103795a;
                                int i10 = this.f103796b;
                                throw v.p(method, i10, "Query map value '" + value + "' converted to null by " + this.f103797c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f103795a;
                            int i11 = this.f103796b;
                            throw v.p(method2, i11, "Query map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw v.p(this.f103795a, this.f103796b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw v.p(this.f103795a, this.f103796b, "Query map was null", new Object[0]);
        }
    }

    static final class n<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        private final f<T, String> f103799a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f103800b;

        n(f<T, String> fVar, boolean z10) {
            this.f103799a = fVar;
            this.f103800b = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) throws IOException {
            if (t10 != null) {
                qVar.g(this.f103799a.convert(t10), (String) null, this.f103800b);
            }
        }
    }

    static final class o extends l<y.b> {

        /* renamed from: a  reason: collision with root package name */
        static final o f103801a = new o();

        private o() {
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(q qVar, @Nullable y.b bVar) {
            if (bVar != null) {
                qVar.e(bVar);
            }
        }
    }

    static final class p extends l<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f103802a;

        /* renamed from: b  reason: collision with root package name */
        private final int f103803b;

        p(Method method, int i10) {
            this.f103802a = method;
            this.f103803b = i10;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable Object obj) {
            if (obj != null) {
                qVar.m(obj);
                return;
            }
            throw v.p(this.f103802a, this.f103803b, "@Url parameter is null.", new Object[0]);
        }
    }

    static final class q<T> extends l<T> {

        /* renamed from: a  reason: collision with root package name */
        final Class<T> f103804a;

        q(Class<T> cls) {
            this.f103804a = cls;
        }

        /* access modifiers changed from: package-private */
        public void a(q qVar, @Nullable T t10) {
            qVar.h(this.f103804a, t10);
        }
    }

    l() {
    }

    /* access modifiers changed from: package-private */
    public abstract void a(q qVar, @Nullable T t10) throws IOException;

    /* access modifiers changed from: package-private */
    public final l<Object> b() {
        return new b();
    }

    /* access modifiers changed from: package-private */
    public final l<Iterable<T>> c() {
        return new a();
    }
}
