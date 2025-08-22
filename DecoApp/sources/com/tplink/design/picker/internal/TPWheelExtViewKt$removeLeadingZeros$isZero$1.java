package com.tplink.design.picker.internal;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(C)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TPWheelExtViewKt$removeLeadingZeros$isZero$1 extends Lambda implements l<Character, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TPWheelExtViewKt$removeLeadingZeros$isZero$1 f46572a = new TPWheelExtViewKt$removeLeadingZeros$isZero$1();

    TPWheelExtViewKt$removeLeadingZeros$isZero$1() {
        super(1);
    }

    @NotNull
    public final Boolean a(char c10) {
        return Boolean.valueOf(c10 == '0');
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Character) obj).charValue());
    }
}
