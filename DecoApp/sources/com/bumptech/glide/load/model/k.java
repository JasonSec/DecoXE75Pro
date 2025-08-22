package com.bumptech.glide.load.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class k implements i {

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<j>> f19153c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Map<String, String> f19154d;

    public static final class a {

        /* renamed from: d  reason: collision with root package name */
        private static final String f19155d = "User-Agent";

        /* renamed from: e  reason: collision with root package name */
        private static final String f19156e;

        /* renamed from: f  reason: collision with root package name */
        private static final Map<String, List<j>> f19157f;

        /* renamed from: a  reason: collision with root package name */
        private boolean f19158a = true;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, List<j>> f19159b = f19157f;

        /* renamed from: c  reason: collision with root package name */
        private boolean f19160c = true;

        static {
            String g10 = g();
            f19156e = g10;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(g10)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(g10)));
            }
            f19157f = Collections.unmodifiableMap(hashMap);
        }

        private Map<String, List<j>> d() {
            HashMap hashMap = new HashMap(this.f19159b.size());
            for (Map.Entry next : this.f19159b.entrySet()) {
                hashMap.put(next.getKey(), new ArrayList((Collection) next.getValue()));
            }
            return hashMap;
        }

        private void e() {
            if (this.f19158a) {
                this.f19158a = false;
                this.f19159b = d();
            }
        }

        private List<j> f(String str) {
            List<j> list = this.f19159b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f19159b.put(str, arrayList);
            return arrayList;
        }

        @VisibleForTesting
        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = property.charAt(i10);
                if ((charAt <= 31 && charAt != 9) || charAt >= 127) {
                    charAt = '?';
                }
                sb2.append(charAt);
            }
            return sb2.toString();
        }

        public a a(@NonNull String str, @NonNull j jVar) {
            if (this.f19160c && "User-Agent".equalsIgnoreCase(str)) {
                return h(str, jVar);
            }
            e();
            f(str).add(jVar);
            return this;
        }

        public a b(@NonNull String str, @NonNull String str2) {
            return a(str, new b(str2));
        }

        public k c() {
            this.f19158a = true;
            return new k(this.f19159b);
        }

        public a h(@NonNull String str, @Nullable j jVar) {
            e();
            if (jVar == null) {
                this.f19159b.remove(str);
            } else {
                List<j> f10 = f(str);
                f10.clear();
                f10.add(jVar);
            }
            if (this.f19160c && "User-Agent".equalsIgnoreCase(str)) {
                this.f19160c = false;
            }
            return this;
        }

        public a i(@NonNull String str, @Nullable String str2) {
            return h(str, str2 == null ? null : new b(str2));
        }
    }

    static final class b implements j {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final String f19161a;

        b(@NonNull String str) {
            this.f19161a = str;
        }

        public String a() {
            return this.f19161a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f19161a.equals(((b) obj).f19161a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19161a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f19161a + '\'' + '}';
        }
    }

    k(Map<String, List<j>> map) {
        this.f19153c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String b(@NonNull List<j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String a10 = list.get(i10).a();
            if (!TextUtils.isEmpty(a10)) {
                sb2.append(a10);
                if (i10 != list.size() - 1) {
                    sb2.append(StringUtil.COMMA);
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f19153c.entrySet()) {
            String b10 = b((List) next.getValue());
            if (!TextUtils.isEmpty(b10)) {
                hashMap.put(next.getKey(), b10);
            }
        }
        return hashMap;
    }

    public Map<String, String> a() {
        if (this.f19154d == null) {
            synchronized (this) {
                if (this.f19154d == null) {
                    this.f19154d = Collections.unmodifiableMap(c());
                }
            }
        }
        return this.f19154d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f19153c.equals(((k) obj).f19153c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19153c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f19153c + '}';
    }
}
