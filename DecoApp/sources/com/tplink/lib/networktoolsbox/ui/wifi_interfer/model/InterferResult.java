package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "", "id", "", "testType", "", "time", "location", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLocation", "()Ljava/lang/String;", "getTestType", "getTime", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class InterferResult {
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private final transient Long f54832id;
    @Nullable
    private final transient String location;
    @NotNull
    private final transient String testType;
    @Nullable
    private final transient Long time;

    public InterferResult(@Nullable Long l10, @NotNull String str, @Nullable Long l11, @Nullable String str2) {
        f0.p(str, "testType");
        this.f54832id = l10;
        this.testType = str;
        this.time = l11;
        this.location = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InterferResult(Long l10, String str, Long l11, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : l10, str, l11, (i10 & 8) != 0 ? null : str2);
    }

    @Nullable
    public Long getId() {
        return this.f54832id;
    }

    @Nullable
    public String getLocation() {
        return this.location;
    }

    @NotNull
    public String getTestType() {
        return this.testType;
    }

    @Nullable
    public Long getTime() {
        return this.time;
    }
}
