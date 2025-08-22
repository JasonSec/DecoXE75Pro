package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.f0;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData;
import e.a;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010.\u001a\u00020\u0017\u0012\u0006\u0010/\u001a\u00020\u001a¢\u0006\u0004\b0\u00101J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\f\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0007J\u001c\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0007R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R*\u0010$\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130'8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/e;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "", "rssi", "p", "Lkotlin/d1;", "n", "Landroidx/lifecycle/f0;", "d", "", "data", "f", "info", "e", "o", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "q", "Lkotlin/Pair;", "", "Landroid/graphics/drawable/Drawable;", "s", "r", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "Landroid/content/Context;", "g", "mContext", "h", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "mData", "i", "Landroidx/lifecycle/f0;", "signalTestViewData", "j", "signalHistoryViewData", "k", "mTestData", "", "l", "[Ljava/lang/String;", "signalLevelList", "m", "[Landroid/graphics/drawable/Drawable;", "signalDrawableList", "module", "context", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class e extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final WeakReference<w> f55007f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WeakReference<Context> f55008g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private SignalData f55009h = new SignalData((Integer) null, 0, 3, (u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<Pair<String, Drawable>> f55010i = new f0<>();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final f0<Pair<String, Drawable>> f55011j = new f0<>();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final f0<Integer> f55012k = new f0<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String[] f55013l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Drawable[] f55014m;

    public e(@NotNull w wVar, @NotNull Context context) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        String str = null;
        this.f55007f = new WeakReference<>(wVar);
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f55008g = weakReference;
        l(TestControlEnum.SIGNAL_TEST);
        String[] strArr = new String[4];
        Context context2 = weakReference.get();
        strArr[0] = context2 != null ? context2.getString(c.r.tools_signal_strong) : null;
        Context context3 = weakReference.get();
        strArr[1] = context3 != null ? context3.getString(c.r.tools_signal_fair) : null;
        Context context4 = weakReference.get();
        strArr[2] = context4 != null ? context4.getString(c.r.tools_signal_poor) : null;
        Context context5 = weakReference.get();
        strArr[3] = context5 != null ? context5.getString(c.r.tools_unknown) : str;
        this.f55013l = strArr;
        Context context6 = weakReference.get();
        kotlin.jvm.internal.f0.m(context6);
        Context context7 = weakReference.get();
        kotlin.jvm.internal.f0.m(context7);
        Context context8 = weakReference.get();
        kotlin.jvm.internal.f0.m(context8);
        Context context9 = weakReference.get();
        kotlin.jvm.internal.f0.m(context9);
        this.f55014m = new Drawable[]{a.b(context6, c.h.tools_signal_strong), a.b(context7, c.h.tools_signal_fair), a.b(context8, c.h.tools_signal_poor), a.b(context9, c.h.tools_signal_unknown)};
    }

    private final int p(int i10) {
        boolean z10 = false;
        if (i10 > -65) {
            return 0;
        }
        if (-81 <= i10 && i10 < -65) {
            z10 = true;
        }
        return z10 ? 1 : 2;
    }

    @NotNull
    public f0<?> d() {
        return this.f55012k;
    }

    public void e(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "info");
        int level = ((SignalData) obj).getLevel();
        this.f55011j.n(new Pair(this.f55013l[level], this.f55014m[level]));
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        int intValue = ((Integer) obj).intValue();
        SignalData signalData = new SignalData(Integer.valueOf(intValue), p(intValue));
        this.f55009h = signalData;
        this.f55010i.n(new Pair(this.f55013l[signalData.getLevel()], this.f55014m[this.f55009h.getLevel()]));
        m(false);
        k();
    }

    public void n() {
        m(true);
        w wVar = this.f55007f.get();
        Integer valueOf = wVar != null ? Integer.valueOf(wVar.z(this.f55008g.get())) : null;
        if (valueOf != null) {
            this.f55012k.n(valueOf);
        } else {
            j(new Throwable("-----------Null RSSI value----------"));
        }
    }

    public void o() {
        if (i()) {
            w wVar = this.f55007f.get();
            if (wVar != null) {
                wVar.Y();
            }
            m(false);
        }
    }

    @NotNull
    /* renamed from: q */
    public SignalData b() {
        return this.f55009h;
    }

    @NotNull
    public final f0<Pair<String, Drawable>> r() {
        return this.f55011j;
    }

    @NotNull
    public final f0<Pair<String, Drawable>> s() {
        return this.f55010i;
    }
}
