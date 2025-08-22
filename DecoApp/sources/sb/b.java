package sb;

import android.util.Log;
import android.view.View;
import pb.b;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private long f51913a = 500;

    public boolean a(View view) {
        int i10 = b.h.click_debounce_time;
        Object tag = view.getTag(i10);
        long currentTimeMillis = System.currentTimeMillis();
        view.setTag(i10, Long.valueOf(currentTimeMillis));
        boolean z10 = tag != null && currentTimeMillis < ((Long) tag).longValue() + this.f51913a;
        Log.d("ClickDebounce", "isShake" + z10);
        return z10;
    }

    public void b(long j10) {
        this.f51913a = j10;
    }
}
