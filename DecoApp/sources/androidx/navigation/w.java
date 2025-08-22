package androidx.navigation;

import android.content.Intent;
import android.net.Uri;
import androidx.annotation.RestrictTo;
import com.tplink.lib.networktoolsbox.common.utils.h;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B'\b\u0017\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0005\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0014"}, d2 = {"Landroidx/navigation/w;", "", "", "toString", "Landroid/net/Uri;", "a", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "uri", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "action", "mimeType", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "(Landroid/content/Intent;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public class w {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Uri f12784a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f12785b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f12786c;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\nR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0013"}, d2 = {"Landroidx/navigation/w$a;", "", "Landroid/net/Uri;", "uri", "g", "", "action", "e", "mimeType", "f", "Landroidx/navigation/w;", "a", "Landroid/net/Uri;", "b", "Ljava/lang/String;", "c", "<init>", "()V", "d", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final C0116a f12787d = new C0116a((u) null);
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Uri f12788a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f12789b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f12790c;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¨\u0006\r"}, d2 = {"Landroidx/navigation/w$a$a;", "", "Landroid/net/Uri;", "uri", "Landroidx/navigation/w$a;", "c", "", "action", "a", "mimeType", "b", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: androidx.navigation.w$a$a  reason: collision with other inner class name */
        public static final class C0116a {
            private C0116a() {
            }

            public /* synthetic */ C0116a(u uVar) {
                this();
            }

            @JvmStatic
            @NotNull
            public final a a(@NotNull String str) {
                f0.p(str, h.f54092e);
                if (str.length() > 0) {
                    a aVar = new a((u) null);
                    aVar.e(str);
                    return aVar;
                }
                throw new IllegalArgumentException("The NavDeepLinkRequest cannot have an empty action.".toString());
            }

            @JvmStatic
            @NotNull
            public final a b(@NotNull String str) {
                f0.p(str, "mimeType");
                a aVar = new a((u) null);
                aVar.f(str);
                return aVar;
            }

            @JvmStatic
            @NotNull
            public final a c(@NotNull Uri uri) {
                f0.p(uri, "uri");
                a aVar = new a((u) null);
                aVar.g(uri);
                return aVar;
            }
        }

        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public static final a b(@NotNull String str) {
            return f12787d.a(str);
        }

        @JvmStatic
        @NotNull
        public static final a c(@NotNull String str) {
            return f12787d.b(str);
        }

        @JvmStatic
        @NotNull
        public static final a d(@NotNull Uri uri) {
            return f12787d.c(uri);
        }

        @NotNull
        public final w a() {
            return new w(this.f12788a, this.f12789b, this.f12790c);
        }

        @NotNull
        public final a e(@NotNull String str) {
            f0.p(str, h.f54092e);
            if (str.length() > 0) {
                this.f12789b = str;
                return this;
            }
            throw new IllegalArgumentException("The NavDeepLinkRequest cannot have an empty action.".toString());
        }

        @NotNull
        public final a f(@NotNull String str) {
            f0.p(str, "mimeType");
            if (new Regex("^[-\\w*.]+/[-\\w+*.]+$").matches(str)) {
                this.f12790c = str;
                return this;
            }
            throw new IllegalArgumentException(("The given mimeType " + str + " does not match to required \"type/subtype\" format").toString());
        }

        @NotNull
        public final a g(@NotNull Uri uri) {
            f0.p(uri, "uri");
            this.f12788a = uri;
            return this;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public w(@NotNull Intent intent) {
        this(intent.getData(), intent.getAction(), intent.getType());
        f0.p(intent, "intent");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public w(@Nullable Uri uri, @Nullable String str, @Nullable String str2) {
        this.f12784a = uri;
        this.f12785b = str;
        this.f12786c = str2;
    }

    @Nullable
    public String a() {
        return this.f12785b;
    }

    @Nullable
    public String b() {
        return this.f12786c;
    }

    @Nullable
    public Uri c() {
        return this.f12784a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NavDeepLinkRequest");
        sb2.append("{");
        if (c() != null) {
            sb2.append(" uri=");
            sb2.append(String.valueOf(c()));
        }
        if (a() != null) {
            sb2.append(" action=");
            sb2.append(a());
        }
        if (b() != null) {
            sb2.append(" mimetype=");
            sb2.append(b());
        }
        sb2.append(" }");
        String sb3 = sb2.toString();
        f0.o(sb3, "sb.toString()");
        return sb3;
    }
}
