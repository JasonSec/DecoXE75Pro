package com.tplink.apps.network.cloud;

import com.tplink.cloud.define.CloudException;
import kotlin.Metadata;
import ob.a;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0005"}, d2 = {"", "", "b", "", "a", "cloud_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(int i10) {
        if (!(i10 == -23029 || i10 == -23003 || i10 == -20684 || i10 == -20681 || i10 == -20661 || i10 == -20651 || i10 == -20615 || i10 == -20607 || i10 == -20004 || i10 == -10306)) {
            switch (i10) {
                case a.b.f49563s1 /*-20677*/:
                case a.b.E0 /*-20676*/:
                case -20675:
                    break;
                default:
                    switch (i10) {
                        case -20602:
                        case -20601:
                        case -20600:
                            break;
                        default:
                            switch (i10) {
                                case -20202:
                                case -20201:
                                case -20200:
                                    break;
                                default:
                                    return false;
                            }
                    }
            }
        }
        return true;
    }

    public static final boolean b(@Nullable Throwable th2) {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        return a(((CloudException) th2).getErrCode());
    }
}
