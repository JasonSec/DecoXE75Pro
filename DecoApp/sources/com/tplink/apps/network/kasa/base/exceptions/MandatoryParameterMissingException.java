package com.tplink.apps.network.kasa.base.exceptions;

public class MandatoryParameterMissingException extends InvalidRequestException {
    public MandatoryParameterMissingException(String str) {
        super("Mandatory parameter missing: " + str);
    }
}
