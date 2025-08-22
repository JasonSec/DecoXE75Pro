package com.jcraft.jsch;

public class SftpStatVFS {
    int atime;
    private long bavail;
    private long bfree;
    private long blocks;
    private long bsize;
    String[] extended = null;
    private long favail;
    private long ffree;
    private long files;
    private long flag;
    int flags = 0;
    private long frsize;
    private long fsid;
    int gid;
    int mtime;
    private long namemax;
    int permissions;
    long size;
    int uid;

    private SftpStatVFS() {
    }

    static SftpStatVFS getStatVFS(Buffer buffer) {
        SftpStatVFS sftpStatVFS = new SftpStatVFS();
        sftpStatVFS.bsize = buffer.getLong();
        sftpStatVFS.frsize = buffer.getLong();
        sftpStatVFS.blocks = buffer.getLong();
        sftpStatVFS.bfree = buffer.getLong();
        sftpStatVFS.bavail = buffer.getLong();
        sftpStatVFS.files = buffer.getLong();
        sftpStatVFS.ffree = buffer.getLong();
        sftpStatVFS.favail = buffer.getLong();
        sftpStatVFS.fsid = buffer.getLong();
        int i10 = (int) buffer.getLong();
        sftpStatVFS.namemax = buffer.getLong();
        long j10 = 0;
        long j11 = (i10 & 1) != 0 ? 1 : 0;
        sftpStatVFS.flag = j11;
        if ((i10 & 2) != 0) {
            j10 = 2;
        }
        sftpStatVFS.flag = j11 | j10;
        return sftpStatVFS;
    }

    public long getAvail() {
        return (getFragmentSize() * getFreeBlocks()) / 1024;
    }

    public long getAvailBlocks() {
        return this.bavail;
    }

    public long getAvailForNonRoot() {
        return (getFragmentSize() * getAvailBlocks()) / 1024;
    }

    public long getAvailINodes() {
        return this.favail;
    }

    public long getBlockSize() {
        return this.bsize;
    }

    public long getBlocks() {
        return this.blocks;
    }

    public int getCapacity() {
        return (int) (((getBlocks() - getFreeBlocks()) * 100) / getBlocks());
    }

    public long getFileSystemID() {
        return this.fsid;
    }

    public long getFragmentSize() {
        return this.frsize;
    }

    public long getFreeBlocks() {
        return this.bfree;
    }

    public long getFreeINodes() {
        return this.ffree;
    }

    public long getINodes() {
        return this.files;
    }

    public long getMaximumFilenameLength() {
        return this.namemax;
    }

    public long getMountFlag() {
        return this.flag;
    }

    public long getSize() {
        return (getFragmentSize() * getBlocks()) / 1024;
    }

    public long getUsed() {
        return (getFragmentSize() * (getBlocks() - getFreeBlocks())) / 1024;
    }
}
