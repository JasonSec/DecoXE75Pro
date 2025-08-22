package com.tplink.apps.feature.parentalcontrols.athome.bean.analysis;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0016R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/bean/analysis/ParentalControlBlockAnalysisFlexibleConfigBean;", "", "", "provider", "Lkotlin/d1;", "transVersion", "toString", "version", "Ljava/lang/String;", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "", "internetBlocked", "I", "saveResult", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ParentalControlBlockAnalysisFlexibleConfigBean {
    private int internetBlocked;
    @Nullable
    private String saveResult;
    @Nullable
    private String version;

    public ParentalControlBlockAnalysisFlexibleConfigBean(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "provider");
        f0.p(str2, "internetBlocked");
        transVersion(str);
        int i10 = 0;
        switch (str2.hashCode()) {
            case -1788382498:
                if (str2.equals("UNTIL_MANUALLY_ALLOW")) {
                    i10 = 4;
                    break;
                }
                break;
            case -1609192547:
                if (str2.equals("NO_LIMIT")) {
                    i10 = -1;
                    break;
                }
                break;
            case -911808188:
                if (str2.equals("BLOCK_1_HOUR")) {
                    i10 = 1;
                    break;
                }
                break;
            case -883179037:
                if (str2.equals("BLOCK_2_HOUR")) {
                    i10 = 2;
                    break;
                }
                break;
            case -825920735:
                if (str2.equals("BLOCK_4_HOUR")) {
                    i10 = 3;
                    break;
                }
                break;
            case 1315642041:
                boolean equals = str2.equals("BLOCK_FOR_TODAY");
                break;
        }
        this.internetBlocked = i10;
        this.saveResult = z10 ? "success" : "failure";
    }

    private final void transVersion(String str) {
        String str2;
        String str3 = "rise";
        if (!f0.g(str3, str)) {
            if (f0.g("nzvdf", str)) {
                str2 = "vnz";
            } else {
                str3 = "tpg";
                if (!f0.g(str3, str)) {
                    str2 = "homeshield";
                }
            }
            this.version = str2;
            return;
        }
        this.version = str3;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
