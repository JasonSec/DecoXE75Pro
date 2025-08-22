package qf;

import android.view.View;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f67930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CandidateTerminalInfo f67931b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f67932c;

    public /* synthetic */ e(h hVar, CandidateTerminalInfo candidateTerminalInfo, int i10) {
        this.f67930a = hVar;
        this.f67931b = candidateTerminalInfo;
        this.f67932c = i10;
    }

    public final void onClick(View view) {
        this.f67930a.i(this.f67931b, this.f67932c, view);
    }
}
