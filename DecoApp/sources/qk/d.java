package qk;

import com.tplink.cloud.bean.ota.result.AppResourceInfo;
import com.tplink.tpresourceupdate.b;
import com.tplink.tpresourceupdate.resourceconfig.a;
import com.tplink.tpresourceupdate.utils.Md5Utils;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J$\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lqk/d;", "", "", "packageUpdatePath", "Lcom/tplink/cloud/bean/ota/result/AppResourceInfo;", "versionInfo", "e", "vInfo", "downloadZipPath", "", "startPos", "Lkotlin/d1;", "b", "", "versionInfoList", "Lqk/a;", "downloadCallback", "c", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "a", "Lcom/tplink/tpresourceupdate/resourceconfig/a;", "configManager", "Lcom/tplink/tpresourceupdate/eventreport/a;", "Lcom/tplink/tpresourceupdate/eventreport/a;", "eventReporter", "Lqk/a;", "mDownloadCallback", "Ljava/util/concurrent/ExecutorService;", "d", "Ljava/util/concurrent/ExecutorService;", "mExecutor", "<init>", "(Lcom/tplink/tpresourceupdate/resourceconfig/a;Lcom/tplink/tpresourceupdate/eventreport/a;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f87323a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.tplink.tpresourceupdate.eventreport.a f87324b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f87325c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ExecutorService f87326d;

    public d(@NotNull a aVar, @NotNull com.tplink.tpresourceupdate.eventreport.a aVar2) {
        f0.p(aVar, "configManager");
        f0.p(aVar2, "eventReporter");
        this.f87323a = aVar;
        this.f87324b = aVar2;
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(5);
        f0.o(newFixedThreadPool, "newFixedThreadPool(5)");
        this.f87326d = newFixedThreadPool;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x01fe A[Catch:{ all -> 0x0276 }] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x021b A[Catch:{ IOException -> 0x025b }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0220 A[Catch:{ IOException -> 0x025b }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x023a A[Catch:{ IOException -> 0x025b }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x024a A[Catch:{ IOException -> 0x025b }] */
    /* JADX WARNING: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b(com.tplink.cloud.bean.ota.result.AppResourceInfo r25, java.lang.String r26, long r27) {
        /*
            r24 = this;
            r1 = r24
            r2 = r27
            java.lang.String r4 = "Error closing IO resources."
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 0
            if (r0 <= 0) goto L_0x000f
            r6 = 1
            goto L_0x0010
        L_0x000f:
            r6 = r5
        L_0x0010:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            com.tplink.tpresourceupdate.resourceconfig.a r7 = r1.f87323a
            java.lang.String r8 = r25.getResourcePackageName()
            java.lang.String r14 = "vInfo.resourcePackageName"
            kotlin.jvm.internal.f0.o(r8, r14)
            java.lang.String r9 = r25.getMd5()
            java.lang.String r15 = "vInfo.md5"
            kotlin.jvm.internal.f0.o(r9, r15)
            r7.w(r8, r9)
            com.tplink.tpresourceupdate.eventreport.a r7 = r1.f87324b
            java.lang.String r8 = r25.getResourcePackageName()
            kotlin.jvm.internal.f0.o(r8, r14)
            r7.e(r8, r6)
            com.tplink.tpresourceupdate.utils.e$a r7 = com.tplink.tpresourceupdate.utils.e.f80154a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "downloadPackage startPos="
            r8.append(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r7.a(r8)
            java.io.RandomAccessFile r11 = new java.io.RandomAccessFile     // Catch:{ IOException -> 0x02d9 }
            java.lang.String r7 = "rwd"
            r8 = r26
            r11.<init>(r8, r7)     // Catch:{ IOException -> 0x02d9 }
            r7 = 0
            java.net.URL r8 = new java.net.URL     // Catch:{ all -> 0x01f1 }
            java.lang.String r9 = r25.getResourceUrl()     // Catch:{ all -> 0x01f1 }
            r8.<init>(r9)     // Catch:{ all -> 0x01f1 }
            java.net.URLConnection r8 = r8.openConnection()     // Catch:{ all -> 0x01f1 }
            if (r8 == 0) goto L_0x01e5
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch:{ all -> 0x01f1 }
            java.lang.String r9 = "Accept-Encoding"
            java.lang.String r10 = "identity"
            r8.setRequestProperty(r9, r10)     // Catch:{ all -> 0x01dd }
            if (r0 <= 0) goto L_0x0099
            java.lang.String r0 = "RANGE"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r9.<init>()     // Catch:{ all -> 0x008e }
            java.lang.String r10 = "bytes="
            r9.append(r10)     // Catch:{ all -> 0x008e }
            r9.append(r2)     // Catch:{ all -> 0x008e }
            r10 = 45
            r9.append(r10)     // Catch:{ all -> 0x008e }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x008e }
            r8.setRequestProperty(r0, r9)     // Catch:{ all -> 0x008e }
            goto L_0x0099
        L_0x008e:
            r0 = move-exception
            r9 = r0
            r3 = r4
            r2 = r5
            r4 = r2
            r5 = r6
            r16 = r7
            r6 = r8
            goto L_0x01fa
        L_0x0099:
            java.io.BufferedInputStream r9 = new java.io.BufferedInputStream     // Catch:{ all -> 0x01dd }
            java.io.InputStream r0 = r8.getInputStream()     // Catch:{ all -> 0x01dd }
            r9.<init>(r0)     // Catch:{ all -> 0x01dd }
            r11.seek(r2)     // Catch:{ all -> 0x01d3 }
            int r2 = r8.getContentLength()     // Catch:{ all -> 0x01d3 }
            r0 = 262144(0x40000, float:3.67342E-40)
            byte[] r3 = new byte[r0]     // Catch:{ all -> 0x01cc }
            r7 = 4
            byte[] r10 = new byte[r7]     // Catch:{ all -> 0x01cc }
            r12 = r5
        L_0x00b1:
            int r7 = r9.read(r3, r5, r0)     // Catch:{ all -> 0x01c4 }
            if (r7 < 0) goto L_0x0134
            long r16 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01c4 }
            r0 = 4
            if (r12 >= r0) goto L_0x00d0
        L_0x00be:
            if (r5 >= r7) goto L_0x00d0
            r19 = r4
            int r4 = r12 + r5
            if (r4 < r0) goto L_0x00c7
            goto L_0x00d2
        L_0x00c7:
            byte r20 = r3[r5]     // Catch:{ all -> 0x012a }
            r10[r4] = r20     // Catch:{ all -> 0x012a }
            int r5 = r5 + 1
            r4 = r19
            goto L_0x00be
        L_0x00d0:
            r19 = r4
        L_0x00d2:
            int r12 = r12 + r7
            r4 = 0
            r11.write(r3, r4, r7)     // Catch:{ all -> 0x012a }
            qk.a r5 = r1.f87325c     // Catch:{ all -> 0x012a }
            if (r5 == 0) goto L_0x00fd
            java.lang.String r0 = r25.getResourcePackageName()     // Catch:{ all -> 0x012a }
            kotlin.jvm.internal.f0.o(r0, r14)     // Catch:{ all -> 0x012a }
            qk.b r4 = new qk.b     // Catch:{ all -> 0x012a }
            r20 = r3
            java.lang.String r3 = r25.getResourcePackageName()     // Catch:{ all -> 0x012a }
            kotlin.jvm.internal.f0.o(r3, r14)     // Catch:{ all -> 0x012a }
            r28 = r10
            java.lang.String r10 = r25.getMd5()     // Catch:{ all -> 0x012a }
            kotlin.jvm.internal.f0.o(r10, r15)     // Catch:{ all -> 0x012a }
            r4.<init>(r3, r10, r2, r12)     // Catch:{ all -> 0x012a }
            r5.c(r0, r4)     // Catch:{ all -> 0x012a }
            goto L_0x0101
        L_0x00fd:
            r20 = r3
            r28 = r10
        L_0x0101:
            double r3 = (double) r7     // Catch:{ all -> 0x012a }
            long r21 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x012a }
            r23 = r6
            long r5 = r21 - r16
            double r5 = (double) r5
            double r3 = r3 / r5
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x011f }
            r13.add(r0)     // Catch:{ all -> 0x011f }
            r10 = r28
            r4 = r19
            r3 = r20
            r6 = r23
            r0 = 262144(0x40000, float:3.67342E-40)
            r5 = 0
            goto L_0x00b1
        L_0x011f:
            r0 = move-exception
            r6 = r8
            r16 = r9
            r4 = r12
            r3 = r19
            r5 = r23
            goto L_0x01db
        L_0x012a:
            r0 = move-exception
            r5 = r6
            r6 = r8
            r16 = r9
            r4 = r12
            r3 = r19
            goto L_0x01db
        L_0x0134:
            r19 = r4
            r23 = r6
            if (r2 != r12) goto L_0x019f
            r11.close()     // Catch:{ IOException -> 0x0180 }
            r9.close()     // Catch:{ IOException -> 0x0180 }
            r8.disconnect()     // Catch:{ IOException -> 0x0180 }
            qk.b r0 = new qk.b     // Catch:{ IOException -> 0x0180 }
            java.lang.String r3 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x0180 }
            kotlin.jvm.internal.f0.o(r3, r14)     // Catch:{ IOException -> 0x0180 }
            java.lang.String r4 = r25.getMd5()     // Catch:{ IOException -> 0x0180 }
            kotlin.jvm.internal.f0.o(r4, r15)     // Catch:{ IOException -> 0x0180 }
            r0.<init>(r3, r4, r2, r12)     // Catch:{ IOException -> 0x0180 }
            qk.a r2 = r1.f87325c     // Catch:{ IOException -> 0x0180 }
            if (r2 == 0) goto L_0x0164
            java.lang.String r3 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x0180 }
            kotlin.jvm.internal.f0.o(r3, r14)     // Catch:{ IOException -> 0x0180 }
            r2.b(r3, r0)     // Catch:{ IOException -> 0x0180 }
        L_0x0164:
            boolean r0 = r0.k()     // Catch:{ IOException -> 0x0180 }
            if (r0 == 0) goto L_0x025a
            com.tplink.tpresourceupdate.eventreport.a r0 = r1.f87324b     // Catch:{ IOException -> 0x0180 }
            java.lang.String r2 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x0180 }
            kotlin.jvm.internal.f0.o(r2, r14)     // Catch:{ IOException -> 0x0180 }
            double r3 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)     // Catch:{ IOException -> 0x0180 }
            r5 = r23
            r0.f(r2, r5, r3)     // Catch:{ IOException -> 0x017e }
            goto L_0x025a
        L_0x017e:
            r0 = move-exception
            goto L_0x0183
        L_0x0180:
            r0 = move-exception
            r5 = r23
        L_0x0183:
            qk.a r7 = r1.f87325c
            if (r7 == 0) goto L_0x0197
            java.lang.String r8 = r25.getResourcePackageName()
            kotlin.jvm.internal.f0.o(r8, r14)
            double r11 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)
            r9 = r0
            r10 = r5
            r7.a(r8, r9, r10, r11)
        L_0x0197:
            com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException r2 = new com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException
            r3 = r19
            r2.<init>(r3, r0)
            throw r2
        L_0x019f:
            r3 = r19
            r5 = r23
            com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException r0 = new com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException     // Catch:{ all -> 0x01c2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c2 }
            r4.<init>()     // Catch:{ all -> 0x01c2 }
            java.lang.String r6 = "Received "
            r4.append(r6)     // Catch:{ all -> 0x01c2 }
            r4.append(r12)     // Catch:{ all -> 0x01c2 }
            java.lang.String r6 = " bytes, expected "
            r4.append(r6)     // Catch:{ all -> 0x01c2 }
            r4.append(r2)     // Catch:{ all -> 0x01c2 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x01c2 }
            r0.<init>(r4)     // Catch:{ all -> 0x01c2 }
            throw r0     // Catch:{ all -> 0x01c2 }
        L_0x01c2:
            r0 = move-exception
            goto L_0x01c7
        L_0x01c4:
            r0 = move-exception
            r3 = r4
            r5 = r6
        L_0x01c7:
            r6 = r8
            r16 = r9
            r4 = r12
            goto L_0x01db
        L_0x01cc:
            r0 = move-exception
            r3 = r4
            r5 = r6
            r6 = r8
            r16 = r9
            goto L_0x01da
        L_0x01d3:
            r0 = move-exception
            r3 = r4
            r5 = r6
            r6 = r8
            r16 = r9
            r2 = 0
        L_0x01da:
            r4 = 0
        L_0x01db:
            r9 = r0
            goto L_0x01fa
        L_0x01dd:
            r0 = move-exception
            r3 = r4
            r5 = r6
            r9 = r0
            r16 = r7
            r6 = r8
            goto L_0x01f8
        L_0x01e5:
            r3 = r4
            r5 = r6
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ all -> 0x01ef }
            java.lang.String r2 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            r0.<init>(r2)     // Catch:{ all -> 0x01ef }
            throw r0     // Catch:{ all -> 0x01ef }
        L_0x01ef:
            r0 = move-exception
            goto L_0x01f4
        L_0x01f1:
            r0 = move-exception
            r3 = r4
            r5 = r6
        L_0x01f4:
            r9 = r0
            r6 = r7
            r16 = r6
        L_0x01f8:
            r2 = 0
            r4 = 0
        L_0x01fa:
            qk.a r7 = r1.f87325c     // Catch:{ all -> 0x0276 }
            if (r7 == 0) goto L_0x0214
            java.lang.String r8 = r25.getResourcePackageName()     // Catch:{ all -> 0x0276 }
            kotlin.jvm.internal.f0.o(r8, r14)     // Catch:{ all -> 0x0276 }
            double r17 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)     // Catch:{ all -> 0x0276 }
            r10 = r5
            r19 = r11
            r11 = r17
            r7.a(r8, r9, r10, r11)     // Catch:{ all -> 0x0212 }
            goto L_0x0216
        L_0x0212:
            r0 = move-exception
            goto L_0x0279
        L_0x0214:
            r19 = r11
        L_0x0216:
            r19.close()     // Catch:{ IOException -> 0x025b }
            if (r16 == 0) goto L_0x021e
            r16.close()     // Catch:{ IOException -> 0x025b }
        L_0x021e:
            if (r6 == 0) goto L_0x0223
            r6.disconnect()     // Catch:{ IOException -> 0x025b }
        L_0x0223:
            qk.b r0 = new qk.b     // Catch:{ IOException -> 0x025b }
            java.lang.String r6 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x025b }
            kotlin.jvm.internal.f0.o(r6, r14)     // Catch:{ IOException -> 0x025b }
            java.lang.String r7 = r25.getMd5()     // Catch:{ IOException -> 0x025b }
            kotlin.jvm.internal.f0.o(r7, r15)     // Catch:{ IOException -> 0x025b }
            r0.<init>(r6, r7, r2, r4)     // Catch:{ IOException -> 0x025b }
            qk.a r2 = r1.f87325c     // Catch:{ IOException -> 0x025b }
            if (r2 == 0) goto L_0x0244
            java.lang.String r4 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x025b }
            kotlin.jvm.internal.f0.o(r4, r14)     // Catch:{ IOException -> 0x025b }
            r2.b(r4, r0)     // Catch:{ IOException -> 0x025b }
        L_0x0244:
            boolean r0 = r0.k()     // Catch:{ IOException -> 0x025b }
            if (r0 == 0) goto L_0x025a
            com.tplink.tpresourceupdate.eventreport.a r0 = r1.f87324b     // Catch:{ IOException -> 0x025b }
            java.lang.String r2 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x025b }
            kotlin.jvm.internal.f0.o(r2, r14)     // Catch:{ IOException -> 0x025b }
            double r6 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)     // Catch:{ IOException -> 0x025b }
            r0.f(r2, r5, r6)     // Catch:{ IOException -> 0x025b }
        L_0x025a:
            return
        L_0x025b:
            r0 = move-exception
            qk.a r7 = r1.f87325c
            if (r7 == 0) goto L_0x0270
            java.lang.String r8 = r25.getResourcePackageName()
            kotlin.jvm.internal.f0.o(r8, r14)
            double r11 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)
            r9 = r0
            r10 = r5
            r7.a(r8, r9, r10, r11)
        L_0x0270:
            com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException r2 = new com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException
            r2.<init>(r3, r0)
            throw r2
        L_0x0276:
            r0 = move-exception
            r19 = r11
        L_0x0279:
            r19.close()     // Catch:{ IOException -> 0x02be }
            if (r16 == 0) goto L_0x0281
            r16.close()     // Catch:{ IOException -> 0x02be }
        L_0x0281:
            if (r6 == 0) goto L_0x0286
            r6.disconnect()     // Catch:{ IOException -> 0x02be }
        L_0x0286:
            qk.b r6 = new qk.b     // Catch:{ IOException -> 0x02be }
            java.lang.String r7 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x02be }
            kotlin.jvm.internal.f0.o(r7, r14)     // Catch:{ IOException -> 0x02be }
            java.lang.String r8 = r25.getMd5()     // Catch:{ IOException -> 0x02be }
            kotlin.jvm.internal.f0.o(r8, r15)     // Catch:{ IOException -> 0x02be }
            r6.<init>(r7, r8, r2, r4)     // Catch:{ IOException -> 0x02be }
            qk.a r2 = r1.f87325c     // Catch:{ IOException -> 0x02be }
            if (r2 == 0) goto L_0x02a7
            java.lang.String r4 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x02be }
            kotlin.jvm.internal.f0.o(r4, r14)     // Catch:{ IOException -> 0x02be }
            r2.b(r4, r6)     // Catch:{ IOException -> 0x02be }
        L_0x02a7:
            boolean r2 = r6.k()     // Catch:{ IOException -> 0x02be }
            if (r2 == 0) goto L_0x02bd
            com.tplink.tpresourceupdate.eventreport.a r2 = r1.f87324b     // Catch:{ IOException -> 0x02be }
            java.lang.String r4 = r25.getResourcePackageName()     // Catch:{ IOException -> 0x02be }
            kotlin.jvm.internal.f0.o(r4, r14)     // Catch:{ IOException -> 0x02be }
            double r6 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)     // Catch:{ IOException -> 0x02be }
            r2.f(r4, r5, r6)     // Catch:{ IOException -> 0x02be }
        L_0x02bd:
            throw r0
        L_0x02be:
            r0 = move-exception
            qk.a r7 = r1.f87325c
            if (r7 == 0) goto L_0x02d3
            java.lang.String r8 = r25.getResourcePackageName()
            kotlin.jvm.internal.f0.o(r8, r14)
            double r11 = kotlin.collections.CollectionsKt___CollectionsKt.F1(r13)
            r9 = r0
            r10 = r5
            r7.a(r8, r9, r10, r11)
        L_0x02d3:
            com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException r2 = new com.tplink.tpresourceupdate.packagedownload.PackageUpdateUnknownException
            r2.<init>(r3, r0)
            throw r2
        L_0x02d9:
            r0 = move-exception
            r5 = r6
            r9 = r0
            qk.a r7 = r1.f87325c
            if (r7 == 0) goto L_0x02ed
            java.lang.String r8 = r25.getResourcePackageName()
            kotlin.jvm.internal.f0.o(r8, r14)
            r11 = 0
            r10 = r5
            r7.a(r8, r9, r10, r11)
        L_0x02ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qk.d.b(com.tplink.cloud.bean.ota.result.AppResourceInfo, java.lang.String, long):void");
    }

    /* access modifiers changed from: private */
    public static final void d(d dVar, AppResourceInfo appResourceInfo, String str, Ref.LongRef longRef) {
        f0.p(dVar, "this$0");
        f0.p(appResourceInfo, "$versionInfo");
        f0.p(str, "$downloadZipPath");
        f0.p(longRef, "$startSeekPos");
        dVar.b(appResourceInfo, str, longRef.element);
    }

    private final String e(String str, AppResourceInfo appResourceInfo) {
        com.tplink.tpresourceupdate.utils.d dVar = com.tplink.tpresourceupdate.utils.d.f80153a;
        File file = new File(dVar.d(dVar.d(str, appResourceInfo.getResourcePackageName()), appResourceInfo.getMd5()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return dVar.d(file.getAbsolutePath(), b.f79968e);
    }

    public final void c(@NotNull String str, @NotNull List<? extends AppResourceInfo> list, @NotNull a aVar) {
        f0.p(str, "packageUpdatePath");
        f0.p(list, "versionInfoList");
        f0.p(aVar, "downloadCallback");
        this.f87325c = aVar;
        for (AppResourceInfo appResourceInfo : list) {
            Ref.LongRef longRef = new Ref.LongRef();
            String e10 = e(str, appResourceInfo);
            File file = new File(e10);
            if (file.exists()) {
                Md5Utils md5Utils = Md5Utils.f80150a;
                String md5 = appResourceInfo.getMd5();
                f0.o(md5, "versionInfo.md5");
                if (md5Utils.b(file, md5)) {
                    a aVar2 = this.f87325c;
                    if (aVar2 != null) {
                        String resourcePackageName = appResourceInfo.getResourcePackageName();
                        f0.o(resourcePackageName, "versionInfo.resourcePackageName");
                        String resourcePackageName2 = appResourceInfo.getResourcePackageName();
                        f0.o(resourcePackageName2, "versionInfo.resourcePackageName");
                        String md52 = appResourceInfo.getMd5();
                        f0.o(md52, "versionInfo.md5");
                        Integer size = appResourceInfo.getSize();
                        f0.o(size, "versionInfo.size");
                        int intValue = size.intValue();
                        Integer size2 = appResourceInfo.getSize();
                        f0.o(size2, "versionInfo.size");
                        aVar2.b(resourcePackageName, new b(resourcePackageName2, md52, intValue, size2.intValue()));
                        return;
                    }
                    return;
                }
                long length = file.length();
                a aVar3 = this.f87323a;
                String resourcePackageName3 = appResourceInfo.getResourcePackageName();
                f0.o(resourcePackageName3, "versionInfo.resourcePackageName");
                String md53 = appResourceInfo.getMd5();
                f0.o(md53, "versionInfo.md5");
                int s10 = aVar3.s(resourcePackageName3, md53);
                boolean z10 = false;
                if (1 <= length && length < ((long) s10)) {
                    z10 = true;
                }
                if (z10) {
                    longRef.element = length;
                } else {
                    file.delete();
                }
            }
            this.f87326d.execute(new c(this, appResourceInfo, e10, longRef));
        }
    }
}
