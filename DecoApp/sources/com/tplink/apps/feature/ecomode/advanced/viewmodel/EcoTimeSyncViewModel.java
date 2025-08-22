package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import android.content.Context;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u0001<B\u0011\b\u0007\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u000f\u001a\u00020\u000eR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R#\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R#\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0,8FX\u0002¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\u00020\u001a8\u0006XD¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b1\u0010\u001eR\"\u00105\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001c\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R!\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0,8FX\u0002¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b6\u0010/¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "index", "p", "", "enable", "Lkotlin/d1;", "z", "q", "s", "r", "t", "y", "Landroid/content/Context;", "context", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "o", "c", "I", "g", "()I", "u", "(I)V", "mDataSource", "", "d", "B", "m", "()B", "x", "(B)V", "mSyncWeek", "e", "h", "v", "mEditCustomDay", "Ljava/util/TreeMap;", "f", "Ljava/util/TreeMap;", "l", "()Ljava/util/TreeMap;", "mSyncStringList", "Landroidx/lifecycle/f0;", "Lkotlin/p;", "i", "()Landroidx/lifecycle/f0;", "mEditCustomDayLiveData", "n", "mWorkday", "j", "w", "mEditWorkday", "k", "mEditWorkdayLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;)V", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class EcoTimeSyncViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f30863k = new a((u) null);

    /* renamed from: l  reason: collision with root package name */
    public static final int f30864l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f30865m = 6;

    /* renamed from: n  reason: collision with root package name */
    public static final int f30866n = 127;

    /* renamed from: o  reason: collision with root package name */
    public static final int f30867o = 62;

    /* renamed from: c  reason: collision with root package name */
    private int f30868c;

    /* renamed from: d  reason: collision with root package name */
    private byte f30869d;

    /* renamed from: e  reason: collision with root package name */
    private byte f30870e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final TreeMap<Integer, Integer> f30871f = new TreeMap<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f30872g = r.a(EcoTimeSyncViewModel$mEditCustomDayLiveData$2.f30876a);

    /* renamed from: h  reason: collision with root package name */
    private final byte f30873h = 62;

    /* renamed from: i  reason: collision with root package name */
    private byte f30874i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f30875j = r.a(EcoTimeSyncViewModel$mEditWorkdayLiveData$2.f30877a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoTimeSyncViewModel$a;", "", "", "MAX_NUM", "I", "NUM_ONE", "NUM_SIX", "WORKDAY_CONFIG", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public EcoTimeSyncViewModel(@NotNull m0 m0Var) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
    }

    private final int p(int i10) {
        switch (i10) {
            case 0:
                return c.k.parent_control_time_control_sunday;
            case 1:
                return c.k.parent_control_time_control_monday;
            case 2:
                return c.k.parent_control_time_control_tuesday;
            case 3:
                return c.k.parent_control_time_control_wednesday;
            case 4:
                return c.k.parent_control_time_control_thursday;
            case 5:
                return c.k.parent_control_time_control_friday;
            case 6:
                return c.k.parent_control_time_control_saturday;
            default:
                return 0;
        }
    }

    public final int g() {
        return this.f30868c;
    }

    public final byte h() {
        return this.f30870e;
    }

    @NotNull
    public final androidx.lifecycle.f0<Byte> i() {
        return (androidx.lifecycle.f0) this.f30872g.getValue();
    }

    public final byte j() {
        return this.f30874i;
    }

    @NotNull
    public final androidx.lifecycle.f0<Byte> k() {
        return (androidx.lifecycle.f0) this.f30875j.getValue();
    }

    @NotNull
    public final TreeMap<Integer, Integer> l() {
        return this.f30871f;
    }

    public final byte m() {
        return this.f30869d;
    }

    public final byte n() {
        return this.f30873h;
    }

    @NotNull
    public final StringBuilder o(@NotNull Context context) {
        String str;
        f0.p(context, "context");
        StringBuilder sb2 = new StringBuilder();
        Iterator<Integer> it2 = this.f30871f.values().iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Integer next = it2.next();
            if (i10 != this.f30871f.size() - 1) {
                int size = this.f30871f.size();
                f0.o(next, "value");
                sb2.append(context.getString(next.intValue()));
                str = size == 2 ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : ", ";
            } else if (this.f30871f.size() == 1) {
                f0.o(next, "value");
                sb2.append(context.getString(next.intValue()));
                break;
            } else {
                s0 s0Var = s0.f92571a;
                String string = context.getString(c.h.mp_ad_sync_connect);
                f0.o(string, "context.getString(\n     …                        )");
                f0.o(next, "value");
                str = String.format(string, Arrays.copyOf(new Object[]{context.getString(next.intValue())}, 1));
                f0.o(str, "format(format, *args)");
            }
            sb2.append(str);
            i10++;
        }
        return sb2;
    }

    public final void q() {
        i().n(Byte.valueOf(this.f30870e));
    }

    public final void r() {
        k().n(Byte.valueOf(this.f30874i));
    }

    public final boolean s(int i10) {
        int i11 = 6 - i10;
        if (((this.f30869d >> i11) & 1) == 1) {
            this.f30871f.put(Integer.valueOf(i10), Integer.valueOf(p(i10)));
        }
        return ((this.f30869d >> i11) & 1) == 1;
    }

    public final boolean t(int i10) {
        return ((this.f30874i >> (6 - i10)) & 1) == 1;
    }

    public final void u(int i10) {
        this.f30868c = i10;
    }

    public final void v(byte b10) {
        this.f30870e = b10;
    }

    public final void w(byte b10) {
        this.f30874i = b10;
    }

    public final void x(byte b10) {
        this.f30869d = b10;
    }

    public final void y(boolean z10, int i10) {
        this.f30874i = (byte) (z10 ? this.f30874i | (1 << (6 - i10)) : this.f30874i & (127 - (1 << (6 - i10))));
    }

    public final void z(boolean z10, int i10) {
        byte b10;
        if (z10) {
            if (!this.f30871f.containsKey(Integer.valueOf(i10))) {
                this.f30871f.put(Integer.valueOf(i10), Integer.valueOf(p(i10)));
            }
            b10 = this.f30870e | (1 << (6 - i10));
        } else {
            this.f30871f.remove(Integer.valueOf(i10));
            b10 = this.f30870e & (127 - (1 << (6 - i10)));
        }
        this.f30870e = (byte) b10;
    }
}
