package va;

import android.content.Context;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0014\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b<\u0010=R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00103\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b#\u0010-\"\u0004\b2\u0010/R\"\u00105\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010$\u001a\u0004\b\u001d\u0010&\"\u0004\b4\u0010(R$\u00107\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010+\u001a\u0004\b1\u0010-\"\u0004\b6\u0010/R\"\u00109\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010$\u001a\u0004\b\u0003\u0010&\"\u0004\b8\u0010(R\"\u0010;\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010$\u001a\u0004\b\u000f\u0010&\"\u0004\b:\u0010(¨\u0006>"}, d2 = {"Lva/b;", "", "", "a", "I", "b", "()I", "o", "(I)V", "bluetoothConnectionId", "", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "ssid", "c", "j", "password", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "d", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "e", "()Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "deviceInfo", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "", "f", "Z", "l", "()Z", "skipDAC", "", "g", "J", "h", "()J", "s", "(J)V", "iotNodeId", "", "[B", "k", "()[B", "u", "([B)V", "rcac", "i", "r", "icac", "q", "fabricId", "t", "ipk", "n", "appNodeId", "p", "cat", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;Landroid/content/Context;Z)V", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private int f52628a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f52629b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f52630c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final IotMatterInfoBean f52631d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Context f52632e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f52633f;

    /* renamed from: g  reason: collision with root package name */
    private long f52634g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private byte[] f52635h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private byte[] f52636i;

    /* renamed from: j  reason: collision with root package name */
    private long f52637j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private byte[] f52638k;

    /* renamed from: l  reason: collision with root package name */
    private long f52639l;

    /* renamed from: m  reason: collision with root package name */
    private long f52640m;

    public b(int i10, @Nullable String str, @Nullable String str2, @NotNull IotMatterInfoBean iotMatterInfoBean, @NotNull Context context, boolean z10) {
        f0.p(iotMatterInfoBean, "deviceInfo");
        f0.p(context, "context");
        this.f52628a = i10;
        this.f52629b = str;
        this.f52630c = str2;
        this.f52631d = iotMatterInfoBean;
        this.f52632e = context;
        this.f52633f = z10;
    }

    public final long a() {
        return this.f52639l;
    }

    public final int b() {
        return this.f52628a;
    }

    public final long c() {
        return this.f52640m;
    }

    @NotNull
    public final Context d() {
        return this.f52632e;
    }

    @NotNull
    public final IotMatterInfoBean e() {
        return this.f52631d;
    }

    public final long f() {
        return this.f52637j;
    }

    @Nullable
    public final byte[] g() {
        return this.f52636i;
    }

    public final long h() {
        return this.f52634g;
    }

    @Nullable
    public final byte[] i() {
        return this.f52638k;
    }

    @Nullable
    public final String j() {
        return this.f52630c;
    }

    @Nullable
    public final byte[] k() {
        return this.f52635h;
    }

    public final boolean l() {
        return this.f52633f;
    }

    @Nullable
    public final String m() {
        return this.f52629b;
    }

    public final void n(long j10) {
        this.f52639l = j10;
    }

    public final void o(int i10) {
        this.f52628a = i10;
    }

    public final void p(long j10) {
        this.f52640m = j10;
    }

    public final void q(long j10) {
        this.f52637j = j10;
    }

    public final void r(@Nullable byte[] bArr) {
        this.f52636i = bArr;
    }

    public final void s(long j10) {
        this.f52634g = j10;
    }

    public final void t(@Nullable byte[] bArr) {
        this.f52638k = bArr;
    }

    public final void u(@Nullable byte[] bArr) {
        this.f52635h = bArr;
    }
}
