package okhttp3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.internal.c;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f93408a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f93409b;

    public h(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f93408a = str;
            this.f93409b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }

    public h(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f93408a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : map.entrySet()) {
                linkedHashMap.put(next.getKey() == null ? null : ((String) next.getKey()).toLowerCase(Locale.US), next.getValue());
            }
            this.f93409b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public Map<String, String> a() {
        return this.f93409b;
    }

    public Charset b() {
        String str = this.f93409b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return c.f93492k;
    }

    public String c() {
        return this.f93409b.get("realm");
    }

    public String d() {
        return this.f93408a;
    }

    public h e(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f93409b);
            linkedHashMap.put("charset", charset.name());
            return new h(this.f93408a, (Map<String, String>) linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            return hVar.f93408a.equals(this.f93408a) && hVar.f93409b.equals(this.f93409b);
        }
    }

    public int hashCode() {
        return ((899 + this.f93408a.hashCode()) * 31) + this.f93409b.hashCode();
    }

    public String toString() {
        return this.f93408a + " authParams=" + this.f93409b;
    }
}
