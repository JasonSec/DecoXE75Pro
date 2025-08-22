package vp;

import java.io.ByteArrayInputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.error.NoPropertyFileFoundException;
import org.koin.core.logger.Level;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004J)\u0010\u000e\u001a\u00020\b\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002J\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\bR \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Lvp/b;", "", "", "content", "Ljava/util/Properties;", "e", "", "properties", "Lkotlin/d1;", "f", "g", "T", "key", "value", "h", "(Ljava/lang/String;Ljava/lang/Object;)V", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "fileName", "d", "c", "a", "", "Ljava/util/Map;", "values", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f104406a = new ConcurrentHashMap();

    private final Properties e(String str) {
        Properties properties = new Properties();
        Charset charset = d.f92868b;
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            f0.h(bytes, "(this as java.lang.String).getBytes(charset)");
            properties.load(new ByteArrayInputStream(bytes));
            return properties;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public final void a() {
        this.f104406a.clear();
    }

    @Nullable
    public final <T> T b(@NotNull String str) {
        f0.q(str, "key");
        T t10 = this.f104406a.get(str);
        if (!(t10 instanceof Object)) {
            return null;
        }
        return t10;
    }

    public final void c() {
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            aVar.b().a("load properties from environment");
        }
        Properties properties = System.getProperties();
        f0.h(properties, "sysProperties");
        g(properties);
        Map<String, String> map = System.getenv();
        f0.h(map, "System.getenv()");
        Properties properties2 = new Properties();
        properties2.putAll(map);
        g(properties2);
    }

    public final void d(@NotNull String str) {
        String str2;
        f0.q(str, "fileName");
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            sp.b b10 = aVar.b();
            b10.a("load properties from " + str);
        }
        URL resource = Koin.class.getResource(str);
        if (resource != null) {
            str2 = new String(TextStreamsKt.i(resource), d.f92868b);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            if (aVar.b().e(Level.INFO)) {
                sp.b b11 = aVar.b();
                b11.d("loaded properties from file:'" + str + '\'');
            }
            g(e(str2));
            return;
        }
        throw new NoPropertyFileFoundException("No properties found for file '" + str + '\'');
    }

    public final void f(@NotNull Map<String, ? extends Object> map) {
        f0.q(map, "properties");
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            sp.b b10 = aVar.b();
            b10.a("load " + map.size() + " properties");
        }
        this.f104406a.putAll(map);
    }

    public final void g(@NotNull Properties properties) {
        f0.q(properties, "properties");
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            sp.b b10 = aVar.b();
            b10.a("load " + properties.size() + " properties");
        }
        Map D0 = u0.D0(properties);
        if (D0 != null) {
            for (Map.Entry entry : D0.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                h(str, xp.b.b(str2) ? Integer.valueOf(Integer.parseInt(str2)) : xp.b.a(str2) ? Float.valueOf(Float.parseFloat(str2)) : xp.b.c(str2));
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
    }

    public final <T> void h(@NotNull String str, @NotNull T t10) {
        f0.q(str, "key");
        f0.q(t10, "value");
        this.f104406a.put(str, t10);
    }
}
