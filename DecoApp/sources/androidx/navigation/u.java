package androidx.navigation;

import androidx.navigation.NavDeepLink;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\n\u001a\u0004\b\t\u0010\f\"\u0004\b\u0012\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Landroidx/navigation/u;", "", "Landroidx/navigation/NavDeepLink;", "a", "()Landroidx/navigation/NavDeepLink;", "Landroidx/navigation/NavDeepLink$a;", "Landroidx/navigation/NavDeepLink$a;", "builder", "", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "uriPattern", "p", "c", "e", "action", "f", "mimeType", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
@NavDeepLinkDsl
public final class u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final NavDeepLink.a f12742a = new NavDeepLink.a();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f12743b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f12744c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f12745d;

    @NotNull
    public final NavDeepLink a() {
        NavDeepLink.a aVar = this.f12742a;
        String str = this.f12743b;
        if ((str == null && this.f12744c == null && this.f12745d == null) ? false : true) {
            if (str != null) {
                aVar.g(str);
            }
            String str2 = this.f12744c;
            if (str2 != null) {
                aVar.e(str2);
            }
            String str3 = this.f12745d;
            if (str3 != null) {
                aVar.f(str3);
            }
            return aVar.a();
        }
        throw new IllegalStateException("The NavDeepLink must have an uri, action, and/or mimeType.".toString());
    }

    @Nullable
    public final String b() {
        return this.f12744c;
    }

    @Nullable
    public final String c() {
        return this.f12745d;
    }

    @Nullable
    public final String d() {
        return this.f12743b;
    }

    public final void e(@Nullable String str) {
        if (str != null) {
            if (str.length() == 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
        }
        this.f12744c = str;
    }

    public final void f(@Nullable String str) {
        this.f12745d = str;
    }

    public final void g(@Nullable String str) {
        this.f12743b = str;
    }
}
