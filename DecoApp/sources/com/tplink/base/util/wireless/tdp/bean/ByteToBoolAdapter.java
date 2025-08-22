package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.stream.a;
import com.tplink.libtputility.tlv.stream.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/ByteToBoolAdapter;", "Lcom/tplink/libtputility/tlv/adapter/d;", "", "Lcom/tplink/libtputility/tlv/stream/c;", "out", "value", "Lkotlin/d1;", "write", "(Lcom/tplink/libtputility/tlv/stream/c;Ljava/lang/Boolean;)V", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "read", "(Lcom/tplink/libtputility/tlv/stream/a;)Ljava/lang/Boolean;", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class ByteToBoolAdapter extends d<Boolean> {
    @NotNull
    public Boolean read(@NotNull a aVar) {
        f0.p(aVar, "in");
        Byte g10 = aVar.g();
        return Boolean.valueOf((g10 == null || g10.byteValue() == 0) ? false : true);
    }

    public void write(@NotNull c cVar, @Nullable Boolean bool) {
        f0.p(cVar, "out");
        cVar.f(Byte.valueOf((bool == null || !bool.booleanValue()) ? (byte) 0 : 1));
    }
}
