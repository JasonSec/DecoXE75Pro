package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0004',\n-B'\b\u0000\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bJ\u0010KB\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bJ\u0010LJ$\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002J*\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0007J(\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\u000b2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0007J\u0013\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010&\u001a\u00020\u001eH\u0016R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b.\u0010*R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u00100R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000202018\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010(R\u001d\u0010:\u001a\u0004\u0018\u00010\u00078BX\u0002¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010(R\u001d\u0010@\u001a\u0004\u0018\u00010\u00078BX\u0002¢\u0006\f\n\u0004\b)\u00107\u001a\u0004\b=\u00109R*\u0010F\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t8G@@X\u000e¢\u0006\u0012\n\u0004\bB\u0010;\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020G8@X\u0004¢\u0006\u0006\u001a\u0004\b3\u0010H¨\u0006M"}, d2 = {"Landroidx/navigation/NavDeepLink;", "", "", "uri", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "Ljava/util/regex/Pattern;", "fillInPattern", "", "c", "Landroid/net/Uri;", "o", "action", "m", "mimeType", "n", "Landroid/os/Bundle;", "bundle", "name", "value", "Landroidx/navigation/o;", "argument", "r", "p", "(Landroid/net/Uri;)Z", "Landroidx/navigation/w;", "deepLinkRequest", "q", "(Landroidx/navigation/w;)Z", "", "h", "deepLink", "", "arguments", "f", "other", "equals", "hashCode", "a", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "uriPattern", "b", "d", "g", "", "Ljava/util/List;", "", "Landroidx/navigation/NavDeepLink$d;", "e", "Ljava/util/Map;", "paramArgMap", "patternFinalRegex", "Lkotlin/p;", "j", "()Ljava/util/regex/Pattern;", "pattern", "Z", "isParameterizedQuery", "i", "isSingleQueryParamValueOnly", "mimeTypeFinalRegex", "mimeTypePattern", "<set-?>", "l", "()Z", "s", "(Z)V", "isExactDeepLink", "", "()Ljava/util/List;", "argumentsNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class NavDeepLink {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final b f12529m = new b((u) null);
    @Deprecated

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f12530n = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f12531a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f12532b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f12533c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f12534d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, d> f12535e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public String f12536f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f12537g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f12538h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f12539i;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public String f12540j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f12541k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f12542l;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\nB\t\b\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\tR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/navigation/NavDeepLink$a;", "", "", "uriPattern", "g", "action", "e", "mimeType", "f", "Landroidx/navigation/NavDeepLink;", "a", "Ljava/lang/String;", "b", "c", "<init>", "()V", "d", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final C0115a f12543d = new C0115a((u) null);
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f12544a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f12545b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f12546c;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0007¨\u0006\f"}, d2 = {"Landroidx/navigation/NavDeepLink$a$a;", "", "", "uriPattern", "Landroidx/navigation/NavDeepLink$a;", "c", "action", "a", "mimeType", "b", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: androidx.navigation.NavDeepLink$a$a  reason: collision with other inner class name */
        public static final class C0115a {
            private C0115a() {
            }

            public /* synthetic */ C0115a(u uVar) {
                this();
            }

            @JvmStatic
            @NotNull
            public final a a(@NotNull String str) {
                f0.p(str, h.f54092e);
                if (str.length() > 0) {
                    a aVar = new a();
                    aVar.e(str);
                    return aVar;
                }
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
            }

            @JvmStatic
            @NotNull
            public final a b(@NotNull String str) {
                f0.p(str, "mimeType");
                a aVar = new a();
                aVar.f(str);
                return aVar;
            }

            @JvmStatic
            @NotNull
            public final a c(@NotNull String str) {
                f0.p(str, "uriPattern");
                a aVar = new a();
                aVar.g(str);
                return aVar;
            }
        }

        @JvmStatic
        @NotNull
        public static final a b(@NotNull String str) {
            return f12543d.a(str);
        }

        @JvmStatic
        @NotNull
        public static final a c(@NotNull String str) {
            return f12543d.b(str);
        }

        @JvmStatic
        @NotNull
        public static final a d(@NotNull String str) {
            return f12543d.c(str);
        }

        @NotNull
        public final NavDeepLink a() {
            return new NavDeepLink(this.f12544a, this.f12545b, this.f12546c);
        }

        @NotNull
        public final a e(@NotNull String str) {
            f0.p(str, h.f54092e);
            if (str.length() > 0) {
                this.f12545b = str;
                return this;
            }
            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
        }

        @NotNull
        public final a f(@NotNull String str) {
            f0.p(str, "mimeType");
            this.f12546c = str;
            return this;
        }

        @NotNull
        public final a g(@NotNull String str) {
            f0.p(str, "uriPattern");
            this.f12544a = str;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/navigation/NavDeepLink$b;", "", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SCHEME_PATTERN", "Ljava/util/regex/Pattern;", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\nJ\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0012"}, d2 = {"Landroidx/navigation/NavDeepLink$c;", "", "other", "", "a", "", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "type", "b", "c", "g", "subType", "mimeType", "<init>", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    private static final class c implements Comparable<c> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f12547a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f12548b;

        public c(@NotNull String str) {
            List list;
            boolean z10;
            f0.p(str, "mimeType");
            List<String> split = new Regex(com.tplink.tpm5.component.more.wan.b.K).split(str, 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (listIterator.previous().length() == 0) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (!z10) {
                        list = CollectionsKt___CollectionsKt.E5(split, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                this.f12547a = (String) list.get(0);
                this.f12548b = (String) list.get(1);
            }
            list = CollectionsKt__CollectionsKt.F();
            this.f12547a = (String) list.get(0);
            this.f12548b = (String) list.get(1);
        }

        /* renamed from: a */
        public int compareTo(@NotNull c cVar) {
            f0.p(cVar, "other");
            int i10 = f0.g(this.f12547a, cVar.f12547a) ? 2 : 0;
            return f0.g(this.f12548b, cVar.f12548b) ? i10 + 1 : i10;
        }

        @NotNull
        public final String c() {
            return this.f12548b;
        }

        @NotNull
        public final String e() {
            return this.f12547a;
        }

        public final void g(@NotNull String str) {
            f0.p(str, "<set-?>");
            this.f12548b = str;
        }

        public final void h(@NotNull String str) {
            f0.p(str, "<set-?>");
            this.f12547a = str;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/navigation/NavDeepLink$d;", "", "", "name", "Lkotlin/d1;", "a", "", "index", "b", "f", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "paramRegex", "", "Ljava/util/List;", "c", "()Ljava/util/List;", "arguments", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    private static final class d {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f12549a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f12550b = new ArrayList();

        public final void a(@NotNull String str) {
            f0.p(str, "name");
            this.f12550b.add(str);
        }

        @NotNull
        public final String b(int i10) {
            return this.f12550b.get(i10);
        }

        @NotNull
        public final List<String> c() {
            return this.f12550b;
        }

        @Nullable
        public final String d() {
            return this.f12549a;
        }

        public final void e(@Nullable String str) {
            this.f12549a = str;
        }

        public final int f() {
            return this.f12550b.size();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public NavDeepLink(@NotNull String str) {
        this(str, (String) null, (String) null);
        f0.p(str, "uri");
    }

    public NavDeepLink(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String str4 = str;
        this.f12531a = str4;
        this.f12532b = str2;
        this.f12533c = str3;
        this.f12534d = new ArrayList();
        this.f12535e = new LinkedHashMap();
        this.f12537g = r.a(new NavDeepLink$pattern$2(this));
        this.f12541k = r.a(new NavDeepLink$mimeTypePattern$2(this));
        if (str4 != null) {
            Uri parse = Uri.parse(str);
            this.f12538h = parse.getQuery() != null;
            StringBuilder sb2 = new StringBuilder("^");
            if (!f12530n.matcher(str4).find()) {
                sb2.append("http[s]?://");
            }
            Pattern compile = Pattern.compile("\\{(.+?)\\}");
            if (this.f12538h) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str4);
                if (matcher.find()) {
                    String substring = str4.substring(0, matcher.start());
                    f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    f0.o(compile, "fillInPattern");
                    this.f12542l = c(substring, sb2, compile);
                }
                for (String next : parse.getQueryParameterNames()) {
                    StringBuilder sb3 = new StringBuilder();
                    String queryParameter = parse.getQueryParameter(next);
                    if (queryParameter == null) {
                        this.f12539i = true;
                        queryParameter = next;
                    }
                    Matcher matcher2 = compile.matcher(queryParameter);
                    d dVar = new d();
                    int i10 = 0;
                    while (matcher2.find()) {
                        String group = matcher2.group(1);
                        if (group != null) {
                            dVar.a(group);
                            f0.o(queryParameter, "queryParam");
                            String substring2 = queryParameter.substring(i10, matcher2.start());
                            f0.o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            sb3.append(Pattern.quote(substring2));
                            sb3.append("(.+?)?");
                            i10 = matcher2.end();
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                    if (i10 < queryParameter.length()) {
                        f0.o(queryParameter, "queryParam");
                        String substring3 = queryParameter.substring(i10);
                        f0.o(substring3, "this as java.lang.String).substring(startIndex)");
                        sb3.append(Pattern.quote(substring3));
                    }
                    String sb4 = sb3.toString();
                    f0.o(sb4, "argRegex.toString()");
                    dVar.e(u.k2(sb4, ".*", "\\E.*\\Q", false, 4, (Object) null));
                    Map<String, d> map = this.f12535e;
                    f0.o(next, "paramName");
                    map.put(next, dVar);
                }
            } else {
                f0.o(compile, "fillInPattern");
                this.f12542l = c(str4, sb2, compile);
            }
            String sb5 = sb2.toString();
            f0.o(sb5, "uriRegex.toString()");
            this.f12536f = u.k2(sb5, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        if (this.f12533c == null) {
            return;
        }
        if (Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.f12533c).matches()) {
            c cVar = new c(this.f12533c);
            this.f12540j = u.k2("^(" + cVar.e() + "|[*]+)/(" + cVar.c() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, (Object) null);
            return;
        }
        throw new IllegalArgumentException(("The given mimeType " + this.f12533c + " does not match to required \"type/subtype\" format").toString());
    }

    private final boolean c(String str, StringBuilder sb2, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        boolean z10 = !StringsKt__StringsKt.V2(str, ".*", false, 2, (Object) null);
        int i10 = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group != null) {
                this.f12534d.add(group);
                String substring = str.substring(i10, matcher.start());
                f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(Pattern.quote(substring));
                sb2.append("([^/]+?)");
                i10 = matcher.end();
                z10 = false;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
        if (i10 < str.length()) {
            String substring2 = str.substring(i10);
            f0.o(substring2, "this as java.lang.String).substring(startIndex)");
            sb2.append(Pattern.quote(substring2));
        }
        sb2.append("($|(\\?(.)*)|(\\#(.)*))");
        return z10;
    }

    private final Pattern i() {
        return (Pattern) this.f12541k.getValue();
    }

    private final Pattern j() {
        return (Pattern) this.f12537g.getValue();
    }

    private final boolean m(String str) {
        boolean z10 = str == null;
        String str2 = this.f12532b;
        return z10 != (str2 != null) && (str == null || f0.g(str2, str));
    }

    private final boolean n(String str) {
        if ((str == null) != (this.f12533c != null)) {
            if (str == null) {
                return true;
            }
            Pattern i10 = i();
            f0.m(i10);
            if (i10.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private final boolean o(Uri uri) {
        if ((uri == null) != (j() != null)) {
            if (uri == null) {
                return true;
            }
            Pattern j10 = j();
            f0.m(j10);
            if (j10.matcher(uri.toString()).matches()) {
                return true;
            }
        }
        return false;
    }

    private final boolean r(Bundle bundle, String str, String str2, o oVar) {
        if (oVar != null) {
            oVar.b().g(bundle, str, str2);
            return false;
        }
        bundle.putString(str, str2);
        return false;
    }

    @Nullable
    public final String d() {
        return this.f12532b;
    }

    @NotNull
    public final List<String> e() {
        Collection collection = this.f12534d;
        ArrayList arrayList = new ArrayList();
        for (d c10 : this.f12535e.values()) {
            boolean unused = z.o0(arrayList, c10.c());
        }
        return CollectionsKt___CollectionsKt.y4(collection, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) obj;
        return f0.g(this.f12531a, navDeepLink.f12531a) && f0.g(this.f12532b, navDeepLink.f12532b) && f0.g(this.f12533c, navDeepLink.f12533c);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Bundle f(@NotNull Uri uri, @NotNull Map<String, o> map) {
        Matcher matcher;
        String str;
        Uri uri2 = uri;
        Map<String, o> map2 = map;
        f0.p(uri2, "deepLink");
        f0.p(map2, "arguments");
        Pattern j10 = j();
        Matcher matcher2 = j10 != null ? j10.matcher(uri.toString()) : null;
        if (matcher2 == null || !matcher2.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.f12534d.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = this.f12534d.get(i10);
            i10++;
            String decode = Uri.decode(matcher2.group(i10));
            o oVar = map2.get(str2);
            try {
                f0.o(decode, "value");
                if (r(bundle, str2, decode, oVar)) {
                    return null;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (this.f12538h) {
            for (String next : this.f12535e.keySet()) {
                d dVar = this.f12535e.get(next);
                String queryParameter = uri2.getQueryParameter(next);
                if (this.f12539i) {
                    String uri3 = uri.toString();
                    f0.o(uri3, "deepLink.toString()");
                    String o52 = StringsKt__StringsKt.o5(uri3, '?', (String) null, 2, (Object) null);
                    if (!f0.g(o52, uri3)) {
                        queryParameter = o52;
                    }
                }
                if (queryParameter != null) {
                    f0.m(dVar);
                    matcher = Pattern.compile(dVar.d(), 32).matcher(queryParameter);
                    if (!matcher.matches()) {
                        return null;
                    }
                } else {
                    matcher = null;
                }
                Bundle bundle2 = new Bundle();
                try {
                    f0.m(dVar);
                    int f10 = dVar.f();
                    for (int i11 = 0; i11 < f10; i11++) {
                        if (matcher != null) {
                            str = matcher.group(i11 + 1);
                            if (str == null) {
                                str = "";
                            }
                        } else {
                            str = null;
                        }
                        String b10 = dVar.b(i11);
                        o oVar2 = map2.get(b10);
                        if (str != null) {
                            if (!f0.g(str, '{' + b10 + '}') && r(bundle2, b10, str, oVar2)) {
                                return null;
                            }
                        }
                    }
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused2) {
                }
            }
        }
        for (Map.Entry next2 : map.entrySet()) {
            String str3 = (String) next2.getKey();
            o oVar3 = (o) next2.getValue();
            if ((oVar3 != null && !oVar3.d() && !oVar3.c()) && !bundle.containsKey(str3)) {
                return null;
            }
        }
        return bundle;
    }

    @Nullable
    public final String g() {
        return this.f12533c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int h(@NotNull String str) {
        f0.p(str, "mimeType");
        if (this.f12533c != null) {
            Pattern i10 = i();
            f0.m(i10);
            if (i10.matcher(str).matches()) {
                return new c(this.f12533c).compareTo(new c(str));
            }
        }
        return -1;
    }

    public int hashCode() {
        String str = this.f12531a;
        int i10 = 0;
        int hashCode = ((str != null ? str.hashCode() : 0) + 0) * 31;
        String str2 = this.f12532b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f12533c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    @Nullable
    public final String k() {
        return this.f12531a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean l() {
        return this.f12542l;
    }

    public final boolean p(@NotNull Uri uri) {
        f0.p(uri, "uri");
        return q(new w(uri, (String) null, (String) null));
    }

    public final boolean q(@NotNull w wVar) {
        f0.p(wVar, "deepLinkRequest");
        if (o(wVar.c()) && m(wVar.a())) {
            return n(wVar.b());
        }
        return false;
    }

    public final void s(boolean z10) {
        this.f12542l = z10;
    }
}
