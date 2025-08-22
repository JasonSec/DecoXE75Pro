package com.jcraft.jsch;

import com.jcraft.jsch.Channel;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.more.wan.b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.util.Hashtable;
import java.util.Vector;

public class ChannelSftp extends ChannelSession {
    public static final int APPEND = 2;
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 32768;
    private static final int LOCAL_WINDOW_SIZE_MAX = 2097152;
    private static final int MAX_MSG_LENGTH = 262144;
    public static final int OVERWRITE = 0;
    public static final int RESUME = 1;
    private static final int SSH_FILEXFER_ATTR_ACMODTIME = 8;
    private static final int SSH_FILEXFER_ATTR_EXTENDED = Integer.MIN_VALUE;
    private static final int SSH_FILEXFER_ATTR_PERMISSIONS = 4;
    private static final int SSH_FILEXFER_ATTR_SIZE = 1;
    private static final int SSH_FILEXFER_ATTR_UIDGID = 2;
    private static final int SSH_FXF_APPEND = 4;
    private static final int SSH_FXF_CREAT = 8;
    private static final int SSH_FXF_EXCL = 32;
    private static final int SSH_FXF_READ = 1;
    private static final int SSH_FXF_TRUNC = 16;
    private static final int SSH_FXF_WRITE = 2;
    private static final byte SSH_FXP_ATTRS = 105;
    private static final byte SSH_FXP_CLOSE = 4;
    private static final byte SSH_FXP_DATA = 103;
    private static final byte SSH_FXP_EXTENDED = -56;
    private static final byte SSH_FXP_EXTENDED_REPLY = -55;
    private static final byte SSH_FXP_FSETSTAT = 10;
    private static final byte SSH_FXP_FSTAT = 8;
    private static final byte SSH_FXP_HANDLE = 102;
    private static final byte SSH_FXP_INIT = 1;
    private static final byte SSH_FXP_LSTAT = 7;
    private static final byte SSH_FXP_MKDIR = 14;
    private static final byte SSH_FXP_NAME = 104;
    private static final byte SSH_FXP_OPEN = 3;
    private static final byte SSH_FXP_OPENDIR = 11;
    private static final byte SSH_FXP_READ = 5;
    private static final byte SSH_FXP_READDIR = 12;
    private static final byte SSH_FXP_READLINK = 19;
    private static final byte SSH_FXP_REALPATH = 16;
    private static final byte SSH_FXP_REMOVE = 13;
    private static final byte SSH_FXP_RENAME = 18;
    private static final byte SSH_FXP_RMDIR = 15;
    private static final byte SSH_FXP_SETSTAT = 9;
    private static final byte SSH_FXP_STAT = 17;
    private static final byte SSH_FXP_STATUS = 101;
    private static final byte SSH_FXP_SYMLINK = 20;
    private static final byte SSH_FXP_VERSION = 2;
    private static final byte SSH_FXP_WRITE = 6;
    public static final int SSH_FX_BAD_MESSAGE = 5;
    public static final int SSH_FX_CONNECTION_LOST = 7;
    public static final int SSH_FX_EOF = 1;
    public static final int SSH_FX_FAILURE = 4;
    public static final int SSH_FX_NO_CONNECTION = 6;
    public static final int SSH_FX_NO_SUCH_FILE = 2;
    public static final int SSH_FX_OK = 0;
    public static final int SSH_FX_OP_UNSUPPORTED = 8;
    public static final int SSH_FX_PERMISSION_DENIED = 3;
    private static final String UTF8 = "UTF-8";
    private static final String file_separator = File.separator;
    private static final char file_separatorc;
    private static boolean fs_is_bs;
    private int[] ackid = new int[1];
    /* access modifiers changed from: private */
    public Buffer buf;
    private int client_version = 3;
    private String cwd;
    private boolean extension_hardlink = false;
    private boolean extension_posix_rename = false;
    private boolean extension_statvfs = false;
    private Hashtable extensions = null;
    private String fEncoding = "UTF-8";
    private boolean fEncoding_is_utf8 = true;
    private String home;
    private boolean interactive = false;
    /* access modifiers changed from: private */
    public InputStream io_in = null;
    private String lcwd;
    private Buffer obuf;
    private Packet opacket;
    private Packet packet;
    /* access modifiers changed from: private */
    public RequestQueue rq = new RequestQueue(16);
    /* access modifiers changed from: private */
    public int seq = 1;
    /* access modifiers changed from: private */
    public int server_version = 3;
    private String version = String.valueOf(3);

    class Header {
        int length;
        int rid;
        int type;

        Header() {
        }
    }

    public class LsEntry implements Comparable {
        private SftpATTRS attrs;
        private String filename;
        private String longname;

        LsEntry(String str, String str2, SftpATTRS sftpATTRS) {
            setFilename(str);
            setLongname(str2);
            setAttrs(sftpATTRS);
        }

        public int compareTo(Object obj) throws ClassCastException {
            if (obj instanceof LsEntry) {
                return this.filename.compareTo(((LsEntry) obj).getFilename());
            }
            throw new ClassCastException("a decendent of LsEntry must be given.");
        }

        public SftpATTRS getAttrs() {
            return this.attrs;
        }

        public String getFilename() {
            return this.filename;
        }

        public String getLongname() {
            return this.longname;
        }

        /* access modifiers changed from: package-private */
        public void setAttrs(SftpATTRS sftpATTRS) {
            this.attrs = sftpATTRS;
        }

        /* access modifiers changed from: package-private */
        public void setFilename(String str) {
            this.filename = str;
        }

        /* access modifiers changed from: package-private */
        public void setLongname(String str) {
            this.longname = str;
        }

        public String toString() {
            return this.longname;
        }
    }

    public interface LsEntrySelector {
        public static final int BREAK = 1;
        public static final int CONTINUE = 0;

        int select(LsEntry lsEntry);
    }

    private class RequestQueue {
        int count;
        int head;
        Request[] rrq = null;

        class OutOfOrderException extends Exception {
            long offset;

            OutOfOrderException(long j10) {
                this.offset = j10;
            }
        }

        class Request {

            /* renamed from: id  reason: collision with root package name */
            int f27587id;
            long length;
            long offset;

            Request() {
            }
        }

        RequestQueue(int i10) {
            this.rrq = new Request[i10];
            int i11 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i11 < requestArr.length) {
                    requestArr[i11] = new Request();
                    i11++;
                } else {
                    init();
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void add(int i10, long j10, int i11) {
            int i12 = this.count;
            if (i12 == 0) {
                this.head = 0;
            }
            int i13 = this.head + i12;
            Request[] requestArr = this.rrq;
            if (i13 >= requestArr.length) {
                i13 -= requestArr.length;
            }
            Request request = requestArr[i13];
            request.f27587id = i10;
            request.offset = j10;
            request.length = (long) i11;
            this.count = i12 + 1;
        }

        /* access modifiers changed from: package-private */
        public void cancel(Header header, Buffer buffer) throws IOException {
            int i10 = this.count;
            for (int i11 = 0; i11 < i10; i11++) {
                header = ChannelSftp.this.header(buffer, header);
                int i12 = header.length;
                int i13 = 0;
                while (true) {
                    Request[] requestArr = this.rrq;
                    if (i13 >= requestArr.length) {
                        break;
                    }
                    Request request = requestArr[i13];
                    if (request.f27587id == header.rid) {
                        request.f27587id = 0;
                        break;
                    }
                    i13++;
                }
                ChannelSftp.this.skip((long) i12);
            }
            init();
        }

        /* access modifiers changed from: package-private */
        public int count() {
            return this.count;
        }

        /* access modifiers changed from: package-private */
        public Request get(int i10) throws OutOfOrderException, SftpException {
            boolean z10 = true;
            this.count--;
            int i11 = this.head;
            int i12 = i11 + 1;
            this.head = i12;
            Request[] requestArr = this.rrq;
            if (i12 == requestArr.length) {
                this.head = 0;
            }
            Request request = requestArr[i11];
            if (request.f27587id != i10) {
                long offset = getOffset();
                int i13 = 0;
                while (true) {
                    Request[] requestArr2 = this.rrq;
                    if (i13 >= requestArr2.length) {
                        z10 = false;
                        break;
                    }
                    Request request2 = requestArr2[i13];
                    if (request2.f27587id == i10) {
                        request2.f27587id = 0;
                        break;
                    }
                    i13++;
                }
                if (z10) {
                    throw new OutOfOrderException(offset);
                }
                throw new SftpException(4, "RequestQueue: unknown request id " + i10);
            }
            request.f27587id = 0;
            return request;
        }

        /* access modifiers changed from: package-private */
        public long getOffset() {
            long j10 = Long.MAX_VALUE;
            int i10 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i10 >= requestArr.length) {
                    return j10;
                }
                Request request = requestArr[i10];
                if (request.f27587id != 0) {
                    long j11 = request.offset;
                    if (j10 > j11) {
                        j10 = j11;
                    }
                }
                i10++;
            }
        }

        /* access modifiers changed from: package-private */
        public void init() {
            this.count = 0;
            this.head = 0;
        }

        /* access modifiers changed from: package-private */
        public int size() {
            return this.rrq.length;
        }
    }

    static {
        char c10 = File.separatorChar;
        file_separatorc = c10;
        fs_is_bs = ((byte) c10) == 92;
    }

    public ChannelSftp() {
        setLocalWindowSizeMax(2097152);
        setLocalWindowSize(2097152);
        setLocalPacketSize(32768);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b4, code lost:
        r13 = r22;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void _get(java.lang.String r21, java.io.OutputStream r22, com.jcraft.jsch.SftpProgressMonitor r23, int r24, long r25) throws com.jcraft.jsch.SftpException {
        /*
            r20 = this;
            r7 = r20
            r8 = r23
            java.lang.String r9 = ""
            java.lang.String r0 = r7.fEncoding
            r1 = r21
            byte[] r0 = com.jcraft.jsch.Util.str2byte(r1, r0)
            r10 = 4
            r7.sendOPENR(r0)     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$Header r0 = new com.jcraft.jsch.ChannelSftp$Header     // Catch:{ Exception -> 0x0187 }
            r0.<init>()     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$Header r0 = r7.header(r1, r0)     // Catch:{ Exception -> 0x0187 }
            int r1 = r0.length     // Catch:{ Exception -> 0x0187 }
            int r2 = r0.type     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r3 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r7.fill(r3, r1)     // Catch:{ Exception -> 0x0187 }
            r11 = 101(0x65, float:1.42E-43)
            if (r2 == r11) goto L_0x0035
            r1 = 102(0x66, float:1.43E-43)
            if (r2 != r1) goto L_0x002f
            goto L_0x0035
        L_0x002f:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0187 }
            r0.<init>(r10, r9)     // Catch:{ Exception -> 0x0187 }
            throw r0     // Catch:{ Exception -> 0x0187 }
        L_0x0035:
            if (r2 != r11) goto L_0x0042
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r2 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r7.throwStatusError(r2, r1)     // Catch:{ Exception -> 0x0187 }
        L_0x0042:
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            byte[] r12 = r1.getString()     // Catch:{ Exception -> 0x0187 }
            r13 = 1
            r1 = 0
            r3 = r24
            if (r3 != r13) goto L_0x0051
            long r1 = r25 + r1
        L_0x0051:
            com.jcraft.jsch.ChannelSftp$RequestQueue r3 = r7.rq     // Catch:{ Exception -> 0x0187 }
            r3.init()     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r3 = r7.buf     // Catch:{ Exception -> 0x0187 }
            byte[] r3 = r3.buffer     // Catch:{ Exception -> 0x0187 }
            int r3 = r3.length     // Catch:{ Exception -> 0x0187 }
            int r3 = r3 + -13
            int r4 = r7.server_version     // Catch:{ Exception -> 0x0187 }
            if (r4 != 0) goto L_0x0063
            r3 = 1024(0x400, float:1.435E-42)
        L_0x0063:
            r14 = r1
            r6 = r3
            r5 = r13
        L_0x0066:
            com.jcraft.jsch.ChannelSftp$RequestQueue r1 = r7.rq     // Catch:{ Exception -> 0x0187 }
            int r1 = r1.count()     // Catch:{ Exception -> 0x0187 }
            if (r1 >= r5) goto L_0x0086
            com.jcraft.jsch.ChannelSftp$RequestQueue r3 = r7.rq     // Catch:{ Exception -> 0x0187 }
            r1 = r20
            r2 = r12
            r16 = r3
            r3 = r14
            r17 = r5
            r5 = r6
            r10 = r6
            r6 = r16
            r1.sendREAD(r2, r3, r5, r6)     // Catch:{ Exception -> 0x0187 }
            long r1 = (long) r10     // Catch:{ Exception -> 0x0187 }
            long r14 = r14 + r1
            r6 = r10
            r5 = r17
            r10 = 4
            goto L_0x0066
        L_0x0086:
            r17 = r5
            r10 = r6
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$Header r6 = r7.header(r1, r0)     // Catch:{ Exception -> 0x0187 }
            int r0 = r6.length     // Catch:{ Exception -> 0x0187 }
            int r1 = r6.type     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$RequestQueue r2 = r7.rq     // Catch:{ OutOfOrderException -> 0x0166 }
            int r3 = r6.rid     // Catch:{ OutOfOrderException -> 0x0166 }
            com.jcraft.jsch.ChannelSftp$RequestQueue$Request r5 = r2.get(r3)     // Catch:{ OutOfOrderException -> 0x0166 }
            if (r1 != r11) goto L_0x00b0
            com.jcraft.jsch.Buffer r2 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r7.fill(r2, r0)     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r2 = r7.buf     // Catch:{ Exception -> 0x0187 }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x0187 }
            if (r2 != r13) goto L_0x00ab
            goto L_0x00b4
        L_0x00ab:
            com.jcraft.jsch.Buffer r3 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r7.throwStatusError(r3, r2)     // Catch:{ Exception -> 0x0187 }
        L_0x00b0:
            r2 = 103(0x67, float:1.44E-43)
            if (r1 == r2) goto L_0x00b7
        L_0x00b4:
            r13 = r22
            goto L_0x0103
        L_0x00b7:
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r1.rewind()     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            byte[] r1 = r1.buffer     // Catch:{ Exception -> 0x0187 }
            r2 = 0
            r3 = 4
            r7.fill(r1, r2, r3)     // Catch:{ Exception -> 0x0187 }
            int r0 = r0 + -4
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x0187 }
            int r0 = r0 - r1
            r3 = r1
        L_0x00cf:
            if (r3 <= 0) goto L_0x011c
            com.jcraft.jsch.Buffer r4 = r7.buf     // Catch:{ Exception -> 0x0187 }
            byte[] r4 = r4.buffer     // Catch:{ Exception -> 0x0187 }
            int r11 = r4.length     // Catch:{ Exception -> 0x0187 }
            if (r3 <= r11) goto L_0x00da
            int r11 = r4.length     // Catch:{ Exception -> 0x0187 }
            goto L_0x00db
        L_0x00da:
            r11 = r3
        L_0x00db:
            java.io.InputStream r13 = r7.io_in     // Catch:{ Exception -> 0x0187 }
            int r4 = r13.read(r4, r2, r11)     // Catch:{ Exception -> 0x0187 }
            if (r4 >= 0) goto L_0x00e4
            goto L_0x00b4
        L_0x00e4:
            com.jcraft.jsch.Buffer r11 = r7.buf     // Catch:{ Exception -> 0x0187 }
            byte[] r11 = r11.buffer     // Catch:{ Exception -> 0x0187 }
            r13 = r22
            r13.write(r11, r2, r4)     // Catch:{ Exception -> 0x0187 }
            r24 = r10
            long r10 = (long) r4     // Catch:{ Exception -> 0x0187 }
            int r3 = r3 - r4
            if (r8 == 0) goto L_0x0116
            boolean r4 = r8.count(r10)     // Catch:{ Exception -> 0x0187 }
            if (r4 != 0) goto L_0x0116
            long r1 = (long) r3     // Catch:{ Exception -> 0x0187 }
            r7.skip(r1)     // Catch:{ Exception -> 0x0187 }
            if (r0 <= 0) goto L_0x0103
            long r0 = (long) r0     // Catch:{ Exception -> 0x0187 }
            r7.skip(r0)     // Catch:{ Exception -> 0x0187 }
        L_0x0103:
            r22.flush()     // Catch:{ Exception -> 0x0187 }
            if (r8 == 0) goto L_0x010b
            r23.end()     // Catch:{ Exception -> 0x0187 }
        L_0x010b:
            com.jcraft.jsch.ChannelSftp$RequestQueue r0 = r7.rq     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r1 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r0.cancel(r6, r1)     // Catch:{ Exception -> 0x0187 }
            r7._sendCLOSE(r12, r6)     // Catch:{ Exception -> 0x0187 }
            return
        L_0x0116:
            r10 = r24
            r11 = 101(0x65, float:1.42E-43)
            r13 = 1
            goto L_0x00cf
        L_0x011c:
            r13 = r22
            r24 = r10
            if (r0 <= 0) goto L_0x0126
            long r2 = (long) r0     // Catch:{ Exception -> 0x0187 }
            r7.skip(r2)     // Catch:{ Exception -> 0x0187 }
        L_0x0126:
            long r0 = (long) r1     // Catch:{ Exception -> 0x0187 }
            long r2 = r5.length     // Catch:{ Exception -> 0x0187 }
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0153
            com.jcraft.jsch.ChannelSftp$RequestQueue r2 = r7.rq     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r3 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r2.cancel(r6, r3)     // Catch:{ Exception -> 0x0187 }
            long r2 = r5.offset     // Catch:{ Exception -> 0x0187 }
            long r3 = r2 + r0
            long r10 = r5.length     // Catch:{ Exception -> 0x0187 }
            long r10 = r10 - r0
            int r0 = (int) r10     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$RequestQueue r10 = r7.rq     // Catch:{ Exception -> 0x0187 }
            r1 = r20
            r2 = r12
            r11 = r5
            r5 = r0
            r14 = r6
            r6 = r10
            r1.sendREAD(r2, r3, r5, r6)     // Catch:{ Exception -> 0x0187 }
            long r0 = r11.offset     // Catch:{ Exception -> 0x0187 }
            long r2 = r11.length     // Catch:{ Exception -> 0x0187 }
            long r0 = r0 + r2
            r18 = r0
            r1 = r14
            r14 = r18
            goto L_0x0154
        L_0x0153:
            r1 = r6
        L_0x0154:
            com.jcraft.jsch.ChannelSftp$RequestQueue r0 = r7.rq     // Catch:{ Exception -> 0x0187 }
            int r0 = r0.size()     // Catch:{ Exception -> 0x0187 }
            r2 = r17
            if (r2 >= r0) goto L_0x0161
            int r5 = r2 + 1
            goto L_0x0162
        L_0x0161:
            r5 = r2
        L_0x0162:
            r6 = r24
            r0 = r1
            goto L_0x0181
        L_0x0166:
            r0 = move-exception
            r13 = r22
            r1 = r6
            r24 = r10
            r2 = r17
            long r14 = r0.offset     // Catch:{ Exception -> 0x0187 }
            int r0 = r1.length     // Catch:{ Exception -> 0x0187 }
            long r3 = (long) r0     // Catch:{ Exception -> 0x0187 }
            r7.skip(r3)     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.ChannelSftp$RequestQueue r0 = r7.rq     // Catch:{ Exception -> 0x0187 }
            com.jcraft.jsch.Buffer r3 = r7.buf     // Catch:{ Exception -> 0x0187 }
            r0.cancel(r1, r3)     // Catch:{ Exception -> 0x0187 }
            r6 = r24
            r0 = r1
            r5 = r2
        L_0x0181:
            r10 = 4
            r11 = 101(0x65, float:1.42E-43)
            r13 = 1
            goto L_0x0066
        L_0x0187:
            r0 = move-exception
            boolean r1 = r0 instanceof com.jcraft.jsch.SftpException
            if (r1 != 0) goto L_0x0193
            com.jcraft.jsch.SftpException r1 = new com.jcraft.jsch.SftpException
            r2 = 4
            r1.<init>(r2, r9, r0)
            throw r1
        L_0x0193:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp._get(java.lang.String, java.io.OutputStream, com.jcraft.jsch.SftpProgressMonitor, int, long):void");
    }

    private SftpATTRS _lstat(String str) throws SftpException {
        try {
            sendLSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i11 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    private byte[] _realpath(String str) throws SftpException, IOException, Exception {
        sendREALPATH(Util.str2byte(str, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i10 = header.length;
        int i11 = header.type;
        fill(this.buf, i10);
        if (i11 == 101 || i11 == 104) {
            if (i11 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            int i12 = this.buf.getInt();
            byte[] bArr = null;
            while (true) {
                int i13 = i12 - 1;
                if (i12 <= 0) {
                    return bArr;
                }
                bArr = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
                i12 = i13;
            }
        } else {
            throw new SftpException(4, "");
        }
    }

    /* access modifiers changed from: private */
    public boolean _sendCLOSE(byte[] bArr, Header header) throws Exception {
        sendCLOSE(bArr);
        return checkStatus((int[]) null, header);
    }

    private void _setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            sendSETSTAT(Util.str2byte(str, this.fEncoding), sftpATTRS);
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 == 101) {
                int i12 = this.buf.getInt();
                if (i12 != 0) {
                    throwStatusError(this.buf, i12);
                    return;
                }
                return;
            }
            throw new SftpException(4, "");
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    private SftpATTRS _stat(String str) throws SftpException {
        return _stat(Util.str2byte(str, this.fEncoding));
    }

    private SftpATTRS _stat(byte[] bArr) throws SftpException {
        try {
            sendSTAT(bArr);
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i11 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    private SftpStatVFS _statVFS(String str) throws SftpException {
        return _statVFS(Util.str2byte(str, this.fEncoding));
    }

    private SftpStatVFS _statVFS(byte[] bArr) throws SftpException {
        if (this.extension_statvfs) {
            try {
                sendSTATVFS(bArr);
                Header header = header(this.buf, new Header());
                int i10 = header.length;
                int i11 = header.type;
                fill(this.buf, i10);
                if (i11 == 201) {
                    return SftpStatVFS.getStatVFS(this.buf);
                }
                if (i11 == 101) {
                    throwStatusError(this.buf, this.buf.getInt());
                }
                throw new SftpException(4, "");
            } catch (Exception e10) {
                if (!(e10 instanceof SftpException)) {
                    throw new SftpException(4, "", e10);
                }
                throw ((SftpException) e10);
            }
        } else {
            throw new SftpException(8, "statvfs@openssh.com is not supported");
        }
    }

    /* access modifiers changed from: private */
    public boolean checkStatus(int[] iArr, Header header) throws IOException, SftpException {
        Header header2 = header(this.buf, header);
        int i10 = header2.length;
        int i11 = header2.type;
        if (iArr != null) {
            iArr[0] = header2.rid;
        }
        fill(this.buf, i10);
        if (i11 == 101) {
            int i12 = this.buf.getInt();
            if (i12 == 0) {
                return true;
            }
            throwStatusError(this.buf, i12);
            return true;
        }
        throw new SftpException(4, "");
    }

    /* access modifiers changed from: private */
    public int fill(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = i10;
        while (i11 > 0) {
            int read = this.io_in.read(bArr, i12, i11);
            if (read > 0) {
                i12 += read;
                i11 -= read;
            } else {
                throw new IOException("inputstream is closed");
            }
        }
        return i12 - i10;
    }

    /* access modifiers changed from: private */
    public void fill(Buffer buffer, int i10) throws IOException {
        buffer.reset();
        fill(buffer.buffer, 0, i10);
        buffer.skip(i10);
    }

    private String getCwd() throws SftpException {
        if (this.cwd == null) {
            this.cwd = getHome();
        }
        return this.cwd;
    }

    private Vector glob_local(String str) throws Exception {
        byte[] bArr;
        Vector vector = new Vector();
        byte[] str2byte = Util.str2byte(str, "UTF-8");
        int length = str2byte.length - 1;
        while (length >= 0) {
            byte b10 = str2byte[length];
            if (b10 == 42 || b10 == 63) {
                if (fs_is_bs || length <= 0 || str2byte[length - 1] != 92 || length - 1 <= 0 || str2byte[length - 1] != 92) {
                    break;
                }
                length--;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        while (length >= 0) {
            byte b11 = str2byte[length];
            if (b11 == file_separatorc || (fs_is_bs && b11 == 47)) {
                break;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        if (length == 0) {
            bArr = new byte[]{(byte) file_separatorc};
        } else {
            bArr = new byte[length];
            System.arraycopy(str2byte, 0, bArr, 0, length);
        }
        int length2 = (str2byte.length - length) - 1;
        byte[] bArr2 = new byte[length2];
        System.arraycopy(str2byte, length + 1, bArr2, 0, length2);
        try {
            String[] list = new File(Util.byte2str(bArr, "UTF-8")).list();
            String str2 = Util.byte2str(bArr) + file_separator;
            for (int i10 = 0; i10 < list.length; i10++) {
                if (Util.glob(bArr2, Util.str2byte(list[i10], "UTF-8"))) {
                    vector.addElement(str2 + list[i10]);
                }
            }
        } catch (Exception unused) {
        }
        return vector;
    }

    private Vector glob_remote(String str) throws Exception {
        byte[] bArr;
        String str2;
        String str3;
        String str4 = str;
        Vector vector = new Vector();
        int lastIndexOf = str4.lastIndexOf(47);
        if (lastIndexOf < 0) {
            str3 = Util.unquote(str);
        } else {
            int i10 = 0;
            String substring = str4.substring(0, lastIndexOf == 0 ? 1 : lastIndexOf);
            String substring2 = str4.substring(lastIndexOf + 1);
            String unquote = Util.unquote(substring);
            byte[][] bArr2 = new byte[1][];
            if (!isPattern(substring2, bArr2)) {
                if (!unquote.equals(b.K)) {
                    unquote = unquote + b.K;
                }
                str3 = unquote + Util.unquote(substring2);
            } else {
                byte[] bArr3 = bArr2[0];
                sendOPENDIR(Util.str2byte(unquote, this.fEncoding));
                Header header = header(this.buf, new Header());
                int i11 = header.length;
                int i12 = header.type;
                fill(this.buf, i11);
                int i13 = 4;
                int i14 = 101;
                if (i12 == 101 || i12 == 102) {
                    if (i12 == 101) {
                        throwStatusError(this.buf, this.buf.getInt());
                    }
                    byte[] string = this.buf.getString();
                    String str5 = null;
                    while (true) {
                        sendREADDIR(string);
                        header = header(this.buf, header);
                        int i15 = header.length;
                        int i16 = header.type;
                        if (i16 != i14 && i16 != 104) {
                            throw new SftpException(i13, "");
                        } else if (i16 == i14) {
                            fill(this.buf, i15);
                            if (_sendCLOSE(string, header)) {
                                return vector;
                            }
                            return null;
                        } else {
                            this.buf.rewind();
                            fill(this.buf.buffer, i10, i13);
                            int i17 = i15 - 4;
                            this.buf.reset();
                            for (int i18 = this.buf.getInt(); i18 > 0; i18--) {
                                if (i17 > 0) {
                                    this.buf.shift();
                                    Buffer buffer = this.buf;
                                    byte[] bArr4 = buffer.buffer;
                                    int length = bArr4.length;
                                    int i19 = buffer.index;
                                    int read = this.io_in.read(bArr4, i19, length > i19 + i17 ? i17 : bArr4.length - i19);
                                    if (read <= 0) {
                                        break;
                                    }
                                    this.buf.index += read;
                                    i17 -= read;
                                }
                                byte[] string2 = this.buf.getString();
                                if (this.server_version <= 3) {
                                    this.buf.getString();
                                }
                                SftpATTRS.getATTR(this.buf);
                                if (!this.fEncoding_is_utf8) {
                                    str2 = Util.byte2str(string2, this.fEncoding);
                                    bArr = Util.str2byte(str2, "UTF-8");
                                } else {
                                    bArr = string2;
                                    str2 = null;
                                }
                                if (Util.glob(bArr3, bArr)) {
                                    if (str2 == null) {
                                        str2 = Util.byte2str(string2, this.fEncoding);
                                    }
                                    if (str5 == null) {
                                        if (!unquote.endsWith(b.K)) {
                                            str5 = unquote + b.K;
                                        } else {
                                            str5 = unquote;
                                        }
                                    }
                                    vector.addElement(str5 + str2);
                                }
                            }
                            i10 = 0;
                            i13 = 4;
                            i14 = 101;
                        }
                    }
                } else {
                    throw new SftpException(4, "");
                }
            }
        }
        vector.addElement(str3);
        return vector;
    }

    /* access modifiers changed from: private */
    public Header header(Buffer buffer, Header header) throws IOException {
        buffer.rewind();
        fill(buffer.buffer, 0, 9);
        header.length = buffer.getInt() - 5;
        header.type = buffer.getByte() & 255;
        header.rid = buffer.getInt();
        return header;
    }

    private static boolean isLocalAbsolutePath(String str) {
        return new File(str).isAbsolute();
    }

    private boolean isPattern(String str) {
        return isPattern(str, (byte[][]) null);
    }

    private boolean isPattern(String str, byte[][] bArr) {
        byte[] str2byte = Util.str2byte(str, "UTF-8");
        if (bArr != null) {
            bArr[0] = str2byte;
        }
        return isPattern(str2byte);
    }

    private boolean isPattern(byte[] bArr) {
        int i10;
        int length = bArr.length;
        int i11 = 0;
        while (i11 < length) {
            byte b10 = bArr[i11];
            if (b10 == 42 || b10 == 63) {
                return true;
            }
            if (b10 == 92 && (i10 = i11 + 1) < length) {
                i11 = i10;
            }
            i11++;
        }
        return false;
    }

    private boolean isRemoteDir(String str) {
        try {
            sendSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 != 105) {
                return false;
            }
            return SftpATTRS.getATTR(this.buf).isDir();
        } catch (Exception unused) {
            return false;
        }
    }

    private String isUnique(String str) throws SftpException, Exception {
        Vector glob_remote = glob_remote(str);
        if (glob_remote.size() == 1) {
            return (String) glob_remote.elementAt(0);
        }
        throw new SftpException(4, str + " is not unique: " + glob_remote.toString());
    }

    private String localAbsolutePath(String str) {
        StringBuilder sb2;
        if (isLocalAbsolutePath(str)) {
            return str;
        }
        String str2 = this.lcwd;
        String str3 = file_separator;
        if (str2.endsWith(str3)) {
            sb2 = new StringBuilder();
            str3 = this.lcwd;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.lcwd);
        }
        sb2.append(str3);
        sb2.append(str);
        return sb2.toString();
    }

    private void putHEAD(byte b10, int i10) throws Exception {
        putHEAD(this.buf, b10, i10);
    }

    private void putHEAD(Buffer buffer, byte b10, int i10) throws Exception {
        buffer.putByte((byte) 94);
        buffer.putInt(this.recipient);
        buffer.putInt(i10 + 4);
        buffer.putInt(i10);
        buffer.putByte(b10);
    }

    private void read(byte[] bArr, int i10, int i11) throws IOException, SftpException {
        while (i11 > 0) {
            int read = this.io_in.read(bArr, i10, i11);
            if (read > 0) {
                i10 += read;
                i11 -= read;
            } else {
                throw new SftpException(4, "");
            }
        }
    }

    private String remoteAbsolutePath(String str) throws SftpException {
        if (str.charAt(0) == '/') {
            return str;
        }
        String cwd2 = getCwd();
        if (cwd2.endsWith(b.K)) {
            return cwd2 + str;
        }
        return cwd2 + b.K + str;
    }

    private void sendCLOSE(byte[] bArr) throws Exception {
        sendPacketPath((byte) 4, bArr);
    }

    private void sendFSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 8, bArr);
    }

    private void sendHARDLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 0, bArr, bArr2, "hardlink@openssh.com");
    }

    private void sendINIT() throws Exception {
        this.packet.reset();
        putHEAD((byte) 1, 5);
        this.buf.putInt(3);
        getSession().write(this.packet, this, 9);
    }

    private void sendLSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 7, bArr);
    }

    private void sendMKDIR(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD((byte) 14, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4));
        Buffer buffer = this.buf;
        int i10 = this.seq;
        this.seq = i10 + 1;
        buffer.putInt(i10);
        this.buf.putString(bArr);
        Buffer buffer2 = this.buf;
        if (sftpATTRS != null) {
            sftpATTRS.dump(buffer2);
        } else {
            buffer2.putInt(0);
        }
        getSession().write(this.packet, this, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4) + 4);
    }

    private void sendOPEN(byte[] bArr, int i10) throws Exception {
        this.packet.reset();
        putHEAD((byte) 3, bArr.length + 17);
        Buffer buffer = this.buf;
        int i11 = this.seq;
        this.seq = i11 + 1;
        buffer.putInt(i11);
        this.buf.putString(bArr);
        this.buf.putInt(i10);
        this.buf.putInt(0);
        getSession().write(this.packet, this, bArr.length + 17 + 4);
    }

    private void sendOPENA(byte[] bArr) throws Exception {
        sendOPEN(bArr, 10);
    }

    private void sendOPENDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 11, bArr);
    }

    private void sendOPENR(byte[] bArr) throws Exception {
        sendOPEN(bArr, 1);
    }

    private void sendOPENW(byte[] bArr) throws Exception {
        sendOPEN(bArr, 26);
    }

    private void sendPacketPath(byte b10, byte[] bArr) throws Exception {
        sendPacketPath(b10, bArr, (String) null);
    }

    private void sendPacketPath(byte b10, byte[] bArr, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 9;
        if (str == null) {
            putHEAD(b10, length);
            Buffer buffer = this.buf;
            int i10 = this.seq;
            this.seq = i10 + 1;
            buffer.putInt(i10);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i11 = this.seq;
            this.seq = i11 + 1;
            buffer2.putInt(i11);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        getSession().write(this.packet, this, length + 4);
    }

    private void sendPacketPath(byte b10, byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath(b10, bArr, bArr2, (String) null);
    }

    private void sendPacketPath(byte b10, byte[] bArr, byte[] bArr2, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 13 + bArr2.length;
        if (str == null) {
            putHEAD(b10, length);
            Buffer buffer = this.buf;
            int i10 = this.seq;
            this.seq = i10 + 1;
            buffer.putInt(i10);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i11 = this.seq;
            this.seq = i11 + 1;
            buffer2.putInt(i11);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        this.buf.putString(bArr2);
        getSession().write(this.packet, this, length + 4);
    }

    private void sendREAD(byte[] bArr, long j10, int i10) throws Exception {
        sendREAD(bArr, j10, i10, (RequestQueue) null);
    }

    /* access modifiers changed from: private */
    public void sendREAD(byte[] bArr, long j10, int i10, RequestQueue requestQueue) throws Exception {
        this.packet.reset();
        putHEAD((byte) 5, bArr.length + 21);
        Buffer buffer = this.buf;
        int i11 = this.seq;
        this.seq = i11 + 1;
        buffer.putInt(i11);
        this.buf.putString(bArr);
        this.buf.putLong(j10);
        this.buf.putInt(i10);
        getSession().write(this.packet, this, bArr.length + 21 + 4);
        if (requestQueue != null) {
            requestQueue.add(this.seq - 1, j10, i10);
        }
    }

    private void sendREADDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 12, bArr);
    }

    private void sendREADLINK(byte[] bArr) throws Exception {
        sendPacketPath((byte) 19, bArr);
    }

    private void sendREALPATH(byte[] bArr) throws Exception {
        sendPacketPath((byte) 16, bArr);
    }

    private void sendREMOVE(byte[] bArr) throws Exception {
        sendPacketPath((byte) 13, bArr);
    }

    private void sendRENAME(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 18, bArr, bArr2, this.extension_posix_rename ? "posix-rename@openssh.com" : null);
    }

    private void sendRMDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 15, bArr);
    }

    private void sendSETSTAT(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD((byte) 9, bArr.length + 9 + sftpATTRS.length());
        Buffer buffer = this.buf;
        int i10 = this.seq;
        this.seq = i10 + 1;
        buffer.putInt(i10);
        this.buf.putString(bArr);
        sftpATTRS.dump(this.buf);
        getSession().write(this.packet, this, bArr.length + 9 + sftpATTRS.length() + 4);
    }

    private void sendSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 17, bArr);
    }

    private void sendSTATVFS(byte[] bArr) throws Exception {
        sendPacketPath((byte) 0, bArr, "statvfs@openssh.com");
    }

    private void sendSYMLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 20, bArr, bArr2);
    }

    /* access modifiers changed from: private */
    public int sendWRITE(byte[] bArr, long j10, byte[] bArr2, int i10, int i11) throws Exception {
        this.opacket.reset();
        Buffer buffer = this.obuf;
        byte[] bArr3 = buffer.buffer;
        int length = bArr3.length;
        int i12 = buffer.index;
        if (length < i12 + 13 + 21 + bArr.length + i11 + 128) {
            i11 = bArr3.length - ((((i12 + 13) + 21) + bArr.length) + 128);
        }
        putHEAD(buffer, (byte) 6, bArr.length + 21 + i11);
        Buffer buffer2 = this.obuf;
        int i13 = this.seq;
        this.seq = i13 + 1;
        buffer2.putInt(i13);
        this.obuf.putString(bArr);
        this.obuf.putLong(j10);
        Buffer buffer3 = this.obuf;
        if (buffer3.buffer != bArr2) {
            buffer3.putString(bArr2, i10, i11);
        } else {
            buffer3.putInt(i11);
            this.obuf.skip(i11);
        }
        getSession().write(this.opacket, this, bArr.length + 21 + i11 + 4);
        return i11;
    }

    private void setCwd(String str) {
        this.cwd = str;
    }

    /* access modifiers changed from: private */
    public void skip(long j10) throws IOException {
        while (j10 > 0) {
            long skip = this.io_in.skip(j10);
            if (skip > 0) {
                j10 -= skip;
            } else {
                return;
            }
        }
    }

    private void throwStatusError(Buffer buffer, int i10) throws SftpException {
        if (this.server_version < 3 || buffer.getLength() < 4) {
            throw new SftpException(i10, "Failure");
        }
        throw new SftpException(i10, Util.byte2str(buffer.getString(), "UTF-8"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038 A[Catch:{ Exception -> 0x01be }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0039 A[Catch:{ Exception -> 0x01be }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void _put(java.io.InputStream r23, java.lang.String r24, com.jcraft.jsch.SftpProgressMonitor r25, int r26) throws com.jcraft.jsch.SftpException {
        /*
            r22 = this;
            r8 = r22
            r0 = r23
            r1 = r24
            r9 = r25
            r2 = r26
            r10 = 4
            java.io.InputStream r3 = r8.io_in     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.Channel$MyPipedInputStream r3 = (com.jcraft.jsch.Channel.MyPipedInputStream) r3     // Catch:{ Exception -> 0x01be }
            r3.updateReadSide()     // Catch:{ Exception -> 0x01be }
            java.lang.String r3 = r8.fEncoding     // Catch:{ Exception -> 0x01be }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r1, r3)     // Catch:{ Exception -> 0x01be }
            r4 = 2
            r5 = 0
            r11 = 1
            if (r2 == r11) goto L_0x0020
            if (r2 != r4) goto L_0x0029
        L_0x0020:
            com.jcraft.jsch.SftpATTRS r7 = r8._stat((byte[]) r3)     // Catch:{ Exception -> 0x0029 }
            long r12 = r7.getSize()     // Catch:{ Exception -> 0x0029 }
            goto L_0x002a
        L_0x0029:
            r12 = r5
        L_0x002a:
            if (r2 != r11) goto L_0x0050
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x0050
            long r14 = r0.skip(r12)     // Catch:{ Exception -> 0x01be }
            int r7 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r7 < 0) goto L_0x0039
            goto L_0x0050
        L_0x0039:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01be }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01be }
            r2.<init>()     // Catch:{ Exception -> 0x01be }
            java.lang.String r3 = "failed to resume for "
            r2.append(r3)     // Catch:{ Exception -> 0x01be }
            r2.append(r1)     // Catch:{ Exception -> 0x01be }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x01be }
            r0.<init>(r10, r1)     // Catch:{ Exception -> 0x01be }
            throw r0     // Catch:{ Exception -> 0x01be }
        L_0x0050:
            if (r2 != 0) goto L_0x0056
            r8.sendOPENW(r3)     // Catch:{ Exception -> 0x01be }
            goto L_0x0059
        L_0x0056:
            r8.sendOPENA(r3)     // Catch:{ Exception -> 0x01be }
        L_0x0059:
            com.jcraft.jsch.ChannelSftp$Header r1 = new com.jcraft.jsch.ChannelSftp$Header     // Catch:{ Exception -> 0x01be }
            r1.<init>()     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.Buffer r3 = r8.buf     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.ChannelSftp$Header r14 = r8.header(r3, r1)     // Catch:{ Exception -> 0x01be }
            int r1 = r14.length     // Catch:{ Exception -> 0x01be }
            int r3 = r14.type     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.Buffer r7 = r8.buf     // Catch:{ Exception -> 0x01be }
            r8.fill(r7, r1)     // Catch:{ Exception -> 0x01be }
            r1 = 101(0x65, float:1.42E-43)
            if (r3 == r1) goto L_0x008d
            r7 = 102(0x66, float:1.43E-43)
            if (r3 != r7) goto L_0x0076
            goto L_0x008d
        L_0x0076:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01be }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01be }
            r1.<init>()     // Catch:{ Exception -> 0x01be }
            java.lang.String r2 = "invalid type="
            r1.append(r2)     // Catch:{ Exception -> 0x01be }
            r1.append(r3)     // Catch:{ Exception -> 0x01be }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x01be }
            r0.<init>(r10, r1)     // Catch:{ Exception -> 0x01be }
            throw r0     // Catch:{ Exception -> 0x01be }
        L_0x008d:
            if (r3 != r1) goto L_0x009a
            com.jcraft.jsch.Buffer r1 = r8.buf     // Catch:{ Exception -> 0x01be }
            int r1 = r1.getInt()     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.Buffer r3 = r8.buf     // Catch:{ Exception -> 0x01be }
            r8.throwStatusError(r3, r1)     // Catch:{ Exception -> 0x01be }
        L_0x009a:
            com.jcraft.jsch.Buffer r1 = r8.buf     // Catch:{ Exception -> 0x01be }
            byte[] r15 = r1.getString()     // Catch:{ Exception -> 0x01be }
            if (r2 == r11) goto L_0x00a4
            if (r2 != r4) goto L_0x00a5
        L_0x00a4:
            long r5 = r5 + r12
        L_0x00a5:
            int r12 = r8.seq     // Catch:{ Exception -> 0x01be }
            com.jcraft.jsch.Buffer r1 = r8.obuf     // Catch:{ Exception -> 0x01be }
            byte[] r1 = r1.buffer     // Catch:{ Exception -> 0x01be }
            int r2 = r15.length     // Catch:{ Exception -> 0x01be }
            int r13 = r2 + 39
            int r2 = r1.length     // Catch:{ Exception -> 0x01be }
            int r2 = r2 - r13
            int r2 = r2 + -128
            com.jcraft.jsch.ChannelSftp$RequestQueue r3 = r8.rq     // Catch:{ Exception -> 0x01be }
            int r7 = r3.size()     // Catch:{ Exception -> 0x01be }
            r16 = 0
            r17 = r5
            r3 = r16
        L_0x00be:
            r5 = r2
            r4 = r13
            r6 = r16
        L_0x00c2:
            int r19 = r0.read(r1, r4, r5)     // Catch:{ Exception -> 0x01be }
            if (r19 <= 0) goto L_0x00ce
            int r4 = r4 + r19
            int r5 = r5 - r19
            int r6 = r6 + r19
        L_0x00ce:
            if (r5 <= 0) goto L_0x00d2
            if (r19 > 0) goto L_0x00c2
        L_0x00d2:
            if (r6 > 0) goto L_0x00d6
            goto L_0x019a
        L_0x00d6:
            r19 = r2
            r20 = r6
            r21 = r3
            r3 = r1
            r1 = r21
        L_0x00df:
            if (r20 <= 0) goto L_0x018b
            int r2 = r8.seq     // Catch:{ Exception -> 0x01be }
            int r4 = r2 + -1
            if (r4 == r12) goto L_0x00eb
            int r2 = r2 - r12
            int r2 = r2 - r1
            if (r2 < r7) goto L_0x015b
        L_0x00eb:
            int r2 = r8.seq     // Catch:{ Exception -> 0x01be }
            int r2 = r2 - r12
            int r2 = r2 - r1
            if (r2 < r7) goto L_0x015b
            int[] r2 = r8.ackid     // Catch:{ Exception -> 0x01be }
            boolean r2 = r8.checkStatus(r2, r14)     // Catch:{ Exception -> 0x01be }
            if (r2 == 0) goto L_0x015b
            int[] r2 = r8.ackid     // Catch:{ Exception -> 0x01be }
            r2 = r2[r16]     // Catch:{ Exception -> 0x01be }
            if (r12 > r2) goto L_0x0104
            int r4 = r8.seq     // Catch:{ Exception -> 0x01be }
            int r4 = r4 - r11
            if (r2 <= r4) goto L_0x0130
        L_0x0104:
            int r4 = r8.seq     // Catch:{ Exception -> 0x01be }
            java.lang.String r5 = " _ackid="
            java.lang.String r11 = " seq="
            java.lang.String r10 = "ack error: startid="
            if (r2 != r4) goto L_0x0137
            java.io.PrintStream r4 = java.lang.System.err     // Catch:{ Exception -> 0x01be }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01be }
            r0.<init>()     // Catch:{ Exception -> 0x01be }
            r0.append(r10)     // Catch:{ Exception -> 0x01be }
            r0.append(r12)     // Catch:{ Exception -> 0x01be }
            r0.append(r11)     // Catch:{ Exception -> 0x01be }
            int r10 = r8.seq     // Catch:{ Exception -> 0x01be }
            r0.append(r10)     // Catch:{ Exception -> 0x01be }
            r0.append(r5)     // Catch:{ Exception -> 0x01be }
            r0.append(r2)     // Catch:{ Exception -> 0x01be }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x01be }
            r4.println(r0)     // Catch:{ Exception -> 0x01be }
        L_0x0130:
            int r1 = r1 + 1
            r0 = r23
            r10 = 4
            r11 = 1
            goto L_0x00eb
        L_0x0137:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01be }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01be }
            r1.<init>()     // Catch:{ Exception -> 0x01be }
            r1.append(r10)     // Catch:{ Exception -> 0x01be }
            r1.append(r12)     // Catch:{ Exception -> 0x01be }
            r1.append(r11)     // Catch:{ Exception -> 0x01be }
            int r3 = r8.seq     // Catch:{ Exception -> 0x01be }
            r1.append(r3)     // Catch:{ Exception -> 0x01be }
            r1.append(r5)     // Catch:{ Exception -> 0x01be }
            r1.append(r2)     // Catch:{ Exception -> 0x01be }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x01be }
            r2 = 4
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x01be }
            throw r0     // Catch:{ Exception -> 0x01be }
        L_0x015b:
            r0 = r1
            r10 = 0
            r1 = r22
            r2 = r15
            r11 = r3
            r3 = r17
            r5 = r11
            r24 = r0
            r0 = r6
            r6 = r10
            r10 = r7
            r7 = r20
            int r1 = r1.sendWRITE(r2, r3, r5, r6, r7)     // Catch:{ Exception -> 0x01be }
            int r20 = r20 - r1
            com.jcraft.jsch.Buffer r1 = r8.obuf     // Catch:{ Exception -> 0x01be }
            byte[] r3 = r1.buffer     // Catch:{ Exception -> 0x01be }
            if (r11 == r3) goto L_0x0180
            int r1 = r3.length     // Catch:{ Exception -> 0x01be }
            int r1 = r1 - r13
            int r19 = r1 + -128
            r1 = r24
            r6 = r0
            r7 = r10
            goto L_0x0185
        L_0x0180:
            r1 = r24
            r6 = r0
            r7 = r10
            r3 = r11
        L_0x0185:
            r10 = 4
            r11 = 1
            r0 = r23
            goto L_0x00df
        L_0x018b:
            r11 = r3
            r0 = r6
            r10 = r7
            long r2 = (long) r0     // Catch:{ Exception -> 0x01be }
            long r17 = r17 + r2
            if (r9 == 0) goto L_0x01b3
            boolean r0 = r9.count(r2)     // Catch:{ Exception -> 0x01be }
            if (r0 != 0) goto L_0x01b3
            r3 = r1
        L_0x019a:
            int r0 = r8.seq     // Catch:{ Exception -> 0x01be }
            int r0 = r0 - r12
        L_0x019d:
            if (r0 <= r3) goto L_0x01aa
            r1 = 0
            boolean r1 = r8.checkStatus(r1, r14)     // Catch:{ Exception -> 0x01be }
            if (r1 != 0) goto L_0x01a7
            goto L_0x01aa
        L_0x01a7:
            int r3 = r3 + 1
            goto L_0x019d
        L_0x01aa:
            if (r9 == 0) goto L_0x01af
            r25.end()     // Catch:{ Exception -> 0x01be }
        L_0x01af:
            r8._sendCLOSE(r15, r14)     // Catch:{ Exception -> 0x01be }
            return
        L_0x01b3:
            r0 = r23
            r3 = r1
            r7 = r10
            r1 = r11
            r2 = r19
            r10 = 4
            r11 = 1
            goto L_0x00be
        L_0x01be:
            r0 = move-exception
            boolean r1 = r0 instanceof com.jcraft.jsch.SftpException
            if (r1 != 0) goto L_0x01ce
            com.jcraft.jsch.SftpException r1 = new com.jcraft.jsch.SftpException
            java.lang.String r2 = r0.toString()
            r3 = 4
            r1.<init>(r3, r2, r0)
            throw r1
        L_0x01ce:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp._put(java.io.InputStream, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public void cd(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String isUnique = isUnique(remoteAbsolutePath(str));
            byte[] _realpath = _realpath(isUnique);
            SftpATTRS _stat = _stat(_realpath);
            if ((_stat.getFlags() & 4) == 0) {
                throw new SftpException(4, "Can't change directory: " + isUnique);
            } else if (_stat.isDir()) {
                setCwd(Util.byte2str(_realpath, this.fEncoding));
            } else {
                throw new SftpException(4, "Can't change directory: " + isUnique);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void chgrp(int i10, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str2 = (String) glob_remote.elementAt(i11);
                SftpATTRS _stat = _stat(str2);
                _stat.setFLAGS(0);
                _stat.setUIDGID(_stat.uid, i10);
                _setStat(str2, _stat);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void chmod(int i10, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str2 = (String) glob_remote.elementAt(i11);
                SftpATTRS _stat = _stat(str2);
                _stat.setFLAGS(0);
                _stat.setPERMISSIONS(i10);
                _setStat(str2, _stat);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void chown(int i10, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str2 = (String) glob_remote.elementAt(i11);
                SftpATTRS _stat = _stat(str2);
                _stat.setFLAGS(0);
                _stat.setUIDGID(i10, _stat.gid);
                _setStat(str2, _stat);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void disconnect() {
        super.disconnect();
    }

    public void exit() {
        disconnect();
    }

    public InputStream get(String str) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0);
    }

    public InputStream get(String str, int i10) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        return get(str, sftpProgressMonitor, 0);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, int i10) throws SftpException {
        return get(str, sftpProgressMonitor, 0);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, long j10) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String isUnique = isUnique(remoteAbsolutePath(str));
            byte[] str2byte = Util.str2byte(isUnique, this.fEncoding);
            SftpATTRS _stat = _stat(str2byte);
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, isUnique, "??", _stat.getSize());
            }
            sendOPENR(str2byte);
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 != 101) {
                if (i11 != 102) {
                    throw new SftpException(4, "");
                }
            }
            if (i11 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            this.rq.init();
            return new InputStream(j10, sftpProgressMonitor, string) {
                byte[] _data = new byte[1];
                boolean closed = false;
                Header header;
                long offset;
                int request_max;
                long request_offset;
                byte[] rest_byte = new byte[1024];
                int rest_length = 0;
                final /* synthetic */ byte[] val$handle;
                final /* synthetic */ SftpProgressMonitor val$monitor;
                final /* synthetic */ long val$skip;

                {
                    this.val$skip = r2;
                    this.val$monitor = r4;
                    this.val$handle = r5;
                    this.offset = r2;
                    this.header = new Header();
                    this.request_max = 1;
                    this.request_offset = this.offset;
                }

                public void close() throws IOException {
                    if (!this.closed) {
                        this.closed = true;
                        SftpProgressMonitor sftpProgressMonitor = this.val$monitor;
                        if (sftpProgressMonitor != null) {
                            sftpProgressMonitor.end();
                        }
                        ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                        try {
                            boolean unused = ChannelSftp.this._sendCLOSE(this.val$handle, this.header);
                        } catch (Exception unused2) {
                            throw new IOException("error");
                        }
                    }
                }

                public int read() throws IOException {
                    if (!this.closed && read(this._data, 0, 1) != -1) {
                        return this._data[0] & 255;
                    }
                    return -1;
                }

                public int read(byte[] bArr) throws IOException {
                    if (this.closed) {
                        return -1;
                    }
                    return read(bArr, 0, bArr.length);
                }

                public int read(byte[] bArr, int i10, int i11) throws IOException {
                    byte[] bArr2 = bArr;
                    int i12 = i10;
                    int i13 = i11;
                    if (this.closed) {
                        return -1;
                    }
                    bArr.getClass();
                    if (i12 < 0 || i13 < 0 || i12 + i13 > bArr2.length) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i14 = 0;
                    if (i13 == 0) {
                        return 0;
                    }
                    int i15 = this.rest_length;
                    if (i15 > 0) {
                        if (i15 <= i13) {
                            i13 = i15;
                        }
                        System.arraycopy(this.rest_byte, 0, bArr2, i12, i13);
                        int i16 = this.rest_length;
                        if (i13 != i16) {
                            byte[] bArr3 = this.rest_byte;
                            System.arraycopy(bArr3, i13, bArr3, 0, i16 - i13);
                        }
                        SftpProgressMonitor sftpProgressMonitor = this.val$monitor;
                        if (sftpProgressMonitor == null || sftpProgressMonitor.count((long) i13)) {
                            this.rest_length -= i13;
                            return i13;
                        }
                        close();
                        return -1;
                    }
                    if (ChannelSftp.this.buf.buffer.length - 13 < i13) {
                        i13 = ChannelSftp.this.buf.buffer.length - 13;
                    }
                    int i17 = 1024;
                    if (ChannelSftp.this.server_version == 0 && i13 > 1024) {
                        i13 = 1024;
                    }
                    ChannelSftp.this.rq.count();
                    int length = ChannelSftp.this.buf.buffer.length - 13;
                    if (ChannelSftp.this.server_version != 0) {
                        i17 = length;
                    }
                    while (ChannelSftp.this.rq.count() < this.request_max) {
                        try {
                            ChannelSftp channelSftp = ChannelSftp.this;
                            channelSftp.sendREAD(this.val$handle, this.request_offset, i17, channelSftp.rq);
                            this.request_offset += (long) i17;
                        } catch (Exception unused) {
                            throw new IOException("error");
                        }
                    }
                    ChannelSftp channelSftp2 = ChannelSftp.this;
                    Header access$500 = channelSftp2.header(channelSftp2.buf, this.header);
                    this.header = access$500;
                    this.rest_length = access$500.length;
                    int i18 = access$500.type;
                    int i19 = access$500.rid;
                    try {
                        RequestQueue.Request request = ChannelSftp.this.rq.get(this.header.rid);
                        if (i18 != 101 && i18 != 103) {
                            throw new IOException("error");
                        } else if (i18 == 101) {
                            ChannelSftp channelSftp3 = ChannelSftp.this;
                            channelSftp3.fill(channelSftp3.buf, this.rest_length);
                            int i20 = ChannelSftp.this.buf.getInt();
                            this.rest_length = 0;
                            if (i20 == 1) {
                                close();
                                return -1;
                            }
                            throw new IOException("error");
                        } else {
                            ChannelSftp.this.buf.rewind();
                            ChannelSftp channelSftp4 = ChannelSftp.this;
                            int unused2 = channelSftp4.fill(channelSftp4.buf.buffer, 0, 4);
                            int i21 = ChannelSftp.this.buf.getInt();
                            int i22 = this.rest_length - 4;
                            this.rest_length = i22;
                            int i23 = i22 - i21;
                            long j10 = (long) i21;
                            this.offset += j10;
                            if (i21 <= 0) {
                                return 0;
                            }
                            if (i21 <= i13) {
                                i13 = i21;
                            }
                            int read = ChannelSftp.this.io_in.read(bArr2, i12, i13);
                            if (read < 0) {
                                return -1;
                            }
                            int i24 = i21 - read;
                            this.rest_length = i24;
                            if (i24 > 0) {
                                if (this.rest_byte.length < i24) {
                                    this.rest_byte = new byte[i24];
                                }
                                while (i24 > 0) {
                                    int read2 = ChannelSftp.this.io_in.read(this.rest_byte, i14, i24);
                                    if (read2 <= 0) {
                                        break;
                                    }
                                    i14 += read2;
                                    i24 -= read2;
                                }
                            }
                            if (i23 > 0) {
                                ChannelSftp.this.io_in.skip((long) i23);
                            }
                            if (j10 < request.length) {
                                ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                                try {
                                    ChannelSftp channelSftp5 = ChannelSftp.this;
                                    channelSftp5.sendREAD(this.val$handle, request.offset + j10, (int) (request.length - j10), channelSftp5.rq);
                                    this.request_offset = request.offset + request.length;
                                } catch (Exception unused3) {
                                    throw new IOException("error");
                                }
                            }
                            if (this.request_max < ChannelSftp.this.rq.size()) {
                                this.request_max++;
                            }
                            SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                            if (sftpProgressMonitor2 == null || sftpProgressMonitor2.count((long) read)) {
                                return read;
                            }
                            close();
                            return -1;
                        }
                    } catch (RequestQueue.OutOfOrderException e10) {
                        this.request_offset = e10.offset;
                        skip((long) this.header.length);
                        ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                        return 0;
                    } catch (SftpException e11) {
                        throw new IOException("error: " + e11.toString());
                    }
                }
            };
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void get(String str, OutputStream outputStream) throws SftpException {
        get(str, outputStream, (SftpProgressMonitor) null, 0, 0);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, outputStream, sftpProgressMonitor, 0, 0);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i10, long j10) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String isUnique = isUnique(remoteAbsolutePath(str));
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, isUnique, "??", _stat(isUnique).getSize());
                if (i10 == 1) {
                    sftpProgressMonitor.count(j10);
                }
            }
            _get(isUnique, outputStream, sftpProgressMonitor, i10, j10);
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void get(String str, String str2) throws SftpException {
        get(str, str2, (SftpProgressMonitor) null, 0);
    }

    public void get(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, str2, sftpProgressMonitor, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0198, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0199, code lost:
        r12 = r10;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0194 A[Catch:{ Exception -> 0x0198 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void get(java.lang.String r26, java.lang.String r27, com.jcraft.jsch.SftpProgressMonitor r28, int r29) throws com.jcraft.jsch.SftpException {
        /*
            r25 = this;
            r8 = r25
            r0 = r28
            r9 = r29
            java.io.InputStream r1 = r8.io_in     // Catch:{ Exception -> 0x01d0 }
            com.jcraft.jsch.Channel$MyPipedInputStream r1 = (com.jcraft.jsch.Channel.MyPipedInputStream) r1     // Catch:{ Exception -> 0x01d0 }
            r1.updateReadSide()     // Catch:{ Exception -> 0x01d0 }
            java.lang.String r1 = r25.remoteAbsolutePath(r26)     // Catch:{ Exception -> 0x01d0 }
            r2 = r27
            java.lang.String r2 = r8.localAbsolutePath(r2)     // Catch:{ Exception -> 0x01d0 }
            java.util.Vector r13 = r8.glob_remote(r1)     // Catch:{ Exception -> 0x01d0 }
            int r14 = r13.size()     // Catch:{ Exception -> 0x01d0 }
            if (r14 == 0) goto L_0x01c4
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x01d0 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x01d0 }
            boolean r15 = r1.isDirectory()     // Catch:{ Exception -> 0x01d0 }
            r7 = 1
            if (r15 == 0) goto L_0x004d
            java.lang.String r1 = file_separator     // Catch:{ Exception -> 0x01d0 }
            boolean r3 = r2.endsWith(r1)     // Catch:{ Exception -> 0x01d0 }
            if (r3 != 0) goto L_0x0045
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01d0 }
            r3.<init>()     // Catch:{ Exception -> 0x01d0 }
            r3.append(r2)     // Catch:{ Exception -> 0x01d0 }
            r3.append(r1)     // Catch:{ Exception -> 0x01d0 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x01d0 }
            r2 = r1
        L_0x0045:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x01d0 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x01d0 }
            r5 = r1
            r6 = r2
            goto L_0x0051
        L_0x004d:
            if (r14 > r7) goto L_0x01ba
            r6 = r2
            r5 = 0
        L_0x0051:
            r1 = 0
            r4 = 0
            r16 = 0
        L_0x0055:
            if (r4 >= r14) goto L_0x01b9
            java.lang.Object r2 = r13.elementAt(r4)     // Catch:{ Exception -> 0x01b4 }
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x01b4 }
            com.jcraft.jsch.SftpATTRS r2 = r8._stat((java.lang.String) r3)     // Catch:{ Exception -> 0x01b4 }
            boolean r17 = r2.isDir()     // Catch:{ Exception -> 0x01b4 }
            if (r17 != 0) goto L_0x019b
            if (r15 == 0) goto L_0x00f6
            r1 = 47
            int r1 = r3.lastIndexOf(r1)     // Catch:{ Exception -> 0x00f1 }
            r12 = -1
            if (r1 != r12) goto L_0x0077
            r5.append(r3)     // Catch:{ Exception -> 0x00f1 }
            goto L_0x0080
        L_0x0077:
            int r1 = r1 + 1
            java.lang.String r1 = r3.substring(r1)     // Catch:{ Exception -> 0x00f1 }
            r5.append(r1)     // Catch:{ Exception -> 0x00f1 }
        L_0x0080:
            java.lang.String r1 = r5.toString()     // Catch:{ Exception -> 0x00f1 }
            java.lang.String r10 = ".."
            int r10 = r1.indexOf(r10)     // Catch:{ Exception -> 0x01b4 }
            if (r10 == r12) goto L_0x00e3
            java.io.File r10 = new java.io.File     // Catch:{ Exception -> 0x01b4 }
            r10.<init>(r6)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r10 = r10.getCanonicalPath()     // Catch:{ Exception -> 0x01b4 }
            java.io.File r12 = new java.io.File     // Catch:{ Exception -> 0x01b4 }
            r12.<init>(r1)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r12 = r12.getCanonicalPath()     // Catch:{ Exception -> 0x01b4 }
            int r11 = r12.length()     // Catch:{ Exception -> 0x01b4 }
            int r7 = r10.length()     // Catch:{ Exception -> 0x01b4 }
            if (r11 <= r7) goto L_0x00cb
            int r7 = r10.length()     // Catch:{ Exception -> 0x01b4 }
            r11 = 1
            int r7 = r7 + r11
            r11 = 0
            java.lang.String r7 = r12.substring(r11, r7)     // Catch:{ Exception -> 0x01b4 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b4 }
            r12.<init>()     // Catch:{ Exception -> 0x01b4 }
            r12.append(r10)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r10 = file_separator     // Catch:{ Exception -> 0x01b4 }
            r12.append(r10)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r10 = r12.toString()     // Catch:{ Exception -> 0x01b4 }
            boolean r7 = r7.equals(r10)     // Catch:{ Exception -> 0x01b4 }
            if (r7 == 0) goto L_0x00cb
            goto L_0x00e4
        L_0x00cb:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01b4 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b4 }
            r2.<init>()     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r4 = "writing to an unexpected file "
            r2.append(r4)     // Catch:{ Exception -> 0x01b4 }
            r2.append(r3)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x01b4 }
            r3 = 4
            r0.<init>(r3, r2)     // Catch:{ Exception -> 0x01b4 }
            throw r0     // Catch:{ Exception -> 0x01b4 }
        L_0x00e3:
            r11 = 0
        L_0x00e4:
            int r7 = r6.length()     // Catch:{ Exception -> 0x01b4 }
            int r10 = r1.length()     // Catch:{ Exception -> 0x01b4 }
            r5.delete(r7, r10)     // Catch:{ Exception -> 0x01b4 }
            r10 = r1
            goto L_0x00f8
        L_0x00f1:
            r0 = move-exception
            r11 = r16
            goto L_0x01d2
        L_0x00f6:
            r11 = 0
            r10 = r6
        L_0x00f8:
            java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x0198 }
            r7.<init>(r10)     // Catch:{ Exception -> 0x0198 }
            r1 = 1
            if (r9 != r1) goto L_0x0127
            long r18 = r2.getSize()     // Catch:{ Exception -> 0x0198 }
            long r20 = r7.length()     // Catch:{ Exception -> 0x0198 }
            int r1 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r1 > 0) goto L_0x010f
            if (r1 != 0) goto L_0x0127
            return
        L_0x010f:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0198 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0198 }
            r1.<init>()     // Catch:{ Exception -> 0x0198 }
            java.lang.String r2 = "failed to resume for "
            r1.append(r2)     // Catch:{ Exception -> 0x0198 }
            r1.append(r10)     // Catch:{ Exception -> 0x0198 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0198 }
            r2 = 4
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x0198 }
            throw r0     // Catch:{ Exception -> 0x0198 }
        L_0x0127:
            if (r0 == 0) goto L_0x0149
            r12 = 1
            long r18 = r2.getSize()     // Catch:{ Exception -> 0x0198 }
            r1 = r28
            r2 = r12
            r12 = r3
            r20 = r4
            r4 = r10
            r22 = r5
            r21 = r6
            r5 = r18
            r1.init(r2, r3, r4, r5)     // Catch:{ Exception -> 0x0198 }
            r1 = 1
            if (r9 != r1) goto L_0x0150
            long r1 = r7.length()     // Catch:{ Exception -> 0x0198 }
            r0.count(r1)     // Catch:{ Exception -> 0x0198 }
            goto L_0x0150
        L_0x0149:
            r12 = r3
            r20 = r4
            r22 = r5
            r21 = r6
        L_0x0150:
            boolean r16 = r7.exists()     // Catch:{ Exception -> 0x0198 }
            if (r9 != 0) goto L_0x015f
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x0190 }
            r1.<init>(r10)     // Catch:{ all -> 0x0190 }
            r18 = r1
            r6 = 1
            goto L_0x0167
        L_0x015f:
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x0190 }
            r6 = 1
            r1.<init>(r10, r6)     // Catch:{ all -> 0x0190 }
            r18 = r1
        L_0x0167:
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x018c }
            r1.<init>(r10)     // Catch:{ all -> 0x018c }
            long r23 = r1.length()     // Catch:{ all -> 0x018c }
            r1 = r25
            r2 = r12
            r3 = r18
            r4 = r28
            r5 = r29
            r12 = r6
            r6 = r23
            r1._get(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x018c }
            r18.close()     // Catch:{ Exception -> 0x0198 }
            int r4 = r20 + 1
            r1 = r10
            r7 = r12
            r6 = r21
            r5 = r22
            goto L_0x0055
        L_0x018c:
            r0 = move-exception
            r12 = r18
            goto L_0x0192
        L_0x0190:
            r0 = move-exception
            r12 = 0
        L_0x0192:
            if (r12 == 0) goto L_0x0197
            r12.close()     // Catch:{ Exception -> 0x0198 }
        L_0x0197:
            throw r0     // Catch:{ Exception -> 0x0198 }
        L_0x0198:
            r0 = move-exception
            r12 = r10
            goto L_0x01b6
        L_0x019b:
            r12 = r3
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01b4 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b4 }
            r2.<init>()     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r3 = "not supported to get directory "
            r2.append(r3)     // Catch:{ Exception -> 0x01b4 }
            r2.append(r12)     // Catch:{ Exception -> 0x01b4 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x01b4 }
            r3 = 4
            r0.<init>(r3, r2)     // Catch:{ Exception -> 0x01b4 }
            throw r0     // Catch:{ Exception -> 0x01b4 }
        L_0x01b4:
            r0 = move-exception
            r12 = r1
        L_0x01b6:
            r11 = r16
            goto L_0x01d3
        L_0x01b9:
            return
        L_0x01ba:
            r11 = 0
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01ce }
            java.lang.String r1 = "Copying multiple files, but destination is missing or a file."
            r2 = 4
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x01ce }
            throw r0     // Catch:{ Exception -> 0x01ce }
        L_0x01c4:
            r11 = 0
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01ce }
            java.lang.String r1 = "No such file"
            r2 = 2
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x01ce }
            throw r0     // Catch:{ Exception -> 0x01ce }
        L_0x01ce:
            r0 = move-exception
            goto L_0x01d2
        L_0x01d0:
            r0 = move-exception
            r11 = 0
        L_0x01d2:
            r12 = 0
        L_0x01d3:
            if (r11 != 0) goto L_0x01ef
            if (r12 == 0) goto L_0x01ef
            java.io.File r1 = new java.io.File
            r1.<init>(r12)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L_0x01ef
            long r2 = r1.length()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x01ef
            r1.delete()
        L_0x01ef:
            boolean r1 = r0 instanceof com.jcraft.jsch.SftpException
            if (r1 != 0) goto L_0x01fc
            com.jcraft.jsch.SftpException r1 = new com.jcraft.jsch.SftpException
            java.lang.String r2 = ""
            r3 = 4
            r1.<init>(r3, r2, r0)
            throw r1
        L_0x01fc:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.get(java.lang.String, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public int getBulkRequests() {
        return this.rq.size();
    }

    public String getExtension(String str) {
        Hashtable hashtable = this.extensions;
        if (hashtable == null) {
            return null;
        }
        return (String) hashtable.get(str);
    }

    public String getHome() throws SftpException {
        if (this.home == null) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                this.home = Util.byte2str(_realpath(""), this.fEncoding);
            } catch (Exception e10) {
                if (!(e10 instanceof SftpException)) {
                    throw new SftpException(4, "", e10);
                }
                throw ((SftpException) e10);
            }
        }
        return this.home;
    }

    public int getServerVersion() throws SftpException {
        if (isConnected()) {
            return this.server_version;
        }
        throw new SftpException(4, "The channel is not connected.");
    }

    public void hardlink(String str, String str2) throws SftpException {
        if (this.extension_hardlink) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                String remoteAbsolutePath = remoteAbsolutePath(str);
                String remoteAbsolutePath2 = remoteAbsolutePath(str2);
                String isUnique = isUnique(remoteAbsolutePath);
                int i10 = 0;
                if (str.charAt(0) != '/') {
                    String cwd2 = getCwd();
                    int length = cwd2.length();
                    if (!cwd2.endsWith(b.K)) {
                        i10 = 1;
                    }
                    isUnique = isUnique.substring(length + i10);
                }
                if (!isPattern(remoteAbsolutePath2)) {
                    sendHARDLINK(Util.str2byte(isUnique, this.fEncoding), Util.str2byte(Util.unquote(remoteAbsolutePath2), this.fEncoding));
                    Header header = header(this.buf, new Header());
                    int i11 = header.length;
                    int i12 = header.type;
                    fill(this.buf, i11);
                    if (i12 == 101) {
                        int i13 = this.buf.getInt();
                        if (i13 != 0) {
                            throwStatusError(this.buf, i13);
                            return;
                        }
                        return;
                    }
                    throw new SftpException(4, "");
                }
                throw new SftpException(4, remoteAbsolutePath2);
            } catch (Exception e10) {
                if (!(e10 instanceof SftpException)) {
                    throw new SftpException(4, "", e10);
                }
                throw ((SftpException) e10);
            }
        } else {
            throw new SftpException(8, "hardlink@openssh.com is not supported");
        }
    }

    /* access modifiers changed from: package-private */
    public void init() {
    }

    public void lcd(String str) throws SftpException {
        String localAbsolutePath = localAbsolutePath(str);
        if (new File(localAbsolutePath).isDirectory()) {
            try {
                localAbsolutePath = new File(localAbsolutePath).getCanonicalPath();
            } catch (Exception unused) {
            }
            this.lcwd = localAbsolutePath;
            return;
        }
        throw new SftpException(2, "No such directory");
    }

    public String lpwd() {
        return this.lcwd;
    }

    public Vector ls(String str) throws SftpException {
        final Vector vector = new Vector();
        ls(str, new LsEntrySelector() {
            public int select(LsEntry lsEntry) {
                vector.addElement(lsEntry);
                return 0;
            }
        });
        return vector;
    }

    /* JADX WARNING: Removed duplicated region for block: B:66:0x015b A[Catch:{ Exception -> 0x01a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0191 A[Catch:{ Exception -> 0x01a0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void ls(java.lang.String r18, com.jcraft.jsch.ChannelSftp.LsEntrySelector r19) throws com.jcraft.jsch.SftpException {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = ""
            r3 = 4
            java.io.InputStream r0 = r1.io_in     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Channel$MyPipedInputStream r0 = (com.jcraft.jsch.Channel.MyPipedInputStream) r0     // Catch:{ Exception -> 0x01a0 }
            r0.updateReadSide()     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r0 = r17.remoteAbsolutePath(r18)     // Catch:{ Exception -> 0x01a0 }
            java.util.Vector r4 = new java.util.Vector     // Catch:{ Exception -> 0x01a0 }
            r4.<init>()     // Catch:{ Exception -> 0x01a0 }
            r4 = 47
            int r4 = r0.lastIndexOf(r4)     // Catch:{ Exception -> 0x01a0 }
            r5 = 1
            if (r4 != 0) goto L_0x0020
            r6 = r5
            goto L_0x0021
        L_0x0020:
            r6 = r4
        L_0x0021:
            r7 = 0
            java.lang.String r6 = r0.substring(r7, r6)     // Catch:{ Exception -> 0x01a0 }
            int r4 = r4 + r5
            java.lang.String r4 = r0.substring(r4)     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r6 = com.jcraft.jsch.Util.unquote((java.lang.String) r6)     // Catch:{ Exception -> 0x01a0 }
            byte[][] r8 = new byte[r5][]     // Catch:{ Exception -> 0x01a0 }
            boolean r9 = r1.isPattern(r4, r8)     // Catch:{ Exception -> 0x01a0 }
            r10 = 0
            if (r9 == 0) goto L_0x003b
            r0 = r8[r7]     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0061
        L_0x003b:
            java.lang.String r0 = com.jcraft.jsch.Util.unquote((java.lang.String) r0)     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.SftpATTRS r11 = r1._stat((java.lang.String) r0)     // Catch:{ Exception -> 0x01a0 }
            boolean r11 = r11.isDir()     // Catch:{ Exception -> 0x01a0 }
            if (r11 == 0) goto L_0x004c
            r6 = r0
            r0 = r10
            goto L_0x0061
        L_0x004c:
            boolean r0 = r1.fEncoding_is_utf8     // Catch:{ Exception -> 0x01a0 }
            if (r0 == 0) goto L_0x0057
            r0 = r8[r7]     // Catch:{ Exception -> 0x01a0 }
            byte[] r0 = com.jcraft.jsch.Util.unquote((byte[]) r0)     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0061
        L_0x0057:
            java.lang.String r0 = com.jcraft.jsch.Util.unquote((java.lang.String) r4)     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r4 = r1.fEncoding     // Catch:{ Exception -> 0x01a0 }
            byte[] r0 = com.jcraft.jsch.Util.str2byte(r0, r4)     // Catch:{ Exception -> 0x01a0 }
        L_0x0061:
            java.lang.String r4 = r1.fEncoding     // Catch:{ Exception -> 0x01a0 }
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r6, r4)     // Catch:{ Exception -> 0x01a0 }
            r1.sendOPENDIR(r4)     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.ChannelSftp$Header r4 = new com.jcraft.jsch.ChannelSftp$Header     // Catch:{ Exception -> 0x01a0 }
            r4.<init>()     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.ChannelSftp$Header r4 = r1.header(r6, r4)     // Catch:{ Exception -> 0x01a0 }
            int r6 = r4.length     // Catch:{ Exception -> 0x01a0 }
            int r8 = r4.type     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r1.fill(r11, r6)     // Catch:{ Exception -> 0x01a0 }
            r6 = 101(0x65, float:1.42E-43)
            if (r8 == r6) goto L_0x008d
            r11 = 102(0x66, float:1.43E-43)
            if (r8 != r11) goto L_0x0087
            goto L_0x008d
        L_0x0087:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01a0 }
            r0.<init>(r3, r2)     // Catch:{ Exception -> 0x01a0 }
            throw r0     // Catch:{ Exception -> 0x01a0 }
        L_0x008d:
            if (r8 != r6) goto L_0x009a
            com.jcraft.jsch.Buffer r8 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            int r8 = r8.getInt()     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r1.throwStatusError(r11, r8)     // Catch:{ Exception -> 0x01a0 }
        L_0x009a:
            com.jcraft.jsch.Buffer r8 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            byte[] r8 = r8.getString()     // Catch:{ Exception -> 0x01a0 }
            r11 = r7
        L_0x00a1:
            if (r11 != 0) goto L_0x019c
            r1.sendREADDIR(r8)     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r12 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.ChannelSftp$Header r4 = r1.header(r12, r4)     // Catch:{ Exception -> 0x01a0 }
            int r12 = r4.length     // Catch:{ Exception -> 0x01a0 }
            int r13 = r4.type     // Catch:{ Exception -> 0x01a0 }
            if (r13 == r6) goto L_0x00bd
            r14 = 104(0x68, float:1.46E-43)
            if (r13 != r14) goto L_0x00b7
            goto L_0x00bd
        L_0x00b7:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x01a0 }
            r0.<init>(r3, r2)     // Catch:{ Exception -> 0x01a0 }
            throw r0     // Catch:{ Exception -> 0x01a0 }
        L_0x00bd:
            if (r13 != r6) goto L_0x00d3
            com.jcraft.jsch.Buffer r13 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r1.fill(r13, r12)     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r13 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            int r13 = r13.getInt()     // Catch:{ Exception -> 0x01a0 }
            if (r13 != r5) goto L_0x00ce
            goto L_0x019c
        L_0x00ce:
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r1.throwStatusError(r14, r13)     // Catch:{ Exception -> 0x01a0 }
        L_0x00d3:
            com.jcraft.jsch.Buffer r13 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r13.rewind()     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r13 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            byte[] r13 = r13.buffer     // Catch:{ Exception -> 0x01a0 }
            r1.fill(r13, r7, r3)     // Catch:{ Exception -> 0x01a0 }
            int r12 = r12 + -4
            com.jcraft.jsch.Buffer r13 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            int r13 = r13.getInt()     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r14.reset()     // Catch:{ Exception -> 0x01a0 }
        L_0x00ec:
            if (r13 <= 0) goto L_0x0197
            if (r12 <= 0) goto L_0x0110
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            r14.shift()     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            byte[] r15 = r14.buffer     // Catch:{ Exception -> 0x01a0 }
            int r6 = r15.length     // Catch:{ Exception -> 0x01a0 }
            int r14 = r14.index     // Catch:{ Exception -> 0x01a0 }
            int r7 = r14 + r12
            if (r6 <= r7) goto L_0x0102
            r6 = r12
            goto L_0x0104
        L_0x0102:
            int r6 = r15.length     // Catch:{ Exception -> 0x01a0 }
            int r6 = r6 - r14
        L_0x0104:
            int r6 = r1.fill(r15, r14, r6)     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            int r14 = r7.index     // Catch:{ Exception -> 0x01a0 }
            int r14 = r14 + r6
            r7.index = r14     // Catch:{ Exception -> 0x01a0 }
            int r12 = r12 - r6
        L_0x0110:
            com.jcraft.jsch.Buffer r6 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            byte[] r6 = r6.getString()     // Catch:{ Exception -> 0x01a0 }
            int r7 = r1.server_version     // Catch:{ Exception -> 0x01a0 }
            r14 = 3
            if (r7 > r14) goto L_0x0122
            com.jcraft.jsch.Buffer r7 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            byte[] r7 = r7.getString()     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0123
        L_0x0122:
            r7 = r10
        L_0x0123:
            com.jcraft.jsch.Buffer r14 = r1.buf     // Catch:{ Exception -> 0x01a0 }
            com.jcraft.jsch.SftpATTRS r14 = com.jcraft.jsch.SftpATTRS.getATTR(r14)     // Catch:{ Exception -> 0x01a0 }
            if (r11 != r5) goto L_0x0131
            int r13 = r13 + -1
        L_0x012d:
            r6 = 101(0x65, float:1.42E-43)
            r7 = 0
            goto L_0x00ec
        L_0x0131:
            if (r0 != 0) goto L_0x0136
            r15 = r5
        L_0x0134:
            r5 = r10
            goto L_0x0159
        L_0x0136:
            if (r9 != 0) goto L_0x013d
            boolean r15 = com.jcraft.jsch.Util.array_equals(r0, r6)     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0134
        L_0x013d:
            boolean r15 = r1.fEncoding_is_utf8     // Catch:{ Exception -> 0x01a0 }
            if (r15 != 0) goto L_0x014e
            java.lang.String r15 = r1.fEncoding     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r15 = com.jcraft.jsch.Util.byte2str(r6, r15)     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r5 = "UTF-8"
            byte[] r5 = com.jcraft.jsch.Util.str2byte(r15, r5)     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0150
        L_0x014e:
            r5 = r6
            r15 = r10
        L_0x0150:
            boolean r5 = com.jcraft.jsch.Util.glob(r0, r5)     // Catch:{ Exception -> 0x01a0 }
            r16 = r15
            r15 = r5
            r5 = r16
        L_0x0159:
            if (r15 == 0) goto L_0x0191
            if (r5 != 0) goto L_0x0163
            java.lang.String r5 = r1.fEncoding     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r5 = com.jcraft.jsch.Util.byte2str(r6, r5)     // Catch:{ Exception -> 0x01a0 }
        L_0x0163:
            if (r7 != 0) goto L_0x017e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01a0 }
            r6.<init>()     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r7 = r14.toString()     // Catch:{ Exception -> 0x01a0 }
            r6.append(r7)     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r7 = " "
            r6.append(r7)     // Catch:{ Exception -> 0x01a0 }
            r6.append(r5)     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x01a0 }
            goto L_0x0184
        L_0x017e:
            java.lang.String r6 = r1.fEncoding     // Catch:{ Exception -> 0x01a0 }
            java.lang.String r6 = com.jcraft.jsch.Util.byte2str(r7, r6)     // Catch:{ Exception -> 0x01a0 }
        L_0x0184:
            com.jcraft.jsch.ChannelSftp$LsEntry r7 = new com.jcraft.jsch.ChannelSftp$LsEntry     // Catch:{ Exception -> 0x01a0 }
            r7.<init>(r5, r6, r14)     // Catch:{ Exception -> 0x01a0 }
            r5 = r19
            int r6 = r5.select(r7)     // Catch:{ Exception -> 0x01a0 }
            r11 = r6
            goto L_0x0193
        L_0x0191:
            r5 = r19
        L_0x0193:
            int r13 = r13 + -1
            r5 = 1
            goto L_0x012d
        L_0x0197:
            r5 = r19
            r5 = 1
            goto L_0x00a1
        L_0x019c:
            r1._sendCLOSE(r8, r4)     // Catch:{ Exception -> 0x01a0 }
            return
        L_0x01a0:
            r0 = move-exception
            boolean r4 = r0 instanceof com.jcraft.jsch.SftpException
            if (r4 != 0) goto L_0x01ab
            com.jcraft.jsch.SftpException r4 = new com.jcraft.jsch.SftpException
            r4.<init>(r3, r2, r0)
            throw r4
        L_0x01ab:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.ls(java.lang.String, com.jcraft.jsch.ChannelSftp$LsEntrySelector):void");
    }

    public SftpATTRS lstat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _lstat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void mkdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendMKDIR(Util.str2byte(remoteAbsolutePath(str), this.fEncoding), (SftpATTRS) null);
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 == 101) {
                int i12 = this.buf.getInt();
                if (i12 != 0) {
                    throwStatusError(this.buf, i12);
                    return;
                }
                return;
            }
            throw new SftpException(4, "");
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public OutputStream put(String str) throws SftpException {
        return put(str, (SftpProgressMonitor) null, 0);
    }

    public OutputStream put(String str, int i10) throws SftpException {
        return put(str, (SftpProgressMonitor) null, i10);
    }

    public OutputStream put(String str, SftpProgressMonitor sftpProgressMonitor, int i10) throws SftpException {
        return put(str, sftpProgressMonitor, i10, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044 A[Catch:{ Exception -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0048 A[Catch:{ Exception -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0063 A[Catch:{ Exception -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0070 A[Catch:{ Exception -> 0x00ad }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0083 A[Catch:{ Exception -> 0x00ad }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.io.OutputStream put(java.lang.String r17, com.jcraft.jsch.SftpProgressMonitor r18, int r19, long r20) throws com.jcraft.jsch.SftpException {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r8 = r19
            java.lang.String r9 = ""
            r10 = 4
            java.io.InputStream r2 = r1.io_in     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.Channel$MyPipedInputStream r2 = (com.jcraft.jsch.Channel.MyPipedInputStream) r2     // Catch:{ Exception -> 0x00ad }
            r2.updateReadSide()     // Catch:{ Exception -> 0x00ad }
            java.lang.String r2 = r16.remoteAbsolutePath(r17)     // Catch:{ Exception -> 0x00ad }
            java.lang.String r5 = r1.isUnique(r2)     // Catch:{ Exception -> 0x00ad }
            boolean r2 = r1.isRemoteDir(r5)     // Catch:{ Exception -> 0x00ad }
            if (r2 != 0) goto L_0x0096
            java.lang.String r2 = r1.fEncoding     // Catch:{ Exception -> 0x00ad }
            byte[] r11 = com.jcraft.jsch.Util.str2byte(r5, r2)     // Catch:{ Exception -> 0x00ad }
            r12 = 2
            r13 = 1
            if (r8 == r13) goto L_0x002a
            if (r8 != r12) goto L_0x0033
        L_0x002a:
            com.jcraft.jsch.SftpATTRS r2 = r1._stat((byte[]) r11)     // Catch:{ Exception -> 0x0033 }
            long r2 = r2.getSize()     // Catch:{ Exception -> 0x0033 }
            goto L_0x0035
        L_0x0033:
            r2 = 0
        L_0x0035:
            r14 = r2
            if (r0 == 0) goto L_0x0042
            r3 = 0
            java.lang.String r4 = "-"
            r6 = -1
            r2 = r18
            r2.init(r3, r4, r5, r6)     // Catch:{ Exception -> 0x00ad }
        L_0x0042:
            if (r8 != 0) goto L_0x0048
            r1.sendOPENW(r11)     // Catch:{ Exception -> 0x00ad }
            goto L_0x004b
        L_0x0048:
            r1.sendOPENA(r11)     // Catch:{ Exception -> 0x00ad }
        L_0x004b:
            com.jcraft.jsch.ChannelSftp$Header r2 = new com.jcraft.jsch.ChannelSftp$Header     // Catch:{ Exception -> 0x00ad }
            r2.<init>()     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.Buffer r3 = r1.buf     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.ChannelSftp$Header r2 = r1.header(r3, r2)     // Catch:{ Exception -> 0x00ad }
            int r3 = r2.length     // Catch:{ Exception -> 0x00ad }
            int r2 = r2.type     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.Buffer r4 = r1.buf     // Catch:{ Exception -> 0x00ad }
            r1.fill(r4, r3)     // Catch:{ Exception -> 0x00ad }
            r3 = 101(0x65, float:1.42E-43)
            if (r2 == r3) goto L_0x006e
            r4 = 102(0x66, float:1.43E-43)
            if (r2 != r4) goto L_0x0068
            goto L_0x006e
        L_0x0068:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x00ad }
            r0.<init>(r10, r9)     // Catch:{ Exception -> 0x00ad }
            throw r0     // Catch:{ Exception -> 0x00ad }
        L_0x006e:
            if (r2 != r3) goto L_0x007b
            com.jcraft.jsch.Buffer r2 = r1.buf     // Catch:{ Exception -> 0x00ad }
            int r2 = r2.getInt()     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.Buffer r3 = r1.buf     // Catch:{ Exception -> 0x00ad }
            r1.throwStatusError(r3, r2)     // Catch:{ Exception -> 0x00ad }
        L_0x007b:
            com.jcraft.jsch.Buffer r2 = r1.buf     // Catch:{ Exception -> 0x00ad }
            byte[] r2 = r2.getString()     // Catch:{ Exception -> 0x00ad }
            if (r8 == r13) goto L_0x0089
            if (r8 != r12) goto L_0x0086
            goto L_0x0089
        L_0x0086:
            r3 = r20
            goto L_0x008b
        L_0x0089:
            long r3 = r20 + r14
        L_0x008b:
            long[] r5 = new long[r13]     // Catch:{ Exception -> 0x00ad }
            r6 = 0
            r5[r6] = r3     // Catch:{ Exception -> 0x00ad }
            com.jcraft.jsch.ChannelSftp$1 r3 = new com.jcraft.jsch.ChannelSftp$1     // Catch:{ Exception -> 0x00ad }
            r3.<init>(r2, r5, r0)     // Catch:{ Exception -> 0x00ad }
            return r3
        L_0x0096:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x00ad }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00ad }
            r2.<init>()     // Catch:{ Exception -> 0x00ad }
            r2.append(r5)     // Catch:{ Exception -> 0x00ad }
            java.lang.String r3 = " is a directory"
            r2.append(r3)     // Catch:{ Exception -> 0x00ad }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x00ad }
            r0.<init>(r10, r2)     // Catch:{ Exception -> 0x00ad }
            throw r0     // Catch:{ Exception -> 0x00ad }
        L_0x00ad:
            r0 = move-exception
            boolean r2 = r0 instanceof com.jcraft.jsch.SftpException
            if (r2 != 0) goto L_0x00b8
            com.jcraft.jsch.SftpException r2 = new com.jcraft.jsch.SftpException
            r2.<init>(r10, r9, r0)
            throw r2
        L_0x00b8:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.put(java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int, long):java.io.OutputStream");
    }

    public void put(InputStream inputStream, String str) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, 0);
    }

    public void put(InputStream inputStream, String str, int i10) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, i10);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(inputStream, str, sftpProgressMonitor, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void put(java.io.InputStream r9, java.lang.String r10, com.jcraft.jsch.SftpProgressMonitor r11, int r12) throws com.jcraft.jsch.SftpException {
        /*
            r8 = this;
            r0 = 4
            java.io.InputStream r1 = r8.io_in     // Catch:{ Exception -> 0x004e }
            com.jcraft.jsch.Channel$MyPipedInputStream r1 = (com.jcraft.jsch.Channel.MyPipedInputStream) r1     // Catch:{ Exception -> 0x004e }
            r1.updateReadSide()     // Catch:{ Exception -> 0x004e }
            java.lang.String r10 = r8.remoteAbsolutePath(r10)     // Catch:{ Exception -> 0x004e }
            java.util.Vector r1 = r8.glob_remote(r10)     // Catch:{ Exception -> 0x004e }
            int r2 = r1.size()     // Catch:{ Exception -> 0x004e }
            r3 = 1
            if (r2 == r3) goto L_0x0034
            if (r2 != 0) goto L_0x002a
            boolean r9 = r8.isPattern((java.lang.String) r10)     // Catch:{ Exception -> 0x004e }
            if (r9 == 0) goto L_0x0025
            com.jcraft.jsch.SftpException r9 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x004e }
            r9.<init>(r0, r10)     // Catch:{ Exception -> 0x004e }
            throw r9     // Catch:{ Exception -> 0x004e }
        L_0x0025:
            java.lang.String r9 = com.jcraft.jsch.Util.unquote((java.lang.String) r10)     // Catch:{ Exception -> 0x004e }
            r10 = r9
        L_0x002a:
            com.jcraft.jsch.SftpException r9 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x004e }
            java.lang.String r11 = r1.toString()     // Catch:{ Exception -> 0x004e }
            r9.<init>(r0, r11)     // Catch:{ Exception -> 0x004e }
            throw r9     // Catch:{ Exception -> 0x004e }
        L_0x0034:
            r2 = 0
            java.lang.Object r1 = r1.elementAt(r2)     // Catch:{ Exception -> 0x004e }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x004e }
            if (r11 == 0) goto L_0x0047
            r3 = 0
            java.lang.String r4 = "-"
            r6 = -1
            r2 = r11
            r5 = r1
            r2.init(r3, r4, r5, r6)     // Catch:{ Exception -> 0x004b }
        L_0x0047:
            r8._put(r9, r1, r11, r12)     // Catch:{ Exception -> 0x004b }
            return
        L_0x004b:
            r9 = move-exception
            r10 = r1
            goto L_0x004f
        L_0x004e:
            r9 = move-exception
        L_0x004f:
            boolean r11 = r9 instanceof com.jcraft.jsch.SftpException
            if (r11 == 0) goto L_0x0077
            com.jcraft.jsch.SftpException r9 = (com.jcraft.jsch.SftpException) r9
            int r11 = r9.f27607id
            if (r11 != r0) goto L_0x0076
            boolean r11 = r8.isRemoteDir(r10)
            if (r11 == 0) goto L_0x0076
            com.jcraft.jsch.SftpException r9 = new com.jcraft.jsch.SftpException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " is a directory"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r0, r10)
            throw r9
        L_0x0076:
            throw r9
        L_0x0077:
            com.jcraft.jsch.SftpException r10 = new com.jcraft.jsch.SftpException
            java.lang.String r11 = r9.toString()
            r10.<init>(r0, r11, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.put(java.io.InputStream, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public void put(String str, String str2) throws SftpException {
        put(str, str2, (SftpProgressMonitor) null, 0);
    }

    public void put(String str, String str2, int i10) throws SftpException {
        put(str, str2, (SftpProgressMonitor) null, i10);
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(str, str2, sftpProgressMonitor, 0);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x00c9 */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d6 A[Catch:{ Exception -> 0x0146 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0138 A[Catch:{ Exception -> 0x0146 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00d9 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void put(java.lang.String r22, java.lang.String r23, com.jcraft.jsch.SftpProgressMonitor r24, int r25) throws com.jcraft.jsch.SftpException {
        /*
            r21 = this;
            r1 = r21
            r0 = r24
            r8 = r25
            java.lang.String r2 = "/"
            r9 = 4
            java.io.InputStream r3 = r1.io_in     // Catch:{ Exception -> 0x0146 }
            com.jcraft.jsch.Channel$MyPipedInputStream r3 = (com.jcraft.jsch.Channel.MyPipedInputStream) r3     // Catch:{ Exception -> 0x0146 }
            r3.updateReadSide()     // Catch:{ Exception -> 0x0146 }
            java.lang.String r3 = r21.localAbsolutePath(r22)     // Catch:{ Exception -> 0x0146 }
            r4 = r23
            java.lang.String r4 = r1.remoteAbsolutePath(r4)     // Catch:{ Exception -> 0x0146 }
            java.util.Vector r5 = r1.glob_remote(r4)     // Catch:{ Exception -> 0x0146 }
            int r6 = r5.size()     // Catch:{ Exception -> 0x0146 }
            r10 = 1
            if (r6 == r10) goto L_0x0040
            if (r6 != 0) goto L_0x0036
            boolean r0 = r1.isPattern((java.lang.String) r4)     // Catch:{ Exception -> 0x0146 }
            if (r0 == 0) goto L_0x0033
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0146 }
            r0.<init>(r9, r4)     // Catch:{ Exception -> 0x0146 }
            throw r0     // Catch:{ Exception -> 0x0146 }
        L_0x0033:
            com.jcraft.jsch.Util.unquote((java.lang.String) r4)     // Catch:{ Exception -> 0x0146 }
        L_0x0036:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0146 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x0146 }
            r0.<init>(r9, r2)     // Catch:{ Exception -> 0x0146 }
            throw r0     // Catch:{ Exception -> 0x0146 }
        L_0x0040:
            r4 = 0
            java.lang.Object r5 = r5.elementAt(r4)     // Catch:{ Exception -> 0x0146 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0146 }
            boolean r11 = r1.isRemoteDir(r5)     // Catch:{ Exception -> 0x0146 }
            java.util.Vector r12 = r1.glob_local(r3)     // Catch:{ Exception -> 0x0146 }
            int r13 = r12.size()     // Catch:{ Exception -> 0x0146 }
            if (r11 == 0) goto L_0x0074
            boolean r3 = r5.endsWith(r2)     // Catch:{ Exception -> 0x0146 }
            if (r3 != 0) goto L_0x006b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0146 }
            r3.<init>()     // Catch:{ Exception -> 0x0146 }
            r3.append(r5)     // Catch:{ Exception -> 0x0146 }
            r3.append(r2)     // Catch:{ Exception -> 0x0146 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0146 }
            r5 = r2
        L_0x006b:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer     // Catch:{ Exception -> 0x0146 }
            r2.<init>(r5)     // Catch:{ Exception -> 0x0146 }
            r15 = r2
            r16 = r5
            goto L_0x0079
        L_0x0074:
            if (r13 > r10) goto L_0x013d
            r16 = r5
            r15 = 0
        L_0x0079:
            r6 = r4
        L_0x007a:
            if (r6 >= r13) goto L_0x013c
            java.lang.Object r2 = r12.elementAt(r6)     // Catch:{ Exception -> 0x0146 }
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0146 }
            if (r11 == 0) goto L_0x00bb
            char r2 = file_separatorc     // Catch:{ Exception -> 0x0146 }
            int r2 = r7.lastIndexOf(r2)     // Catch:{ Exception -> 0x0146 }
            boolean r3 = fs_is_bs     // Catch:{ Exception -> 0x0146 }
            r4 = -1
            if (r3 == 0) goto L_0x009b
            r3 = 47
            int r3 = r7.lastIndexOf(r3)     // Catch:{ Exception -> 0x0146 }
            if (r3 == r4) goto L_0x009b
            if (r3 <= r2) goto L_0x009b
            r2 = r3
        L_0x009b:
            if (r2 != r4) goto L_0x00a1
            r15.append(r7)     // Catch:{ Exception -> 0x0146 }
            goto L_0x00aa
        L_0x00a1:
            int r2 = r2 + 1
            java.lang.String r2 = r7.substring(r2)     // Catch:{ Exception -> 0x0146 }
            r15.append(r2)     // Catch:{ Exception -> 0x0146 }
        L_0x00aa:
            java.lang.String r2 = r15.toString()     // Catch:{ Exception -> 0x0146 }
            int r3 = r16.length()     // Catch:{ Exception -> 0x0146 }
            int r4 = r2.length()     // Catch:{ Exception -> 0x0146 }
            r15.delete(r3, r4)     // Catch:{ Exception -> 0x0146 }
            r5 = r2
            goto L_0x00bd
        L_0x00bb:
            r5 = r16
        L_0x00bd:
            r2 = 0
            if (r8 != r10) goto L_0x00f0
            com.jcraft.jsch.SftpATTRS r4 = r1._stat((java.lang.String) r5)     // Catch:{ Exception -> 0x00c9 }
            long r2 = r4.getSize()     // Catch:{ Exception -> 0x00c9 }
        L_0x00c9:
            java.io.File r4 = new java.io.File     // Catch:{ Exception -> 0x0146 }
            r4.<init>(r7)     // Catch:{ Exception -> 0x0146 }
            long r17 = r4.length()     // Catch:{ Exception -> 0x0146 }
            int r4 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x00d9
            if (r4 != 0) goto L_0x00f0
            return
        L_0x00d9:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0146 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0146 }
            r2.<init>()     // Catch:{ Exception -> 0x0146 }
            java.lang.String r3 = "failed to resume for "
            r2.append(r3)     // Catch:{ Exception -> 0x0146 }
            r2.append(r5)     // Catch:{ Exception -> 0x0146 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0146 }
            r0.<init>(r9, r2)     // Catch:{ Exception -> 0x0146 }
            throw r0     // Catch:{ Exception -> 0x0146 }
        L_0x00f0:
            r3 = r2
            if (r0 == 0) goto L_0x0116
            r17 = 0
            java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x0146 }
            r2.<init>(r7)     // Catch:{ Exception -> 0x0146 }
            long r18 = r2.length()     // Catch:{ Exception -> 0x0146 }
            r2 = r24
            r23 = r15
            r14 = r3
            r3 = r17
            r4 = r7
            r17 = r5
            r20 = r6
            r9 = r7
            r6 = r18
            r2.init(r3, r4, r5, r6)     // Catch:{ Exception -> 0x0146 }
            if (r8 != r10) goto L_0x011d
            r0.count(r14)     // Catch:{ Exception -> 0x0146 }
            goto L_0x011d
        L_0x0116:
            r17 = r5
            r20 = r6
            r9 = r7
            r23 = r15
        L_0x011d:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x0134 }
            r2.<init>(r9)     // Catch:{ all -> 0x0134 }
            r3 = r17
            r1._put(r2, r3, r0, r8)     // Catch:{ all -> 0x0131 }
            r2.close()     // Catch:{ Exception -> 0x0146 }
            int r6 = r20 + 1
            r15 = r23
            r9 = 4
            goto L_0x007a
        L_0x0131:
            r0 = move-exception
            r14 = r2
            goto L_0x0136
        L_0x0134:
            r0 = move-exception
            r14 = 0
        L_0x0136:
            if (r14 == 0) goto L_0x013b
            r14.close()     // Catch:{ Exception -> 0x0146 }
        L_0x013b:
            throw r0     // Catch:{ Exception -> 0x0146 }
        L_0x013c:
            return
        L_0x013d:
            com.jcraft.jsch.SftpException r0 = new com.jcraft.jsch.SftpException     // Catch:{ Exception -> 0x0146 }
            java.lang.String r2 = "Copying multiple files, but the destination is missing or a file."
            r3 = 4
            r0.<init>(r3, r2)     // Catch:{ Exception -> 0x0146 }
            throw r0     // Catch:{ Exception -> 0x0146 }
        L_0x0146:
            r0 = move-exception
            boolean r2 = r0 instanceof com.jcraft.jsch.SftpException
            if (r2 != 0) goto L_0x0156
            com.jcraft.jsch.SftpException r2 = new com.jcraft.jsch.SftpException
            java.lang.String r3 = r0.toString()
            r4 = 4
            r2.<init>(r4, r3, r0)
            throw r2
        L_0x0156:
            com.jcraft.jsch.SftpException r0 = (com.jcraft.jsch.SftpException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.put(java.lang.String, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public String pwd() throws SftpException {
        return getCwd();
    }

    public void quit() {
        disconnect();
    }

    public String readlink(String str) throws SftpException {
        try {
            if (this.server_version >= 3) {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                sendREADLINK(Util.str2byte(isUnique(remoteAbsolutePath(str)), this.fEncoding));
                Header header = header(this.buf, new Header());
                int i10 = header.length;
                int i11 = header.type;
                fill(this.buf, i10);
                if (i11 != 101) {
                    if (i11 != 104) {
                        throw new SftpException(4, "");
                    }
                }
                byte[] bArr = null;
                if (i11 == 104) {
                    int i12 = this.buf.getInt();
                    for (int i13 = 0; i13 < i12; i13++) {
                        bArr = this.buf.getString();
                        if (this.server_version <= 3) {
                            this.buf.getString();
                        }
                        SftpATTRS.getATTR(this.buf);
                    }
                    return Util.byte2str(bArr, this.fEncoding);
                }
                throwStatusError(this.buf, this.buf.getInt());
                return null;
            }
            throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public String realpath(String str) throws SftpException {
        try {
            return Util.byte2str(_realpath(remoteAbsolutePath(str)), this.fEncoding);
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void rename(String str, String str2) throws SftpException {
        String str3;
        if (this.server_version >= 2) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                String remoteAbsolutePath = remoteAbsolutePath(str);
                String remoteAbsolutePath2 = remoteAbsolutePath(str2);
                String isUnique = isUnique(remoteAbsolutePath);
                Vector glob_remote = glob_remote(remoteAbsolutePath2);
                int size = glob_remote.size();
                if (size < 2) {
                    if (size == 1) {
                        str3 = (String) glob_remote.elementAt(0);
                    } else if (!isPattern(remoteAbsolutePath2)) {
                        str3 = Util.unquote(remoteAbsolutePath2);
                    } else {
                        throw new SftpException(4, remoteAbsolutePath2);
                    }
                    sendRENAME(Util.str2byte(isUnique, this.fEncoding), Util.str2byte(str3, this.fEncoding));
                    Header header = header(this.buf, new Header());
                    int i10 = header.length;
                    int i11 = header.type;
                    fill(this.buf, i10);
                    if (i11 == 101) {
                        int i12 = this.buf.getInt();
                        if (i12 != 0) {
                            throwStatusError(this.buf, i12);
                            return;
                        }
                        return;
                    }
                    throw new SftpException(4, "");
                }
                throw new SftpException(4, glob_remote.toString());
            } catch (Exception e10) {
                if (!(e10 instanceof SftpException)) {
                    throw new SftpException(4, "", e10);
                }
                throw ((SftpException) e10);
            }
        } else {
            throw new SftpException(8, "The remote sshd is too old to support rename operation.");
        }
    }

    public void rm(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            Header header = new Header();
            int i10 = 0;
            while (i10 < size) {
                sendREMOVE(Util.str2byte((String) glob_remote.elementAt(i10), this.fEncoding));
                header = header(this.buf, header);
                int i11 = header.length;
                int i12 = header.type;
                fill(this.buf, i11);
                if (i12 == 101) {
                    int i13 = this.buf.getInt();
                    if (i13 != 0) {
                        throwStatusError(this.buf, i13);
                    }
                    i10++;
                } else {
                    throw new SftpException(4, "");
                }
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void rmdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            Header header = new Header();
            int i10 = 0;
            while (i10 < size) {
                sendRMDIR(Util.str2byte((String) glob_remote.elementAt(i10), this.fEncoding));
                header = header(this.buf, header);
                int i11 = header.length;
                int i12 = header.type;
                fill(this.buf, i11);
                if (i12 == 101) {
                    int i13 = this.buf.getInt();
                    if (i13 != 0) {
                        throwStatusError(this.buf, i13);
                    }
                    i10++;
                } else {
                    throw new SftpException(4, "");
                }
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    public /* bridge */ /* synthetic */ void setAgentForwarding(boolean z10) {
        super.setAgentForwarding(z10);
    }

    public void setBulkRequests(int i10) throws JSchException {
        if (i10 > 0) {
            this.rq = new RequestQueue(i10);
            return;
        }
        throw new JSchException("setBulkRequests: " + i10 + " must be greater than 0.");
    }

    public /* bridge */ /* synthetic */ void setEnv(String str, String str2) {
        super.setEnv(str, str2);
    }

    public /* bridge */ /* synthetic */ void setEnv(Hashtable hashtable) {
        super.setEnv(hashtable);
    }

    public /* bridge */ /* synthetic */ void setEnv(byte[] bArr, byte[] bArr2) {
        super.setEnv(bArr, bArr2);
    }

    public void setFilenameEncoding(String str) throws SftpException {
        int serverVersion = getServerVersion();
        if (3 > serverVersion || serverVersion > 5 || str.equals("UTF-8")) {
            if (str.equals("UTF-8")) {
                str = "UTF-8";
            }
            this.fEncoding = str;
            this.fEncoding_is_utf8 = str.equals("UTF-8");
            return;
        }
        throw new SftpException(4, "The encoding can not be changed for this sftp server.");
    }

    public void setMtime(String str, int i10) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str2 = (String) glob_remote.elementAt(i11);
                SftpATTRS _stat = _stat(str2);
                _stat.setFLAGS(0);
                _stat.setACMODTIME(_stat.getATime(), i10);
                _setStat(str2, _stat);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public /* bridge */ /* synthetic */ void setPty(boolean z10) {
        super.setPty(z10);
    }

    public /* bridge */ /* synthetic */ void setPtySize(int i10, int i11, int i12, int i13) {
        super.setPtySize(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ void setPtyType(String str) {
        super.setPtyType(str);
    }

    public /* bridge */ /* synthetic */ void setPtyType(String str, int i10, int i11, int i12, int i13) {
        super.setPtyType(str, i10, i11, i12, i13);
    }

    public void setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector glob_remote = glob_remote(remoteAbsolutePath(str));
            int size = glob_remote.size();
            for (int i10 = 0; i10 < size; i10++) {
                _setStat((String) glob_remote.elementAt(i10), sftpATTRS);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public /* bridge */ /* synthetic */ void setTerminalMode(byte[] bArr) {
        super.setTerminalMode(bArr);
    }

    public /* bridge */ /* synthetic */ void setXForwarding(boolean z10) {
        super.setXForwarding(z10);
    }

    public void start() throws JSchException {
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream();
            this.f27585io.setOutputStream(pipedOutputStream);
            this.f27585io.setInputStream(new Channel.MyPipedInputStream(pipedOutputStream, this.rmpsize));
            InputStream inputStream = this.f27585io.f27601in;
            this.io_in = inputStream;
            if (inputStream != null) {
                new RequestSftp().request(getSession(), this);
                this.buf = new Buffer(this.lmpsize);
                this.packet = new Packet(this.buf);
                this.obuf = new Buffer(this.rmpsize);
                this.opacket = new Packet(this.obuf);
                sendINIT();
                Header header = header(this.buf, new Header());
                int i10 = header.length;
                if (i10 <= 262144) {
                    this.server_version = header.rid;
                    this.extensions = new Hashtable();
                    if (i10 > 0) {
                        fill(this.buf, i10);
                        while (i10 > 0) {
                            byte[] string = this.buf.getString();
                            int length = i10 - (string.length + 4);
                            byte[] string2 = this.buf.getString();
                            i10 = length - (string2.length + 4);
                            this.extensions.put(Util.byte2str(string), Util.byte2str(string2));
                        }
                    }
                    if (this.extensions.get("posix-rename@openssh.com") != null) {
                        if (this.extensions.get("posix-rename@openssh.com").equals(TerminalMeta.ANDROID)) {
                            this.extension_posix_rename = true;
                        }
                    }
                    if (this.extensions.get("statvfs@openssh.com") != null && this.extensions.get("statvfs@openssh.com").equals("2")) {
                        this.extension_statvfs = true;
                    }
                    if (this.extensions.get("hardlink@openssh.com") != null && this.extensions.get("hardlink@openssh.com").equals(TerminalMeta.ANDROID)) {
                        this.extension_hardlink = true;
                    }
                    this.lcwd = new File(com.alibaba.android.arouter.utils.b.f17338h).getCanonicalPath();
                    return;
                }
                throw new SftpException(4, "Received message is too long: " + i10);
            }
            throw new JSchException("channel is down");
        } catch (Exception e10) {
            if (!(e10 instanceof JSchException)) {
                throw new JSchException(e10.toString(), e10);
            }
            throw ((JSchException) e10);
        }
    }

    public SftpATTRS stat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _stat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public SftpStatVFS statVFS(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _statVFS(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e10) {
            if (!(e10 instanceof SftpException)) {
                throw new SftpException(4, "", e10);
            }
            throw ((SftpException) e10);
        }
    }

    public void symlink(String str, String str2) throws SftpException {
        if (this.server_version >= 3) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                String remoteAbsolutePath = remoteAbsolutePath(str);
                String remoteAbsolutePath2 = remoteAbsolutePath(str2);
                String isUnique = isUnique(remoteAbsolutePath);
                int i10 = 0;
                if (str.charAt(0) != '/') {
                    String cwd2 = getCwd();
                    int length = cwd2.length();
                    if (!cwd2.endsWith(b.K)) {
                        i10 = 1;
                    }
                    isUnique = isUnique.substring(length + i10);
                }
                if (!isPattern(remoteAbsolutePath2)) {
                    sendSYMLINK(Util.str2byte(isUnique, this.fEncoding), Util.str2byte(Util.unquote(remoteAbsolutePath2), this.fEncoding));
                    Header header = header(this.buf, new Header());
                    int i11 = header.length;
                    int i12 = header.type;
                    fill(this.buf, i11);
                    if (i12 == 101) {
                        int i13 = this.buf.getInt();
                        if (i13 != 0) {
                            throwStatusError(this.buf, i13);
                            return;
                        }
                        return;
                    }
                    throw new SftpException(4, "");
                }
                throw new SftpException(4, remoteAbsolutePath2);
            } catch (Exception e10) {
                if (!(e10 instanceof SftpException)) {
                    throw new SftpException(4, "", e10);
                }
                throw ((SftpException) e10);
            }
        } else {
            throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
        }
    }

    public String version() {
        return this.version;
    }
}
