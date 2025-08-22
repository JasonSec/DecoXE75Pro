package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ProxyConfig {

    /* renamed from: c  reason: collision with root package name */
    public static final String f15134c = "http";

    /* renamed from: d  reason: collision with root package name */
    public static final String f15135d = "https";

    /* renamed from: e  reason: collision with root package name */
    public static final String f15136e = "*";

    /* renamed from: f  reason: collision with root package name */
    private static final String f15137f = "direct://";

    /* renamed from: g  reason: collision with root package name */
    private static final String f15138g = "<local>";

    /* renamed from: h  reason: collision with root package name */
    private static final String f15139h = "<-loopback>";

    /* renamed from: a  reason: collision with root package name */
    private List<b> f15140a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f15141b;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProxyScheme {
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private List<b> f15142a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f15143b;

        public a() {
            this.f15142a = new ArrayList();
            this.f15143b = new ArrayList();
        }

        public a(@NonNull ProxyConfig proxyConfig) {
            this.f15142a = proxyConfig.b();
            this.f15143b = proxyConfig.a();
        }

        @NonNull
        private List<String> g() {
            return this.f15143b;
        }

        @NonNull
        private List<b> i() {
            return this.f15142a;
        }

        @NonNull
        public a a(@NonNull String str) {
            this.f15143b.add(str);
            return this;
        }

        @NonNull
        public a b() {
            return c("*");
        }

        @NonNull
        public a c(@NonNull String str) {
            this.f15142a.add(new b(str, ProxyConfig.f15137f));
            return this;
        }

        @NonNull
        public a d(@NonNull String str) {
            this.f15142a.add(new b(str));
            return this;
        }

        @NonNull
        public a e(@NonNull String str, @NonNull String str2) {
            this.f15142a.add(new b(str2, str));
            return this;
        }

        @NonNull
        public ProxyConfig f() {
            return new ProxyConfig(i(), g());
        }

        @NonNull
        public a h() {
            return a(ProxyConfig.f15138g);
        }

        @NonNull
        public a j() {
            return a(ProxyConfig.f15139h);
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f15144a;

        /* renamed from: b  reason: collision with root package name */
        private String f15145b;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public b(@NonNull String str) {
            this("*", str);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public b(@NonNull String str, @NonNull String str2) {
            this.f15144a = str;
            this.f15145b = str2;
        }

        @NonNull
        public String a() {
            return this.f15144a;
        }

        @NonNull
        public String b() {
            return this.f15145b;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProxyConfig(@NonNull List<b> list, @NonNull List<String> list2) {
        this.f15140a = list;
        this.f15141b = list2;
    }

    @NonNull
    public List<String> a() {
        return Collections.unmodifiableList(this.f15141b);
    }

    @NonNull
    public List<b> b() {
        return Collections.unmodifiableList(this.f15140a);
    }
}
