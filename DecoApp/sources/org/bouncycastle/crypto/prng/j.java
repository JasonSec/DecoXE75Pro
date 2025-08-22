package org.bouncycastle.crypto.prng;

public class j {

    private class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private volatile int f51291a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f51292b;

        private b() {
            this.f51291a = 0;
            this.f51292b = false;
        }

        public byte[] a(int i10, boolean z10) {
            Thread thread = new Thread(this);
            byte[] bArr = new byte[i10];
            this.f51291a = 0;
            this.f51292b = false;
            thread.start();
            if (!z10) {
                i10 *= 8;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                while (this.f51291a == i11) {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException unused) {
                    }
                }
                i11 = this.f51291a;
                if (z10) {
                    bArr[i12] = (byte) (i11 & 255);
                } else {
                    int i13 = i12 / 8;
                    bArr[i13] = (byte) ((bArr[i13] << 1) | (i11 & 1));
                }
            }
            this.f51292b = true;
            return bArr;
        }

        public void run() {
            while (!this.f51292b) {
                this.f51291a++;
            }
        }
    }

    public byte[] a(int i10, boolean z10) {
        return new b().a(i10, z10);
    }
}
