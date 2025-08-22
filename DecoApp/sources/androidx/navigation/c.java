package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.IdRes;
import androidx.navigation.ActivityNavigator;
import fm.a;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0017\u0012\u0006\u0010'\u001a\u00020&\u0012\b\b\u0001\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+B\u0019\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b*\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR,\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010%\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000e¨\u0006."}, d2 = {"Landroidx/navigation/c;", "Landroidx/navigation/x;", "Landroidx/navigation/ActivityNavigator$b;", "k", "Landroid/content/Context;", "h", "Landroid/content/Context;", "context", "", "i", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "targetPackage", "Lkotlin/reflect/d;", "Landroid/app/Activity;", "j", "Lkotlin/reflect/d;", "m", "()Lkotlin/reflect/d;", "r", "(Lkotlin/reflect/d;)V", "activityClass", "l", "q", "action", "Landroid/net/Uri;", "Landroid/net/Uri;", "n", "()Landroid/net/Uri;", "s", "(Landroid/net/Uri;)V", "data", "o", "t", "dataPattern", "Landroidx/navigation/ActivityNavigator;", "navigator", "", "id", "<init>", "(Landroidx/navigation/ActivityNavigator;I)V", "route", "(Landroidx/navigation/ActivityNavigator;Ljava/lang/String;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
@NavDestinationDsl
public final class c extends x<ActivityNavigator.b> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private Context f12595h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f12596i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private d<? extends Activity> f12597j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f12598k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Uri f12599l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f12600m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to create your ActivityNavigatorDestinationBuilder instead", replaceWith = @ReplaceWith(expression = "ActivityNavigatorDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public c(@NotNull ActivityNavigator activityNavigator, @IdRes int i10) {
        super(activityNavigator, i10);
        f0.p(activityNavigator, "navigator");
        this.f12595h = activityNavigator.n();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull ActivityNavigator activityNavigator, @NotNull String str) {
        super(activityNavigator, str);
        f0.p(activityNavigator, "navigator");
        f0.p(str, "route");
        this.f12595h = activityNavigator.n();
    }

    @NotNull
    /* renamed from: k */
    public ActivityNavigator.b c() {
        ActivityNavigator.b bVar = (ActivityNavigator.b) super.c();
        bVar.q0(this.f12596i);
        d<? extends Activity> dVar = this.f12597j;
        if (dVar != null) {
            bVar.m0(new ComponentName(this.f12595h, a.e(dVar)));
        }
        bVar.l0(this.f12598k);
        bVar.n0(this.f12599l);
        bVar.o0(this.f12600m);
        return bVar;
    }

    @Nullable
    public final String l() {
        return this.f12598k;
    }

    @Nullable
    public final d<? extends Activity> m() {
        return this.f12597j;
    }

    @Nullable
    public final Uri n() {
        return this.f12599l;
    }

    @Nullable
    public final String o() {
        return this.f12600m;
    }

    @Nullable
    public final String p() {
        return this.f12596i;
    }

    public final void q(@Nullable String str) {
        this.f12598k = str;
    }

    public final void r(@Nullable d<? extends Activity> dVar) {
        this.f12597j = dVar;
    }

    public final void s(@Nullable Uri uri) {
        this.f12599l = uri;
    }

    public final void t(@Nullable String str) {
        this.f12600m = str;
    }

    public final void u(@Nullable String str) {
        this.f12596i = str;
    }
}
