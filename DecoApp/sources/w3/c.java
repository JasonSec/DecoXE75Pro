package w3;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.view.View;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.d;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.interfaces.g;
import com.lzf.easyfloat.interfaces.h;
import com.lzf.easyfloat.widget.activityfloat.FloatingView;
import gm.l;
import gm.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lw3/c;", "", "<init>", "()V", "d", "a", "b", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static boolean f35176a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static WeakReference<Activity> f35177b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static boolean f35178c;

    /* renamed from: d  reason: collision with root package name */
    public static final b f35179d = new b((u) null);

    @Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010E\u001a\u00020C¢\u0006\u0004\bF\u0010GJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u001c\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007J$\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u0011H\u0007J\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0002J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0002J\u0010\u0010#\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$J#\u0010,\u001a\u00020\u00002\u001b\u0010+\u001a\u0017\u0012\b\u0012\u00060(R\u00020)\u0012\u0004\u0012\u00020\u00040'¢\u0006\u0002\b*J\u0010\u0010/\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010-J\u0010\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u000100J\u000e\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203J\u001a\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u00106\u001a\u00020\u00022\b\b\u0002\u00107\u001a\u00020\u0002J)\u0010;\u001a\u00020\u00002\u001a\u0010:\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030908\"\u0006\u0012\u0002\b\u000309¢\u0006\u0004\b;\u0010<J\u0006\u0010=\u001a\u00020\u0004J\u0010\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0002H\u0016R\u0014\u0010B\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010D¨\u0006H"}, d2 = {"Lw3/c$a;", "Lcom/lzf/easyfloat/interfaces/h;", "", "c", "Lkotlin/d1;", "d", "e", "j", "", "reason", "b", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "A", "Lcom/lzf/easyfloat/enums/ShowPattern;", "showPattern", "z", "", "layoutId", "Lcom/lzf/easyfloat/interfaces/g;", "invokeView", "u", "gravity", "offsetX", "offsetY", "r", "x", "y", "w", "floatTag", "B", "dragEnable", "n", "hasEditText", "f", "g", "Lcom/lzf/easyfloat/interfaces/e;", "callbacks", "i", "Lkotlin/Function1;", "Lcom/lzf/easyfloat/interfaces/a$a;", "Lcom/lzf/easyfloat/interfaces/a;", "Lkotlin/ExtensionFunctionType;", "builder", "h", "Lcom/lzf/easyfloat/interfaces/d;", "floatAnimator", "k", "Lcom/lzf/easyfloat/interfaces/b;", "appFloatAnimator", "l", "Lcom/lzf/easyfloat/interfaces/c;", "displayHeight", "m", "widthMatch", "heightMatch", "", "Ljava/lang/Class;", "clazz", "o", "([Ljava/lang/Class;)Lw3/c$a;", "C", "isOpen", "a", "Lx3/a;", "Lx3/a;", "config", "Landroid/content/Context;", "Landroid/content/Context;", "activity", "<init>", "(Landroid/content/Context;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        private final x3.a f35180a = new x3.a((Integer) null, (View) null, (String) null, false, false, false, false, false, (SidePattern) null, (ShowPattern) null, false, false, 0, (Pair) null, (Pair) null, (g) null, (e) null, (com.lzf.easyfloat.interfaces.a) null, (d) null, (com.lzf.easyfloat.interfaces.b) null, (com.lzf.easyfloat.interfaces.c) null, (Set) null, false, false, 16777215, (u) null);

        /* renamed from: b  reason: collision with root package name */
        private final Context f35181b;

        public a(@NotNull Context context) {
            Context context2 = context;
            f0.q(context2, "activity");
            this.f35181b = context2;
        }

        private final void b(String str) {
            a.C0280a a10;
            q<Boolean, String, View, d1> e10;
            e B = this.f35180a.B();
            if (B != null) {
                B.d(false, str, (View) null);
            }
            com.lzf.easyfloat.interfaces.a H = this.f35180a.H();
            if (!(H == null || (a10 = H.a()) == null || (e10 = a10.e()) == null)) {
                d1 invoke = e10.invoke(Boolean.FALSE, str, null);
            }
            com.lzf.easyfloat.utils.e.f27686c.i(str);
            if (f0.g(str, d.f35183b) || f0.g(str, d.f35184c) || f0.g(str, d.f35186e)) {
                throw new Exception(str);
            }
        }

        private final boolean c() {
            int i10 = b.f35175a[this.f35180a.S().ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2 || i10 == 3) {
                if (c.f35178c) {
                    return false;
                }
            } else if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            } else if (!(!this.f35180a.F().isEmpty()) || c.f35178c) {
                return false;
            }
            return true;
        }

        private final void d() {
            Context context = this.f35181b;
            if (context instanceof Activity) {
                new com.lzf.easyfloat.widget.activityfloat.b((Activity) context).a(this.f35180a);
            } else {
                b(d.f35186e);
            }
        }

        private final void e() {
            com.lzf.easyfloat.widget.appfloat.b.f27733c.b(this.f35181b, this.f35180a);
        }

        private final void j() {
            Context context = this.f35181b;
            if (context instanceof Activity) {
                com.lzf.easyfloat.permission.b.j((Activity) context, this);
            } else {
                b(d.f35187f);
            }
        }

        public static /* synthetic */ a s(a aVar, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = 0;
            }
            return aVar.r(i10, i11, i12);
        }

        public static /* synthetic */ a v(a aVar, int i10, g gVar, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                gVar = null;
            }
            return aVar.u(i10, gVar);
        }

        public static /* synthetic */ a y(a aVar, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            return aVar.x(z10, z11);
        }

        @NotNull
        public final a A(@NotNull SidePattern sidePattern) {
            f0.q(sidePattern, "sidePattern");
            this.f35180a.t0(sidePattern);
            return this;
        }

        @NotNull
        public final a B(@Nullable String str) {
            this.f35180a.h0(str);
            return this;
        }

        public final void C() {
            String str;
            if (this.f35180a.N() == null) {
                str = d.f35183b;
            } else if (c()) {
                str = d.f35184c;
            } else if (this.f35180a.S() == ShowPattern.CURRENT_ACTIVITY) {
                d();
                return;
            } else if (com.lzf.easyfloat.permission.b.a(this.f35181b)) {
                e();
                return;
            } else {
                j();
                return;
            }
            b(str);
        }

        public void a(boolean z10) {
            if (z10) {
                e();
            } else {
                b(d.f35182a);
            }
        }

        @NotNull
        public final a f(boolean z10) {
            this.f35180a.j0(z10);
            return this;
        }

        @NotNull
        @Deprecated(message = "建议直接在 setLayout 设置详细布局")
        public final a g(@NotNull g gVar) {
            f0.q(gVar, "invokeView");
            this.f35180a.l0(gVar);
            return this;
        }

        @NotNull
        public final a h(@NotNull l<? super a.C0280a, d1> lVar) {
            f0.q(lVar, "builder");
            x3.a aVar = this.f35180a;
            com.lzf.easyfloat.interfaces.a aVar2 = new com.lzf.easyfloat.interfaces.a();
            aVar2.b(lVar);
            aVar.g0(aVar2);
            return this;
        }

        @NotNull
        public final a i(@NotNull e eVar) {
            f0.q(eVar, "callbacks");
            this.f35180a.a0(eVar);
            return this;
        }

        @NotNull
        public final a k(@Nullable d dVar) {
            this.f35180a.f0(dVar);
            return this;
        }

        @NotNull
        public final a l(@Nullable com.lzf.easyfloat.interfaces.b bVar) {
            this.f35180a.Z(bVar);
            return this;
        }

        @NotNull
        public final a m(@NotNull com.lzf.easyfloat.interfaces.c cVar) {
            f0.q(cVar, "displayHeight");
            this.f35180a.b0(cVar);
            return this;
        }

        @NotNull
        public final a n(boolean z10) {
            this.f35180a.d0(z10);
            return this;
        }

        @NotNull
        public final a o(@NotNull Class<?>... clsArr) {
            f0.q(clsArr, "clazz");
            for (Class<?> cls : clsArr) {
                Set<String> F = this.f35180a.F();
                String name = cls.getName();
                f0.h(name, "it.name");
                F.add(name);
                if (this.f35181b instanceof Activity) {
                    String name2 = cls.getName();
                    ComponentName componentName = ((Activity) this.f35181b).getComponentName();
                    f0.h(componentName, "activity.componentName");
                    if (f0.g(name2, componentName.getClassName())) {
                        this.f35180a.e0(true);
                    }
                }
            }
            return this;
        }

        @NotNull
        @JvmOverloads
        public final a p(int i10) {
            return s(this, i10, 0, 0, 6, (Object) null);
        }

        @NotNull
        @JvmOverloads
        public final a q(int i10, int i11) {
            return s(this, i10, i11, 0, 4, (Object) null);
        }

        @NotNull
        @JvmOverloads
        public final a r(int i10, int i11, int i12) {
            this.f35180a.i0(i10);
            this.f35180a.q0(new Pair(Integer.valueOf(i11), Integer.valueOf(i12)));
            return this;
        }

        @NotNull
        @JvmOverloads
        public final a t(int i10) {
            return v(this, i10, (g) null, 2, (Object) null);
        }

        @NotNull
        @JvmOverloads
        public final a u(int i10, @Nullable g gVar) {
            this.f35180a.m0(Integer.valueOf(i10));
            this.f35180a.l0(gVar);
            return this;
        }

        @NotNull
        public final a w(int i10, int i11) {
            this.f35180a.o0(new Pair(Integer.valueOf(i10), Integer.valueOf(i11)));
            return this;
        }

        @NotNull
        public final a x(boolean z10, boolean z11) {
            this.f35180a.u0(z10);
            this.f35180a.k0(z11);
            return this;
        }

        @NotNull
        public final a z(@NotNull ShowPattern showPattern) {
            f0.q(showPattern, "showPattern");
            this.f35180a.s0(showPattern);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b:\u0010;J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0012H\u0007J)\u0010\u0015\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J1\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001d\u0010!\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b#\u0010\"J\u001d\u0010$\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010\"J\u001c\u0010%\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010&\u001a\u00020\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0016\u0010'\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J%\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b(\u0010\u001eJ9\u0010,\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001a\u0010+\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030*0)\"\u0006\u0012\u0002\b\u00030*H\u0007¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b.\u0010\u001eJ9\u0010/\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001a\u0010+\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030*0)\"\u0006\u0012\u0002\b\u00030*H\u0007¢\u0006\u0004\b/\u0010-J\u001d\u00100\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b0\u0010\"R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00101¨\u0006<"}, d2 = {"Lw3/c$b;", "", "Landroid/app/Activity;", "activity", "Lcom/lzf/easyfloat/widget/activityfloat/b;", "U", "", "tag", "Lx3/a;", "z", "", "A", "Landroid/app/Application;", "application", "", "isDebug", "Lkotlin/d1;", "N", "Landroid/content/Context;", "Lw3/c$a;", "n0", "l", "(Landroid/app/Activity;Ljava/lang/String;)Lkotlin/d1;", "Lcom/lzf/easyfloat/widget/activityfloat/FloatingView;", "H", "i0", "dragEnable", "d0", "(Landroid/app/Activity;ZLjava/lang/String;)Lkotlin/d1;", "S", "(Landroid/app/Activity;Ljava/lang/String;)Ljava/lang/Boolean;", "Landroid/view/View;", "D", "o", "(Ljava/lang/String;)Lkotlin/d1;", "K", "l0", "b", "e", "x", "u", "", "Ljava/lang/Class;", "clazz", "q", "(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/Boolean;", "W", "Y", "h", "Z", "P", "()Z", "b0", "(Z)V", "Ljava/lang/ref/WeakReference;", "activityWr", "Ljava/lang/ref/WeakReference;", "isInitialized", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        private final Set<String> A(String str) {
            x3.a z10 = z(str);
            if (z10 != null) {
                return z10.F();
            }
            return null;
        }

        public static /* synthetic */ View E(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.D(activity, str);
        }

        public static /* synthetic */ FloatingView I(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.H(activity, str);
        }

        public static /* synthetic */ d1 L(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.K(str);
        }

        public static /* synthetic */ void O(b bVar, Application application, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            bVar.N(application, z10);
        }

        public static /* synthetic */ Boolean T(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.S(activity, str);
        }

        private final com.lzf.easyfloat.widget.activityfloat.b U(Activity activity) {
            if (activity == null) {
                WeakReference a10 = c.f35177b;
                activity = a10 != null ? (Activity) a10.get() : null;
            }
            if (activity != null) {
                return new com.lzf.easyfloat.widget.activityfloat.b(activity);
            }
            return null;
        }

        public static /* synthetic */ Boolean X(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.W(activity, str);
        }

        public static /* synthetic */ Boolean a0(b bVar, String str, Class[] clsArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.Y(str, clsArr);
        }

        public static /* synthetic */ void c(b bVar, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            bVar.b(z10, str);
        }

        public static /* synthetic */ boolean f(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.e(str);
        }

        public static /* synthetic */ d1 f0(b bVar, Activity activity, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 4) != 0) {
                str = null;
            }
            return bVar.d0(activity, z10, str);
        }

        public static /* synthetic */ d1 i(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.h(str);
        }

        public static /* synthetic */ FloatingView j0(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.i0(activity, str);
        }

        public static /* synthetic */ d1 m(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                activity = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.l(activity, str);
        }

        public static /* synthetic */ d1 m0(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.l0(str);
        }

        public static /* synthetic */ d1 p(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.o(str);
        }

        public static /* synthetic */ Boolean s(b bVar, String str, Class[] clsArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.q(str, clsArr);
        }

        public static /* synthetic */ Boolean v(b bVar, Activity activity, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bVar.u(activity, str);
        }

        public static /* synthetic */ View y(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return bVar.x(str);
        }

        private final x3.a z(String str) {
            com.lzf.easyfloat.widget.appfloat.a e10 = com.lzf.easyfloat.widget.appfloat.b.f27733c.e(str);
            if (e10 != null) {
                return e10.k();
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final View B() {
            return E(this, (Activity) null, (String) null, 3, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final View C(@Nullable Activity activity) {
            return E(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final View D(@Nullable Activity activity, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U != null) {
                return U.e(str);
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView F() {
            return I(this, (Activity) null, (String) null, 3, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView G(@Nullable Activity activity) {
            return I(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView H(@Nullable Activity activity, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U != null) {
                return U.l(str, 8);
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 J() {
            return L(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 K(@Nullable String str) {
            return com.lzf.easyfloat.widget.appfloat.b.f27733c.i(false, str, false);
        }

        @JvmStatic
        @JvmOverloads
        public final void M(@NotNull Application application) {
            O(this, application, false, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void N(@NotNull Application application, boolean z10) {
            f0.q(application, "application");
            b0(z10);
            c.f35178c = true;
            com.lzf.easyfloat.utils.d.f27683c.h(application);
        }

        public final boolean P() {
            return c.f35176a;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean Q() {
            return T(this, (Activity) null, (String) null, 3, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean R(@Nullable Activity activity) {
            return T(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean S(@Nullable Activity activity, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U != null) {
                return Boolean.valueOf(U.h(str));
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean V(@NotNull Activity activity) {
            return X(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean W(@NotNull Activity activity, @Nullable String str) {
            f0.q(activity, "activity");
            Set<String> A = A(str);
            if (A == null) {
                return null;
            }
            ComponentName componentName = activity.getComponentName();
            f0.h(componentName, "activity.componentName");
            return Boolean.valueOf(A.remove(componentName.getClassName()));
        }

        @Nullable
        @JvmStatic
        @JvmOverloads
        public final Boolean Y(@Nullable String str, @NotNull Class<?>... clsArr) {
            f0.q(clsArr, "clazz");
            Set<String> A = A(str);
            if (A == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(clsArr.length);
            for (Class<?> name : clsArr) {
                arrayList.add(name.getName());
            }
            return Boolean.valueOf(A.removeAll(arrayList));
        }

        @Nullable
        @JvmStatic
        @JvmOverloads
        public final Boolean Z(@NotNull Class<?>... clsArr) {
            return a0(this, (String) null, clsArr, 1, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void a(boolean z10) {
            c(this, z10, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final void b(boolean z10, @Nullable String str) {
            x3.a z11 = z(str);
            if (z11 != null) {
                z11.d0(z10);
            }
        }

        public final void b0(boolean z10) {
            c.f35176a = z10;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 c0(@Nullable Activity activity, boolean z10) {
            return f0(this, activity, z10, (String) null, 4, (Object) null);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean d() {
            return f(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 d0(@Nullable Activity activity, boolean z10, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U == null) {
                return null;
            }
            U.j(z10, str);
            return d1.f92397a;
        }

        @JvmStatic
        @JvmOverloads
        public final boolean e(@Nullable String str) {
            if (z(str) != null) {
                x3.a z10 = z(str);
                if (z10 == null) {
                    f0.L();
                }
                if (z10.X()) {
                    return true;
                }
            }
            return false;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 e0(boolean z10) {
            return f0(this, (Activity) null, z10, (String) null, 5, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 g() {
            return i(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView g0() {
            return j0(this, (Activity) null, (String) null, 3, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 h(@Nullable String str) {
            Set<String> A = A(str);
            if (A == null) {
                return null;
            }
            A.clear();
            return d1.f92397a;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView h0(@Nullable Activity activity) {
            return j0(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final FloatingView i0(@Nullable Activity activity, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U != null) {
                return U.l(str, 0);
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 j() {
            return m(this, (Activity) null, (String) null, 3, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 k(@Nullable Activity activity) {
            return m(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 k0() {
            return m0(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 l(@Nullable Activity activity, @Nullable String str) {
            com.lzf.easyfloat.widget.activityfloat.b U = U(activity);
            if (U != null) {
                return U.b(str);
            }
            return null;
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 l0(@Nullable String str) {
            return com.lzf.easyfloat.widget.appfloat.b.f27733c.i(true, str, true);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 n() {
            return p(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @NotNull
        public final a n0(@NotNull Context context) {
            f0.q(context, "activity");
            if (context instanceof Activity) {
                c.f35177b = new WeakReference(context);
            }
            return new a(context);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final d1 o(@Nullable String str) {
            return com.lzf.easyfloat.widget.appfloat.b.f27733c.c(str);
        }

        @Nullable
        @JvmStatic
        @JvmOverloads
        public final Boolean q(@Nullable String str, @NotNull Class<?>... clsArr) {
            f0.q(clsArr, "clazz");
            Set<String> A = A(str);
            if (A == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(clsArr.length);
            for (Class<?> name : clsArr) {
                arrayList.add(name.getName());
            }
            return Boolean.valueOf(A.addAll(arrayList));
        }

        @Nullable
        @JvmStatic
        @JvmOverloads
        public final Boolean r(@NotNull Class<?>... clsArr) {
            return s(this, (String) null, clsArr, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean t(@NotNull Activity activity) {
            return v(this, activity, (String) null, 2, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final Boolean u(@NotNull Activity activity, @Nullable String str) {
            f0.q(activity, "activity");
            Set<String> A = A(str);
            if (A == null) {
                return null;
            }
            ComponentName componentName = activity.getComponentName();
            f0.h(componentName, "activity.componentName");
            String className = componentName.getClassName();
            f0.h(className, "activity.componentName.className");
            return Boolean.valueOf(A.add(className));
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final View w() {
            return y(this, (String) null, 1, (Object) null);
        }

        @JvmStatic
        @Nullable
        @JvmOverloads
        public final View x(@Nullable String str) {
            x3.a z10 = z(str);
            if (z10 != null) {
                return z10.O();
            }
            return null;
        }
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView A() {
        return b.I(f35179d, (Activity) null, (String) null, 3, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView B(@Nullable Activity activity) {
        return b.I(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView C(@Nullable Activity activity, @Nullable String str) {
        return f35179d.H(activity, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 D() {
        return b.L(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 E(@Nullable String str) {
        return f35179d.K(str);
    }

    @JvmStatic
    @JvmOverloads
    public static final void F(@NotNull Application application) {
        b.O(f35179d, application, false, 2, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void G(@NotNull Application application, boolean z10) {
        f35179d.N(application, z10);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean H() {
        return b.T(f35179d, (Activity) null, (String) null, 3, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean I(@Nullable Activity activity) {
        return b.T(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean J(@Nullable Activity activity, @Nullable String str) {
        return f35179d.S(activity, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean K(@NotNull Activity activity) {
        return b.X(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean L(@NotNull Activity activity, @Nullable String str) {
        return f35179d.W(activity, str);
    }

    @Nullable
    @JvmStatic
    @JvmOverloads
    public static final Boolean M(@Nullable String str, @NotNull Class<?>... clsArr) {
        return f35179d.Y(str, clsArr);
    }

    @Nullable
    @JvmStatic
    @JvmOverloads
    public static final Boolean N(@NotNull Class<?>... clsArr) {
        return b.a0(f35179d, (String) null, clsArr, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 O(@Nullable Activity activity, boolean z10) {
        return b.f0(f35179d, activity, z10, (String) null, 4, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 P(@Nullable Activity activity, boolean z10, @Nullable String str) {
        return f35179d.d0(activity, z10, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 Q(boolean z10) {
        return b.f0(f35179d, (Activity) null, z10, (String) null, 5, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView R() {
        return b.j0(f35179d, (Activity) null, (String) null, 3, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView S(@Nullable Activity activity) {
        return b.j0(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final FloatingView T(@Nullable Activity activity, @Nullable String str) {
        return f35179d.i0(activity, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 U() {
        return b.m0(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 V(@Nullable String str) {
        return f35179d.l0(str);
    }

    @JvmStatic
    @NotNull
    public static final a W(@NotNull Context context) {
        return f35179d.n0(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final void g(boolean z10) {
        b.c(f35179d, z10, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void h(boolean z10, @Nullable String str) {
        f35179d.b(z10, str);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean i() {
        return b.f(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean j(@Nullable String str) {
        return f35179d.e(str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 k() {
        return b.i(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 l(@Nullable String str) {
        return f35179d.h(str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 m() {
        return b.m(f35179d, (Activity) null, (String) null, 3, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 n(@Nullable Activity activity) {
        return b.m(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 o(@Nullable Activity activity, @Nullable String str) {
        return f35179d.l(activity, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 p() {
        return b.p(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 q(@Nullable String str) {
        return f35179d.o(str);
    }

    @Nullable
    @JvmStatic
    @JvmOverloads
    public static final Boolean r(@Nullable String str, @NotNull Class<?>... clsArr) {
        return f35179d.q(str, clsArr);
    }

    @Nullable
    @JvmStatic
    @JvmOverloads
    public static final Boolean s(@NotNull Class<?>... clsArr) {
        return b.s(f35179d, (String) null, clsArr, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean t(@NotNull Activity activity) {
        return b.v(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Boolean u(@NotNull Activity activity, @Nullable String str) {
        return f35179d.u(activity, str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final View v() {
        return b.y(f35179d, (String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final View w(@Nullable String str) {
        return f35179d.x(str);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final View x() {
        return b.E(f35179d, (Activity) null, (String) null, 3, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final View y(@Nullable Activity activity) {
        return b.E(f35179d, activity, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final View z(@Nullable Activity activity, @Nullable String str) {
        return f35179d.D(activity, str);
    }
}
