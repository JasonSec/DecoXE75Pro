package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.stream.a;
import com.tplink.libtputility.tlv.stream.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/Base64TLVAdapter;", "Lcom/tplink/libtputility/tlv/adapter/d;", "", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "read", "Lcom/tplink/libtputility/tlv/stream/c;", "out", "value", "Lkotlin/d1;", "write", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class Base64TLVAdapter extends d<String> {
    @Nullable
    public String read(@NotNull a aVar) {
        f0.p(aVar, "in");
        String o10 = aVar.o();
        if (!b.i(o10)) {
            f0.o(o10, "raw");
            if (!new Regex("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$").matches(o10)) {
                td.a.A("Attention!!! illegal base64 string");
                return o10;
            }
        }
        return xd.a.a(o10);
    }

    public void write(@NotNull c cVar, @Nullable String str) {
        f0.p(cVar, "out");
        cVar.o(xd.a.e(str));
    }
}
