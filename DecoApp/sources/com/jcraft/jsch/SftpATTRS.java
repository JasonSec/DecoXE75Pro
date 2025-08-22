package com.jcraft.jsch;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Date;

public class SftpATTRS {
    public static final int SSH_FILEXFER_ATTR_ACMODTIME = 8;
    public static final int SSH_FILEXFER_ATTR_EXTENDED = Integer.MIN_VALUE;
    public static final int SSH_FILEXFER_ATTR_PERMISSIONS = 4;
    public static final int SSH_FILEXFER_ATTR_SIZE = 1;
    public static final int SSH_FILEXFER_ATTR_UIDGID = 2;
    static final int S_IEXEC = 64;
    static final int S_IFBLK = 24576;
    static final int S_IFCHR = 8192;
    static final int S_IFDIR = 16384;
    static final int S_IFIFO = 4096;
    static final int S_IFLNK = 40960;
    static final int S_IFMT = 61440;
    static final int S_IFREG = 32768;
    static final int S_IFSOCK = 49152;
    static final int S_IREAD = 256;
    static final int S_IRGRP = 32;
    static final int S_IROTH = 4;
    static final int S_IRUSR = 256;
    static final int S_ISGID = 1024;
    static final int S_ISUID = 2048;
    static final int S_ISVTX = 512;
    static final int S_IWGRP = 16;
    static final int S_IWOTH = 2;
    static final int S_IWRITE = 128;
    static final int S_IWUSR = 128;
    static final int S_IXGRP = 8;
    static final int S_IXOTH = 1;
    static final int S_IXUSR = 64;
    private static final int pmask = 4095;
    int atime;
    String[] extended = null;
    int flags = 0;
    int gid;
    int mtime;
    int permissions;
    long size;
    int uid;

    private SftpATTRS() {
    }

    static SftpATTRS getATTR(Buffer buffer) {
        int i10;
        SftpATTRS sftpATTRS = new SftpATTRS();
        int i11 = buffer.getInt();
        sftpATTRS.flags = i11;
        if ((i11 & 1) != 0) {
            sftpATTRS.size = buffer.getLong();
        }
        if ((sftpATTRS.flags & 2) != 0) {
            sftpATTRS.uid = buffer.getInt();
            sftpATTRS.gid = buffer.getInt();
        }
        if ((sftpATTRS.flags & 4) != 0) {
            sftpATTRS.permissions = buffer.getInt();
        }
        if ((sftpATTRS.flags & 8) != 0) {
            sftpATTRS.atime = buffer.getInt();
        }
        if ((sftpATTRS.flags & 8) != 0) {
            sftpATTRS.mtime = buffer.getInt();
        }
        if ((sftpATTRS.flags & Integer.MIN_VALUE) != 0 && (i10 = buffer.getInt()) > 0) {
            sftpATTRS.extended = new String[(i10 * 2)];
            for (int i12 = 0; i12 < i10; i12++) {
                int i13 = i12 * 2;
                sftpATTRS.extended[i13] = Util.byte2str(buffer.getString());
                sftpATTRS.extended[i13 + 1] = Util.byte2str(buffer.getString());
            }
        }
        return sftpATTRS;
    }

    private boolean isType(int i10) {
        return (this.flags & 4) != 0 && (this.permissions & S_IFMT) == i10;
    }

    /* access modifiers changed from: package-private */
    public void dump(Buffer buffer) {
        int length;
        buffer.putInt(this.flags);
        if ((this.flags & 1) != 0) {
            buffer.putLong(this.size);
        }
        if ((this.flags & 2) != 0) {
            buffer.putInt(this.uid);
            buffer.putInt(this.gid);
        }
        if ((this.flags & 4) != 0) {
            buffer.putInt(this.permissions);
        }
        if ((this.flags & 8) != 0) {
            buffer.putInt(this.atime);
        }
        if ((this.flags & 8) != 0) {
            buffer.putInt(this.mtime);
        }
        if ((this.flags & Integer.MIN_VALUE) != 0 && (length = this.extended.length / 2) > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                buffer.putString(Util.str2byte(this.extended[i11]));
                buffer.putString(Util.str2byte(this.extended[i11 + 1]));
            }
        }
    }

    public int getATime() {
        return this.atime;
    }

    public String getAtimeString() {
        return new Date(((long) this.atime) * 1000).toString();
    }

    public String[] getExtended() {
        return this.extended;
    }

    public int getFlags() {
        return this.flags;
    }

    public int getGId() {
        return this.gid;
    }

    public int getMTime() {
        return this.mtime;
    }

    public String getMtimeString() {
        return new Date(((long) this.mtime) * 1000).toString();
    }

    public int getPermissions() {
        return this.permissions;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getPermissionsString() {
        /*
            r8 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r1 = 10
            r0.<init>(r1)
            boolean r1 = r8.isDir()
            r2 = 45
            if (r1 == 0) goto L_0x0015
            r1 = 100
        L_0x0011:
            r0.append(r1)
            goto L_0x0021
        L_0x0015:
            boolean r1 = r8.isLink()
            if (r1 == 0) goto L_0x001e
            r1 = 108(0x6c, float:1.51E-43)
            goto L_0x0011
        L_0x001e:
            r0.append(r2)
        L_0x0021:
            int r1 = r8.permissions
            r1 = r1 & 256(0x100, float:3.59E-43)
            r3 = 114(0x72, float:1.6E-43)
            if (r1 == 0) goto L_0x002d
            r0.append(r3)
            goto L_0x0030
        L_0x002d:
            r0.append(r2)
        L_0x0030:
            int r1 = r8.permissions
            r1 = r1 & 128(0x80, float:1.794E-43)
            r4 = 119(0x77, float:1.67E-43)
            if (r1 == 0) goto L_0x003c
            r0.append(r4)
            goto L_0x003f
        L_0x003c:
            r0.append(r2)
        L_0x003f:
            int r1 = r8.permissions
            r5 = r1 & 2048(0x800, float:2.87E-42)
            r6 = 115(0x73, float:1.61E-43)
            r7 = 120(0x78, float:1.68E-43)
            if (r5 == 0) goto L_0x004d
            r0.append(r6)
            goto L_0x0058
        L_0x004d:
            r1 = r1 & 64
            if (r1 == 0) goto L_0x0055
            r0.append(r7)
            goto L_0x0058
        L_0x0055:
            r0.append(r2)
        L_0x0058:
            int r1 = r8.permissions
            r1 = r1 & 32
            if (r1 == 0) goto L_0x0062
            r0.append(r3)
            goto L_0x0065
        L_0x0062:
            r0.append(r2)
        L_0x0065:
            int r1 = r8.permissions
            r1 = r1 & 16
            if (r1 == 0) goto L_0x006f
            r0.append(r4)
            goto L_0x0072
        L_0x006f:
            r0.append(r2)
        L_0x0072:
            int r1 = r8.permissions
            r5 = r1 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L_0x007c
            r0.append(r6)
            goto L_0x0087
        L_0x007c:
            r1 = r1 & 8
            if (r1 == 0) goto L_0x0084
            r0.append(r7)
            goto L_0x0087
        L_0x0084:
            r0.append(r2)
        L_0x0087:
            int r1 = r8.permissions
            r1 = r1 & 4
            if (r1 == 0) goto L_0x0091
            r0.append(r3)
            goto L_0x0094
        L_0x0091:
            r0.append(r2)
        L_0x0094:
            int r1 = r8.permissions
            r1 = r1 & 2
            if (r1 == 0) goto L_0x009e
            r0.append(r4)
            goto L_0x00a1
        L_0x009e:
            r0.append(r2)
        L_0x00a1:
            int r1 = r8.permissions
            r1 = r1 & 1
            if (r1 == 0) goto L_0x00ab
            r0.append(r7)
            goto L_0x00ae
        L_0x00ab:
            r0.append(r2)
        L_0x00ae:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.SftpATTRS.getPermissionsString():java.lang.String");
    }

    public long getSize() {
        return this.size;
    }

    public int getUId() {
        return this.uid;
    }

    public boolean isBlk() {
        return isType(S_IFBLK);
    }

    public boolean isChr() {
        return isType(8192);
    }

    public boolean isDir() {
        return isType(16384);
    }

    public boolean isFifo() {
        return isType(4096);
    }

    public boolean isLink() {
        return isType(S_IFLNK);
    }

    public boolean isReg() {
        return isType(32768);
    }

    public boolean isSock() {
        return isType(49152);
    }

    /* access modifiers changed from: package-private */
    public int length() {
        int i10 = this.flags;
        int i11 = (i10 & 1) != 0 ? 12 : 4;
        if ((i10 & 2) != 0) {
            i11 += 8;
        }
        if ((i10 & 4) != 0) {
            i11 += 4;
        }
        if ((i10 & 8) != 0) {
            i11 += 8;
        }
        if ((i10 & Integer.MIN_VALUE) != 0) {
            i11 += 4;
            int length = this.extended.length / 2;
            if (length > 0) {
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = i12 * 2;
                    i11 = i11 + 4 + this.extended[i13].length() + 4 + this.extended[i13 + 1].length();
                }
            }
        }
        return i11;
    }

    public void setACMODTIME(int i10, int i11) {
        this.flags |= 8;
        this.atime = i10;
        this.mtime = i11;
    }

    /* access modifiers changed from: package-private */
    public void setFLAGS(int i10) {
        this.flags = i10;
    }

    public void setPERMISSIONS(int i10) {
        this.flags |= 4;
        this.permissions = (i10 & 4095) | (this.permissions & -4096);
    }

    public void setSIZE(long j10) {
        this.flags |= 1;
        this.size = j10;
    }

    public void setUIDGID(int i10, int i11) {
        this.flags |= 2;
        this.uid = i10;
        this.gid = i11;
    }

    public String toString() {
        return getPermissionsString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getUId() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getGId() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getSize() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getMtimeString();
    }
}
