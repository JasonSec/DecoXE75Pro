package com.tplink.apps.data.parentalcontrols.athome.model;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\f\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u0003¨\u0006\u0005"}, d2 = {"", "a", "(Ljava/lang/Integer;)I", "", "b", "homeshield_release"}, k = 2, mv = {1, 7, 1})
public final class g {
    public static final int a(@Nullable Integer num) {
        if (num == null) {
            return 13;
        }
        int i10 = 6;
        if (num.intValue() == 6) {
            return 1;
        }
        int i11 = 2;
        if (num.intValue() != 13) {
            int i12 = 3;
            if (num.intValue() != 3) {
                i12 = 4;
                if (num.intValue() != 12) {
                    if (num.intValue() == 9) {
                        return 5;
                    }
                    if (num.intValue() != 5) {
                        i10 = 7;
                        if (num.intValue() != 2) {
                            i11 = 8;
                            if (num.intValue() != 8) {
                                i11 = 11;
                                if (num.intValue() == 11) {
                                    return 9;
                                }
                                if (num.intValue() == 4) {
                                    return 10;
                                }
                                if (num.intValue() != 14) {
                                    return num.intValue() == 7 ? 12 : 13;
                                }
                            }
                        }
                    }
                    return i10;
                }
            }
            return i12;
        }
        return i11;
    }

    public static final int b(@Nullable String str) {
        return a(str != null ? t.X0(str) : null);
    }
}
