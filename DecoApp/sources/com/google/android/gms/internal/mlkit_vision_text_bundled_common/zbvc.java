package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public class zbvc {
    private static final zbtu zbb = zbtu.zba;
    protected volatile zbvx zba;
    private volatile zbth zbc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbvc)) {
            return false;
        }
        zbvc zbvc = (zbvc) obj;
        zbvx zbvx = this.zba;
        zbvx zbvx2 = zbvc.zba;
        if (zbvx == null && zbvx2 == null) {
            return zbb().equals(zbvc.zbb());
        }
        if (zbvx != null && zbvx2 != null) {
            return zbvx.equals(zbvx2);
        }
        if (zbvx != null) {
            zbvc.zbd(zbvx.zbm());
            return zbvx.equals(zbvc.zba);
        }
        zbd(zbvx2.zbm());
        return this.zba.equals(zbvx2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zba() {
        if (this.zbc != null) {
            return ((zbte) this.zbc).zba.length;
        }
        if (this.zba != null) {
            return this.zba.zbo();
        }
        return 0;
    }

    public final zbth zbb() {
        if (this.zbc != null) {
            return this.zbc;
        }
        synchronized (this) {
            if (this.zbc != null) {
                zbth zbth = this.zbc;
                return zbth;
            }
            this.zbc = this.zba == null ? zbth.zbb : this.zba.zbk();
            zbth zbth2 = this.zbc;
            return zbth2;
        }
    }

    public final zbvx zbc(zbvx zbvx) {
        zbvx zbvx2 = this.zba;
        this.zbc = null;
        this.zba = zbvx;
        return zbvx2;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:7|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zbd(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r2) {
        /*
            r1 = this;
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r0 = r1.zba
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx r0 = r1.zba     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0019
            r1.zba = r2     // Catch:{ zbuw -> 0x0011 }
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r0 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbb     // Catch:{ zbuw -> 0x0011 }
            r1.zbc = r0     // Catch:{ zbuw -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r1.zba = r2     // Catch:{ all -> 0x001b }
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbth.zbb     // Catch:{ all -> 0x001b }
            r1.zbc = r2     // Catch:{ all -> 0x001b }
        L_0x0017:
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return
        L_0x0019:
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return
        L_0x001b:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvc.zbd(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx):void");
    }
}
