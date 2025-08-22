package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "t", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class OnTheGoIntegratedCloudRepository$getRemoteProfileListData$4 extends Lambda implements l<Throwable, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnTheGoIntegratedCloudRepository$getRemoteProfileListData$4 f28861a = new OnTheGoIntegratedCloudRepository$getRemoteProfileListData$4();

    OnTheGoIntegratedCloudRepository$getRemoteProfileListData$4() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@NotNull Throwable th2) {
        boolean z10;
        f0.p(th2, "t");
        if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            if (nbuCloudException.getErrorCode() == 0 && f0.g(nbuCloudException.getMsg(), "get_next_page")) {
                z10 = true;
                return Boolean.valueOf(z10);
            }
        }
        z10 = false;
        return Boolean.valueOf(z10);
    }
}
