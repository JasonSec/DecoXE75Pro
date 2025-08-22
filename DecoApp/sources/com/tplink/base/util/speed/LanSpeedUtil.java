package com.tplink.base.util.speed;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.tplink.base.entity.speed.LanSpeedParams;
import com.tplink.base.entity.speed.LanSpeedTaskParams;
import com.tplink.base.entity.speed.Protocol;
import com.tplink.base.util.c0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

public class LanSpeedUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45414a = "LanSpeedUtil";

    /* renamed from: b  reason: collision with root package name */
    private static final String f45415b = "data/data/com.tplink.tool/iperf3";

    /* renamed from: c  reason: collision with root package name */
    private static final int f45416c = 5000;

    /* renamed from: d  reason: collision with root package name */
    private static a f45417d = null;

    /* renamed from: e  reason: collision with root package name */
    private static Process f45418e = null;

    /* renamed from: f  reason: collision with root package name */
    private static long f45419f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static String f45420g = " -u -b 0";

    private enum LanSpeedTestError {
        CONNECT_FAILED("连接服务器失败，请检查服务器地址、工作状态或尝试关闭服务器端防火墙后再重试"),
        TIME_OUT("超时中断，请检查服务器地址、工作状态或尝试关闭服务器端防火墙后再重试"),
        IPERF_ERROR("iperf运行出错，已重新初始化iperf运行环境，请重新测试");
        
        private final String value;

        private LanSpeedTestError(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    private static class a extends AsyncTask<LanSpeedTaskParams, Void, String> {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<Context> f45421a;

        public a(Context context) {
            this.f45421a = new WeakReference<>(context);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(LanSpeedTaskParams... lanSpeedTaskParamsArr) {
            LanSpeedUtil.d(this.f45421a.get(), lanSpeedTaskParamsArr[0].getDownloadCommand(), lanSpeedTaskParamsArr[0].getDuration(), lanSpeedTaskParamsArr[0].getThreadNum(), lanSpeedTaskParamsArr[0].getListener());
            return null;
        }
    }

    private static void b(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileOutputStream.flush();
                fileOutputStream.close();
                inputStream.close();
                return;
            }
        }
    }

    private static void c(File file) throws IOException, InterruptedException {
        File file2 = new File(f45415b);
        if (!file2.setExecutable(true) || !file2.setWritable(true) || !file2.setReadable(true)) {
            Runtime runtime = Runtime.getRuntime();
            runtime.exec("chmod 777 " + file.getAbsolutePath()).waitFor();
            Runtime runtime2 = Runtime.getRuntime();
            runtime2.exec("chmod 777 " + file.getAbsolutePath()).waitFor();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00df A[SYNTHETIC, Splitter:B:49:0x00df] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e7 A[Catch:{ IOException -> 0x00e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fb A[SYNTHETIC, Splitter:B:60:0x00fb] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0103 A[Catch:{ IOException -> 0x00ff }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(android.content.Context r9, java.lang.String r10, int r11, int r12, @androidx.annotation.NonNull com.tplink.base.util.speed.o r13) {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            f45419f = r0
            r0 = 0
            java.lang.ProcessBuilder r1 = new java.lang.ProcessBuilder     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.lang.String r2 = " "
            java.lang.String[] r2 = r10.split(r2)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.lang.ProcessBuilder r1 = r1.command(r2)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            r2 = 1
            java.lang.ProcessBuilder r1 = r1.redirectErrorStream(r2)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.lang.Process r1 = r1.start()     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            f45418e = r1     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.lang.Process r3 = f45418e     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.io.InputStream r3 = r3.getErrorStream()     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x00cb, all -> 0x00c8 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
            java.lang.Process r4 = f45418e     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
            java.io.InputStream r4 = r4.getInputStream()     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x00c4, all -> 0x00c0 }
        L_0x0044:
            com.tplink.base.util.speed.LanSpeedUtil$a r0 = f45417d     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            boolean r0 = r0.isCancelled()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x0050
            s()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            goto L_0x007d
        L_0x0050:
            boolean r0 = o()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x005c
            java.lang.String r10 = ""
            p(r9, r10, r13)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            goto L_0x007d
        L_0x005c:
            boolean r0 = r1.ready()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x0088
            java.lang.String r0 = r1.readLine()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x0088
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            f45419f = r3     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            java.lang.String r3 = r0.toLowerCase()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            java.lang.String r4 = "warning"
            boolean r3 = r3.contains(r4)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r3 != 0) goto L_0x0088
            p(r9, r0, r13)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
        L_0x007d:
            r1.close()     // Catch:{ IOException -> 0x0085 }
            r2.close()     // Catch:{ IOException -> 0x0085 }
            goto L_0x00f4
        L_0x0085:
            r9 = move-exception
            goto L_0x00eb
        L_0x0088:
            boolean r0 = r2.ready()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x0044
        L_0x008e:
            java.lang.String r0 = r2.readLine()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x0044
            com.tplink.base.util.speed.LanSpeedUtil$a r3 = f45417d     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            boolean r3 = r3.isCancelled()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r3 == 0) goto L_0x00a0
            s()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            goto L_0x0044
        L_0x00a0:
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            f45419f = r3     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r0
            r8 = r13
            q(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            boolean r3 = g(r0, r11)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r3 == 0) goto L_0x008e
            boolean r0 = l(r0)     // Catch:{ Exception -> 0x00be, all -> 0x00bc }
            if (r0 == 0) goto L_0x008e
            goto L_0x0044
        L_0x00bc:
            r9 = move-exception
            goto L_0x00c2
        L_0x00be:
            r10 = move-exception
            goto L_0x00c6
        L_0x00c0:
            r9 = move-exception
            r2 = r0
        L_0x00c2:
            r0 = r1
            goto L_0x00f9
        L_0x00c4:
            r10 = move-exception
            r2 = r0
        L_0x00c6:
            r0 = r1
            goto L_0x00cd
        L_0x00c8:
            r9 = move-exception
            r2 = r0
            goto L_0x00f9
        L_0x00cb:
            r10 = move-exception
            r2 = r0
        L_0x00cd:
            java.lang.String r11 = f45414a     // Catch:{ all -> 0x00f8 }
            java.lang.String r12 = r10.getMessage()     // Catch:{ all -> 0x00f8 }
            td.a.g(r11, r12)     // Catch:{ all -> 0x00f8 }
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x00f8 }
            p(r9, r10, r13)     // Catch:{ all -> 0x00f8 }
            if (r0 == 0) goto L_0x00e5
            r0.close()     // Catch:{ IOException -> 0x00e3 }
            goto L_0x00e5
        L_0x00e3:
            r9 = move-exception
            goto L_0x00eb
        L_0x00e5:
            if (r2 == 0) goto L_0x00f4
            r2.close()     // Catch:{ IOException -> 0x00e3 }
            goto L_0x00f4
        L_0x00eb:
            java.lang.String r10 = f45414a
            java.lang.String r9 = r9.getMessage()
            td.a.g(r10, r9)
        L_0x00f4:
            s()
            return
        L_0x00f8:
            r9 = move-exception
        L_0x00f9:
            if (r0 == 0) goto L_0x0101
            r0.close()     // Catch:{ IOException -> 0x00ff }
            goto L_0x0101
        L_0x00ff:
            r10 = move-exception
            goto L_0x0107
        L_0x0101:
            if (r2 == 0) goto L_0x0110
            r2.close()     // Catch:{ IOException -> 0x00ff }
            goto L_0x0110
        L_0x0107:
            java.lang.String r11 = f45414a
            java.lang.String r10 = r10.getMessage()
            td.a.g(r11, r10)
        L_0x0110:
            s()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.speed.LanSpeedUtil.d(android.content.Context, java.lang.String, int, int, com.tplink.base.util.speed.o):void");
    }

    private static String e(int i10, boolean z10, String str) {
        if (z10 && i10 > 1 && !str.contains("[SUM]")) {
            return null;
        }
        int indexOf = str.indexOf("Bytes");
        int indexOf2 = str.indexOf("bits/sec");
        if (indexOf == -1 || indexOf2 == -1) {
            return null;
        }
        return c0.o(str.substring(indexOf + 7, indexOf2).trim());
    }

    private static String f(String str) {
        return str.replace(" -R -c ", " -c ");
    }

    private static boolean g(String str, int i10) {
        String str2 = "0.0-" + i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0.00-");
        sb2.append(i10);
        return (str.contains(str2) || str.contains(sb2.toString())) && str.contains("Bytes") && str.contains("bits/sec");
    }

    private static boolean h(String str) {
        return str.toLowerCase().contains("connect failed") || str.toLowerCase().contains("connection refused");
    }

    private static boolean i(String str) {
        return str.contains(" -R ");
    }

    private static boolean j(String str) {
        return str.toLowerCase().contains("no such file or directory") || str.toLowerCase().contains("permission denied") || str.toLowerCase().contains("text file busy");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: java.nio.channels.FileChannel} */
    /* JADX WARNING: type inference failed for: r3v1, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARNING: type inference failed for: r3v12 */
    /* JADX WARNING: type inference failed for: r3v13 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x013c A[SYNTHETIC, Splitter:B:104:0x013c] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x014c A[SYNTHETIC, Splitter:B:109:0x014c] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00da A[SYNTHETIC, Splitter:B:72:0x00da] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00ea A[SYNTHETIC, Splitter:B:77:0x00ea] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00fa A[SYNTHETIC, Splitter:B:82:0x00fa] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x010a A[SYNTHETIC, Splitter:B:87:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x011c A[SYNTHETIC, Splitter:B:94:0x011c] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x012c A[SYNTHETIC, Splitter:B:99:0x012c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean k(android.content.Context r7, boolean r8) {
        /*
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "data/data/com.tplink.tool/iperf3"
            r0.<init>(r1)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x000f
            if (r8 == 0) goto L_0x00aa
        L_0x000f:
            r8 = 0
            r2 = 0
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch:{ Exception -> 0x00cb, all -> 0x00c6 }
            java.lang.String r3 = "iperf3"
            java.io.InputStream r7 = r7.open(r3)     // Catch:{ Exception -> 0x00cb, all -> 0x00c6 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00c3, all -> 0x00c0 }
            java.lang.String r4 = r0.getAbsolutePath()     // Catch:{ Exception -> 0x00c3, all -> 0x00c0 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x00c3, all -> 0x00c0 }
            java.nio.channels.FileChannel r3 = r3.getChannel()     // Catch:{ Exception -> 0x00c3, all -> 0x00c0 }
            java.nio.channels.FileLock r4 = r3.tryLock()     // Catch:{ Exception -> 0x00bd, all -> 0x00b9 }
            if (r4 != 0) goto L_0x005d
            if (r4 == 0) goto L_0x003e
            r4.release()     // Catch:{ IOException -> 0x0034 }
            goto L_0x003e
        L_0x0034:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x003e:
            r3.close()     // Catch:{ IOException -> 0x0042 }
            goto L_0x004c
        L_0x0042:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x004c:
            if (r7 == 0) goto L_0x005c
            r7.close()     // Catch:{ Exception -> 0x0052 }
            goto L_0x005c
        L_0x0052:
            r7 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r0, r7)
        L_0x005c:
            return r8
        L_0x005d:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            java.io.File r6 = new java.io.File     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            r6.<init>(r1)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            r5.<init>(r6)     // Catch:{ Exception -> 0x00b5, all -> 0x00b0 }
            b(r7, r5)     // Catch:{ Exception -> 0x00ae, all -> 0x00ac }
            c(r0)     // Catch:{ Exception -> 0x00ae, all -> 0x00ac }
            r4.release()     // Catch:{ Exception -> 0x00ae, all -> 0x00ac }
            r4.release()     // Catch:{ IOException -> 0x0074 }
            goto L_0x007e
        L_0x0074:
            r8 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r8 = r8.getMessage()
            td.a.g(r0, r8)
        L_0x007e:
            r3.close()     // Catch:{ IOException -> 0x0082 }
            goto L_0x008c
        L_0x0082:
            r8 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r8 = r8.getMessage()
            td.a.g(r0, r8)
        L_0x008c:
            if (r7 == 0) goto L_0x009c
            r7.close()     // Catch:{ Exception -> 0x0092 }
            goto L_0x009c
        L_0x0092:
            r7 = move-exception
            java.lang.String r8 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r8, r7)
        L_0x009c:
            r5.close()     // Catch:{ Exception -> 0x00a0 }
            goto L_0x00aa
        L_0x00a0:
            r7 = move-exception
            java.lang.String r8 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r8, r7)
        L_0x00aa:
            r7 = 1
            return r7
        L_0x00ac:
            r8 = move-exception
            goto L_0x00b2
        L_0x00ae:
            r0 = move-exception
            goto L_0x00b7
        L_0x00b0:
            r8 = move-exception
            r5 = r2
        L_0x00b2:
            r2 = r4
            goto L_0x011a
        L_0x00b5:
            r0 = move-exception
            r5 = r2
        L_0x00b7:
            r2 = r4
            goto L_0x00cf
        L_0x00b9:
            r8 = move-exception
            r5 = r2
            goto L_0x011a
        L_0x00bd:
            r0 = move-exception
            r5 = r2
            goto L_0x00cf
        L_0x00c0:
            r8 = move-exception
            r3 = r2
            goto L_0x00c9
        L_0x00c3:
            r0 = move-exception
            r3 = r2
            goto L_0x00ce
        L_0x00c6:
            r8 = move-exception
            r7 = r2
            r3 = r7
        L_0x00c9:
            r5 = r3
            goto L_0x011a
        L_0x00cb:
            r0 = move-exception
            r7 = r2
            r3 = r7
        L_0x00ce:
            r5 = r3
        L_0x00cf:
            java.lang.String r1 = f45414a     // Catch:{ all -> 0x0119 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0119 }
            td.a.g(r1, r0)     // Catch:{ all -> 0x0119 }
            if (r2 == 0) goto L_0x00e8
            r2.release()     // Catch:{ IOException -> 0x00de }
            goto L_0x00e8
        L_0x00de:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x00e8:
            if (r3 == 0) goto L_0x00f8
            r3.close()     // Catch:{ IOException -> 0x00ee }
            goto L_0x00f8
        L_0x00ee:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x00f8:
            if (r7 == 0) goto L_0x0108
            r7.close()     // Catch:{ Exception -> 0x00fe }
            goto L_0x0108
        L_0x00fe:
            r7 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r0, r7)
        L_0x0108:
            if (r5 == 0) goto L_0x0118
            r5.close()     // Catch:{ Exception -> 0x010e }
            goto L_0x0118
        L_0x010e:
            r7 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r0, r7)
        L_0x0118:
            return r8
        L_0x0119:
            r8 = move-exception
        L_0x011a:
            if (r2 == 0) goto L_0x012a
            r2.release()     // Catch:{ IOException -> 0x0120 }
            goto L_0x012a
        L_0x0120:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x012a:
            if (r3 == 0) goto L_0x013a
            r3.close()     // Catch:{ IOException -> 0x0130 }
            goto L_0x013a
        L_0x0130:
            r0 = move-exception
            java.lang.String r1 = f45414a
            java.lang.String r0 = r0.getMessage()
            td.a.g(r1, r0)
        L_0x013a:
            if (r7 == 0) goto L_0x014a
            r7.close()     // Catch:{ Exception -> 0x0140 }
            goto L_0x014a
        L_0x0140:
            r7 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r0, r7)
        L_0x014a:
            if (r5 == 0) goto L_0x015a
            r5.close()     // Catch:{ Exception -> 0x0150 }
            goto L_0x015a
        L_0x0150:
            r7 = move-exception
            java.lang.String r0 = f45414a
            java.lang.String r7 = r7.getMessage()
            td.a.g(r0, r7)
        L_0x015a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.speed.LanSpeedUtil.k(android.content.Context, boolean):boolean");
    }

    private static boolean l(String str) {
        return str.toLowerCase().contains("receiver");
    }

    private static boolean m(String str) {
        return str.toLowerCase().contains("sender");
    }

    private static boolean n(String str) {
        return str.toLowerCase().equals("stream closed") || str.toLowerCase().equals("read interrupted");
    }

    private static boolean o() {
        return System.currentTimeMillis() - f45419f > CoroutineLiveDataKt.f11872a;
    }

    private static void p(Context context, String str, @NonNull o oVar) {
        LanSpeedTestError lanSpeedTestError;
        if (!n(str)) {
            if (h(str)) {
                lanSpeedTestError = LanSpeedTestError.CONNECT_FAILED;
            } else if (j(str)) {
                k(context, true);
                lanSpeedTestError = LanSpeedTestError.IPERF_ERROR;
            } else {
                lanSpeedTestError = LanSpeedTestError.TIME_OUT;
            }
            oVar.onError(lanSpeedTestError.getValue());
            s();
        }
    }

    private static void q(Context context, String str, int i10, int i11, String str2, @NonNull o oVar) {
        String e10 = e(i11, !str.contains(f45420g), str2);
        if (!TextUtils.isEmpty(e10)) {
            if (i(str)) {
                if (!g(str2, i10)) {
                    oVar.a(Float.valueOf(e10).floatValue());
                } else if (l(str2)) {
                    d(context, f(str), i10, i11, oVar);
                }
            } else if (!g(str2, i10)) {
                oVar.b(Float.valueOf(e10).floatValue());
            } else if (m(str2)) {
                oVar.c();
                s();
            }
        }
    }

    public static void r(Context context, LanSpeedParams lanSpeedParams, @NonNull o oVar) {
        String str;
        if (k(context, false)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("data/data/com.tplink.tool/iperf3 -R -c ");
            sb2.append(lanSpeedParams.getServerAddress());
            sb2.append(" -i 1 -t ");
            sb2.append(lanSpeedParams.getDuration());
            if (lanSpeedParams.getProtocol().equals(Protocol.TCP)) {
                str = " -P " + lanSpeedParams.getThreadNum();
            } else {
                str = f45420g;
            }
            sb2.append(str);
            String sb3 = sb2.toString();
            a aVar = new a(context);
            f45417d = aVar;
            aVar.execute(new LanSpeedTaskParams[]{new LanSpeedTaskParams(sb3, lanSpeedParams.getDuration(), lanSpeedParams.getThreadNum(), oVar)});
            return;
        }
        k(context, true);
        String value = LanSpeedTestError.IPERF_ERROR.getValue();
        td.a.g(f45414a, value);
        oVar.onError(value);
    }

    public static void s() {
        Process process = f45418e;
        if (process != null) {
            process.destroy();
        }
        a aVar = f45417d;
        if (aVar != null) {
            aVar.cancel(true);
        }
    }
}
