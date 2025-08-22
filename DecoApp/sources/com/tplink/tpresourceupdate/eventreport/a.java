package com.tplink.tpresourceupdate.eventreport;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.view.s1;
import com.tplink.libtpanalytics.core.e;
import com.tplink.libtpanalytics.core.f;
import com.tplink.tpresourceupdate.b;
import com.tplink.tpresourceupdate.utils.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010)\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u0001\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002J\u001c\u0010\u001e\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u001c\u0010\u001f\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ$\u0010 \u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002J\u0016\u0010!\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006J\u001e\u0010\"\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ(\u0010#\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010&\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0016R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010(¨\u0006,"}, d2 = {"Lcom/tplink/tpresourceupdate/eventreport/a;", "", "", "resourcePackageName", "", "resourcePackageNameList", "", "addCurrentVersionInfo", "addDownloadVersionInfo", "addDownloadTrackId", "", "avgBytesPerMs", "", "startTimestampMs", "endTimestampMs", "isResumed", "errCode", "Lorg/json/JSONObject;", "m", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)Lorg/json/JSONObject;", "action", "labelJson", "", "value", "Lkotlin/d1;", "g", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/Integer;)V", "resultString", "i", "packageNameList", "b", "c", "a", "e", "f", "d", "k", "l", "j", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "configManager", "<init>", "(Lcom/tplink/tpresourceupdate/resourceconfig/a;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.resourceconfig.a f80011a;

    public a(@NotNull com.tplink.tpresourceupdate.resourceconfig.a aVar) {
        f0.p(aVar, "configManager");
        this.f80011a = aVar;
    }

    private final void g(String str, JSONObject jSONObject, Integer num) {
        Bundle bundle = new Bundle();
        bundle.putString(f.f55184p, str);
        bundle.putString(f.f55185q, jSONObject.toString());
        if (num != null) {
            bundle.putString(f.f55186r, String.valueOf(num.intValue()));
        }
        e.v().h("TPResourceUpdate", bundle);
        e.a aVar = com.tplink.tpresourceupdate.utils.e.f80154a;
        aVar.a("event_action:" + str + "; event_label:" + jSONObject + "; event_value:" + num);
    }

    static /* synthetic */ void h(a aVar, String str, JSONObject jSONObject, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        aVar.g(str, jSONObject, num);
    }

    private final JSONObject m(String str, List<String> list, Boolean bool, Boolean bool2, Boolean bool3, Double d10, Long l10, Long l11, Boolean bool4, String str2) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put(b.F, str);
            Boolean bool5 = Boolean.TRUE;
            if (f0.g(bool3, bool5)) {
                jSONObject.put(b.E, this.f80011a.o(str));
            }
            if (f0.g(bool, bool5)) {
                jSONObject.put(b.H, this.f80011a.f(str));
                jSONObject.put(b.I, this.f80011a.g(str));
            }
            if (f0.g(bool2, bool5)) {
                jSONObject.put(b.H, this.f80011a.k(str));
                jSONObject.put(b.I, this.f80011a.l(str));
            }
        }
        if (d10 != null) {
            d10.doubleValue();
            jSONObject.put(b.L, (int) ((d10.doubleValue() * ((double) 1000)) / ((double) 1024)));
        }
        if (list != null) {
            jSONObject.put(b.G, list);
        }
        if (l10 != null) {
            l10.longValue();
            jSONObject.put(b.C, l10.longValue());
        }
        if (l11 != null) {
            l11.longValue();
            jSONObject.put(b.D, l11.longValue());
        }
        if (bool4 != null) {
            bool4.booleanValue();
            jSONObject.put(b.K, bool4.booleanValue());
        }
        if (str2 != null) {
            jSONObject.put(b.J, str2);
        }
        return jSONObject;
    }

    static /* synthetic */ JSONObject n(a aVar, String str, List list, Boolean bool, Boolean bool2, Boolean bool3, Double d10, Long l10, Long l11, Boolean bool4, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            bool = null;
        }
        if ((i10 & 8) != 0) {
            bool2 = null;
        }
        if ((i10 & 16) != 0) {
            bool3 = null;
        }
        if ((i10 & 32) != 0) {
            d10 = null;
        }
        if ((i10 & 64) != 0) {
            l10 = null;
        }
        if ((i10 & 128) != 0) {
            l11 = null;
        }
        if ((i10 & 256) != 0) {
            bool4 = null;
        }
        if ((i10 & 512) != 0) {
            str2 = null;
        }
        return aVar.m(str, list, bool, bool2, bool3, d10, l10, l11, bool4, str2);
    }

    public final void a(@NotNull List<String> list, long j10, @NotNull String str) {
        f0.p(list, "packageNameList");
        String str2 = str;
        f0.p(str2, b.J);
        g(b.f79984u, n(this, (String) null, list, (Boolean) null, (Boolean) null, (Boolean) null, (Double) null, Long.valueOf(j10), Long.valueOf(System.currentTimeMillis()), (Boolean) null, str2, v.a.f6140r, (Object) null), 0);
    }

    public final void b(@NotNull List<String> list, long j10) {
        List<String> list2 = list;
        f0.p(list2, "packageNameList");
        h(this, b.f79983t, n(this, (String) null, list2, (Boolean) null, (Boolean) null, (Boolean) null, (Double) null, Long.valueOf(j10), (Long) null, (Boolean) null, (String) null, 957, (Object) null), (Integer) null, 4, (Object) null);
    }

    public final void c(@NotNull List<String> list, long j10) {
        f0.p(list, "packageNameList");
        g(b.f79984u, n(this, (String) null, list, (Boolean) null, (Boolean) null, (Boolean) null, (Double) null, Long.valueOf(j10), Long.valueOf(System.currentTimeMillis()), (Boolean) null, (String) null, 829, (Object) null), 1);
    }

    public final void d(@NotNull String str, boolean z10, double d10, @Nullable String str2) {
        f0.p(str, b.F);
        Long n10 = this.f80011a.n(str);
        long currentTimeMillis = System.currentTimeMillis();
        Boolean bool = Boolean.TRUE;
        g(b.f79986w, n(this, str, (List) null, (Boolean) null, bool, bool, Double.valueOf(d10), n10, Long.valueOf(currentTimeMillis), Boolean.valueOf(z10), str2, 6, (Object) null), 0);
    }

    public final void e(@NotNull String str, boolean z10) {
        String str2 = str;
        f0.p(str2, b.F);
        long currentTimeMillis = System.currentTimeMillis();
        if (!z10) {
            this.f80011a.x(str2, currentTimeMillis);
        }
        Boolean bool = Boolean.TRUE;
        h(this, b.f79985v, n(this, str, (List) null, (Boolean) null, bool, bool, (Double) null, Long.valueOf(currentTimeMillis), (Long) null, Boolean.valueOf(z10), (String) null, 678, (Object) null), (Integer) null, 4, (Object) null);
    }

    public final void f(@NotNull String str, boolean z10, double d10) {
        String str2 = str;
        f0.p(str2, b.F);
        Long n10 = this.f80011a.n(str2);
        long currentTimeMillis = System.currentTimeMillis();
        Boolean bool = Boolean.TRUE;
        g(b.f79986w, n(this, str2, (List) null, (Boolean) null, bool, bool, Double.valueOf(d10), n10, Long.valueOf(currentTimeMillis), Boolean.valueOf(z10), (String) null, 518, (Object) null), 1);
    }

    public final void i(@NotNull String str, @NotNull String str2) {
        String str3 = str;
        f0.p(str3, b.F);
        f0.p(str2, "resultString");
        g(b.f79989z, n(this, str3, (List) null, Boolean.TRUE, (Boolean) null, (Boolean) null, (Double) null, (Long) null, (Long) null, (Boolean) null, (String) null, s1.f9987t, (Object) null), Integer.valueOf(str2.length() > 0 ? 1 : 0));
    }

    public final void j(@NotNull String str, int i10) {
        f0.p(str, b.F);
        g(b.f79988y, n(this, str, (List) null, (Boolean) null, Boolean.TRUE, (Boolean) null, (Double) null, (Long) null, (Long) null, (Boolean) null, String.valueOf(i10), 502, (Object) null), 0);
    }

    public final void k(@NotNull String str) {
        String str2 = str;
        f0.p(str2, b.F);
        h(this, b.f79987x, n(this, str2, (List) null, (Boolean) null, Boolean.TRUE, (Boolean) null, (Double) null, (Long) null, (Long) null, (Boolean) null, (String) null, 1014, (Object) null), (Integer) null, 4, (Object) null);
    }

    public final void l(@NotNull String str) {
        f0.p(str, b.F);
        g(b.f79988y, n(this, str, (List) null, Boolean.TRUE, (Boolean) null, (Boolean) null, (Double) null, (Long) null, (Long) null, (Boolean) null, (String) null, s1.f9987t, (Object) null), 1);
    }
}
