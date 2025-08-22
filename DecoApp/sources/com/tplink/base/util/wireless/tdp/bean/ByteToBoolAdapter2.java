package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.libtputility.tlv.adapter.d;
import com.tplink.libtputility.tlv.stream.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/ByteToBoolAdapter2;", "Lcom/tplink/libtputility/tlv/adapter/d;", "", "Lcom/tplink/libtputility/tlv/stream/c;", "out", "value", "Lkotlin/d1;", "write", "(Lcom/tplink/libtputility/tlv/stream/c;Ljava/lang/Boolean;)V", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "read", "(Lcom/tplink/libtputility/tlv/stream/a;)Ljava/lang/Boolean;", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class ByteToBoolAdapter2 extends d<Boolean> {
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r2.byteValue() == 1) goto L_0x0014;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Boolean read(@org.jetbrains.annotations.NotNull com.tplink.libtputility.tlv.stream.a r2) {
        /*
            r1 = this;
            java.lang.String r0 = "in"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.Byte r2 = r2.g()
            if (r2 == 0) goto L_0x0013
            byte r2 = r2.byteValue()
            r0 = 1
            if (r2 != r0) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.ByteToBoolAdapter2.read(com.tplink.libtputility.tlv.stream.a):java.lang.Boolean");
    }

    public void write(@NotNull c cVar, @Nullable Boolean bool) {
        f0.p(cVar, "out");
        cVar.f(Byte.valueOf((bool == null || !bool.booleanValue()) ? (byte) 0 : 1));
    }
}
