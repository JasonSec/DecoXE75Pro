package ki;

import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final long f67191a;

    /* renamed from: b  reason: collision with root package name */
    private final long f67192b;

    /* renamed from: c  reason: collision with root package name */
    private final long f67193c;

    /* renamed from: d  reason: collision with root package name */
    private final Double f67194d;

    /* renamed from: e  reason: collision with root package name */
    private final Double f67195e;

    public a(long j10, long j11, long j12, Double d10, Double d11) {
        this.f67191a = j10;
        this.f67192b = j11;
        this.f67193c = j12;
        this.f67194d = d10;
        this.f67195e = d11;
    }

    public long a() {
        return this.f67191a;
    }

    public int b() {
        long j10 = this.f67191a;
        return j10 <= 0 ? R.string.common_unit_mbps_title : FlowUnitUtils.m(j10);
    }

    public String c() {
        long j10 = this.f67191a;
        return j10 < 0 ? "- -" : FlowUnitUtils.l((double) j10);
    }

    public Double d() {
        return this.f67195e;
    }

    public Double e() {
        return this.f67194d;
    }

    public long f() {
        return this.f67193c;
    }

    public long g() {
        return this.f67192b;
    }

    public int h() {
        long j10 = this.f67192b;
        return j10 <= 0 ? R.string.common_unit_mbps_title : FlowUnitUtils.m(j10);
    }

    public String i() {
        long j10 = this.f67192b;
        return j10 < 0 ? "- -" : FlowUnitUtils.l((double) j10);
    }
}
