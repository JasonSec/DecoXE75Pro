package com.tplink.apps.extensions.talkback;

import android.graphics.Rect;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 62\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0011\u0012\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u001f\u0010\u000fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b\"\u0010%\"\u0004\b*\u0010'R$\u0010.\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b-\u0010\u001dR#\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000/8\u0006¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b,\u00102R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0004048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/tplink/apps/extensions/talkback/f;", "", "Lkotlin/d1;", "b", "", "actionId", "", "actionLabel", "Lcom/tplink/apps/extensions/talkback/a;", "actionListener", "a", "I", "i", "()I", "q", "(I)V", "id", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "d", "()Landroid/graphics/Rect;", "m", "(Landroid/graphics/Rect;)V", "bounds", "c", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "s", "(Ljava/lang/String;)V", "text", "l", "alpha", "", "e", "Z", "h", "()Z", "p", "(Z)V", "heading", "f", "n", "checkable", "g", "o", "className", "Ljava/util/TreeMap;", "Lcom/tplink/apps/extensions/talkback/b;", "Ljava/util/TreeMap;", "()Ljava/util/TreeMap;", "customActionMap", "", "Ljava/util/List;", "j", "()Ljava/util/List;", "r", "(Ljava/util/List;)V", "systemAction", "<init>", "(ILandroid/graphics/Rect;Ljava/lang/String;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f29816j = new a((u) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f29817k = 255;

    /* renamed from: l  reason: collision with root package name */
    public static final int f29818l = 127;

    /* renamed from: a  reason: collision with root package name */
    private int f29819a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Rect f29820b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f29821c;

    /* renamed from: d  reason: collision with root package name */
    private int f29822d = 127;

    /* renamed from: e  reason: collision with root package name */
    private boolean f29823e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f29824f = true;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f29825g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final TreeMap<Integer, b> f29826h = new TreeMap<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private List<Integer> f29827i = CollectionsKt__CollectionsKt.M(16, 32, 1);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/extensions/talkback/f$a;", "", "", "ALPHA_NOT_SELECTED", "I", "ALPHA_SELECTED", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public f(int i10, @NotNull Rect rect, @NotNull String str) {
        f0.p(rect, "bounds");
        f0.p(str, e.f16351i);
        this.f29819a = i10;
        this.f29820b = rect;
        this.f29821c = str;
    }

    public final void a(int i10, @NotNull String str, @NotNull a aVar) {
        f0.p(str, "actionLabel");
        f0.p(aVar, "actionListener");
        if (this.f29826h.containsKey(Integer.valueOf(i10))) {
            b bVar = this.f29826h.get(Integer.valueOf(i10));
            if (bVar != null) {
                bVar.h(str);
                bVar.g(aVar);
                return;
            }
            return;
        }
        this.f29826h.put(Integer.valueOf(i10), new b(str, aVar));
    }

    public final void b() {
        this.f29826h.clear();
    }

    public final int c() {
        return this.f29822d;
    }

    @NotNull
    public final Rect d() {
        return this.f29820b;
    }

    public final boolean e() {
        return this.f29824f;
    }

    @Nullable
    public final String f() {
        return this.f29825g;
    }

    @NotNull
    public final TreeMap<Integer, b> g() {
        return this.f29826h;
    }

    public final boolean h() {
        return this.f29823e;
    }

    public final int i() {
        return this.f29819a;
    }

    @NotNull
    public final List<Integer> j() {
        return this.f29827i;
    }

    @NotNull
    public final String k() {
        return this.f29821c;
    }

    public final void l(int i10) {
        this.f29822d = i10;
    }

    public final void m(@NotNull Rect rect) {
        f0.p(rect, "<set-?>");
        this.f29820b = rect;
    }

    public final void n(boolean z10) {
        this.f29824f = z10;
    }

    public final void o(@Nullable String str) {
        this.f29825g = str;
    }

    public final void p(boolean z10) {
        this.f29823e = z10;
    }

    public final void q(int i10) {
        this.f29819a = i10;
    }

    public final void r(@NotNull List<Integer> list) {
        f0.p(list, "<set-?>");
        this.f29827i = list;
    }

    public final void s(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f29821c = str;
    }
}
