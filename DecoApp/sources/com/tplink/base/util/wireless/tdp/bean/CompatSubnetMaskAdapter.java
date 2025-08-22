package com.tplink.base.util.wireless.tdp.bean;

import com.tplink.libtputility.tlv.adapter.IPAdapter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/CompatSubnetMaskAdapter;", "Lcom/tplink/libtputility/tlv/adapter/IPAdapter;", "Lcom/tplink/libtputility/tlv/stream/a;", "in", "", "read", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class CompatSubnetMaskAdapter extends IPAdapter {
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String read(@org.jetbrains.annotations.NotNull com.tplink.libtputility.tlv.stream.a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "in"
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r7 = super.read((com.tplink.libtputility.tlv.stream.a) r7)
            if (r7 == 0) goto L_0x009a
            boolean r0 = vd.b.r(r7)
            if (r0 != 0) goto L_0x009a
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "\\."
            r0.<init>((java.lang.String) r1)
            r1 = 0
            java.util.List r0 = r0.split(r7, r1)
            boolean r2 = r0.isEmpty()
            r3 = 1
            if (r2 != 0) goto L_0x004f
            int r2 = r0.size()
            java.util.ListIterator r2 = r0.listIterator(r2)
        L_0x002c:
            boolean r4 = r2.hasPrevious()
            if (r4 == 0) goto L_0x004f
            java.lang.Object r4 = r2.previous()
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0040
            r4 = r3
            goto L_0x0041
        L_0x0040:
            r4 = r1
        L_0x0041:
            if (r4 != 0) goto L_0x002c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            int r2 = r2.nextIndex()
            int r2 = r2 + r3
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r0, r2)
            goto L_0x0053
        L_0x004f:
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0053:
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.f0.n(r0, r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r2 = r0.length
            r4 = 4
            if (r2 != r4) goto L_0x0091
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r4 = 3
            r4 = r0[r4]
            r2.append(r4)
            r4 = 46
            r2.append(r4)
            r5 = 2
            r5 = r0[r5]
            r2.append(r5)
            r2.append(r4)
            r3 = r0[r3]
            r2.append(r3)
            r2.append(r4)
            r0 = r0[r1]
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L_0x0093
        L_0x0091:
            java.lang.String r0 = ""
        L_0x0093:
            boolean r1 = vd.b.r(r0)
            if (r1 == 0) goto L_0x009a
            r7 = r0
        L_0x009a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.CompatSubnetMaskAdapter.read(com.tplink.libtputility.tlv.stream.a):java.lang.String");
    }
}
