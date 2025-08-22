package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.savedstate.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0002!$B\u001f\b\u0016\u0012\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010.¢\u0006\u0004\b0\u00101B\t\b\u0016¢\u0006\u0004\b0\u00102J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\f\u001a\u00020\u000bH\u0007J\u0011\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0007J+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0007J \u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001c\u0010\u0017J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000bH\u0007J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0007R\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R(\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,¨\u00063"}, d2 = {"Landroidx/lifecycle/m0;", "", "T", "", "key", "", "hasInitialValue", "initialValue", "Landroidx/lifecycle/f0;", "k", "(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/f0;", "Landroidx/savedstate/c$c;", "o", "f", "i", "j", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/lifecycle/f0;", "Lkotlinx/coroutines/flow/StateFlow;", "l", "(Ljava/lang/String;Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;", "", "m", "h", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "Lkotlin/d1;", "q", "(Ljava/lang/String;Ljava/lang/Object;)V", "n", "provider", "r", "e", "", "a", "Ljava/util/Map;", "regular", "b", "savedStateProviders", "Landroidx/lifecycle/m0$b;", "c", "liveDatas", "Lkotlinx/coroutines/flow/MutableStateFlow;", "d", "flows", "Landroidx/savedstate/c$c;", "savedStateProvider", "", "initialState", "<init>", "(Ljava/util/Map;)V", "()V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
public final class m0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f12010f = new a((u) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f12011g = "values";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f12012h = "keys";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final Class<? extends Object>[] f12013i = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f12014a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, c.C0137c> f12015b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, b<?>> f12016c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, MutableStateFlow<Object>> f12017d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final c.C0137c f12018e;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0007R$\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/lifecycle/m0$a;", "", "Landroid/os/Bundle;", "restoredState", "defaultState", "Landroidx/lifecycle/m0;", "a", "value", "", "b", "", "Ljava/lang/Class;", "ACCEPTABLE_CLASSES", "[Ljava/lang/Class;", "", "KEYS", "Ljava/lang/String;", "VALUES", "<init>", "()V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final m0 a(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
                int i10 = 0;
                if ((parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) ? false : true) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size = parcelableArrayList.size();
                    while (i10 < size) {
                        Object obj = parcelableArrayList.get(i10);
                        if (obj != null) {
                            linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
                            i10++;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                    return new m0(linkedHashMap);
                }
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            } else if (bundle2 == null) {
                return new m0();
            } else {
                HashMap hashMap = new HashMap();
                for (String next : bundle2.keySet()) {
                    f0.o(next, "key");
                    hashMap.put(next, bundle2.get(next));
                }
                return new m0(hashMap);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final boolean b(@Nullable Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : m0.f12013i) {
                f0.m(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/m0$b;", "T", "Landroidx/lifecycle/f0;", "value", "Lkotlin/d1;", "q", "(Ljava/lang/Object;)V", "r", "", "m", "Ljava/lang/String;", "key", "Landroidx/lifecycle/m0;", "n", "Landroidx/lifecycle/m0;", "handle", "<init>", "(Landroidx/lifecycle/m0;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/m0;Ljava/lang/String;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b<T> extends f0<T> {
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private String f12019m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private m0 f12020n;

        public b(@Nullable m0 m0Var, @NotNull String str) {
            f0.p(str, "key");
            this.f12019m = str;
            this.f12020n = m0Var;
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@Nullable m0 m0Var, @NotNull String str, T t10) {
            super(t10);
            f0.p(str, "key");
            this.f12019m = str;
            this.f12020n = m0Var;
        }

        public void q(T t10) {
            m0 m0Var = this.f12020n;
            if (m0Var != null) {
                m0Var.f12014a.put(this.f12019m, t10);
                MutableStateFlow mutableStateFlow = (MutableStateFlow) m0Var.f12017d.get(this.f12019m);
                if (mutableStateFlow != null) {
                    mutableStateFlow.setValue(t10);
                }
            }
            super.q(t10);
        }

        public final void r() {
            this.f12020n = null;
        }
    }

    public m0() {
        this.f12014a = new LinkedHashMap();
        this.f12015b = new LinkedHashMap();
        this.f12016c = new LinkedHashMap();
        this.f12017d = new LinkedHashMap();
        this.f12018e = new l0(this);
    }

    public m0(@NotNull Map<String, ? extends Object> map) {
        f0.p(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f12014a = linkedHashMap;
        this.f12015b = new LinkedHashMap();
        this.f12016c = new LinkedHashMap();
        this.f12017d = new LinkedHashMap();
        this.f12018e = new l0(this);
        linkedHashMap.putAll(map);
    }

    @JvmStatic
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final m0 g(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        return f12010f.a(bundle, bundle2);
    }

    private final <T> f0<T> k(String str, boolean z10, T t10) {
        b bVar;
        b<?> bVar2 = this.f12016c.get(str);
        f0<T> f0Var = bVar2 instanceof f0 ? bVar2 : null;
        if (f0Var != null) {
            return f0Var;
        }
        if (this.f12014a.containsKey(str)) {
            bVar = new b(this, str, this.f12014a.get(str));
        } else if (z10) {
            this.f12014a.put(str, t10);
            bVar = new b(this, str, t10);
        } else {
            bVar = new b(this, str);
        }
        this.f12016c.put(str, bVar);
        return bVar;
    }

    /* access modifiers changed from: private */
    public static final Bundle p(m0 m0Var) {
        f0.p(m0Var, "this$0");
        for (Map.Entry entry : u0.D0(m0Var.f12015b).entrySet()) {
            m0Var.q((String) entry.getKey(), ((c.C0137c) entry.getValue()).a());
        }
        Set<String> keySet = m0Var.f12014a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String next : keySet) {
            arrayList.add(next);
            arrayList2.add(m0Var.f12014a.get(next));
        }
        return androidx.core.os.c.b(j0.a("keys", arrayList), j0.a("values", arrayList2));
    }

    @MainThread
    public final void e(@NotNull String str) {
        f0.p(str, "key");
        this.f12015b.remove(str);
    }

    @MainThread
    public final boolean f(@NotNull String str) {
        f0.p(str, "key");
        return this.f12014a.containsKey(str);
    }

    @Nullable
    @MainThread
    public final <T> T h(@NotNull String str) {
        f0.p(str, "key");
        return this.f12014a.get(str);
    }

    @NotNull
    @MainThread
    public final <T> f0<T> i(@NotNull String str) {
        f0.p(str, "key");
        return k(str, false, (Object) null);
    }

    @NotNull
    @MainThread
    public final <T> f0<T> j(@NotNull String str, T t10) {
        f0.p(str, "key");
        return k(str, true, t10);
    }

    @NotNull
    @MainThread
    public final <T> StateFlow<T> l(@NotNull String str, T t10) {
        f0.p(str, "key");
        Map<String, MutableStateFlow<Object>> map = this.f12017d;
        MutableStateFlow<Object> mutableStateFlow = map.get(str);
        if (mutableStateFlow == null) {
            if (!this.f12014a.containsKey(str)) {
                this.f12014a.put(str, t10);
            }
            mutableStateFlow = StateFlowKt.MutableStateFlow(this.f12014a.get(str));
            this.f12017d.put(str, mutableStateFlow);
            map.put(str, mutableStateFlow);
        }
        return FlowKt.asStateFlow(mutableStateFlow);
    }

    @NotNull
    @MainThread
    public final Set<String> m() {
        return g1.C(g1.C(this.f12014a.keySet(), this.f12015b.keySet()), this.f12016c.keySet());
    }

    @Nullable
    @MainThread
    public final <T> T n(@NotNull String str) {
        f0.p(str, "key");
        T remove = this.f12014a.remove(str);
        b remove2 = this.f12016c.remove(str);
        if (remove2 != null) {
            remove2.r();
        }
        this.f12017d.remove(str);
        return remove;
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final c.C0137c o() {
        return this.f12018e;
    }

    @MainThread
    public final <T> void q(@NotNull String str, @Nullable T t10) {
        f0.p(str, "key");
        if (f12010f.b(t10)) {
            b<?> bVar = this.f12016c.get(str);
            f0 f0Var = bVar instanceof f0 ? bVar : null;
            if (f0Var != null) {
                f0Var.q(t10);
            } else {
                this.f12014a.put(str, t10);
            }
            MutableStateFlow mutableStateFlow = this.f12017d.get(str);
            if (mutableStateFlow != null) {
                mutableStateFlow.setValue(t10);
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't put value with type ");
        f0.m(t10);
        sb2.append(t10.getClass());
        sb2.append(" into saved state");
        throw new IllegalArgumentException(sb2.toString());
    }

    @MainThread
    public final void r(@NotNull String str, @NotNull c.C0137c cVar) {
        f0.p(str, "key");
        f0.p(cVar, "provider");
        this.f12015b.put(str, cVar);
    }
}
