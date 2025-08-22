package kotlin.concurrent;

import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.l;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.d1;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001a3\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a3\u0010\u000b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a;\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a;\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a;\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a;\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a\u001a\u0010\u0015\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001\u001aO\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001aM\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001aO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001aM\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a'\u0010\u001c\u001a\u00020\u00042\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001d"}, d2 = {"Ljava/util/Timer;", "", "delay", "Lkotlin/Function1;", "Ljava/util/TimerTask;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "action", "f", "Ljava/util/Date;", "time", "h", "period", "e", "g", "i", "j", "", "name", "", "daemon", "k", "initialDelay", "l", "startAt", "m", "a", "b", "p", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "TimersKt")
public final class c {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"kotlin/concurrent/c$a", "Ljava/util/TimerTask;", "Lkotlin/d1;", "run", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<TimerTask, d1> f92377a;

        public a(l<? super TimerTask, d1> lVar) {
            this.f92377a = lVar;
        }

        public void run() {
            this.f92377a.invoke(this);
        }
    }

    @InlineOnly
    private static final Timer a(String str, boolean z10, long j10, long j11, l<? super TimerTask, d1> lVar) {
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.scheduleAtFixedRate(new a(lVar), j10, j11);
        return k10;
    }

    @InlineOnly
    private static final Timer b(String str, boolean z10, Date date, long j10, l<? super TimerTask, d1> lVar) {
        f0.p(date, "startAt");
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.scheduleAtFixedRate(new a(lVar), date, j10);
        return k10;
    }

    static /* synthetic */ Timer c(String str, boolean z10, long j10, long j11, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            j10 = 0;
        }
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        Timer timer = k10;
        timer.scheduleAtFixedRate(new a(lVar), j10, j11);
        return k10;
    }

    static /* synthetic */ Timer d(String str, boolean z10, Date date, long j10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        f0.p(date, "startAt");
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.scheduleAtFixedRate(new a(lVar), date, j10);
        return k10;
    }

    @InlineOnly
    private static final TimerTask e(Timer timer, long j10, long j11, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.schedule(aVar, j10, j11);
        return aVar;
    }

    @InlineOnly
    private static final TimerTask f(Timer timer, long j10, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.schedule(aVar, j10);
        return aVar;
    }

    @InlineOnly
    private static final TimerTask g(Timer timer, Date date, long j10, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(date, "time");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.schedule(aVar, date, j10);
        return aVar;
    }

    @InlineOnly
    private static final TimerTask h(Timer timer, Date date, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(date, "time");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.schedule(aVar, date);
        return aVar;
    }

    @InlineOnly
    private static final TimerTask i(Timer timer, long j10, long j11, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.scheduleAtFixedRate(aVar, j10, j11);
        return aVar;
    }

    @InlineOnly
    private static final TimerTask j(Timer timer, Date date, long j10, l<? super TimerTask, d1> lVar) {
        f0.p(timer, "<this>");
        f0.p(date, "time");
        f0.p(lVar, h.f54092e);
        a aVar = new a(lVar);
        timer.scheduleAtFixedRate(aVar, date, j10);
        return aVar;
    }

    @NotNull
    @PublishedApi
    public static final Timer k(@Nullable String str, boolean z10) {
        return str == null ? new Timer(z10) : new Timer(str, z10);
    }

    @InlineOnly
    private static final Timer l(String str, boolean z10, long j10, long j11, l<? super TimerTask, d1> lVar) {
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.schedule(new a(lVar), j10, j11);
        return k10;
    }

    @InlineOnly
    private static final Timer m(String str, boolean z10, Date date, long j10, l<? super TimerTask, d1> lVar) {
        f0.p(date, "startAt");
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.schedule(new a(lVar), date, j10);
        return k10;
    }

    static /* synthetic */ Timer n(String str, boolean z10, long j10, long j11, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            j10 = 0;
        }
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        Timer timer = k10;
        timer.schedule(new a(lVar), j10, j11);
        return k10;
    }

    static /* synthetic */ Timer o(String str, boolean z10, Date date, long j10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        f0.p(date, "startAt");
        f0.p(lVar, h.f54092e);
        Timer k10 = k(str, z10);
        k10.schedule(new a(lVar), date, j10);
        return k10;
    }

    @InlineOnly
    private static final TimerTask p(l<? super TimerTask, d1> lVar) {
        f0.p(lVar, h.f54092e);
        return new a(lVar);
    }
}
