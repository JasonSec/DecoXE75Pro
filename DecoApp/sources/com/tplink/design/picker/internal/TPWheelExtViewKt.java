package com.tplink.design.picker.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¨\u0006\u0002"}, d2 = {"", "a", "libtpdesign_release"}, k = 2, mv = {1, 7, 1})
public final class TPWheelExtViewKt {
    @NotNull
    public static final String a(@NotNull String str) {
        f0.p(str, "<this>");
        TPWheelExtViewKt$removeLeadingZeros$isZero$1 tPWheelExtViewKt$removeLeadingZeros$isZero$1 = TPWheelExtViewKt$removeLeadingZeros$isZero$1.f46572a;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= str.length()) {
                z10 = true;
                break;
            } else if (!((Boolean) tPWheelExtViewKt$removeLeadingZeros$isZero$1.invoke(Character.valueOf(str.charAt(i10)))).booleanValue()) {
                break;
            } else {
                i10++;
            }
        }
        return z10 ? "0" : new Regex("^0+").replaceFirst(str, "");
    }
}
