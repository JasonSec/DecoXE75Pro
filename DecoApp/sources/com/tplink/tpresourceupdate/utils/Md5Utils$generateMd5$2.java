package com.tplink.tpresourceupdate.utils;

import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 6, 0})
final class Md5Utils$generateMd5$2 extends Lambda implements l<Byte, CharSequence> {

    /* renamed from: a  reason: collision with root package name */
    public static final Md5Utils$generateMd5$2 f80151a = new Md5Utils$generateMd5$2();

    Md5Utils$generateMd5$2() {
        super(1);
    }

    @NotNull
    public final CharSequence a(byte b10) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        f0.o(format, "format(this, *args)");
        return format;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).byteValue());
    }
}
