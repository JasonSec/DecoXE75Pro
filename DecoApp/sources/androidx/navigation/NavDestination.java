package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.collection.m;
import androidx.collection.n;
import androidx.navigation.NavDeepLink;
import com.tplink.lib.networktoolsbox.common.utils.h;
import d1.a;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.collections.i;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 h2\u00020\u0001:\u0003ij2B\u000f\u0012\u0006\u00106\u001a\u00020\u000f¢\u0006\u0004\bd\u0010]B\u0019\b\u0016\u0012\u000e\u0010f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000e¢\u0006\u0004\bd\u0010gJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0017J\u0014\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0000H\u0007J\b\u0010\u001b\u001a\u00020\nH\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0001\u0010\u001d\u001a\u00020\u001cJ\u001a\u0010\"\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020\u001cJ\u0018\u0010$\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001eJ\u0010\u0010%\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020\u001cJ\u0016\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'J\u000e\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000fJ\u0014\u0010-\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+H\u0007J\b\u0010.\u001a\u00020\u000fH\u0016J\u0013\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u00101\u001a\u00020\u001cH\u0016R\u0017\u00106\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R.\u0010?\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078\u0006@GX\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u00103R$\u0010G\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00120H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001e0L8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010MR\"\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020'0O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR,\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020\u001c8G@FX\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR.\u0010Y\u001a\u0004\u0018\u00010\u000f2\b\u0010Y\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bZ\u00103\u001a\u0004\b[\u00105\"\u0004\b\\\u0010]R\u001d\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020'0^8F¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u000f8WX\u0004¢\u0006\u0006\u001a\u0004\bb\u00105¨\u0006k"}, d2 = {"Landroidx/navigation/NavDestination;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "S", "Landroid/net/Uri;", "deepLink", "", "K", "Landroidx/navigation/w;", "deepLinkRequest", "L", "", "uriPattern", "f", "Landroidx/navigation/NavDeepLink;", "navDeepLink", "d", "navDeepLinkRequest", "Landroidx/navigation/NavDestination$a;", "Q", "previousDestination", "", "n", "e0", "", "id", "Landroidx/navigation/j;", "p", "actionId", "destId", "W", "action", "X", "Y", "argumentName", "Landroidx/navigation/o;", "argument", "c", "Z", "Landroid/os/Bundle;", "args", "k", "toString", "other", "equals", "hashCode", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "navigatorName", "Landroidx/navigation/NavGraph;", "<set-?>", "b", "Landroidx/navigation/NavGraph;", "H", "()Landroidx/navigation/NavGraph;", "c0", "(Landroidx/navigation/NavGraph;)V", "parent", "idName", "", "Ljava/lang/CharSequence;", "E", "()Ljava/lang/CharSequence;", "b0", "(Ljava/lang/CharSequence;)V", "label", "", "e", "Ljava/util/List;", "deepLinks", "Landroidx/collection/m;", "Landroidx/collection/m;", "actions", "", "g", "Ljava/util/Map;", "_arguments", "h", "I", "w", "()I", "a0", "(I)V", "route", "i", "J", "d0", "(Ljava/lang/String;)V", "", "s", "()Ljava/util/Map;", "arguments", "t", "displayName", "<init>", "Landroidx/navigation/Navigator;", "navigator", "(Landroidx/navigation/Navigator;)V", "j", "ClassType", "Companion", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public class NavDestination {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final Companion f12551j = new Companion((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final Map<String, Class<?>> f12552k = new LinkedHashMap();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f12553a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private NavGraph f12554b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f12555c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f12556d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<NavDeepLink> f12557e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m<j> f12558f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private Map<String, o> f12559g;

    /* renamed from: h  reason: collision with root package name */
    private int f12560h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f12561i;

    @Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(AnnotationRetention.BINARY)
    @java.lang.annotation.Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\f\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002R\u0015\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lkotlin/reflect/d;", "value", "()Ljava/lang/Class;", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    @java.lang.annotation.Retention(RetentionPolicy.CLASS)
    public @interface ClassType {
        Class<?> value();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0007H\u0005J:\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0007H\u0007J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007R$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0011*\u00020\u00108FX\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/navigation/NavDestination$Companion;", "", "C", "Landroid/content/Context;", "context", "", "name", "Ljava/lang/Class;", "expectedClassType", "e", "f", "", "id", "b", "route", "a", "Landroidx/navigation/NavDestination;", "Lkotlin/sequences/m;", "c", "(Landroidx/navigation/NavDestination;)Lkotlin/sequences/m;", "getHierarchy$annotations", "(Landroidx/navigation/NavDestination;)V", "hierarchy", "", "classes", "Ljava/util/Map;", "<init>", "()V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void d(NavDestination navDestination) {
        }

        @NotNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final String a(@Nullable String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        @JvmStatic
        @NotNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final String b(@NotNull Context context, int i10) {
            String str;
            f0.p(context, "context");
            if (i10 <= 16777215) {
                return String.valueOf(i10);
            }
            try {
                str = context.getResources().getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                str = String.valueOf(i10);
            }
            f0.o(str, "try {\n                co….toString()\n            }");
            return str;
        }

        @NotNull
        public final kotlin.sequences.m<NavDestination> c(@NotNull NavDestination navDestination) {
            f0.p(navDestination, "<this>");
            return SequencesKt__SequencesKt.n(navDestination, NavDestination$Companion$hierarchy$1.f12562a);
        }

        /* access modifiers changed from: protected */
        @JvmStatic
        @NotNull
        public final <C> Class<? extends C> e(@NotNull Context context, @NotNull String str, @NotNull Class<? extends C> cls) {
            String str2;
            f0.p(context, "context");
            f0.p(str, "name");
            f0.p(cls, "expectedClassType");
            if (str.charAt(0) == '.') {
                str2 = context.getPackageName() + str;
            } else {
                str2 = str;
            }
            Class<?> cls2 = (Class) NavDestination.f12552k.get(str2);
            if (cls2 == null) {
                try {
                    cls2 = Class.forName(str2, true, context.getClassLoader());
                    NavDestination.f12552k.put(str, cls2);
                } catch (ClassNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
            f0.m(cls2);
            if (cls.isAssignableFrom(cls2)) {
                return cls2;
            }
            throw new IllegalArgumentException((str2 + " must be a subclass of " + cls).toString());
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @JvmStatic
        @NotNull
        public final <C> Class<? extends C> f(@NotNull Context context, @NotNull String str, @NotNull Class<? extends C> cls) {
            f0.p(context, "context");
            f0.p(str, "name");
            f0.p(cls, "expectedClassType");
            return NavDestination.T(context, str, cls);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/navigation/NavDestination$a;", "", "other", "", "a", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/NavDestination;", "c", "()Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "b", "Landroid/os/Bundle;", "e", "()Landroid/os/Bundle;", "matchingArgs", "", "Z", "isExactDeepLink", "d", "hasMatchingAction", "I", "mimeTypeMatchLevel", "<init>", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;ZZI)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements Comparable<a> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final NavDestination f12563a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Bundle f12564b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f12565c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f12566d;

        /* renamed from: e  reason: collision with root package name */
        private final int f12567e;

        public a(@NotNull NavDestination navDestination, @Nullable Bundle bundle, boolean z10, boolean z11, int i10) {
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            this.f12563a = navDestination;
            this.f12564b = bundle;
            this.f12565c = z10;
            this.f12566d = z11;
            this.f12567e = i10;
        }

        /* renamed from: a */
        public int compareTo(@NotNull a aVar) {
            f0.p(aVar, "other");
            boolean z10 = this.f12565c;
            if (z10 && !aVar.f12565c) {
                return 1;
            }
            if (!z10 && aVar.f12565c) {
                return -1;
            }
            Bundle bundle = this.f12564b;
            if (bundle != null && aVar.f12564b == null) {
                return 1;
            }
            if (bundle == null && aVar.f12564b != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = aVar.f12564b;
                f0.m(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z11 = this.f12566d;
            if (z11 && !aVar.f12566d) {
                return 1;
            }
            if (z11 || !aVar.f12566d) {
                return this.f12567e - aVar.f12567e;
            }
            return -1;
        }

        @NotNull
        public final NavDestination c() {
            return this.f12563a;
        }

        @Nullable
        public final Bundle e() {
            return this.f12564b;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NavDestination(@NotNull Navigator<? extends NavDestination> navigator) {
        this(n0.f12707b.a(navigator.getClass()));
        f0.p(navigator, "navigator");
    }

    public NavDestination(@NotNull String str) {
        f0.p(str, "navigatorName");
        this.f12553a = str;
        this.f12557e = new ArrayList();
        this.f12558f = new m<>();
        this.f12559g = new LinkedHashMap();
    }

    @JvmStatic
    @NotNull
    protected static final <C> Class<? extends C> T(@NotNull Context context, @NotNull String str, @NotNull Class<? extends C> cls) {
        return f12551j.e(context, str, cls);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @JvmStatic
    @NotNull
    public static final <C> Class<? extends C> V(@NotNull Context context, @NotNull String str, @NotNull Class<? extends C> cls) {
        return f12551j.f(context, str, cls);
    }

    public static /* synthetic */ int[] o(NavDestination navDestination, NavDestination navDestination2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                navDestination2 = null;
            }
            return navDestination.n(navDestination2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
    }

    @JvmStatic
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String u(@NotNull Context context, int i10) {
        return f12551j.b(context, i10);
    }

    @NotNull
    public static final kotlin.sequences.m<NavDestination> v(@NotNull NavDestination navDestination) {
        return f12551j.c(navDestination);
    }

    @Nullable
    public final CharSequence E() {
        return this.f12556d;
    }

    @NotNull
    public final String G() {
        return this.f12553a;
    }

    @Nullable
    public final NavGraph H() {
        return this.f12554b;
    }

    @Nullable
    public final String J() {
        return this.f12561i;
    }

    public boolean K(@NotNull Uri uri) {
        f0.p(uri, "deepLink");
        return L(new w(uri, (String) null, (String) null));
    }

    public boolean L(@NotNull w wVar) {
        f0.p(wVar, "deepLinkRequest");
        return Q(wVar) != null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public a Q(@NotNull w wVar) {
        f0.p(wVar, "navDeepLinkRequest");
        if (this.f12557e.isEmpty()) {
            return null;
        }
        a aVar = null;
        for (NavDeepLink next : this.f12557e) {
            Uri c10 = wVar.c();
            Bundle f10 = c10 != null ? next.f(c10, s()) : null;
            String a10 = wVar.a();
            boolean z10 = a10 != null && f0.g(a10, next.d());
            String b10 = wVar.b();
            int h10 = b10 != null ? next.h(b10) : -1;
            if (f10 != null || z10 || h10 > -1) {
                a aVar2 = new a(this, f10, next.l(), z10, h10);
                if (aVar == null || aVar2.compareTo(aVar) > 0) {
                    aVar = aVar2;
                }
            }
        }
        return aVar;
    }

    @CallSuper
    public void S(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, a.b.Navigator);
        f0.o(obtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        d0(obtainAttributes.getString(a.b.Navigator_route));
        int i10 = a.b.Navigator_android_id;
        if (obtainAttributes.hasValue(i10)) {
            a0(obtainAttributes.getResourceId(i10, 0));
            this.f12555c = f12551j.b(context, this.f12560h);
        }
        this.f12556d = obtainAttributes.getText(a.b.Navigator_android_label);
        d1 d1Var = d1.f92397a;
        obtainAttributes.recycle();
    }

    public final void W(@IdRes int i10, @IdRes int i11) {
        X(i10, new j(i11, (h0) null, (Bundle) null, 6, (u) null));
    }

    public final void X(@IdRes int i10, @NotNull j jVar) {
        f0.p(jVar, h.f54092e);
        if (e0()) {
            if (i10 != 0) {
                this.f12558f.p(i10, jVar);
                return;
            }
            throw new IllegalArgumentException("Cannot have an action with actionId 0".toString());
        }
        throw new UnsupportedOperationException("Cannot add action " + i10 + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
    }

    public final void Y(@IdRes int i10) {
        this.f12558f.s(i10);
    }

    public final void Z(@NotNull String str) {
        f0.p(str, "argumentName");
        this.f12559g.remove(str);
    }

    public final void a0(@IdRes int i10) {
        this.f12560h = i10;
        this.f12555c = null;
    }

    public final void b0(@Nullable CharSequence charSequence) {
        this.f12556d = charSequence;
    }

    public final void c(@NotNull String str, @NotNull o oVar) {
        f0.p(str, "argumentName");
        f0.p(oVar, "argument");
        this.f12559g.put(str, oVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void c0(@Nullable NavGraph navGraph) {
        this.f12554b = navGraph;
    }

    public final void d(@NotNull NavDeepLink navDeepLink) {
        f0.p(navDeepLink, "navDeepLink");
        Map<String, o> s10 = s();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, o>> it2 = s10.entrySet().iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry next = it2.next();
            o oVar = (o) next.getValue();
            if (oVar.d() || oVar.c()) {
                z10 = false;
            }
            if (z10) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object next2 : keySet) {
            if (!navDeepLink.e().contains((String) next2)) {
                arrayList.add(next2);
            }
        }
        if (arrayList.isEmpty()) {
            this.f12557e.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.k() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    public final void d0(@Nullable String str) {
        Object obj;
        if (str == null) {
            a0(0);
        } else if (!u.U1(str)) {
            String a10 = f12551j.a(str);
            a0(a10.hashCode());
            f(a10);
        } else {
            throw new IllegalArgumentException("Cannot have an empty route".toString());
        }
        List<NavDeepLink> list = this.f12557e;
        Collection collection = list;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (f0.g(((NavDeepLink) obj).k(), f12551j.a(this.f12561i))) {
                break;
            }
        }
        t0.a(collection).remove(obj);
        this.f12561i = str;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean e0() {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(@org.jetbrains.annotations.Nullable java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x013e
            boolean r1 = r9 instanceof androidx.navigation.NavDestination
            if (r1 != 0) goto L_0x0009
            goto L_0x013e
        L_0x0009:
            java.util.List<androidx.navigation.NavDeepLink> r1 = r8.f12557e
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            androidx.navigation.NavDestination r9 = (androidx.navigation.NavDestination) r9
            java.util.List<androidx.navigation.NavDeepLink> r2 = r9.f12557e
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r1 = kotlin.collections.CollectionsKt___CollectionsKt.d3(r1, r2)
            int r1 = r1.size()
            java.util.List<androidx.navigation.NavDeepLink> r2 = r8.f12557e
            int r2 = r2.size()
            r3 = 1
            if (r1 != r2) goto L_0x0026
            r1 = r3
            goto L_0x0027
        L_0x0026:
            r1 = r0
        L_0x0027:
            androidx.collection.m<androidx.navigation.j> r2 = r8.f12558f
            int r2 = r2.z()
            androidx.collection.m<androidx.navigation.j> r4 = r9.f12558f
            int r4 = r4.z()
            if (r2 != r4) goto L_0x0085
            androidx.collection.m<androidx.navigation.j> r2 = r8.f12558f
            java.util.Iterator r2 = androidx.collection.n.k(r2)
            kotlin.sequences.m r2 = kotlin.sequences.SequencesKt__SequencesKt.e(r2)
            java.util.Iterator r2 = r2.iterator()
        L_0x0043:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0059
            java.lang.Object r4 = r2.next()
            androidx.navigation.j r4 = (androidx.navigation.j) r4
            androidx.collection.m<androidx.navigation.j> r5 = r9.f12558f
            boolean r4 = r5.f(r4)
            if (r4 != 0) goto L_0x0043
            r2 = r0
            goto L_0x005a
        L_0x0059:
            r2 = r3
        L_0x005a:
            if (r2 == 0) goto L_0x0085
            androidx.collection.m<androidx.navigation.j> r2 = r9.f12558f
            java.util.Iterator r2 = androidx.collection.n.k(r2)
            kotlin.sequences.m r2 = kotlin.sequences.SequencesKt__SequencesKt.e(r2)
            java.util.Iterator r2 = r2.iterator()
        L_0x006a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r2.next()
            androidx.navigation.j r4 = (androidx.navigation.j) r4
            androidx.collection.m<androidx.navigation.j> r5 = r8.f12558f
            boolean r4 = r5.f(r4)
            if (r4 != 0) goto L_0x006a
            r2 = r0
            goto L_0x0081
        L_0x0080:
            r2 = r3
        L_0x0081:
            if (r2 == 0) goto L_0x0085
            r2 = r3
            goto L_0x0086
        L_0x0085:
            r2 = r0
        L_0x0086:
            java.util.Map r4 = r8.s()
            int r4 = r4.size()
            java.util.Map r5 = r9.s()
            int r5 = r5.size()
            if (r4 != r5) goto L_0x0126
            java.util.Map r4 = r8.s()
            kotlin.sequences.m r4 = kotlin.collections.w0.T0(r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x00a4:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00db
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map r6 = r9.s()
            java.lang.Object r7 = r5.getKey()
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto L_0x00d6
            java.util.Map r6 = r9.s()
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r6 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.f0.g(r6, r5)
            if (r5 == 0) goto L_0x00d6
            r5 = r3
            goto L_0x00d7
        L_0x00d6:
            r5 = r0
        L_0x00d7:
            if (r5 != 0) goto L_0x00a4
            r4 = r0
            goto L_0x00dc
        L_0x00db:
            r4 = r3
        L_0x00dc:
            if (r4 == 0) goto L_0x0126
            java.util.Map r4 = r9.s()
            kotlin.sequences.m r4 = kotlin.collections.w0.T0(r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x00ea:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0121
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map r6 = r8.s()
            java.lang.Object r7 = r5.getKey()
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto L_0x011c
            java.util.Map r6 = r8.s()
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r6 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.f0.g(r6, r5)
            if (r5 == 0) goto L_0x011c
            r5 = r3
            goto L_0x011d
        L_0x011c:
            r5 = r0
        L_0x011d:
            if (r5 != 0) goto L_0x00ea
            r4 = r0
            goto L_0x0122
        L_0x0121:
            r4 = r3
        L_0x0122:
            if (r4 == 0) goto L_0x0126
            r4 = r3
            goto L_0x0127
        L_0x0126:
            r4 = r0
        L_0x0127:
            int r5 = r8.f12560h
            int r6 = r9.f12560h
            if (r5 != r6) goto L_0x013e
            java.lang.String r5 = r8.f12561i
            java.lang.String r9 = r9.f12561i
            boolean r9 = kotlin.jvm.internal.f0.g(r5, r9)
            if (r9 == 0) goto L_0x013e
            if (r1 == 0) goto L_0x013e
            if (r2 == 0) goto L_0x013e
            if (r4 == 0) goto L_0x013e
            r0 = r3
        L_0x013e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.equals(java.lang.Object):boolean");
    }

    public final void f(@NotNull String str) {
        f0.p(str, "uriPattern");
        d(new NavDeepLink.a().g(str).a());
    }

    public int hashCode() {
        int i10;
        Set<String> keySet;
        int i11 = this.f12560h * 31;
        String str = this.f12561i;
        int hashCode = i11 + (str != null ? str.hashCode() : 0);
        for (NavDeepLink navDeepLink : this.f12557e) {
            int i12 = i10 * 31;
            String k10 = navDeepLink.k();
            int hashCode2 = (i12 + (k10 != null ? k10.hashCode() : 0)) * 31;
            String d10 = navDeepLink.d();
            int hashCode3 = (hashCode2 + (d10 != null ? d10.hashCode() : 0)) * 31;
            String g10 = navDeepLink.g();
            hashCode = hashCode3 + (g10 != null ? g10.hashCode() : 0);
        }
        Iterator<T> k11 = n.k(this.f12558f);
        while (k11.hasNext()) {
            j jVar = (j) k11.next();
            int b10 = ((i10 * 31) + jVar.b()) * 31;
            h0 c10 = jVar.c();
            i10 = b10 + (c10 != null ? c10.hashCode() : 0);
            Bundle a10 = jVar.a();
            if (!(a10 == null || (keySet = a10.keySet()) == null)) {
                f0.o(keySet, "keySet()");
                for (String str2 : keySet) {
                    int i13 = i10 * 31;
                    Bundle a11 = jVar.a();
                    f0.m(a11);
                    Object obj = a11.get(str2);
                    i10 = i13 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : s().keySet()) {
            int hashCode4 = ((i10 * 31) + str3.hashCode()) * 31;
            o oVar = s().get(str3);
            i10 = hashCode4 + (oVar != null ? oVar.hashCode() : 0);
        }
        return i10;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Bundle k(@Nullable Bundle bundle) {
        if (bundle == null) {
            Map<String, o> map = this.f12559g;
            if (map == null || map.isEmpty()) {
                return null;
            }
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry next : this.f12559g.entrySet()) {
            ((o) next.getValue()).e((String) next.getKey(), bundle2);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry next2 : this.f12559g.entrySet()) {
                String str = (String) next2.getKey();
                o oVar = (o) next2.getValue();
                if (!oVar.f(str, bundle2)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument bundle. " + oVar.b().c() + " expected.").toString());
                }
            }
        }
        return bundle2;
    }

    @NotNull
    @JvmOverloads
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int[] m() {
        return o(this, (NavDestination) null, 1, (Object) null);
    }

    @NotNull
    @JvmOverloads
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int[] n(@Nullable NavDestination navDestination) {
        i iVar = new i();
        NavGraph navGraph = this;
        while (true) {
            f0.m(navGraph);
            NavGraph navGraph2 = navGraph.f12554b;
            if ((navDestination != null ? navDestination.f12554b : null) != null) {
                NavGraph navGraph3 = navDestination.f12554b;
                f0.m(navGraph3);
                if (navGraph3.j0(navGraph.f12560h) == navGraph) {
                    iVar.addFirst(navGraph);
                    break;
                }
            }
            if (navGraph2 == null || navGraph2.r0() != navGraph.f12560h) {
                iVar.addFirst(navGraph);
            }
            if (f0.g(navGraph2, navDestination) || navGraph2 == null) {
                break;
            }
            navGraph = navGraph2;
        }
        Iterable<NavDestination> Q5 = CollectionsKt___CollectionsKt.Q5(iVar);
        ArrayList arrayList = new ArrayList(v.Z(Q5, 10));
        for (NavDestination navDestination2 : Q5) {
            arrayList.add(Integer.valueOf(navDestination2.f12560h));
        }
        return CollectionsKt___CollectionsKt.P5(arrayList);
    }

    @Nullable
    public final j p(@IdRes int i10) {
        j i11 = this.f12558f.n() ? null : this.f12558f.i(i10);
        if (i11 != null) {
            return i11;
        }
        NavGraph navGraph = this.f12554b;
        if (navGraph != null) {
            return navGraph.p(i10);
        }
        return null;
    }

    @NotNull
    public final Map<String, o> s() {
        return u0.D0(this.f12559g);
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public String t() {
        String str = this.f12555c;
        return str == null ? String.valueOf(this.f12560h) : str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        String str = this.f12555c;
        if (str == null) {
            sb2.append("0x");
            str = Integer.toHexString(this.f12560h);
        }
        sb2.append(str);
        sb2.append(")");
        String str2 = this.f12561i;
        if (!(str2 == null || u.U1(str2))) {
            sb2.append(" route=");
            sb2.append(this.f12561i);
        }
        if (this.f12556d != null) {
            sb2.append(" label=");
            sb2.append(this.f12556d);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "sb.toString()");
        return sb3;
    }

    @IdRes
    public final int w() {
        return this.f12560h;
    }
}
