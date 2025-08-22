package com.tplink.tmp.transport.tls.scp.bo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.util.encoders.h;

public class ScpFileStatusBean {
    private static final int FILE_ACCESS_R = 4;
    private static final int FILE_ACCESS_W = 2;
    private static final int FILE_ACCESS_X = 1;
    private static final int FILE_BUFFER_SIZE = 1024;
    private static final int FILE_CHECKSUM_SIZE = 32;
    private String checksum;
    private ScpFileDateBean date;
    private String permissions;
    private long size;

    public ScpFileStatusBean() {
    }

    public ScpFileStatusBean(long j10, String str, String str2, ScpFileDateBean scpFileDateBean) {
        this.size = j10;
        this.permissions = str;
        this.checksum = str2;
        this.date = scpFileDateBean;
    }

    public ScpFileStatusBean(File file) {
        this.size = file.length();
        this.permissions = fileAccess(file);
        this.checksum = fileChecksum(file);
        this.date = new ScpFileDateBean(file.lastModified(), file.lastModified());
    }

    private String fileAccess(File file) {
        int i10 = file.canRead() ? 4 : 0;
        if (file.canWrite()) {
            i10 += 2;
        }
        if (file.canExecute()) {
            i10++;
        }
        return "0" + i10 + i10 + i10;
    }

    private String fileChecksum(File file) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            e0 e0Var = new e0();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    e0Var.update(bArr, 0, read);
                } else {
                    byte[] bArr2 = new byte[32];
                    e0Var.doFinal(bArr2, 0);
                    String j10 = h.j(bArr2);
                    fileInputStream.close();
                    return j10;
                }
            }
        } catch (IOException unused) {
            return null;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public String getChecksum() {
        return this.checksum;
    }

    public ScpFileDateBean getDate() {
        return this.date;
    }

    public String getPermissions() {
        return this.permissions;
    }

    public long getSize() {
        return this.size;
    }

    public void setChecksum(String str) {
        this.checksum = str;
    }

    public void setDate(ScpFileDateBean scpFileDateBean) {
        this.date = scpFileDateBean;
    }

    public void setPermissions(String str) {
        this.permissions = str;
    }

    public void setSize(long j10) {
        this.size = j10;
    }
}
