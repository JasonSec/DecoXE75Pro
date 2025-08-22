package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import androidx.navigation.NavDeepLink;
import androidx.navigation.h0;
import androidx.navigation.s0;
import d1.a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParserException;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J(\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J0\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\t\u001a\u00020\bH\u0007R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/navigation/g0;", "", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "", "graphResId", "Landroidx/navigation/NavDestination;", "a", "dest", "Lkotlin/d1;", "f", "Landroid/os/Bundle;", "bundle", "e", "Landroid/content/res/TypedArray;", "Landroidx/navigation/o;", "d", "g", "c", "Landroidx/navigation/NavGraph;", "b", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Landroidx/navigation/n0;", "Landroidx/navigation/n0;", "navigatorProvider", "<init>", "(Landroid/content/Context;Landroidx/navigation/n0;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public final class g0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f12643c = new a((u) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f12644d = "argument";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f12645e = "deepLink";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f12646f = "action";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f12647g = "include";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: h  reason: collision with root package name */
    public static final String f12648h = "${applicationId}";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f12649i = new ThreadLocal<>();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f12650a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final n0 f12651b;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016JG\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/navigation/g0$a;", "", "Landroid/util/TypedValue;", "value", "Landroidx/navigation/j0;", "navType", "expectedNavType", "", "argType", "foundType", "a", "(Landroid/util/TypedValue;Landroidx/navigation/j0;Landroidx/navigation/j0;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/j0;", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/String;", "TAG_ACTION", "TAG_ARGUMENT", "TAG_DEEP_LINK", "TAG_INCLUDE", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final j0<?> a(@NotNull TypedValue typedValue, @Nullable j0<?> j0Var, @NotNull j0<?> j0Var2, @Nullable String str, @NotNull String str2) throws XmlPullParserException {
            f0.p(typedValue, "value");
            f0.p(j0Var2, "expectedNavType");
            f0.p(str2, "foundType");
            if (j0Var == null || j0Var == j0Var2) {
                return j0Var == null ? j0Var2 : j0Var;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + str2 + kl.a.f87086c + typedValue.data);
        }
    }

    public g0(@NotNull Context context, @NotNull n0 n0Var) {
        f0.p(context, "context");
        f0.p(n0Var, "navigatorProvider");
        this.f12650a = context;
        this.f12651b = n0Var;
    }

    private final NavDestination a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i10) throws XmlPullParserException, IOException {
        int depth;
        n0 n0Var = this.f12651b;
        String name = xmlResourceParser.getName();
        f0.o(name, "parser.name");
        NavDestination a10 = n0Var.f(name).a();
        a10.S(this.f12650a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                return a10;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (f0.g(f12644d, name2)) {
                    f(resources, a10, attributeSet, i10);
                } else if (f0.g(f12645e, name2)) {
                    g(resources, a10, attributeSet);
                } else if (f0.g("action", name2)) {
                    c(resources, a10, attributeSet, xmlResourceParser, i10);
                } else if (f0.g(f12647g, name2) && (a10 instanceof NavGraph)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, s0.c.NavInclude);
                    f0.o(obtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                    ((NavGraph) a10).g0(b(obtainAttributes.getResourceId(s0.c.NavInclude_graph, 0)));
                    d1 d1Var = d1.f92397a;
                    obtainAttributes.recycle();
                } else if (a10 instanceof NavGraph) {
                    ((NavGraph) a10).g0(a(resources, xmlResourceParser, attributeSet, i10));
                }
            }
        }
        return a10;
    }

    private final void c(Resources resources, NavDestination navDestination, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i10) throws IOException, XmlPullParserException {
        int depth;
        Context context = this.f12650a;
        int[] iArr = a.b.NavAction;
        f0.o(iArr, "NavAction");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(a.b.NavAction_android_id, 0);
        j jVar = new j(obtainStyledAttributes.getResourceId(a.b.NavAction_destination, 0), (h0) null, (Bundle) null, 6, (u) null);
        h0.a aVar = new h0.a();
        aVar.d(obtainStyledAttributes.getBoolean(a.b.NavAction_launchSingleTop, false));
        aVar.m(obtainStyledAttributes.getBoolean(a.b.NavAction_restoreState, false));
        aVar.h(obtainStyledAttributes.getResourceId(a.b.NavAction_popUpTo, -1), obtainStyledAttributes.getBoolean(a.b.NavAction_popUpToInclusive, false), obtainStyledAttributes.getBoolean(a.b.NavAction_popUpToSaveState, false));
        aVar.b(obtainStyledAttributes.getResourceId(a.b.NavAction_enterAnim, -1));
        aVar.c(obtainStyledAttributes.getResourceId(a.b.NavAction_exitAnim, -1));
        aVar.e(obtainStyledAttributes.getResourceId(a.b.NavAction_popEnterAnim, -1));
        aVar.f(obtainStyledAttributes.getResourceId(a.b.NavAction_popExitAnim, -1));
        jVar.e(aVar.a());
        Bundle bundle = new Bundle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next != 1 && ((depth = xmlResourceParser.getDepth()) >= depth2 || next != 3)) {
                if (next == 2 && depth <= depth2 && f0.g(f12644d, xmlResourceParser.getName())) {
                    e(resources, bundle, attributeSet, i10);
                }
            }
        }
        if (!bundle.isEmpty()) {
            jVar.d(bundle);
        }
        navDestination.X(resourceId, jVar);
        obtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: androidx.navigation.j0<java.lang.Float>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: androidx.navigation.j0<java.lang.Integer>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: androidx.navigation.j0<java.lang.Boolean>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: androidx.navigation.j0<java.lang.Float>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: androidx.navigation.j0<java.lang.Integer>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: androidx.navigation.j0<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: androidx.navigation.j0<?>} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final androidx.navigation.o d(android.content.res.TypedArray r11, android.content.res.Resources r12, int r13) throws org.xmlpull.v1.XmlPullParserException {
        /*
            r10 = this;
            androidx.navigation.o$a r0 = new androidx.navigation.o$a
            r0.<init>()
            int r1 = d1.a.b.NavArgument_nullable
            r2 = 0
            boolean r1 = r11.getBoolean(r1, r2)
            r0.c(r1)
            java.lang.ThreadLocal<android.util.TypedValue> r1 = f12649i
            java.lang.Object r3 = r1.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L_0x0021
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r1.set(r3)
        L_0x0021:
            int r1 = d1.a.b.NavArgument_argType
            java.lang.String r8 = r11.getString(r1)
            r1 = 0
            if (r8 == 0) goto L_0x0036
            androidx.navigation.j0$l r4 = androidx.navigation.j0.f12677c
            java.lang.String r13 = r12.getResourcePackageName(r13)
            androidx.navigation.j0 r13 = r4.a(r8, r13)
            r6 = r13
            goto L_0x0037
        L_0x0036:
            r6 = r1
        L_0x0037:
            int r13 = d1.a.b.NavArgument_android_defaultValue
            boolean r4 = r11.getValue(r13, r3)
            if (r4 == 0) goto L_0x016d
            androidx.navigation.j0<java.lang.Integer> r1 = androidx.navigation.j0.f12679e
            java.lang.String r4 = "' for "
            java.lang.String r5 = "unsupported value '"
            r7 = 16
            if (r6 != r1) goto L_0x0083
            int r11 = r3.resourceId
            if (r11 == 0) goto L_0x004f
            r2 = r11
            goto L_0x0057
        L_0x004f:
            int r11 = r3.type
            if (r11 != r7) goto L_0x005d
            int r11 = r3.data
            if (r11 != 0) goto L_0x005d
        L_0x0057:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x016d
        L_0x005d:
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r5)
            java.lang.CharSequence r13 = r3.string
            r12.append(r13)
            r12.append(r4)
            java.lang.String r13 = r6.c()
            r12.append(r13)
            java.lang.String r13 = ". Must be a reference to a resource."
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x0083:
            int r9 = r3.resourceId
            if (r9 == 0) goto L_0x00c3
            if (r6 != 0) goto L_0x0091
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)
            r6 = r1
            r1 = r11
            goto L_0x016d
        L_0x0091:
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r5)
            java.lang.CharSequence r13 = r3.string
            r12.append(r13)
            r12.append(r4)
            java.lang.String r13 = r6.c()
            r12.append(r13)
            java.lang.String r13 = ". You must use a \""
            r12.append(r13)
            java.lang.String r13 = r1.c()
            r12.append(r13)
            java.lang.String r13 = "\" type to reference other resources."
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x00c3:
            androidx.navigation.j0<java.lang.String> r1 = androidx.navigation.j0.f12687m
            if (r6 != r1) goto L_0x00cd
            java.lang.String r1 = r11.getString(r13)
            goto L_0x016d
        L_0x00cd:
            int r11 = r3.type
            r13 = 3
            if (r11 == r13) goto L_0x015a
            r13 = 4
            if (r11 == r13) goto L_0x0146
            r13 = 5
            if (r11 == r13) goto L_0x012d
            r12 = 18
            if (r11 == r12) goto L_0x0118
            if (r11 < r7) goto L_0x00ff
            r12 = 31
            if (r11 > r12) goto L_0x00ff
            androidx.navigation.j0<java.lang.Float> r7 = androidx.navigation.j0.f12683i
            androidx.navigation.g0$a r4 = f12643c
            if (r6 != r7) goto L_0x00f3
            java.lang.String r9 = "float"
            r5 = r3
            androidx.navigation.j0 r6 = r4.a(r5, r6, r7, r8, r9)
            int r11 = r3.data
            float r11 = (float) r11
            goto L_0x0155
        L_0x00f3:
            androidx.navigation.j0<java.lang.Integer> r7 = androidx.navigation.j0.f12678d
            java.lang.String r9 = "integer"
            r5 = r3
            androidx.navigation.j0 r6 = r4.a(r5, r6, r7, r8, r9)
            int r11 = r3.data
            goto L_0x0141
        L_0x00ff:
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "unsupported argument type "
            r12.append(r13)
            int r13 = r3.type
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x0118:
            androidx.navigation.g0$a r4 = f12643c
            androidx.navigation.j0<java.lang.Boolean> r7 = androidx.navigation.j0.f12685k
            java.lang.String r9 = "boolean"
            r5 = r3
            androidx.navigation.j0 r6 = r4.a(r5, r6, r7, r8, r9)
            int r11 = r3.data
            if (r11 == 0) goto L_0x0128
            r2 = 1
        L_0x0128:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            goto L_0x016d
        L_0x012d:
            androidx.navigation.g0$a r4 = f12643c
            androidx.navigation.j0<java.lang.Integer> r7 = androidx.navigation.j0.f12678d
            java.lang.String r9 = "dimension"
            r5 = r3
            androidx.navigation.j0 r6 = r4.a(r5, r6, r7, r8, r9)
            android.util.DisplayMetrics r11 = r12.getDisplayMetrics()
            float r11 = r3.getDimension(r11)
            int r11 = (int) r11
        L_0x0141:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            goto L_0x016d
        L_0x0146:
            androidx.navigation.g0$a r4 = f12643c
            androidx.navigation.j0<java.lang.Float> r7 = androidx.navigation.j0.f12683i
            java.lang.String r9 = "float"
            r5 = r3
            androidx.navigation.j0 r6 = r4.a(r5, r6, r7, r8, r9)
            float r11 = r3.getFloat()
        L_0x0155:
            java.lang.Float r1 = java.lang.Float.valueOf(r11)
            goto L_0x016d
        L_0x015a:
            java.lang.CharSequence r11 = r3.string
            java.lang.String r11 = r11.toString()
            if (r6 != 0) goto L_0x0169
            androidx.navigation.j0$l r12 = androidx.navigation.j0.f12677c
            androidx.navigation.j0 r12 = r12.b(r11)
            r6 = r12
        L_0x0169:
            java.lang.Object r1 = r6.h(r11)
        L_0x016d:
            if (r1 == 0) goto L_0x0172
            r0.b(r1)
        L_0x0172:
            if (r6 == 0) goto L_0x0177
            r0.d(r6)
        L_0x0177:
            androidx.navigation.o r11 = r0.a()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.g0.d(android.content.res.TypedArray, android.content.res.Resources, int):androidx.navigation.o");
    }

    private final void e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.b.NavArgument);
        f0.o(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(a.b.NavArgument_android_name);
        if (string != null) {
            f0.o(string, "array.getString(R.stylea…uments must have a name\")");
            o d10 = d(obtainAttributes, resources, i10);
            if (d10.c()) {
                d10.e(string, bundle);
            }
            d1 d1Var = d1.f92397a;
            obtainAttributes.recycle();
            return;
        }
        throw new XmlPullParserException("Arguments must have a name");
    }

    private final void f(Resources resources, NavDestination navDestination, AttributeSet attributeSet, int i10) throws XmlPullParserException {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.b.NavArgument);
        f0.o(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = obtainAttributes.getString(a.b.NavArgument_android_name);
        if (string != null) {
            f0.o(string, "array.getString(R.stylea…uments must have a name\")");
            navDestination.c(string, d(obtainAttributes, resources, i10));
            d1 d1Var = d1.f92397a;
            obtainAttributes.recycle();
            return;
        }
        throw new XmlPullParserException("Arguments must have a name");
    }

    private final void g(Resources resources, NavDestination navDestination, AttributeSet attributeSet) throws XmlPullParserException {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.b.NavDeepLink);
        f0.o(obtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = obtainAttributes.getString(a.b.NavDeepLink_uri);
        String string2 = obtainAttributes.getString(a.b.NavDeepLink_action);
        String string3 = obtainAttributes.getString(a.b.NavDeepLink_mimeType);
        boolean z10 = false;
        if (string == null || string.length() == 0) {
            if (string2 == null || string2.length() == 0) {
                if (string3 == null || string3.length() == 0) {
                    throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                }
            }
        }
        NavDeepLink.a aVar = new NavDeepLink.a();
        if (string != null) {
            String packageName = this.f12650a.getPackageName();
            f0.o(packageName, "context.packageName");
            aVar.g(u.k2(string, f12648h, packageName, false, 4, (Object) null));
        }
        if (string2 == null || string2.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            String packageName2 = this.f12650a.getPackageName();
            f0.o(packageName2, "context.packageName");
            aVar.e(u.k2(string2, f12648h, packageName2, false, 4, (Object) null));
        }
        if (string3 != null) {
            String packageName3 = this.f12650a.getPackageName();
            f0.o(packageName3, "context.packageName");
            aVar.f(u.k2(string3, f12648h, packageName3, false, 4, (Object) null));
        }
        navDestination.d(aVar.a());
        d1 d1Var = d1.f92397a;
        obtainAttributes.recycle();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005b A[Catch:{ Exception -> 0x0065, all -> 0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001f A[Catch:{ Exception -> 0x0065, all -> 0x0063 }] */
    @org.jetbrains.annotations.NotNull
    @android.annotation.SuppressLint({"ResourceType"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.navigation.NavGraph b(@androidx.annotation.NavigationRes int r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f12650a
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.XmlResourceParser r1 = r0.getXml(r7)
            java.lang.String r2 = "res.getXml(graphResId)"
            kotlin.jvm.internal.f0.o(r1, r2)
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r1)
        L_0x0013:
            int r3 = r1.next()     // Catch:{ Exception -> 0x0065 }
            r4 = 2
            if (r3 == r4) goto L_0x001d
            r5 = 1
            if (r3 != r5) goto L_0x0013
        L_0x001d:
            if (r3 != r4) goto L_0x005b
            java.lang.String r3 = r1.getName()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = "res"
            kotlin.jvm.internal.f0.o(r0, r4)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = "attrs"
            kotlin.jvm.internal.f0.o(r2, r4)     // Catch:{ Exception -> 0x0065 }
            androidx.navigation.NavDestination r2 = r6.a(r0, r1, r2, r7)     // Catch:{ Exception -> 0x0065 }
            boolean r4 = r2 instanceof androidx.navigation.NavGraph     // Catch:{ Exception -> 0x0065 }
            if (r4 == 0) goto L_0x003b
            androidx.navigation.NavGraph r2 = (androidx.navigation.NavGraph) r2     // Catch:{ Exception -> 0x0065 }
            r1.close()
            return r2
        L_0x003b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0065 }
            r2.<init>()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = "Root element <"
            r2.append(r4)     // Catch:{ Exception -> 0x0065 }
            r2.append(r3)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r3 = "> did not inflate into a NavGraph"
            r2.append(r3)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0065 }
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0065 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0065 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x0065 }
            throw r3     // Catch:{ Exception -> 0x0065 }
        L_0x005b:
            org.xmlpull.v1.XmlPullParserException r2 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0065 }
            java.lang.String r3 = "No start tag found"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0065 }
            throw r2     // Catch:{ Exception -> 0x0065 }
        L_0x0063:
            r7 = move-exception
            goto L_0x008d
        L_0x0065:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0063 }
            r4.<init>()     // Catch:{ all -> 0x0063 }
            java.lang.String r5 = "Exception inflating "
            r4.append(r5)     // Catch:{ all -> 0x0063 }
            java.lang.String r7 = r0.getResourceName(r7)     // Catch:{ all -> 0x0063 }
            r4.append(r7)     // Catch:{ all -> 0x0063 }
            java.lang.String r7 = " line "
            r4.append(r7)     // Catch:{ all -> 0x0063 }
            int r7 = r1.getLineNumber()     // Catch:{ all -> 0x0063 }
            r4.append(r7)     // Catch:{ all -> 0x0063 }
            java.lang.String r7 = r4.toString()     // Catch:{ all -> 0x0063 }
            r3.<init>(r7, r2)     // Catch:{ all -> 0x0063 }
            throw r3     // Catch:{ all -> 0x0063 }
        L_0x008d:
            r1.close()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.g0.b(int):androidx.navigation.NavGraph");
    }
}
