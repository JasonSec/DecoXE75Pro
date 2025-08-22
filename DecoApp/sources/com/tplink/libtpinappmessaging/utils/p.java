package com.tplink.libtpinappmessaging.utils;

import android.os.CountDownTimer;
import com.tplink.libtpinappmessaging.model.IAMException;

public class p extends CountDownTimer {
    public p(int i10) {
        super(((long) i10) * 1000, 1000);
    }

    public void onFinish() {
        m.p(new IAMException(-2, "splash time out"));
    }

    public void onTick(long j10) {
    }
}
