package com.jcraft.jsch;

import kl.a;

public class SftpException extends Exception {
    private Throwable cause;

    /* renamed from: id  reason: collision with root package name */
    public int f27607id;

    public SftpException(int i10, String str) {
        super(str);
        this.cause = null;
        this.f27607id = i10;
    }

    public SftpException(int i10, String str, Throwable th2) {
        super(str);
        this.f27607id = i10;
        this.cause = th2;
    }

    public Throwable getCause() {
        return this.cause;
    }

    public String toString() {
        return this.f27607id + a.f87086c + getMessage();
    }
}
