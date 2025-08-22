package retrofit2;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kl.c;
import okhttp3.b0;
import okhttp3.u;
import okhttp3.v;
import okhttp3.x;
import okhttp3.y;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;
import retrofit2.l;

final class r {

    /* renamed from: a  reason: collision with root package name */
    private final Method f103823a;

    /* renamed from: b  reason: collision with root package name */
    private final v f103824b;

    /* renamed from: c  reason: collision with root package name */
    final String f103825c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f103826d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final u f103827e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final x f103828f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f103829g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f103830h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f103831i;

    /* renamed from: j  reason: collision with root package name */
    private final l<?>[] f103832j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f103833k;

    static final class a {

        /* renamed from: x  reason: collision with root package name */
        private static final String f103834x = "[a-zA-Z][a-zA-Z0-9_-]*";

        /* renamed from: y  reason: collision with root package name */
        private static final Pattern f103835y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: z  reason: collision with root package name */
        private static final Pattern f103836z = Pattern.compile(f103834x);

        /* renamed from: a  reason: collision with root package name */
        final t f103837a;

        /* renamed from: b  reason: collision with root package name */
        final Method f103838b;

        /* renamed from: c  reason: collision with root package name */
        final Annotation[] f103839c;

        /* renamed from: d  reason: collision with root package name */
        final Annotation[][] f103840d;

        /* renamed from: e  reason: collision with root package name */
        final Type[] f103841e;

        /* renamed from: f  reason: collision with root package name */
        boolean f103842f;

        /* renamed from: g  reason: collision with root package name */
        boolean f103843g;

        /* renamed from: h  reason: collision with root package name */
        boolean f103844h;

        /* renamed from: i  reason: collision with root package name */
        boolean f103845i;

        /* renamed from: j  reason: collision with root package name */
        boolean f103846j;

        /* renamed from: k  reason: collision with root package name */
        boolean f103847k;

        /* renamed from: l  reason: collision with root package name */
        boolean f103848l;

        /* renamed from: m  reason: collision with root package name */
        boolean f103849m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        String f103850n;

        /* renamed from: o  reason: collision with root package name */
        boolean f103851o;

        /* renamed from: p  reason: collision with root package name */
        boolean f103852p;

        /* renamed from: q  reason: collision with root package name */
        boolean f103853q;
        @Nullable

        /* renamed from: r  reason: collision with root package name */
        String f103854r;
        @Nullable

        /* renamed from: s  reason: collision with root package name */
        u f103855s;
        @Nullable

        /* renamed from: t  reason: collision with root package name */
        x f103856t;
        @Nullable

        /* renamed from: u  reason: collision with root package name */
        Set<String> f103857u;
        @Nullable

        /* renamed from: v  reason: collision with root package name */
        l<?>[] f103858v;

        /* renamed from: w  reason: collision with root package name */
        boolean f103859w;

        a(t tVar, Method method) {
            this.f103837a = tVar;
            this.f103838b = method;
            this.f103839c = method.getAnnotations();
            this.f103841e = method.getGenericParameterTypes();
            this.f103840d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        private u c(String[] strArr) {
            u.a aVar = new u.a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw v.n(this.f103838b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f103856t = x.c(trim);
                    } catch (IllegalArgumentException e10) {
                        throw v.o(this.f103838b, e10, "Malformed content type: %s", trim);
                    }
                } else {
                    aVar.b(substring, trim);
                }
            }
            return aVar.h();
        }

        private void d(String str, String str2, boolean z10) {
            String str3 = this.f103850n;
            if (str3 == null) {
                this.f103850n = str;
                this.f103851o = z10;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (f103835y.matcher(substring).find()) {
                            throw v.n(this.f103838b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.f103854r = str2;
                    this.f103857u = h(str2);
                    return;
                }
                return;
            }
            throw v.n(this.f103838b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        private void e(Annotation annotation) {
            String value;
            String str;
            String value2;
            String str2;
            if (annotation instanceof DELETE) {
                value = ((DELETE) annotation).value();
                str = c.f87122e;
            } else if (annotation instanceof GET) {
                value = ((GET) annotation).value();
                str = "GET";
            } else if (annotation instanceof HEAD) {
                value = ((HEAD) annotation).value();
                str = c.f87119b;
            } else {
                if (annotation instanceof PATCH) {
                    value2 = ((PATCH) annotation).value();
                    str2 = "PATCH";
                } else if (annotation instanceof POST) {
                    value2 = ((POST) annotation).value();
                    str2 = "POST";
                } else if (annotation instanceof PUT) {
                    value2 = ((PUT) annotation).value();
                    str2 = "PUT";
                } else if (annotation instanceof OPTIONS) {
                    value = ((OPTIONS) annotation).value();
                    str = c.f87123f;
                } else if (annotation instanceof HTTP) {
                    HTTP http = (HTTP) annotation;
                    d(http.method(), http.path(), http.hasBody());
                    return;
                } else if (annotation instanceof Headers) {
                    String[] value3 = ((Headers) annotation).value();
                    if (value3.length != 0) {
                        this.f103855s = c(value3);
                        return;
                    }
                    throw v.n(this.f103838b, "@Headers annotation is empty.", new Object[0]);
                } else if (annotation instanceof Multipart) {
                    if (!this.f103852p) {
                        this.f103853q = true;
                        return;
                    }
                    throw v.n(this.f103838b, "Only one encoding annotation is allowed.", new Object[0]);
                } else if (!(annotation instanceof FormUrlEncoded)) {
                    return;
                } else {
                    if (!this.f103853q) {
                        this.f103852p = true;
                        return;
                    }
                    throw v.n(this.f103838b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                d(str2, value2, true);
                return;
            }
            d(str, value, false);
        }

        @Nullable
        private l<?> f(int i10, Type type, @Nullable Annotation[] annotationArr, boolean z10) {
            l<?> lVar;
            if (annotationArr != null) {
                lVar = null;
                for (Annotation g10 : annotationArr) {
                    l<?> g11 = g(i10, type, annotationArr, g10);
                    if (g11 != null) {
                        if (lVar == null) {
                            lVar = g11;
                        } else {
                            throw v.p(this.f103838b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            } else {
                lVar = null;
            }
            if (lVar != null) {
                return lVar;
            }
            if (z10) {
                try {
                    if (v.i(type) == kotlin.coroutines.c.class) {
                        this.f103859w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw v.p(this.f103838b, i10, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        private l<?> g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            Class<String> cls = String.class;
            if (annotation instanceof Url) {
                j(i10, type);
                if (this.f103849m) {
                    throw v.p(this.f103838b, i10, "Multiple @Url method annotations found.", new Object[0]);
                } else if (this.f103845i) {
                    throw v.p(this.f103838b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f103846j) {
                    throw v.p(this.f103838b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                } else if (this.f103847k) {
                    throw v.p(this.f103838b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f103848l) {
                    throw v.p(this.f103838b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f103854r == null) {
                    this.f103849m = true;
                    if (type == v.class || type == cls || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                        return new l.p(this.f103838b, i10);
                    }
                    throw v.p(this.f103838b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                } else {
                    throw v.p(this.f103838b, i10, "@Url cannot be used with @%s URL", this.f103850n);
                }
            } else if (annotation instanceof Path) {
                j(i10, type);
                if (this.f103846j) {
                    throw v.p(this.f103838b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                } else if (this.f103847k) {
                    throw v.p(this.f103838b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f103848l) {
                    throw v.p(this.f103838b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f103849m) {
                    throw v.p(this.f103838b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f103854r != null) {
                    this.f103845i = true;
                    Path path = (Path) annotation;
                    String value = path.value();
                    i(i10, value);
                    return new l.k(this.f103838b, i10, value, this.f103837a.p(type, annotationArr), path.encoded());
                } else {
                    throw v.p(this.f103838b, i10, "@Path can only be used with relative url on @%s", this.f103850n);
                }
            } else {
                Class<Iterable> cls2 = Iterable.class;
                if (annotation instanceof Query) {
                    j(i10, type);
                    Query query = (Query) annotation;
                    String value2 = query.value();
                    boolean encoded = query.encoded();
                    Class<?> i11 = v.i(type);
                    this.f103846j = true;
                    if (cls2.isAssignableFrom(i11)) {
                        if (type instanceof ParameterizedType) {
                            return new l.C0738l(value2, this.f103837a.p(v.h(0, (ParameterizedType) type), annotationArr), encoded).c();
                        }
                        throw v.p(this.f103838b, i10, i11.getSimpleName() + " must include generic type (e.g., " + i11.getSimpleName() + "<String>)", new Object[0]);
                    } else if (!i11.isArray()) {
                        return new l.C0738l(value2, this.f103837a.p(type, annotationArr), encoded);
                    } else {
                        return new l.C0738l(value2, this.f103837a.p(a(i11.getComponentType()), annotationArr), encoded).b();
                    }
                } else if (annotation instanceof QueryName) {
                    j(i10, type);
                    boolean encoded2 = ((QueryName) annotation).encoded();
                    Class<?> i12 = v.i(type);
                    this.f103847k = true;
                    if (cls2.isAssignableFrom(i12)) {
                        if (type instanceof ParameterizedType) {
                            return new l.n(this.f103837a.p(v.h(0, (ParameterizedType) type), annotationArr), encoded2).c();
                        }
                        throw v.p(this.f103838b, i10, i12.getSimpleName() + " must include generic type (e.g., " + i12.getSimpleName() + "<String>)", new Object[0]);
                    } else if (!i12.isArray()) {
                        return new l.n(this.f103837a.p(type, annotationArr), encoded2);
                    } else {
                        return new l.n(this.f103837a.p(a(i12.getComponentType()), annotationArr), encoded2).b();
                    }
                } else {
                    Class<Map> cls3 = Map.class;
                    if (annotation instanceof QueryMap) {
                        j(i10, type);
                        Class<?> i13 = v.i(type);
                        this.f103848l = true;
                        if (cls3.isAssignableFrom(i13)) {
                            Type j10 = v.j(type, i13, cls3);
                            if (j10 instanceof ParameterizedType) {
                                ParameterizedType parameterizedType = (ParameterizedType) j10;
                                Type h10 = v.h(0, parameterizedType);
                                if (cls == h10) {
                                    return new l.m(this.f103838b, i10, this.f103837a.p(v.h(1, parameterizedType), annotationArr), ((QueryMap) annotation).encoded());
                                }
                                throw v.p(this.f103838b, i10, "@QueryMap keys must be of type String: " + h10, new Object[0]);
                            }
                            throw v.p(this.f103838b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                        }
                        throw v.p(this.f103838b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                    } else if (annotation instanceof Header) {
                        j(i10, type);
                        String value3 = ((Header) annotation).value();
                        Class<?> i14 = v.i(type);
                        if (cls2.isAssignableFrom(i14)) {
                            if (type instanceof ParameterizedType) {
                                return new l.f(value3, this.f103837a.p(v.h(0, (ParameterizedType) type), annotationArr)).c();
                            }
                            throw v.p(this.f103838b, i10, i14.getSimpleName() + " must include generic type (e.g., " + i14.getSimpleName() + "<String>)", new Object[0]);
                        } else if (!i14.isArray()) {
                            return new l.f(value3, this.f103837a.p(type, annotationArr));
                        } else {
                            return new l.f(value3, this.f103837a.p(a(i14.getComponentType()), annotationArr)).b();
                        }
                    } else if (annotation instanceof HeaderMap) {
                        if (type == u.class) {
                            return new l.h(this.f103838b, i10);
                        }
                        j(i10, type);
                        Class<?> i15 = v.i(type);
                        if (cls3.isAssignableFrom(i15)) {
                            Type j11 = v.j(type, i15, cls3);
                            if (j11 instanceof ParameterizedType) {
                                ParameterizedType parameterizedType2 = (ParameterizedType) j11;
                                Type h11 = v.h(0, parameterizedType2);
                                if (cls == h11) {
                                    return new l.g(this.f103838b, i10, this.f103837a.p(v.h(1, parameterizedType2), annotationArr));
                                }
                                throw v.p(this.f103838b, i10, "@HeaderMap keys must be of type String: " + h11, new Object[0]);
                            }
                            throw v.p(this.f103838b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                        }
                        throw v.p(this.f103838b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
                    } else if (annotation instanceof Field) {
                        j(i10, type);
                        if (this.f103852p) {
                            Field field = (Field) annotation;
                            String value4 = field.value();
                            boolean encoded3 = field.encoded();
                            this.f103842f = true;
                            Class<?> i16 = v.i(type);
                            if (cls2.isAssignableFrom(i16)) {
                                if (type instanceof ParameterizedType) {
                                    return new l.d(value4, this.f103837a.p(v.h(0, (ParameterizedType) type), annotationArr), encoded3).c();
                                }
                                throw v.p(this.f103838b, i10, i16.getSimpleName() + " must include generic type (e.g., " + i16.getSimpleName() + "<String>)", new Object[0]);
                            } else if (!i16.isArray()) {
                                return new l.d(value4, this.f103837a.p(type, annotationArr), encoded3);
                            } else {
                                return new l.d(value4, this.f103837a.p(a(i16.getComponentType()), annotationArr), encoded3).b();
                            }
                        } else {
                            throw v.p(this.f103838b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                        }
                    } else if (annotation instanceof FieldMap) {
                        j(i10, type);
                        if (this.f103852p) {
                            Class<?> i17 = v.i(type);
                            if (cls3.isAssignableFrom(i17)) {
                                Type j12 = v.j(type, i17, cls3);
                                if (j12 instanceof ParameterizedType) {
                                    ParameterizedType parameterizedType3 = (ParameterizedType) j12;
                                    Type h12 = v.h(0, parameterizedType3);
                                    if (cls == h12) {
                                        f p10 = this.f103837a.p(v.h(1, parameterizedType3), annotationArr);
                                        this.f103842f = true;
                                        return new l.e(this.f103838b, i10, p10, ((FieldMap) annotation).encoded());
                                    }
                                    throw v.p(this.f103838b, i10, "@FieldMap keys must be of type String: " + h12, new Object[0]);
                                }
                                throw v.p(this.f103838b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                            }
                            throw v.p(this.f103838b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                        }
                        throw v.p(this.f103838b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                    } else {
                        Class<y.b> cls4 = y.b.class;
                        if (annotation instanceof Part) {
                            j(i10, type);
                            if (this.f103853q) {
                                Part part = (Part) annotation;
                                this.f103843g = true;
                                String value5 = part.value();
                                Class<?> i18 = v.i(type);
                                if (!value5.isEmpty()) {
                                    u k10 = u.k("Content-Disposition", "form-data; name=\"" + value5 + "\"", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, part.encoding());
                                    if (cls2.isAssignableFrom(i18)) {
                                        if (type instanceof ParameterizedType) {
                                            Type h13 = v.h(0, (ParameterizedType) type);
                                            if (!cls4.isAssignableFrom(v.i(h13))) {
                                                return new l.i(this.f103838b, i10, k10, this.f103837a.n(h13, annotationArr, this.f103839c)).c();
                                            }
                                            throw v.p(this.f103838b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                        }
                                        throw v.p(this.f103838b, i10, i18.getSimpleName() + " must include generic type (e.g., " + i18.getSimpleName() + "<String>)", new Object[0]);
                                    } else if (i18.isArray()) {
                                        Class<?> a10 = a(i18.getComponentType());
                                        if (!cls4.isAssignableFrom(a10)) {
                                            return new l.i(this.f103838b, i10, k10, this.f103837a.n(a10, annotationArr, this.f103839c)).b();
                                        }
                                        throw v.p(this.f103838b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                    } else if (!cls4.isAssignableFrom(i18)) {
                                        return new l.i(this.f103838b, i10, k10, this.f103837a.n(type, annotationArr, this.f103839c));
                                    } else {
                                        throw v.p(this.f103838b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                    }
                                } else if (cls2.isAssignableFrom(i18)) {
                                    if (!(type instanceof ParameterizedType)) {
                                        throw v.p(this.f103838b, i10, i18.getSimpleName() + " must include generic type (e.g., " + i18.getSimpleName() + "<String>)", new Object[0]);
                                    } else if (cls4.isAssignableFrom(v.i(v.h(0, (ParameterizedType) type)))) {
                                        return l.o.f103801a.c();
                                    } else {
                                        throw v.p(this.f103838b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                    }
                                } else if (i18.isArray()) {
                                    if (cls4.isAssignableFrom(i18.getComponentType())) {
                                        return l.o.f103801a.b();
                                    }
                                    throw v.p(this.f103838b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                } else if (cls4.isAssignableFrom(i18)) {
                                    return l.o.f103801a;
                                } else {
                                    throw v.p(this.f103838b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                }
                            } else {
                                throw v.p(this.f103838b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                            }
                        } else if (annotation instanceof PartMap) {
                            j(i10, type);
                            if (this.f103853q) {
                                this.f103843g = true;
                                Class<?> i19 = v.i(type);
                                if (cls3.isAssignableFrom(i19)) {
                                    Type j13 = v.j(type, i19, cls3);
                                    if (j13 instanceof ParameterizedType) {
                                        ParameterizedType parameterizedType4 = (ParameterizedType) j13;
                                        Type h14 = v.h(0, parameterizedType4);
                                        if (cls == h14) {
                                            Type h15 = v.h(1, parameterizedType4);
                                            if (!cls4.isAssignableFrom(v.i(h15))) {
                                                return new l.j(this.f103838b, i10, this.f103837a.n(h15, annotationArr, this.f103839c), ((PartMap) annotation).encoding());
                                            }
                                            throw v.p(this.f103838b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                        }
                                        throw v.p(this.f103838b, i10, "@PartMap keys must be of type String: " + h14, new Object[0]);
                                    }
                                    throw v.p(this.f103838b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                }
                                throw v.p(this.f103838b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                            }
                            throw v.p(this.f103838b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                        } else if (annotation instanceof Body) {
                            j(i10, type);
                            if (this.f103852p || this.f103853q) {
                                throw v.p(this.f103838b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                            } else if (!this.f103844h) {
                                try {
                                    f n10 = this.f103837a.n(type, annotationArr, this.f103839c);
                                    this.f103844h = true;
                                    return new l.c(this.f103838b, i10, n10);
                                } catch (RuntimeException e10) {
                                    throw v.q(this.f103838b, e10, i10, "Unable to create @Body converter for %s", type);
                                }
                            } else {
                                throw v.p(this.f103838b, i10, "Multiple @Body method annotations found.", new Object[0]);
                            }
                        } else if (!(annotation instanceof Tag)) {
                            return null;
                        } else {
                            j(i10, type);
                            Class<?> i20 = v.i(type);
                            int i21 = i10 - 1;
                            while (i21 >= 0) {
                                l<?> lVar = this.f103858v[i21];
                                if (!(lVar instanceof l.q) || !((l.q) lVar).f103804a.equals(i20)) {
                                    i21--;
                                } else {
                                    throw v.p(this.f103838b, i10, "@Tag type " + i20.getName() + " is duplicate of parameter #" + (i21 + 1) + " and would always overwrite its value.", new Object[0]);
                                }
                            }
                            return new l.q(i20);
                        }
                    }
                }
            }
        }

        static Set<String> h(String str) {
            Matcher matcher = f103835y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i10, String str) {
            if (!f103836z.matcher(str).matches()) {
                throw v.p(this.f103838b, i10, "@Path parameter name must match %s. Found: %s", f103835y.pattern(), str);
            } else if (!this.f103857u.contains(str)) {
                throw v.p(this.f103838b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f103854r, str);
            }
        }

        private void j(int i10, Type type) {
            if (v.k(type)) {
                throw v.p(this.f103838b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        /* access modifiers changed from: package-private */
        public r b() {
            for (Annotation e10 : this.f103839c) {
                e(e10);
            }
            if (this.f103850n != null) {
                if (!this.f103851o) {
                    if (this.f103853q) {
                        throw v.n(this.f103838b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (this.f103852p) {
                        throw v.n(this.f103838b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f103840d.length;
                this.f103858v = new l[length];
                int i10 = length - 1;
                int i11 = 0;
                while (true) {
                    boolean z10 = true;
                    if (i11 >= length) {
                        break;
                    }
                    l<?>[] lVarArr = this.f103858v;
                    Type type = this.f103841e[i11];
                    Annotation[] annotationArr = this.f103840d[i11];
                    if (i11 != i10) {
                        z10 = false;
                    }
                    lVarArr[i11] = f(i11, type, annotationArr, z10);
                    i11++;
                }
                if (this.f103854r != null || this.f103849m) {
                    boolean z11 = this.f103852p;
                    if (!z11 && !this.f103853q && !this.f103851o && this.f103844h) {
                        throw v.n(this.f103838b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    } else if (z11 && !this.f103842f) {
                        throw v.n(this.f103838b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    } else if (!this.f103853q || this.f103843g) {
                        return new r(this);
                    } else {
                        throw v.n(this.f103838b, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                } else {
                    throw v.n(this.f103838b, "Missing either @%s URL or @Url parameter.", this.f103850n);
                }
            } else {
                throw v.n(this.f103838b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
    }

    r(a aVar) {
        this.f103823a = aVar.f103838b;
        this.f103824b = aVar.f103837a.f103865c;
        this.f103825c = aVar.f103850n;
        this.f103826d = aVar.f103854r;
        this.f103827e = aVar.f103855s;
        this.f103828f = aVar.f103856t;
        this.f103829g = aVar.f103851o;
        this.f103830h = aVar.f103852p;
        this.f103831i = aVar.f103853q;
        this.f103832j = aVar.f103858v;
        this.f103833k = aVar.f103859w;
    }

    static r b(t tVar, Method method) {
        return new a(tVar, method).b();
    }

    /* access modifiers changed from: package-private */
    public b0 a(Object[] objArr) throws IOException {
        l<?>[] lVarArr = this.f103832j;
        int length = objArr.length;
        if (length == lVarArr.length) {
            q qVar = new q(this.f103825c, this.f103824b, this.f103826d, this.f103827e, this.f103828f, this.f103829g, this.f103830h, this.f103831i);
            if (this.f103833k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(objArr[i10]);
                lVarArr[i10].a(qVar, objArr[i10]);
            }
            return qVar.k().o(i.class, new i(this.f103823a, arrayList)).b();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + lVarArr.length + ")");
    }
}
