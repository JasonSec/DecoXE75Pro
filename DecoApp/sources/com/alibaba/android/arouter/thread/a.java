package com.alibaba.android.arouter.thread;

import java.util.concurrent.CountDownLatch;

public class a extends CountDownLatch {
    public a(int i10) {
        super(i10);
    }

    public void a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
