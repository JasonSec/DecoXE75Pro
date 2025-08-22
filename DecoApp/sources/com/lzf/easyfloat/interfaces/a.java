package com.lzf.easyfloat.interfaces;

import android.view.MotionEvent;
import android.view.View;
import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.l;
import gm.p;
import gm.q;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0007\u001a\u00020\u00042\u001b\u0010\u0006\u001a\u0017\u0012\b\u0012\u00060\u0003R\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005R&\u0010\u0006\u001a\u00060\u0003R\u00020\u00008\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a;", "", "Lkotlin/Function1;", "Lcom/lzf/easyfloat/interfaces/a$a;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "builder", "b", "a", "Lcom/lzf/easyfloat/interfaces/a$a;", "()Lcom/lzf/easyfloat/interfaces/a$a;", "c", "(Lcom/lzf/easyfloat/interfaces/a$a;)V", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public C0280a f27661a;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b4\u00105J*\u0010\b\u001a\u00020\u00062\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0002J\u001a\u0010\n\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\tJ\u001a\u0010\u000b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\tJ\u0014\u0010\r\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ \u0010\u0010\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000eJ \u0010\u0011\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000eJ\u001a\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\tR@\u0010\u0018\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR0\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R6\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b#\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R0\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001d¨\u00066"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a$a;", "", "Lkotlin/Function3;", "", "", "Landroid/view/View;", "Lkotlin/d1;", "action", "a", "Lkotlin/Function1;", "t", "l", "Lkotlin/Function0;", "b", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "u", "c", "d", "Lgm/q;", "e", "()Lgm/q;", "m", "(Lgm/q;)V", "createdResult", "Lgm/l;", "j", "()Lgm/l;", "r", "(Lgm/l;)V", "show", "i", "q", "hide", "Lgm/a;", "f", "()Lgm/a;", "n", "(Lgm/a;)V", "dismiss", "Lgm/p;", "k", "()Lgm/p;", "s", "(Lgm/p;)V", "touchEvent", "g", "o", "drag", "h", "p", "dragEnd", "<init>", "(Lcom/lzf/easyfloat/interfaces/a;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.lzf.easyfloat.interfaces.a$a  reason: collision with other inner class name */
    public final class C0280a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private q<? super Boolean, ? super String, ? super View, d1> f27662a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private l<? super View, d1> f27663b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private l<? super View, d1> f27664c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private gm.a<d1> f27665d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private p<? super View, ? super MotionEvent, d1> f27666e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private p<? super View, ? super MotionEvent, d1> f27667f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private l<? super View, d1> f27668g;

        public C0280a() {
        }

        public final void a(@NotNull q<? super Boolean, ? super String, ? super View, d1> qVar) {
            f0.q(qVar, h.f54092e);
            this.f27662a = qVar;
        }

        public final void b(@NotNull gm.a<d1> aVar) {
            f0.q(aVar, h.f54092e);
            this.f27665d = aVar;
        }

        public final void c(@NotNull p<? super View, ? super MotionEvent, d1> pVar) {
            f0.q(pVar, h.f54092e);
            this.f27667f = pVar;
        }

        public final void d(@NotNull l<? super View, d1> lVar) {
            f0.q(lVar, h.f54092e);
            this.f27668g = lVar;
        }

        @Nullable
        public final q<Boolean, String, View, d1> e() {
            return this.f27662a;
        }

        @Nullable
        public final gm.a<d1> f() {
            return this.f27665d;
        }

        @Nullable
        public final p<View, MotionEvent, d1> g() {
            return this.f27667f;
        }

        @Nullable
        public final l<View, d1> h() {
            return this.f27668g;
        }

        @Nullable
        public final l<View, d1> i() {
            return this.f27664c;
        }

        @Nullable
        public final l<View, d1> j() {
            return this.f27663b;
        }

        @Nullable
        public final p<View, MotionEvent, d1> k() {
            return this.f27666e;
        }

        public final void l(@NotNull l<? super View, d1> lVar) {
            f0.q(lVar, h.f54092e);
            this.f27664c = lVar;
        }

        public final void m(@Nullable q<? super Boolean, ? super String, ? super View, d1> qVar) {
            this.f27662a = qVar;
        }

        public final void n(@Nullable gm.a<d1> aVar) {
            this.f27665d = aVar;
        }

        public final void o(@Nullable p<? super View, ? super MotionEvent, d1> pVar) {
            this.f27667f = pVar;
        }

        public final void p(@Nullable l<? super View, d1> lVar) {
            this.f27668g = lVar;
        }

        public final void q(@Nullable l<? super View, d1> lVar) {
            this.f27664c = lVar;
        }

        public final void r(@Nullable l<? super View, d1> lVar) {
            this.f27663b = lVar;
        }

        public final void s(@Nullable p<? super View, ? super MotionEvent, d1> pVar) {
            this.f27666e = pVar;
        }

        public final void t(@NotNull l<? super View, d1> lVar) {
            f0.q(lVar, h.f54092e);
            this.f27663b = lVar;
        }

        public final void u(@NotNull p<? super View, ? super MotionEvent, d1> pVar) {
            f0.q(pVar, h.f54092e);
            this.f27666e = pVar;
        }
    }

    @NotNull
    public final C0280a a() {
        C0280a aVar = this.f27661a;
        if (aVar == null) {
            f0.S("builder");
        }
        return aVar;
    }

    public final void b(@NotNull l<? super C0280a, d1> lVar) {
        f0.q(lVar, "builder");
        C0280a aVar = new C0280a();
        lVar.invoke(aVar);
        this.f27661a = aVar;
    }

    public final void c(@NotNull C0280a aVar) {
        f0.q(aVar, "<set-?>");
        this.f27661a = aVar;
    }
}
