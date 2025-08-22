package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GALandingModule;", "", "functions", "", "", "([Ljava/lang/String;)V", "getFunctions", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "copy", "([Ljava/lang/String;)Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GALandingModule;", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GALandingModule {
    @NotNull
    private final String[] functions;

    public GALandingModule(@NotNull String[] strArr) {
        f0.p(strArr, "functions");
        this.functions = strArr;
    }

    public static /* synthetic */ GALandingModule copy$default(GALandingModule gALandingModule, String[] strArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            strArr = gALandingModule.functions;
        }
        return gALandingModule.copy(strArr);
    }

    @NotNull
    public final String[] component1() {
        return this.functions;
    }

    @NotNull
    public final GALandingModule copy(@NotNull String[] strArr) {
        f0.p(strArr, "functions");
        return new GALandingModule(strArr);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GALandingModule) && f0.g(this.functions, ((GALandingModule) obj).functions);
    }

    @NotNull
    public final String[] getFunctions() {
        return this.functions;
    }

    public int hashCode() {
        return Arrays.hashCode(this.functions);
    }

    @NotNull
    public String toString() {
        return "GALandingModule(functions=" + Arrays.toString(this.functions) + ')';
    }
}
