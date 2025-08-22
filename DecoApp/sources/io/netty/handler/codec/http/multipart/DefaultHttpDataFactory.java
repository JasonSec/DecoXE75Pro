package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpRequest;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DefaultHttpDataFactory implements HttpDataFactory {
    public static final long MAXSIZE = -1;
    public static final long MINSIZE = 16384;
    private String baseDir;
    private Charset charset;
    private final boolean checkSize;
    private boolean deleteOnExit;
    private long maxSize;
    private long minSize;
    private final Map<HttpRequest, List<HttpData>> requestFileDeleteMap;
    private final boolean useDisk;

    public DefaultHttpDataFactory() {
        this.maxSize = -1;
        this.charset = HttpConstants.DEFAULT_CHARSET;
        this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
        this.useDisk = false;
        this.checkSize = true;
        this.minSize = 16384;
    }

    public DefaultHttpDataFactory(long j10) {
        this.maxSize = -1;
        this.charset = HttpConstants.DEFAULT_CHARSET;
        this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
        this.useDisk = false;
        this.checkSize = true;
        this.minSize = j10;
    }

    public DefaultHttpDataFactory(long j10, Charset charset2) {
        this(j10);
        this.charset = charset2;
    }

    public DefaultHttpDataFactory(Charset charset2) {
        this();
        this.charset = charset2;
    }

    public DefaultHttpDataFactory(boolean z10) {
        this.maxSize = -1;
        this.charset = HttpConstants.DEFAULT_CHARSET;
        this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
        this.useDisk = z10;
        this.checkSize = false;
    }

    public DefaultHttpDataFactory(boolean z10, Charset charset2) {
        this(z10);
        this.charset = charset2;
    }

    private static void checkHttpDataSize(HttpData httpData) {
        try {
            httpData.checkSize(httpData.length());
        } catch (IOException unused) {
            throw new IllegalArgumentException("Attribute bigger than maxSize allowed");
        }
    }

    private List<HttpData> getList(HttpRequest httpRequest) {
        List<HttpData> list = this.requestFileDeleteMap.get(httpRequest);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.requestFileDeleteMap.put(httpRequest, arrayList);
        return arrayList;
    }

    public void cleanAllHttpData() {
        Iterator<Map.Entry<HttpRequest, List<HttpData>>> it2 = this.requestFileDeleteMap.entrySet().iterator();
        while (it2.hasNext()) {
            for (HttpData release : (List) it2.next().getValue()) {
                release.release();
            }
            it2.remove();
        }
    }

    public void cleanAllHttpDatas() {
        cleanAllHttpData();
    }

    public void cleanRequestHttpData(HttpRequest httpRequest) {
        List<HttpData> remove = this.requestFileDeleteMap.remove(httpRequest);
        if (remove != null) {
            for (HttpData release : remove) {
                release.release();
            }
        }
    }

    public void cleanRequestHttpDatas(HttpRequest httpRequest) {
        cleanRequestHttpData(httpRequest);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [io.netty.handler.codec.http.multipart.DiskAttribute] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest r9, java.lang.String r10) {
        /*
            r8 = this;
            boolean r0 = r8.useDisk
            if (r0 == 0) goto L_0x001c
            io.netty.handler.codec.http.multipart.DiskAttribute r0 = new io.netty.handler.codec.http.multipart.DiskAttribute
            java.nio.charset.Charset r1 = r8.charset
            java.lang.String r2 = r8.baseDir
            boolean r3 = r8.deleteOnExit
            r0.<init>((java.lang.String) r10, (java.nio.charset.Charset) r1, (java.lang.String) r2, (boolean) r3)
        L_0x000f:
            long r1 = r8.maxSize
            r0.setMaxSize(r1)
            java.util.List r9 = r8.getList(r9)
            r9.add(r0)
            return r0
        L_0x001c:
            boolean r0 = r8.checkSize
            if (r0 == 0) goto L_0x0030
            io.netty.handler.codec.http.multipart.MixedAttribute r0 = new io.netty.handler.codec.http.multipart.MixedAttribute
            long r3 = r8.minSize
            java.nio.charset.Charset r5 = r8.charset
            java.lang.String r6 = r8.baseDir
            boolean r7 = r8.deleteOnExit
            r1 = r0
            r2 = r10
            r1.<init>(r2, r3, r5, r6, r7)
            goto L_0x000f
        L_0x0030:
            io.netty.handler.codec.http.multipart.MemoryAttribute r9 = new io.netty.handler.codec.http.multipart.MemoryAttribute
            r9.<init>(r10)
            long r0 = r8.maxSize
            r9.setMaxSize(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.createAttribute(io.netty.handler.codec.http.HttpRequest, java.lang.String):io.netty.handler.codec.http.multipart.Attribute");
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [io.netty.handler.codec.http.multipart.Attribute, io.netty.handler.codec.http.multipart.HttpData, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [io.netty.handler.codec.http.multipart.MixedAttribute] */
    /* JADX WARNING: type inference failed for: r1v3, types: [io.netty.handler.codec.http.multipart.DiskAttribute] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest r11, java.lang.String r12, long r13) {
        /*
            r10 = this;
            boolean r0 = r10.useDisk
            if (r0 == 0) goto L_0x001f
            io.netty.handler.codec.http.multipart.DiskAttribute r0 = new io.netty.handler.codec.http.multipart.DiskAttribute
            java.nio.charset.Charset r5 = r10.charset
            java.lang.String r6 = r10.baseDir
            boolean r7 = r10.deleteOnExit
            r1 = r0
            r2 = r12
            r3 = r13
            r1.<init>((java.lang.String) r2, (long) r3, (java.nio.charset.Charset) r5, (java.lang.String) r6, (boolean) r7)
        L_0x0012:
            long r12 = r10.maxSize
            r0.setMaxSize(r12)
            java.util.List r11 = r10.getList(r11)
            r11.add(r0)
            return r0
        L_0x001f:
            boolean r0 = r10.checkSize
            if (r0 == 0) goto L_0x0034
            io.netty.handler.codec.http.multipart.MixedAttribute r0 = new io.netty.handler.codec.http.multipart.MixedAttribute
            long r5 = r10.minSize
            java.nio.charset.Charset r7 = r10.charset
            java.lang.String r8 = r10.baseDir
            boolean r9 = r10.deleteOnExit
            r1 = r0
            r2 = r12
            r3 = r13
            r1.<init>((java.lang.String) r2, (long) r3, (long) r5, (java.nio.charset.Charset) r7, (java.lang.String) r8, (boolean) r9)
            goto L_0x0012
        L_0x0034:
            io.netty.handler.codec.http.multipart.MemoryAttribute r11 = new io.netty.handler.codec.http.multipart.MemoryAttribute
            r11.<init>((java.lang.String) r12, (long) r13)
            long r12 = r10.maxSize
            r11.setMaxSize(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.createAttribute(io.netty.handler.codec.http.HttpRequest, java.lang.String, long):io.netty.handler.codec.http.multipart.Attribute");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: io.netty.handler.codec.http.multipart.MixedAttribute} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: io.netty.handler.codec.http.multipart.DiskAttribute} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: io.netty.handler.codec.http.multipart.DiskAttribute} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: io.netty.handler.codec.http.multipart.MixedAttribute} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: io.netty.handler.codec.http.multipart.MixedAttribute} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: io.netty.handler.codec.http.multipart.DiskAttribute} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest r12, java.lang.String r13, java.lang.String r14) {
        /*
            r11 = this;
            boolean r0 = r11.useDisk
            if (r0 == 0) goto L_0x0034
            io.netty.handler.codec.http.multipart.DiskAttribute r0 = new io.netty.handler.codec.http.multipart.DiskAttribute     // Catch:{ IOException -> 0x0018 }
            java.nio.charset.Charset r4 = r11.charset     // Catch:{ IOException -> 0x0018 }
            java.lang.String r5 = r11.baseDir     // Catch:{ IOException -> 0x0018 }
            boolean r6 = r11.deleteOnExit     // Catch:{ IOException -> 0x0018 }
            r1 = r0
            r2 = r13
            r3 = r14
            r1.<init>((java.lang.String) r2, (java.lang.String) r3, (java.nio.charset.Charset) r4, (java.lang.String) r5, (boolean) r6)     // Catch:{ IOException -> 0x0018 }
            long r1 = r11.maxSize     // Catch:{ IOException -> 0x0018 }
            r0.setMaxSize(r1)     // Catch:{ IOException -> 0x0018 }
            goto L_0x0029
        L_0x0018:
            io.netty.handler.codec.http.multipart.MixedAttribute r0 = new io.netty.handler.codec.http.multipart.MixedAttribute
            long r6 = r11.minSize
            java.nio.charset.Charset r8 = r11.charset
            java.lang.String r9 = r11.baseDir
            boolean r10 = r11.deleteOnExit
            r3 = r0
            r4 = r13
            r5 = r14
            r3.<init>((java.lang.String) r4, (java.lang.String) r5, (long) r6, (java.nio.charset.Charset) r8, (java.lang.String) r9, (boolean) r10)
            goto L_0x0048
        L_0x0029:
            checkHttpDataSize(r0)
            java.util.List r12 = r11.getList(r12)
            r12.add(r0)
            return r0
        L_0x0034:
            boolean r0 = r11.checkSize
            if (r0 == 0) goto L_0x004e
            io.netty.handler.codec.http.multipart.MixedAttribute r0 = new io.netty.handler.codec.http.multipart.MixedAttribute
            long r4 = r11.minSize
            java.nio.charset.Charset r6 = r11.charset
            java.lang.String r7 = r11.baseDir
            boolean r8 = r11.deleteOnExit
            r1 = r0
            r2 = r13
            r3 = r14
            r1.<init>((java.lang.String) r2, (java.lang.String) r3, (long) r4, (java.nio.charset.Charset) r6, (java.lang.String) r7, (boolean) r8)
        L_0x0048:
            long r13 = r11.maxSize
            r0.setMaxSize(r13)
            goto L_0x0029
        L_0x004e:
            io.netty.handler.codec.http.multipart.MemoryAttribute r12 = new io.netty.handler.codec.http.multipart.MemoryAttribute     // Catch:{ IOException -> 0x005e }
            java.nio.charset.Charset r0 = r11.charset     // Catch:{ IOException -> 0x005e }
            r12.<init>((java.lang.String) r13, (java.lang.String) r14, (java.nio.charset.Charset) r0)     // Catch:{ IOException -> 0x005e }
            long r13 = r11.maxSize     // Catch:{ IOException -> 0x005e }
            r12.setMaxSize(r13)     // Catch:{ IOException -> 0x005e }
            checkHttpDataSize(r12)     // Catch:{ IOException -> 0x005e }
            return r12
        L_0x005e:
            r12 = move-exception
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            r13.<init>(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.createAttribute(io.netty.handler.codec.http.HttpRequest, java.lang.String, java.lang.String):io.netty.handler.codec.http.multipart.Attribute");
    }

    public FileUpload createFileUpload(HttpRequest httpRequest, String str, String str2, String str3, String str4, Charset charset2, long j10) {
        if (this.useDisk) {
            DiskFileUpload diskFileUpload = new DiskFileUpload(str, str2, str3, str4, charset2, j10, this.baseDir, this.deleteOnExit);
            diskFileUpload.setMaxSize(this.maxSize);
            checkHttpDataSize(diskFileUpload);
            getList(httpRequest).add(diskFileUpload);
            return diskFileUpload;
        } else if (this.checkSize) {
            MixedFileUpload mixedFileUpload = new MixedFileUpload(str, str2, str3, str4, charset2, j10, this.minSize, this.baseDir, this.deleteOnExit);
            mixedFileUpload.setMaxSize(this.maxSize);
            checkHttpDataSize(mixedFileUpload);
            getList(httpRequest).add(mixedFileUpload);
            return mixedFileUpload;
        } else {
            MemoryFileUpload memoryFileUpload = new MemoryFileUpload(str, str2, str3, str4, charset2, j10);
            memoryFileUpload.setMaxSize(this.maxSize);
            checkHttpDataSize(memoryFileUpload);
            return memoryFileUpload;
        }
    }

    public void removeHttpDataFromClean(HttpRequest httpRequest, InterfaceHttpData interfaceHttpData) {
        List list;
        if ((interfaceHttpData instanceof HttpData) && (list = this.requestFileDeleteMap.get(httpRequest)) != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((HttpData) it2.next()) == interfaceHttpData) {
                    it2.remove();
                    if (list.isEmpty()) {
                        this.requestFileDeleteMap.remove(httpRequest);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void setBaseDir(String str) {
        this.baseDir = str;
    }

    public void setDeleteOnExit(boolean z10) {
        this.deleteOnExit = z10;
    }

    public void setMaxLimit(long j10) {
        this.maxSize = j10;
    }
}
