package org.apache.commons.net.telnet;

import kl.a;

public class InvalidTelnetOptionException extends Exception {
    private static final long serialVersionUID = -2516777155928793597L;
    private final String msg;
    private final int optionCode;

    public InvalidTelnetOptionException(String str, int i10) {
        this.optionCode = i10;
        this.msg = str;
    }

    public String getMessage() {
        return this.msg + a.f87086c + this.optionCode;
    }
}
