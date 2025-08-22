package com.tplink.apps.data.tss.utils;

import com.tplink.apps.data.tss.model.TssReport;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.libtputility.tlv.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0006R#\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/data/tss/utils/TlvUtils;", "", "", "tssReport", "Lcom/tplink/apps/data/tss/model/TssReport;", "d", "", "tssReports", "e", "Lcom/tplink/apps/data/tss/model/TssResponse;", "tssResponse", "a", "tssResponses", "b", "Lcom/tplink/libtputility/tlv/a;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "c", "()Lcom/tplink/libtputility/tlv/a;", "tlv", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class TlvUtils {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final TlvUtils f29430a = new TlvUtils();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final p f29431b = r.a(TlvUtils$tlv$2.f29432a);

    private TlvUtils() {
    }

    private final a c() {
        return (a) f29431b.getValue();
    }

    @NotNull
    public final String a(@NotNull TssResponse tssResponse) {
        f0.p(tssResponse, "tssResponse");
        String f10 = xd.a.f(c().g(tssResponse));
        f0.o(f10, "base64Encode(tlv.toTlv(tssResponse))");
        return f10;
    }

    @NotNull
    public final List<String> b(@NotNull List<TssResponse> list) {
        f0.p(list, "tssResponses");
        ArrayList arrayList = new ArrayList();
        for (TssResponse a10 : list) {
            arrayList.add(a(a10));
        }
        return arrayList;
    }

    @NotNull
    public final TssReport d(@NotNull String str) {
        f0.p(str, "tssReport");
        Object c10 = c().c(xd.a.c(str), TssReport.class);
        f0.o(c10, "tlv.fromTlv(CodecUtils.b…), TssReport::class.java)");
        return (TssReport) c10;
    }

    @NotNull
    public final List<TssReport> e(@NotNull List<String> list) {
        f0.p(list, "tssReports");
        ArrayList arrayList = new ArrayList();
        for (String d10 : list) {
            arrayList.add(d(d10));
        }
        return arrayList;
    }
}
