package com.tplink.libtpinappmessaging.windowmanager;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010#\u001a\u0004\b\u0017\u0010$\"\u0004\b%\u0010&R\"\u0010*\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015¨\u0006/"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/c;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "a", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "c", "()Lcom/tplink/libtpinappmessaging/windowmanager/a;", "k", "(Lcom/tplink/libtpinappmessaging/windowmanager/a;)V", "window", "", "b", "I", "()I", "j", "(I)V", "priority", "", "Z", "()Z", "h", "(Z)V", "autoShowNext", "d", "f", "i", "isCanShow", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "e", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "n", "(Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;)V", "windowType", "", "Ljava/lang/String;", "()Ljava/lang/String;", "l", "(Ljava/lang/String;)V", "windowName", "g", "m", "isWindowShow", "Lcom/tplink/libtpinappmessaging/windowmanager/c$a;", "builder", "<init>", "(Lcom/tplink/libtpinappmessaging/windowmanager/c$a;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f55933a;

    /* renamed from: b  reason: collision with root package name */
    private int f55934b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55935c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f55936d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private WindowType f55937e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f55938f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f55939g;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b7\u00108J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010&\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u000b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u00020\u000b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\"\u0010'\u001a\u0004\b\u001b\u0010)\"\u0004\b2\u0010+R\"\u00106\u001a\u00020\u000b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+¨\u00069"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/c$a;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "window", "u", "", "priority", "i", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "type", "v", "", "canShow", "l", "", "windowName", "p", "show", "j", "r", "Lcom/tplink/libtpinappmessaging/windowmanager/c;", "a", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "d", "()Lcom/tplink/libtpinappmessaging/windowmanager/a;", "o", "(Lcom/tplink/libtpinappmessaging/windowmanager/a;)V", "b", "I", "c", "()I", "n", "(I)V", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "f", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;", "t", "(Lcom/tplink/libtpinappmessaging/windowmanager/WindowType;)V", "windowType", "Z", "g", "()Z", "m", "(Z)V", "isCanShow", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "k", "autoShowNext", "h", "s", "isWindowShow", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private a f55940a;

        /* renamed from: b  reason: collision with root package name */
        private int f55941b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private WindowType f55942c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f55943d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private String f55944e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f55945f = true;

        /* renamed from: g  reason: collision with root package name */
        private boolean f55946g;

        @NotNull
        public final c a() {
            return new c(this, (u) null);
        }

        public final boolean b() {
            return this.f55945f;
        }

        public final int c() {
            return this.f55941b;
        }

        @Nullable
        public final a d() {
            return this.f55940a;
        }

        @Nullable
        public final String e() {
            return this.f55944e;
        }

        @Nullable
        public final WindowType f() {
            return this.f55942c;
        }

        public final boolean g() {
            return this.f55943d;
        }

        public final boolean h() {
            return this.f55946g;
        }

        @NotNull
        public final a i(int i10) {
            this.f55941b = i10;
            return this;
        }

        @NotNull
        public final a j(boolean z10) {
            this.f55945f = z10;
            return this;
        }

        public final void k(boolean z10) {
            this.f55945f = z10;
        }

        @NotNull
        public final a l(boolean z10) {
            this.f55943d = z10;
            return this;
        }

        public final void m(boolean z10) {
            this.f55943d = z10;
        }

        public final void n(int i10) {
            this.f55941b = i10;
        }

        public final void o(@Nullable a aVar) {
            this.f55940a = aVar;
        }

        @NotNull
        public final a p(@Nullable String str) {
            this.f55944e = str;
            return this;
        }

        public final void q(@Nullable String str) {
            this.f55944e = str;
        }

        @NotNull
        public final a r(boolean z10) {
            this.f55946g = z10;
            return this;
        }

        public final void s(boolean z10) {
            this.f55946g = z10;
        }

        public final void t(@Nullable WindowType windowType) {
            this.f55942c = windowType;
        }

        @NotNull
        public final a u(@Nullable a aVar) {
            this.f55940a = aVar;
            return this;
        }

        @NotNull
        public final a v(@Nullable WindowType windowType) {
            this.f55942c = windowType;
            return this;
        }
    }

    private c(a aVar) {
        this.f55935c = true;
        this.f55933a = aVar.d();
        this.f55934b = aVar.c();
        this.f55937e = aVar.f();
        this.f55936d = aVar.g();
        this.f55938f = aVar.e();
        this.f55935c = aVar.b();
    }

    public /* synthetic */ c(a aVar, u uVar) {
        this(aVar);
    }

    public final boolean a() {
        return this.f55935c;
    }

    public final int b() {
        return this.f55934b;
    }

    @Nullable
    public final a c() {
        return this.f55933a;
    }

    @Nullable
    public final String d() {
        return this.f55938f;
    }

    @Nullable
    public final WindowType e() {
        return this.f55937e;
    }

    public final boolean f() {
        return this.f55936d;
    }

    public final boolean g() {
        return this.f55939g;
    }

    public final void h(boolean z10) {
        this.f55935c = z10;
    }

    public final void i(boolean z10) {
        this.f55936d = z10;
    }

    public final void j(int i10) {
        this.f55934b = i10;
    }

    public final void k(@Nullable a aVar) {
        this.f55933a = aVar;
    }

    public final void l(@Nullable String str) {
        this.f55938f = str;
    }

    public final void m(boolean z10) {
        this.f55939g = z10;
    }

    public final void n(@Nullable WindowType windowType) {
        this.f55937e = windowType;
    }
}
