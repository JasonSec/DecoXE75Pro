package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.PingTestData;
import com.tplink.base.lib.b;
import com.tplink.base.module.w;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.PingData;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001<B'\u0012\u0006\u00108\u001a\u00020\u001e\u0012\u0006\u00109\u001a\u00020\"\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0016J\f\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\nR\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u0018\u0010&\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0017R\u0018\u0010(\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0017R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0017R\u0018\u0010,\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0017R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u00103R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u00106¨\u0006="}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lcom/tplink/base/entity/wireless/wirelessdata/PingTestData;", "pingTestData", "Lkotlin/d1;", "p", "r", "u", "q", "n", "Landroidx/lifecycle/f0;", "d", "", "data", "f", "info", "e", "o", "b", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c$a;", "t", "s", "", "Ljava/lang/String;", "url", "", "g", "I", "timeout", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "h", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "Landroid/content/Context;", "i", "mContext", "j", "pingTestContent", "k", "pingWebpageHost", "l", "pingGatewayResult", "m", "pingWebpageResult", "", "Landroid/graphics/drawable/Drawable;", "[Landroid/graphics/drawable/Drawable;", "pingDrawableList", "Landroid/graphics/drawable/Drawable;", "pingDrawable", "Landroidx/lifecycle/f0;", "pingTestViewData", "pingHistoryViewData", "Lcom/tplink/base/entity/wireless/wirelessdata/PingTestData;", "mData", "module", "context", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;Ljava/lang/String;I)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class c extends a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f54961f;

    /* renamed from: g  reason: collision with root package name */
    private final int f54962g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final WeakReference<w> f54963h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final WeakReference<Context> f54964i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f54965j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f54966k = "Google.com";
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f54967l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f54968m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Drawable[] f54969n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f54970o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final f0<a> f54971p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final f0<a> f54972q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private PingTestData f54973r;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0003\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/c$a;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "pingTestContent", "b", "d", "i", "pingWebpageHost", "g", "pingGatewayResult", "e", "j", "pingWebpageResult", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "f", "(Landroid/graphics/drawable/Drawable;)V", "pingDrawable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f54974a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f54975b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f54976c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f54977d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private Drawable f54978e;

        public a() {
            this((String) null, (String) null, (String) null, (String) null, (Drawable) null, 31, (u) null);
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable) {
            this.f54974a = str;
            this.f54975b = str2;
            this.f54976c = str3;
            this.f54977d = str4;
            this.f54978e = drawable;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, android.graphics.drawable.Drawable r9, int r10, kotlin.jvm.internal.u r11) {
            /*
                r4 = this;
                r11 = r10 & 1
                r0 = 0
                if (r11 == 0) goto L_0x0007
                r11 = r0
                goto L_0x0008
            L_0x0007:
                r11 = r5
            L_0x0008:
                r5 = r10 & 2
                if (r5 == 0) goto L_0x000e
                java.lang.String r6 = "Google.com"
            L_0x000e:
                r1 = r6
                r5 = r10 & 4
                if (r5 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r7
            L_0x0016:
                r5 = r10 & 8
                if (r5 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r8
            L_0x001d:
                r5 = r10 & 16
                if (r5 == 0) goto L_0x0023
                r10 = r0
                goto L_0x0024
            L_0x0023:
                r10 = r9
            L_0x0024:
                r5 = r4
                r6 = r11
                r7 = r1
                r8 = r2
                r9 = r3
                r5.<init>(r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.c.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.graphics.drawable.Drawable, int, kotlin.jvm.internal.u):void");
        }

        @Nullable
        public final Drawable a() {
            return this.f54978e;
        }

        @Nullable
        public final String b() {
            return this.f54976c;
        }

        @Nullable
        public final String c() {
            return this.f54974a;
        }

        @Nullable
        public final String d() {
            return this.f54975b;
        }

        @Nullable
        public final String e() {
            return this.f54977d;
        }

        public final void f(@Nullable Drawable drawable) {
            this.f54978e = drawable;
        }

        public final void g(@Nullable String str) {
            this.f54976c = str;
        }

        public final void h(@Nullable String str) {
            this.f54974a = str;
        }

        public final void i(@Nullable String str) {
            this.f54975b = str;
        }

        public final void j(@Nullable String str) {
            this.f54977d = str;
        }
    }

    public c(@NotNull w wVar, @NotNull Context context, @NotNull String str, int i10) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(str, "url");
        this.f54961f = str;
        this.f54962g = i10;
        this.f54963h = new WeakReference<>(wVar);
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f54964i = weakReference;
        l(TestControlEnum.PING_TEST);
        Context context2 = weakReference.get();
        kotlin.jvm.internal.f0.m(context2);
        Context context3 = weakReference.get();
        kotlin.jvm.internal.f0.m(context3);
        Context context4 = weakReference.get();
        kotlin.jvm.internal.f0.m(context4);
        this.f54969n = new Drawable[]{e.a.b(context2, c.h.tools_ping_fast), e.a.b(context3, c.h.tools_ping_timeout), e.a.b(context4, c.h.tools_ping_slow)};
        this.f54971p = new f0<>();
        this.f54972q = new f0<>();
        this.f54973r = new PingTestData();
    }

    private final void p(PingTestData pingTestData) {
        Drawable drawable;
        int i10 = (int) pingTestData.ping;
        if (i10 >= 0 && i10 < 101) {
            Context context = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context);
            this.f54965j = context.getString(c.r.tools_ping_fast);
            drawable = this.f54969n[0];
        } else if (i10 > 100) {
            Context context2 = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context2);
            this.f54965j = context2.getString(c.r.tools_ping_slow);
            drawable = this.f54969n[2];
        } else if (i10 < 0) {
            Context context3 = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context3);
            this.f54965j = context3.getString(c.r.tools_ping_timeout);
            drawable = this.f54969n[1];
        } else {
            return;
        }
        this.f54970o = drawable;
    }

    private final void q(PingTestData pingTestData) {
        p(pingTestData);
        r(pingTestData);
        u(pingTestData);
    }

    private final void r(PingTestData pingTestData) {
        String str;
        if (pingTestData.gatewayDelay < 0.0f) {
            Context context = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context);
            str = context.getString(c.r.tools_ping_timeout);
        } else {
            s0 s0Var = s0.f92571a;
            Context context2 = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context2);
            String string = context2.getString(c.r.tools_common_ms_num);
            kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…ring.tools_common_ms_num)");
            str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(new BigDecimal((double) pingTestData.gatewayDelay).setScale(1, 4).floatValue())}, 1));
            kotlin.jvm.internal.f0.o(str, "format(format, *args)");
        }
        this.f54967l = str;
    }

    private final void u(PingTestData pingTestData) {
        String str;
        if (pingTestData.ping < 0.0f) {
            Context context = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context);
            str = context.getString(c.r.tools_ping_timeout);
        } else {
            s0 s0Var = s0.f92571a;
            Context context2 = this.f54964i.get();
            kotlin.jvm.internal.f0.m(context2);
            String string = context2.getString(c.r.tools_common_ms_num);
            kotlin.jvm.internal.f0.o(string, "mContext.get()!!.getStri…ring.tools_common_ms_num)");
            str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(new BigDecimal((double) pingTestData.ping).setScale(1, 4).floatValue())}, 1));
            kotlin.jvm.internal.f0.o(str, "format(format, *args)");
        }
        this.f54968m = str;
    }

    @NotNull
    public Object b() {
        return this.f54973r;
    }

    @NotNull
    public f0<?> d() {
        w wVar = this.f54963h.get();
        kotlin.jvm.internal.f0.m(wVar);
        b<PingTestData> y10 = wVar.y();
        kotlin.jvm.internal.f0.o(y10, "mWirelessModule.get()!!.pingTestLiveData");
        return y10;
    }

    public void e(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "info");
        PingData pingData = (PingData) obj;
        q(new PingTestData(pingData.getPing(), pingData.getGateway(), pingData.getGatewayDelay()));
        this.f54972q.n(new a(this.f54965j, this.f54966k, this.f54967l, this.f54968m, this.f54970o));
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        PingTestData pingTestData = (PingTestData) obj;
        this.f54973r = pingTestData;
        q(pingTestData);
        this.f54971p.n(new a(this.f54965j, this.f54966k, this.f54967l, this.f54968m, this.f54970o));
        m(false);
        k();
    }

    public void n() {
        m(true);
        w wVar = this.f54963h.get();
        if (wVar != null) {
            wVar.x(this.f54961f, this.f54962g);
        }
    }

    public void o() {
        if (i()) {
            w wVar = this.f54963h.get();
            if (wVar != null) {
                wVar.Y();
            }
            m(false);
        }
    }

    @NotNull
    public final f0<a> s() {
        return this.f54972q;
    }

    @NotNull
    public final f0<a> t() {
        return this.f54971p;
    }
}
