package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.global.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tmp/exception/TMPException;", "", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class f0 {
    public static final int a(@NotNull TMPException tMPException) {
        kotlin.jvm.internal.f0.p(tMPException, "<this>");
        int errCode = tMPException.getErrCode();
        if (errCode == -6001) {
            return 3;
        }
        if (errCode == -6000) {
            return 2;
        }
        switch (errCode) {
            case s.a.f56574p2:
                return 12;
            case s.a.f56570o2:
                return 11;
            case s.a.f56566n2:
                return 10;
            case s.a.f56562m2:
                return 9;
            default:
                switch (errCode) {
                    case s.a.f56558l2:
                        return 8;
                    case s.a.f56554k2:
                        return 7;
                    case s.a.f56550j2:
                        return 6;
                    case s.a.f56546i2:
                        return 5;
                    case s.a.f56542h2:
                        return 4;
                    default:
                        return 1;
                }
        }
    }
}
