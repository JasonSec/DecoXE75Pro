package com.tplink.ssh2;

import com.jcraft.jsch.Session;

class o0 implements n0 {

    /* renamed from: a  reason: collision with root package name */
    private final Session f57584a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f57585b;

    /* renamed from: c  reason: collision with root package name */
    private String f57586c;

    /* renamed from: d  reason: collision with root package name */
    private int f57587d;

    /* renamed from: e  reason: collision with root package name */
    private int f57588e;

    /* renamed from: f  reason: collision with root package name */
    private int f57589f;

    o0(Session session) {
        this.f57584a = session;
        d();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d() {
        /*
            r11 = this;
            java.lang.String r0 = "com.jcraft.jsch.Session"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x00ba }
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()     // Catch:{ Exception -> 0x00ba }
            int r1 = r0.length     // Catch:{ Exception -> 0x00ba }
            r2 = 0
            r3 = r2
        L_0x000d:
            if (r3 >= r1) goto L_0x00ba
            r4 = r0[r3]     // Catch:{ Exception -> 0x00ba }
            java.lang.String r5 = r4.getName()     // Catch:{ Exception -> 0x00ba }
            int r6 = r5.hashCode()     // Catch:{ Exception -> 0x00ba }
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            switch(r6) {
                case -956550944: goto L_0x0049;
                case -224945155: goto L_0x003f;
                case 3208616: goto L_0x0035;
                case 3446913: goto L_0x002b;
                case 1216985755: goto L_0x0021;
                default: goto L_0x0020;
            }     // Catch:{ Exception -> 0x00ba }
        L_0x0020:
            goto L_0x0053
        L_0x0021:
            java.lang.String r6 = "password"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0053
            r5 = r2
            goto L_0x0054
        L_0x002b:
            java.lang.String r6 = "port"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0053
            r5 = r9
            goto L_0x0054
        L_0x0035:
            java.lang.String r6 = "host"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0053
            r5 = r10
            goto L_0x0054
        L_0x003f:
            java.lang.String r6 = "max_auth_tries"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0053
            r5 = r7
            goto L_0x0054
        L_0x0049:
            java.lang.String r6 = "auth_failures"
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0053
            r5 = r8
            goto L_0x0054
        L_0x0053:
            r5 = -1
        L_0x0054:
            if (r5 == 0) goto L_0x00a9
            if (r5 == r10) goto L_0x009b
            if (r5 == r9) goto L_0x0087
            if (r5 == r8) goto L_0x0073
            if (r5 == r7) goto L_0x005f
            goto L_0x00b6
        L_0x005f:
            r4.setAccessible(r10)     // Catch:{ Exception -> 0x00ba }
            com.jcraft.jsch.Session r5 = r11.f57584a     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00ba }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ Exception -> 0x00ba }
            if (r4 == 0) goto L_0x00b6
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x00ba }
            r11.f57589f = r4     // Catch:{ Exception -> 0x00ba }
            goto L_0x00b6
        L_0x0073:
            r4.setAccessible(r10)     // Catch:{ Exception -> 0x00ba }
            com.jcraft.jsch.Session r5 = r11.f57584a     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00ba }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ Exception -> 0x00ba }
            if (r4 == 0) goto L_0x00b6
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x00ba }
            r11.f57588e = r4     // Catch:{ Exception -> 0x00ba }
            goto L_0x00b6
        L_0x0087:
            r4.setAccessible(r10)     // Catch:{ Exception -> 0x00ba }
            com.jcraft.jsch.Session r5 = r11.f57584a     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00ba }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ Exception -> 0x00ba }
            if (r4 == 0) goto L_0x00b6
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x00ba }
            r11.f57587d = r4     // Catch:{ Exception -> 0x00ba }
            goto L_0x00b6
        L_0x009b:
            r4.setAccessible(r10)     // Catch:{ Exception -> 0x00ba }
            com.jcraft.jsch.Session r5 = r11.f57584a     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00ba }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x00ba }
            r11.f57586c = r4     // Catch:{ Exception -> 0x00ba }
            goto L_0x00b6
        L_0x00a9:
            r4.setAccessible(r10)     // Catch:{ Exception -> 0x00ba }
            com.jcraft.jsch.Session r5 = r11.f57584a     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00ba }
            byte[] r4 = (byte[]) r4     // Catch:{ Exception -> 0x00ba }
            r11.f57585b = r4     // Catch:{ Exception -> 0x00ba }
        L_0x00b6:
            int r3 = r3 + 1
            goto L_0x000d
        L_0x00ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.ssh2.o0.d():void");
    }

    public int a() {
        return this.f57589f;
    }

    public String b() {
        return this.f57586c;
    }

    public int c() {
        return this.f57588e;
    }

    public void e(int i10) {
        this.f57588e = i10;
    }

    public byte[] getPassword() {
        return this.f57585b;
    }

    public int getPort() {
        return this.f57587d;
    }
}
