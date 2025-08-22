package com.tplink.apps.data.ecomode.advanced.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/a;", "", "", "a", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "b", "type", "subOptions", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "e", "()Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "g", "(Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;)V", "<init>", "(Ljava/lang/String;Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f28222a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private FeatureInfo f28223b;

    public a(@NotNull String str, @NotNull FeatureInfo featureInfo) {
        f0.p(str, "type");
        f0.p(featureInfo, "subOptions");
        this.f28222a = str;
        this.f28223b = featureInfo;
    }

    public static /* synthetic */ a d(a aVar, String str, FeatureInfo featureInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f28222a;
        }
        if ((i10 & 2) != 0) {
            featureInfo = aVar.f28223b;
        }
        return aVar.c(str, featureInfo);
    }

    @NotNull
    public final String a() {
        return this.f28222a;
    }

    @NotNull
    public final FeatureInfo b() {
        return this.f28223b;
    }

    @NotNull
    public final a c(@NotNull String str, @NotNull FeatureInfo featureInfo) {
        f0.p(str, "type");
        f0.p(featureInfo, "subOptions");
        return new a(str, featureInfo);
    }

    @NotNull
    public final FeatureInfo e() {
        return this.f28223b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28222a, aVar.f28222a) && f0.g(this.f28223b, aVar.f28223b);
    }

    @NotNull
    public final String f() {
        return this.f28222a;
    }

    public final void g(@NotNull FeatureInfo featureInfo) {
        f0.p(featureInfo, "<set-?>");
        this.f28223b = featureInfo;
    }

    public final void h(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28222a = str;
    }

    public int hashCode() {
        return (this.f28222a.hashCode() * 31) + this.f28223b.hashCode();
    }

    @NotNull
    public String toString() {
        return "EcoModeChangeMode(type=" + this.f28222a + ", subOptions=" + this.f28223b + ')';
    }
}
