package com.tplink.design.util.accessibility;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.SeekBar;
import androidx.core.view.accessibility.f0;
import gm.p;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\bN\u0010OJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0016J\u001a\u0010\u0014\u001a\u00020\u00022\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fH\u0016J\"\u0010\u0017\u001a\u00020\u00022\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0016J#\u0010\u001d\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0010\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0013H\u0016J\b\u0010#\u001a\u00020\u0002H\u0016J\b\u0010$\u001a\u00020\u0002H\u0016J\b\u0010%\u001a\u00020\u0002H\u0016J\u0010\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\rH\u0016J&\u0010+\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016J\u0016\u0010.\u001a\u00020\u00022\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0,H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\u0018\u00100\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\u0018\u00101\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fH\u0016J\b\u00102\u001a\u00020\u0007H\u0016R\"\u00105\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b3\u00107R\"\u00108\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b.\u00104\u001a\u0004\b8\u00106\"\u0004\b9\u00107R\"\u0010:\u001a\u00020\r8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00107R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010<R \u0010>\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010<R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010<R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010<R*\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010BR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010DR\u0018\u0010!\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ER$\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020H\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010IR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010E¨\u0006P"}, d2 = {"Lcom/tplink/design/util/accessibility/CustomAccessibilityDelegateCompat;", "Landroidx/core/view/a;", "Lcom/tplink/design/util/accessibility/d;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "C", "", "action", "Landroid/os/Bundle;", "args", "", "F", "Lkotlin/Function0;", "obj", "i", "f", "", "r", "h", "Lkotlin/Function2;", "o", "k", "eventType", "H", "targetView", "firstViewId", "a", "(Landroid/view/View;Ljava/lang/Integer;)V", "className", "n", "actionClickLabel", "b", "g", "s", "t", "isHead", "m", "customActionId", "customActionLabel", "customActionListener", "q", "", "customActionIdList", "e", "p", "c", "j", "l", "d", "Z", "isSelected", "()Z", "(Z)V", "isCheckable", "setCheckable", "isChecked", "setChecked", "Lgm/a;", "onCheckedProvider", "onContentDescriptionProvider", "onHintTextProvider", "onSelectedProvider", "onTalkBackFocusListener", "Lgm/p;", "onInitializeAccessibilityNodeInfo", "Ljava/lang/String;", "Ljava/lang/Boolean;", "isHeading", "Ljava/util/TreeMap;", "Lcom/tplink/design/util/accessibility/CustomAccessibilityDelegateCompat$a;", "Ljava/util/TreeMap;", "customActionMap", "Ljava/util/List;", "removeActionIdList", "allowScrollActionFlag", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class CustomAccessibilityDelegateCompat extends androidx.core.view.a implements d {

    /* renamed from: d  reason: collision with root package name */
    private boolean f46956d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46957e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46958f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private gm.a<Boolean> f46959g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private gm.a<String> f46960h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private gm.a<String> f46961i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private gm.a<Boolean> f46962j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private gm.a<d1> f46963k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private p<? super View, ? super f0, d1> f46964l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f46965m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f46966n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Boolean f46967o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private TreeMap<Integer, a> f46968p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private List<Integer> f46969q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private Boolean f46970r;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J'\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/design/util/accessibility/CustomAccessibilityDelegateCompat$a;", "", "", "a", "Lkotlin/Function0;", "Lkotlin/d1;", "b", "actionName", "actionClickListener", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Lgm/a;", "e", "()Lgm/a;", "g", "(Lgm/a;)V", "<init>", "(Ljava/lang/String;Lgm/a;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f46971a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private gm.a<d1> f46972b;

        public a(@Nullable String str, @Nullable gm.a<d1> aVar) {
            this.f46971a = str;
            this.f46972b = aVar;
        }

        public static /* synthetic */ a d(a aVar, String str, gm.a<d1> aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f46971a;
            }
            if ((i10 & 2) != 0) {
                aVar2 = aVar.f46972b;
            }
            return aVar.c(str, aVar2);
        }

        @Nullable
        public final String a() {
            return this.f46971a;
        }

        @Nullable
        public final gm.a<d1> b() {
            return this.f46972b;
        }

        @NotNull
        public final a c(@Nullable String str, @Nullable gm.a<d1> aVar) {
            return new a(str, aVar);
        }

        @Nullable
        public final gm.a<d1> e() {
            return this.f46972b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.f0.g(this.f46971a, aVar.f46971a) && kotlin.jvm.internal.f0.g(this.f46972b, aVar.f46972b);
        }

        @Nullable
        public final String f() {
            return this.f46971a;
        }

        public final void g(@Nullable gm.a<d1> aVar) {
            this.f46972b = aVar;
        }

        public final void h(@Nullable String str) {
            this.f46971a = str;
        }

        public int hashCode() {
            String str = this.f46971a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            gm.a<d1> aVar = this.f46972b;
            if (aVar != null) {
                i10 = aVar.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "AccessibilityActionNode(actionName=" + this.f46971a + ", actionClickListener=" + this.f46972b + ')';
        }
    }

    public void C(@NotNull View view, @NotNull f0 f0Var) {
        String f10;
        String invoke;
        String invoke2;
        kotlin.jvm.internal.f0.p(view, "host");
        kotlin.jvm.internal.f0.p(f0Var, "info");
        super.C(view, f0Var);
        p<? super View, ? super f0, d1> pVar = this.f46964l;
        if (pVar != null) {
            pVar.invoke(view, f0Var);
        }
        gm.a<Boolean> aVar = this.f46959g;
        setChecked(aVar != null ? aVar.invoke().booleanValue() : isChecked());
        gm.a<Boolean> aVar2 = this.f46962j;
        d(aVar2 != null ? aVar2.invoke().booleanValue() : isSelected());
        f0Var.Y0(isChecked());
        f0Var.J1(isSelected());
        f0Var.X0(isCheckable());
        gm.a<String> aVar3 = this.f46960h;
        if (!(aVar3 == null || (invoke2 = aVar3.invoke()) == null)) {
            f0Var.d1(invoke2);
        }
        String str = this.f46965m;
        if (str != null) {
            f0Var.Z0(str);
        }
        gm.a<String> aVar4 = this.f46961i;
        if (!(aVar4 == null || (invoke = aVar4.invoke()) == null)) {
            f0Var.o1(invoke);
        }
        String str2 = this.f46966n;
        if (str2 != null) {
            f0Var.b(new f0.a(16, str2));
        }
        Boolean bool = this.f46967o;
        if (bool != null) {
            bool.booleanValue();
            f0Var.n1(true);
        }
        TreeMap<Integer, a> treeMap = this.f46968p;
        if (treeMap != null) {
            for (Integer next : treeMap.keySet()) {
                a aVar5 = treeMap.get(next);
                if (!(aVar5 == null || (f10 = aVar5.f()) == null || aVar5.e() == null)) {
                    AccessibilityNodeInfo b22 = f0Var.b2();
                    kotlin.jvm.internal.f0.o(next, "id");
                    b22.addAction(new AccessibilityNodeInfo.AccessibilityAction(next.intValue(), f10));
                }
            }
        }
        List<Integer> list = this.f46969q;
        if (list != null) {
            for (Integer intValue : list) {
                f0Var.b2().removeAction(new AccessibilityNodeInfo.AccessibilityAction(intValue.intValue(), (CharSequence) null));
            }
            List<Integer> list2 = this.f46969q;
            if (list2 != null) {
                list2.clear();
            }
        }
        Boolean bool2 = this.f46970r;
        if (bool2 != null && bool2.booleanValue()) {
            f0Var.Z0(SeekBar.class.getName());
        }
    }

    public boolean F(@NotNull View view, int i10, @Nullable Bundle bundle) {
        TreeMap<Integer, a> treeMap;
        a aVar;
        gm.a<d1> e10;
        kotlin.jvm.internal.f0.p(view, "host");
        TreeMap<Integer, a> treeMap2 = this.f46968p;
        boolean z10 = false;
        if (treeMap2 != null && treeMap2.containsKey(Integer.valueOf(i10))) {
            z10 = true;
        }
        if (!(!z10 || (treeMap = this.f46968p) == null || (aVar = treeMap.get(Integer.valueOf(i10))) == null || (e10 = aVar.e()) == null)) {
            e10.invoke();
        }
        return super.F(view, i10, bundle);
    }

    public void H(@NotNull View view, int i10) {
        gm.a<d1> aVar;
        kotlin.jvm.internal.f0.p(view, "host");
        if (i10 == 32768 && (aVar = this.f46963k) != null) {
            aVar.invoke();
        }
        super.H(view, i10);
    }

    public void a(@Nullable View view, @Nullable Integer num) {
        if (view != null && num != null) {
            num.intValue();
            view.setAccessibilityTraversalBefore(num.intValue());
            k(new CustomAccessibilityDelegateCompat$setFocusTargetView$1(view));
        }
    }

    @NotNull
    public d b(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "actionClickLabel");
        this.f46966n = str;
        return this;
    }

    @NotNull
    public d c(@Nullable gm.a<d1> aVar) {
        if (aVar != null) {
            this.f46970r = Boolean.TRUE;
            q(4096, "Scroll Up", aVar);
        }
        return this;
    }

    public void d(boolean z10) {
        this.f46956d = z10;
    }

    @NotNull
    public d e(@NotNull List<Integer> list) {
        kotlin.jvm.internal.f0.p(list, "customActionIdList");
        List<Integer> list2 = this.f46969q;
        if (list2 != null) {
            list2.clear();
        }
        List<Integer> list3 = this.f46969q;
        if (list3 != null) {
            list3.addAll(list);
        }
        return this;
    }

    @NotNull
    public d f(@Nullable gm.a<Boolean> aVar) {
        this.f46962j = aVar;
        return this;
    }

    @NotNull
    public d g() {
        String name = Button.class.getName();
        kotlin.jvm.internal.f0.o(name, "Button::class.java.name");
        return n(name);
    }

    @NotNull
    public d h(@Nullable gm.a<String> aVar) {
        this.f46961i = aVar;
        return this;
    }

    @NotNull
    public d i(@Nullable gm.a<Boolean> aVar) {
        this.f46959g = aVar;
        setCheckable(true);
        return this;
    }

    public boolean isCheckable() {
        return this.f46957e;
    }

    public boolean isChecked() {
        return this.f46958f;
    }

    public boolean isSelected() {
        return this.f46956d;
    }

    @NotNull
    public d j(@Nullable gm.a<d1> aVar) {
        if (aVar != null) {
            this.f46970r = Boolean.TRUE;
            q(8192, "Scroll Down", aVar);
        }
        return this;
    }

    @NotNull
    public d k(@Nullable gm.a<d1> aVar) {
        this.f46963k = aVar;
        return this;
    }

    public void l() {
        this.f46964l = null;
        this.f46962j = null;
        this.f46959g = null;
        this.f46960h = null;
        this.f46961i = null;
    }

    @NotNull
    public d m(boolean z10) {
        this.f46967o = Boolean.valueOf(z10);
        return this;
    }

    @NotNull
    public d n(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "className");
        this.f46965m = str;
        return this;
    }

    @NotNull
    public d o(@NotNull p<? super View, ? super f0, d1> pVar) {
        kotlin.jvm.internal.f0.p(pVar, "obj");
        this.f46964l = pVar;
        return this;
    }

    @NotNull
    public d p() {
        TreeMap<Integer, a> treeMap = this.f46968p;
        if (treeMap != null) {
            treeMap.clear();
        }
        return this;
    }

    @NotNull
    public d q(int i10, @NotNull String str, @NotNull gm.a<d1> aVar) {
        a aVar2;
        kotlin.jvm.internal.f0.p(str, "customActionLabel");
        kotlin.jvm.internal.f0.p(aVar, "customActionListener");
        if (this.f46968p == null) {
            this.f46968p = new TreeMap<>();
        }
        TreeMap<Integer, a> treeMap = this.f46968p;
        boolean z10 = false;
        if (treeMap != null && treeMap.containsKey(Integer.valueOf(i10))) {
            z10 = true;
        }
        TreeMap<Integer, a> treeMap2 = this.f46968p;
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
    public d r(@Nullable gm.a<String> aVar) {
        this.f46960h = aVar;
        return this;
    }

    @NotNull
    public d s() {
        String name = SeekBar.class.getName();
        kotlin.jvm.internal.f0.o(name, "SeekBar::class.java.name");
        return n(name);
    }

    public void setCheckable(boolean z10) {
        this.f46957e = z10;
    }

    public void setChecked(boolean z10) {
        this.f46958f = z10;
    }

    @NotNull
    public d t() {
        this.f46967o = Boolean.TRUE;
        return this;
    }
}
