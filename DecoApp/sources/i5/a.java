package i5;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0005R\u0017\u0010\u0019\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0017\u0010\u0005R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0014\u0010\u0005¨\u0006\u001f"}, d2 = {"Li5/a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "deviceId", "b", "c", "deviceName", "", "I", "d", "()I", "deviceNameResId", "", "Z", "i", "()Z", "isOnline", "e", "g", "mac", "f", "h", "isGatewayDevice", "deviceModel", "hardwareVersion", "firmwareVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33190a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33191b;

    /* renamed from: c  reason: collision with root package name */
    private final int f33192c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f33193d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f33194e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f33195f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f33196g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f33197h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f33198i;

    public a(@NotNull String str, @NotNull String str2, int i10, boolean z10, @NotNull String str3, boolean z11, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        f0.p(str, "deviceId");
        f0.p(str2, "deviceName");
        f0.p(str3, "mac");
        f0.p(str4, "deviceModel");
        f0.p(str5, "hardwareVersion");
        f0.p(str6, "firmwareVersion");
        this.f33190a = str;
        this.f33191b = str2;
        this.f33192c = i10;
        this.f33193d = z10;
        this.f33194e = str3;
        this.f33195f = z11;
        this.f33196g = str4;
        this.f33197h = str5;
        this.f33198i = str6;
    }

    @NotNull
    public final String a() {
        return this.f33190a;
    }

    @NotNull
    public final String b() {
        return this.f33196g;
    }

    @NotNull
    public final String c() {
        return this.f33191b;
    }

    public final int d() {
        return this.f33192c;
    }

    @NotNull
    public final String e() {
        return this.f33198i;
    }

    @NotNull
    public final String f() {
        return this.f33197h;
    }

    @NotNull
    public final String g() {
        return this.f33194e;
    }

    public final boolean h() {
        return this.f33195f;
    }

    public final boolean i() {
        return this.f33193d;
    }
}
