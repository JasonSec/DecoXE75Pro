package okio;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.IOException;

final class q implements y {

    /* renamed from: a  reason: collision with root package name */
    private final e f94327a;

    /* renamed from: b  reason: collision with root package name */
    private final c f94328b;

    /* renamed from: c  reason: collision with root package name */
    private v f94329c;

    /* renamed from: d  reason: collision with root package name */
    private int f94330d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f94331e;

    /* renamed from: f  reason: collision with root package name */
    private long f94332f;

    q(e eVar) {
        this.f94327a = eVar;
        c buffer = eVar.buffer();
        this.f94328b = buffer;
        v vVar = buffer.f94276a;
        this.f94329c = vVar;
        this.f94330d = vVar != null ? vVar.f94359b : -1;
    }

    public long J3(c cVar, long j10) throws IOException {
        v vVar;
        v vVar2;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (!this.f94331e) {
            v vVar3 = this.f94329c;
            if (vVar3 != null && (vVar3 != (vVar2 = this.f94328b.f94276a) || this.f94330d != vVar2.f94359b)) {
                throw new IllegalStateException("Peek source is invalid because upstream source was used");
            } else if (i10 == 0) {
                return 0;
            } else {
                if (!this.f94327a.request(this.f94332f + 1)) {
                    return -1;
                }
                if (this.f94329c == null && (vVar = this.f94328b.f94276a) != null) {
                    this.f94329c = vVar;
                    this.f94330d = vVar.f94359b;
                }
                long min = Math.min(j10, this.f94328b.f94277b - this.f94332f);
                this.f94328b.l(cVar, this.f94332f, min);
                this.f94332f += min;
                return min;
            }
        } else {
            throw new IllegalStateException(l.f58357d);
        }
    }

    public void close() throws IOException {
        this.f94331e = true;
    }

    public z timeout() {
        return this.f94327a.timeout();
    }
}
