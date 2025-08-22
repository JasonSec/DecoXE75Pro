package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.stream.a;
import com.tplink.libtputility.tlv.stream.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/ByteToIntAdapter;", "Lcom/tplink/libtputility/tlv/adapter/d;", "", "Lcom/tplink/libtputility/tlv/stream/c;", "writer", "value", "Lkotlin/d1;", "write", "Lcom/tplink/libtputility/tlv/stream/a;", "reader", "read", "(Lcom/tplink/libtputility/tlv/stream/a;)Ljava/lang/Integer;", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class ByteToIntAdapter extends d<Integer> {
    @NotNull
    public Integer read(@NotNull a aVar) {
        f0.p(aVar, "reader");
        return Integer.valueOf(aVar.g().byteValue());
    }

    public void write(@NotNull c cVar, int i10) {
        f0.p(cVar, "writer");
        cVar.f(Byte.valueOf((byte) i10));
    }

    public /* bridge */ /* synthetic */ void write(c cVar, Object obj) {
        write(cVar, ((Number) obj).intValue());
    }
}
