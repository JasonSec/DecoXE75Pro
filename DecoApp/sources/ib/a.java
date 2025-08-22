package ib;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class a extends Thread {

    /* renamed from: e  reason: collision with root package name */
    private static String f48228e = "OnvifSdk";

    /* renamed from: a  reason: collision with root package name */
    private byte[] f48229a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f48230b = false;

    /* renamed from: c  reason: collision with root package name */
    private String f48231c;

    /* renamed from: d  reason: collision with root package name */
    private C0413a f48232d;

    /* renamed from: ib.a$a  reason: collision with other inner class name */
    public interface C0413a {
        void a(ArrayList<jb.a> arrayList);
    }

    public interface b {
        void a(ArrayList<jb.a> arrayList);
    }

    public a(Context context, String str, C0413a aVar) {
        boolean z10 = false;
        this.f48232d = aVar;
        this.f48231c = str;
        InputStream inputStream = null;
        try {
            InputStream open = context.getAssets().open("probe.xml");
            byte[] bArr = new byte[open.available()];
            this.f48229a = bArr;
            this.f48230b = open.read(bArr) > 0 ? true : z10;
            try {
                open.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            throw th2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r9 = this;
            super.run()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r1]
            boolean r3 = r9.f48230b
            if (r3 == 0) goto L_0x0086
            r3 = 0
            java.net.DatagramSocket r4 = new java.net.DatagramSocket     // Catch:{ Exception -> 0x0076 }
            r5 = 3702(0xe76, float:5.188E-42)
            r4.<init>(r5)     // Catch:{ Exception -> 0x0076 }
            r3 = 4000(0xfa0, float:5.605E-42)
            r4.setSoTimeout(r3)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r3 = 1
            r4.setBroadcast(r3)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.net.DatagramPacket r3 = new java.net.DatagramPacket     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            byte[] r6 = r9.f48229a     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            int r7 = r6.length     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r3.<init>(r6, r7)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.lang.String r6 = r9.f48231c     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.net.InetAddress r6 = java.net.InetAddress.getByName(r6)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r3.setAddress(r6)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r3.setPort(r5)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r4.send(r3)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.net.DatagramPacket r3 = new java.net.DatagramPacket     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r3.<init>(r2, r1)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0071, all -> 0x006e }
        L_0x0041:
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            long r5 = r5 - r1
            r7 = 4000(0xfa0, double:1.9763E-320)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L_0x006a
            r4.receive(r3)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.lang.String r5 = new java.lang.String     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            byte[] r6 = r3.getData()     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            int r7 = r3.getLength()     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r8 = 0
            r5.<init>(r6, r8, r7)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            java.lang.String r6 = f48228e     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            android.util.Log.v(r6, r5)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            jb.a r5 = com.tplink.base.util.wireless.onvif.util.c.a(r5)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            r0.add(r5)     // Catch:{ Exception -> 0x0071, all -> 0x006e }
            goto L_0x0041
        L_0x006a:
            r4.close()
            goto L_0x0086
        L_0x006e:
            r0 = move-exception
            r3 = r4
            goto L_0x0080
        L_0x0071:
            r1 = move-exception
            r3 = r4
            goto L_0x0077
        L_0x0074:
            r0 = move-exception
            goto L_0x0080
        L_0x0076:
            r1 = move-exception
        L_0x0077:
            r1.printStackTrace()     // Catch:{ all -> 0x0074 }
            if (r3 == 0) goto L_0x0086
            r3.close()
            goto L_0x0086
        L_0x0080:
            if (r3 == 0) goto L_0x0085
            r3.close()
        L_0x0085:
            throw r0
        L_0x0086:
            ib.a$a r1 = r9.f48232d
            if (r1 == 0) goto L_0x008d
            r1.a(r0)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ib.a.run():void");
    }
}
