package jcifs.smb;

import tl.j;

public class DfsReferral extends SmbException {
    private static final long serialVersionUID = 1486630733410281686L;
    private final j data;

    public DfsReferral(j jVar) {
        this.data = jVar;
    }

    public j getData() {
        return this.data;
    }

    public String toString() {
        return this.data.toString();
    }
}
