package com.tplink.libtpinappmessaging.accessibility;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.SeekBar;
import androidx.annotation.RequiresApi;
import androidx.core.view.accessibility.f0;
import androidx.core.widget.l;
import gm.p;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\bR\u0010SJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0017J\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fH\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fH\u0016J\"\u0010\u0018\u001a\u00020\u00022\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0002H\u0016J\u0010\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\rH\u0016J\u0010\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u0002H\u0016J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\rH\u0016J&\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016J\u0016\u0010*\u001a\u00020\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0(H\u0016J\u0018\u0010+\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\u0018\u0010,\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\b\u0010-\u001a\u00020\u0002H\u0016J\b\u0010.\u001a\u00020\u0007H\u0016J\u0018\u0010/\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\u0018\u00101\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00100\u001a\u00020\tH\u0016J#\u00104\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u00032\b\u00103\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b4\u00105R\"\u00108\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b6\u0010:R\"\u0010;\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b*\u00107\u001a\u0004\b;\u00109\"\u0004\b<\u0010:R\"\u0010=\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010:R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010?R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010?R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010?R\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010?R*\u0010G\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010FR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010HR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010IR$\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020L\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010MR\u001e\u0010P\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010I¨\u0006T"}, d2 = {"Lcom/tplink/libtpinappmessaging/accessibility/IACCustomAccessibilityDelegateCompat;", "Landroidx/core/view/a;", "Lcom/tplink/libtpinappmessaging/accessibility/b;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "C", "", "action", "Landroid/os/Bundle;", "args", "", "F", "Lkotlin/Function0;", "obj", "i", "f", "v", "", "r", "h", "Lkotlin/Function2;", "o", "className", "n", "g", "s", "isButton", "u", "actionClickLabel", "b", "t", "isHead", "m", "customActionId", "customActionLabel", "customActionListener", "q", "", "customActionIdList", "e", "c", "j", "p", "l", "k", "eventType", "H", "targetView", "firstViewId", "a", "(Landroid/view/View;Ljava/lang/Integer;)V", "d", "Z", "isSelected", "()Z", "(Z)V", "isCheckable", "setCheckable", "isChecked", "setChecked", "Lgm/a;", "onCheckedProvider", "onEnabledProvider", "onContentDescriptionProvider", "onHintTextProvider", "onSelectedProvider", "onTalkBackFocusListener", "Lgm/p;", "onInitializeAccessibilityNodeInfo", "Ljava/lang/String;", "Ljava/lang/Boolean;", "isHeading", "Ljava/util/TreeMap;", "Lcom/tplink/libtpinappmessaging/accessibility/IACCustomAccessibilityDelegateCompat$a;", "Ljava/util/TreeMap;", "customActionMap", "Ljava/util/List;", "removeActionIdList", "allowScrollActionFlag", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class IACCustomAccessibilityDelegateCompat extends androidx.core.view.a implements b {

    /* renamed from: d  reason: collision with root package name */
    private boolean f55335d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f55336e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f55337f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private gm.a<Boolean> f55338g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private gm.a<Boolean> f55339h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private gm.a<String> f55340i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private gm.a<String> f55341j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private gm.a<Boolean> f55342k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private gm.a<d1> f55343l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private p<? super View, ? super f0, d1> f55344m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f55345n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f55346o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Boolean f55347p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private TreeMap<Integer, a> f55348q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private List<Integer> f55349r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private Boolean f55350s;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J'\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpinappmessaging/accessibility/IACCustomAccessibilityDelegateCompat$a;", "", "", "a", "Lkotlin/Function0;", "Lkotlin/d1;", "b", "actionName", "actionClickListener", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Lgm/a;", "e", "()Lgm/a;", "g", "(Lgm/a;)V", "<init>", "(Ljava/lang/String;Lgm/a;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f55351a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private gm.a<d1> f55352b;

        public a(@Nullable String str, @Nullable gm.a<d1> aVar) {
            this.f55351a = str;
            this.f55352b = aVar;
        }

        public static /* synthetic */ a d(a aVar, String str, gm.a<d1> aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f55351a;
            }
            if ((i10 & 2) != 0) {
                aVar2 = aVar.f55352b;
            }
            return aVar.c(str, aVar2);
        }

        @Nullable
        public final String a() {
            return this.f55351a;
        }

        @Nullable
        public final gm.a<d1> b() {
            return this.f55352b;
        }

        @NotNull
        public final a c(@Nullable String str, @Nullable gm.a<d1> aVar) {
            return new a(str, aVar);
        }

        @Nullable
        public final gm.a<d1> e() {
            return this.f55352b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.f0.g(this.f55351a, aVar.f55351a) && kotlin.jvm.internal.f0.g(this.f55352b, aVar.f55352b);
        }

        @Nullable
        public final String f() {
            return this.f55351a;
        }

        public final void g(@Nullable gm.a<d1> aVar) {
            this.f55352b = aVar;
        }

        public final void h(@Nullable String str) {
            this.f55351a = str;
        }

        public int hashCode() {
            String str = this.f55351a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            gm.a<d1> aVar = this.f55352b;
            if (aVar != null) {
                i10 = aVar.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "AccessibilityActionNode(actionName=" + this.f55351a + ", actionClickListener=" + this.f55352b + ')';
        }
    }

    @RequiresApi(21)
    public void C(@NotNull View view, @NotNull f0 f0Var) {
        String f10;
        String invoke;
        String invoke2;
        kotlin.jvm.internal.f0.p(view, "host");
        kotlin.jvm.internal.f0.p(f0Var, "info");
        super.C(view, f0Var);
        p<? super View, ? super f0, d1> pVar = this.f55344m;
        if (pVar != null) {
            pVar.invoke(view, f0Var);
        }
        gm.a<Boolean> aVar = this.f55338g;
        setChecked(aVar != null ? aVar.invoke().booleanValue() : isChecked());
        gm.a<Boolean> aVar2 = this.f55342k;
        d(aVar2 != null ? aVar2.invoke().booleanValue() : isSelected());
        f0Var.Y0(isChecked());
        f0Var.J1(isSelected());
        f0Var.X0(isCheckable());
        gm.a<Boolean> aVar3 = this.f55339h;
        if (aVar3 != null) {
            f0Var.j1(aVar3.invoke().booleanValue());
        }
        gm.a<String> aVar4 = this.f55340i;
        if (!(aVar4 == null || (invoke2 = aVar4.invoke()) == null)) {
            f0Var.d1(invoke2);
        }
        String str = this.f55345n;
        if (str != null) {
            f0Var.Z0(str);
        }
        gm.a<String> aVar5 = this.f55341j;
        if (!(aVar5 == null || (invoke = aVar5.invoke()) == null)) {
            f0Var.o1(invoke);
        }
        String str2 = this.f55346o;
        if (str2 != null) {
            f0Var.b(new f0.a(16, str2));
        }
        Boolean bool = this.f55347p;
        if (bool != null) {
            bool.booleanValue();
            f0Var.n1(true);
        }
        TreeMap<Integer, a> treeMap = this.f55348q;
        if (treeMap != null) {
            for (Integer next : treeMap.keySet()) {
                a aVar6 = treeMap.get(next);
                if (!(aVar6 == null || (f10 = aVar6.f()) == null || aVar6.e() == null)) {
                    AccessibilityNodeInfo b22 = f0Var.b2();
                    kotlin.jvm.internal.f0.o(next, "id");
                    b22.addAction(new AccessibilityNodeInfo.AccessibilityAction(next.intValue(), f10));
                }
            }
        }
        List<Integer> list = this.f55349r;
        if (list != null) {
            for (Integer intValue : list) {
                f0Var.b2().removeAction(new AccessibilityNodeInfo.AccessibilityAction(intValue.intValue(), (CharSequence) null));
            }
            List<Integer> list2 = this.f55349r;
            if (list2 != null) {
                list2.clear();
            }
        }
        Boolean bool2 = this.f55350s;
        if (bool2 != null && bool2.booleanValue()) {
            f0Var.Z0(SeekBar.class.getName());
        }
    }

    public boolean F(@NotNull View view, int i10, @Nullable Bundle bundle) {
        TreeMap<Integer, a> treeMap;
        a aVar;
        gm.a<d1> e10;
        kotlin.jvm.internal.f0.p(view, "host");
        TreeMap<Integer, a> treeMap2 = this.f55348q;
        boolean z10 = false;
        if (treeMap2 != null && treeMap2.containsKey(Integer.valueOf(i10))) {
            z10 = true;
        }
        if (!(!z10 || (treeMap = this.f55348q) == null || (aVar = treeMap.get(Integer.valueOf(i10))) == null || (e10 = aVar.e()) == null)) {
            e10.invoke();
        }
        return super.F(view, i10, bundle);
    }

    public void H(@NotNull View view, int i10) {
        gm.a<d1> aVar;
        kotlin.jvm.internal.f0.p(view, "host");
        if (i10 == 32768 && (aVar = this.f55343l) != null) {
            aVar.invoke();
        }
        super.H(view, i10);
    }

    public void a(@Nullable View view, @Nullable Integer num) {
        if (view != null && num != null) {
            num.intValue();
            int accessibilityTraversalBefore = view.getAccessibilityTraversalBefore();
            view.setAccessibilityTraversalBefore(num.intValue());
            k(new IACCustomAccessibilityDelegateCompat$setFocusTargetView$1(view, accessibilityTraversalBefore));
        }
    }

    @NotNull
    public b b(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "actionClickLabel");
        this.f55346o = str;
        return this;
    }

    @NotNull
    public b c(@Nullable gm.a<d1> aVar) {
        if (aVar != null) {
            this.f55350s = Boolean.TRUE;
            q(4096, "Scroll Up", aVar);
        }
        return this;
    }

    public void d(boolean z10) {
        this.f55335d = z10;
    }

    @NotNull
    public b e(@NotNull List<Integer> list) {
        kotlin.jvm.internal.f0.p(list, "customActionIdList");
        List<Integer> list2 = this.f55349r;
        if (list2 != null) {
            list2.clear();
        }
        List<Integer> list3 = this.f55349r;
        if (list3 != null) {
            list3.addAll(list);
        }
        return this;
    }

    @NotNull
    public b f(@Nullable gm.a<Boolean> aVar) {
        this.f55342k = aVar;
        return this;
    }

    @NotNull
    public b g() {
        String name = Button.class.getName();
        kotlin.jvm.internal.f0.o(name, "Button::class.java.name");
        return n(name);
    }

    @NotNull
    public b h(@Nullable gm.a<String> aVar) {
        this.f55341j = aVar;
        return this;
    }

    @NotNull
    public b i(@Nullable gm.a<Boolean> aVar) {
        this.f55338g = aVar;
        setCheckable(true);
        return this;
    }

    public boolean isCheckable() {
        return this.f55336e;
    }

    public boolean isChecked() {
        return this.f55337f;
    }

    public boolean isSelected() {
        return this.f55335d;
    }

    @NotNull
    public b j(@Nullable gm.a<d1> aVar) {
        if (aVar != null) {
            this.f55350s = Boolean.TRUE;
            q(8192, "Scroll Down", aVar);
        }
        return this;
    }

    @NotNull
    public b k(@Nullable gm.a<d1> aVar) {
        this.f55343l = aVar;
        return this;
    }

    public void l() {
        this.f55344m = null;
        this.f55342k = null;
        this.f55338g = null;
        this.f55340i = null;
        this.f55341j = null;
    }

    @NotNull
    public b m(boolean z10) {
        this.f55347p = Boolean.valueOf(z10);
        return this;
    }

    @NotNull
    public b n(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "className");
        this.f55345n = str;
        return this;
    }

    @NotNull
    public b o(@NotNull p<? super View, ? super f0, d1> pVar) {
        kotlin.jvm.internal.f0.p(pVar, "obj");
        this.f55344m = pVar;
        return this;
    }

    @NotNull
    public b p() {
        TreeMap<Integer, a> treeMap = this.f55348q;
        if (treeMap != null) {
            treeMap.clear();
        }
        return this;
    }

    @NotNull
    public b q(int i10, @NotNull String str, @NotNull gm.a<d1> aVar) {
        a aVar2;
        kotlin.jvm.internal.f0.p(str, "customActionLabel");
        kotlin.jvm.internal.f0.p(aVar, "customActionListener");
        if (this.f55348q == null) {
            this.f55348q = new TreeMap<>();
        }
        TreeMap<Integer, a> treeMap = this.f55348q;
        boolean z10 = false;
        if (treeMap != null && treeMap.containsKey(Integer.valueOf(i10))) {
            z10 = true;
        }
        TreeMap<Integer, a> treeMap2 = this.f55348q;
        if (z10) {
            if (!(treeMap2 == null || (aVar2 = treeMap2.get(Integer.valueOf(i10))) == null)) {
                aVar2.h(str);
                aVar2.g(aVar);
            }
        } else if (treeMap2 != null) {
            a put = treeMap2.put(Integer.valueOf(i10), new a(str, aVar));
        }
        return this;
    }

    @NotNull
    public b r(@Nullable gm.a<String> aVar) {
        this.f55340i = aVar;
        return this;
    }

    @NotNull
    public b s() {
        String name = SeekBar.class.getName();
        kotlin.jvm.internal.f0.o(name, "SeekBar::class.java.name");
        return n(name);
    }

    public void setCheckable(boolean z10) {
        this.f55336e = z10;
    }

    public void setChecked(boolean z10) {
        this.f55337f = z10;
    }

    @NotNull
    public b t() {
        this.f55347p = Boolean.TRUE;
        return this;
    }

    @NotNull
    public b u(boolean z10) {
        String str;
        String str2;
        if (z10) {
            str = Button.class.getName();
            str2 = "Button::class.java.name";
        } else {
            str = l.class.getName();
            str2 = "ImageViewCompat::class.java.name";
        }
        kotlin.jvm.internal.f0.o(str, str2);
        return n(str);
    }

    @NotNull
    public b v(@Nullable gm.a<Boolean> aVar) {
        this.f55339h = aVar;
        return this;
    }
}
