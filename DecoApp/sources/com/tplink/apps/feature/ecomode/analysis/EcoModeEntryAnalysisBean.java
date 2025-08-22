package com.tplink.apps.feature.ecomode.analysis;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\b\u0010\n\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/EcoModeEntryAnalysisBean;", "", "()V", "entry", "", "(Ljava/lang/String;)V", "isTurnOffAll", "", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "toString", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EcoModeEntryAnalysisBean {
    @Nullable
    private String entry;
    @Nullable
    private Boolean isTurnOffAll;

    public EcoModeEntryAnalysisBean() {
    }

    public EcoModeEntryAnalysisBean(@Nullable Boolean bool, @Nullable String str) {
        this.isTurnOffAll = bool;
        this.entry = str;
    }

    public EcoModeEntryAnalysisBean(@NotNull String str) {
        f0.p(str, "entry");
        this.entry = str;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
