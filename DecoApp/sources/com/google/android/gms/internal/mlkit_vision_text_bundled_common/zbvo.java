package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbvo implements zbwk {
    private static final zbvv zba = new zbvm();
    private final zbvv zbb;

    public zbvo() {
        zbvv zbvv;
        zbvv[] zbvvArr = new zbvv[2];
        zbvvArr[0] = zbud.zba();
        try {
            zbvv = (zbvv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            zbvv = zba;
        }
        zbvvArr[1] = zbvv;
        zbvn zbvn = new zbvn(zbvvArr);
        byte[] bArr = zbuu.zbd;
        this.zbb = zbvn;
    }

    private static boolean zbb(zbvu zbvu) {
        return zbvu.zbc() == 1;
    }

    public final zbwj zba(Class cls) {
        zbvs zbvs;
        zbtv zbtv;
        zbxa zbxa;
        zbvk zbvk;
        zbwd zbwd;
        zbtv zbtv2;
        zbxa zby;
        zbtv zba2;
        zbwl.zbE(cls);
        zbvu zbb2 = this.zbb.zbb(cls);
        Class<zbuk> cls2 = zbuk.class;
        if (zbb2.zbb()) {
            if (cls2.isAssignableFrom(cls)) {
                zby = zbwl.zbA();
                zba2 = zbtx.zbb();
            } else {
                zby = zbwl.zby();
                zba2 = zbtx.zba();
            }
            return zbwb.zbc(zby, zba2, zbb2.zba());
        }
        if (cls2.isAssignableFrom(cls)) {
            boolean zbb3 = zbb(zbb2);
            zbwd = zbwe.zbb();
            zbvk = zbvk.zbd();
            zbxa = zbwl.zbA();
            zbtv = zbb3 ? zbtx.zbb() : null;
            zbvs = zbvt.zbb();
        } else {
            boolean zbb4 = zbb(zbb2);
            zbwd = zbwe.zba();
            zbvk = zbvk.zbc();
            if (zbb4) {
                zbxa = zbwl.zby();
                zbtv2 = zbtx.zba();
            } else {
                zbxa = zbwl.zbz();
                zbtv2 = null;
            }
            zbvs = zbvt.zba();
        }
        return zbwa.zbl(cls, zbb2, zbwd, zbvk, zbxa, zbtv, zbvs);
    }
}
