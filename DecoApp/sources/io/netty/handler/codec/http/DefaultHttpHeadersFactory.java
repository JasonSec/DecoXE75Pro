package io.netty.handler.codec.http;

import io.netty.handler.codec.DefaultHeaders;
import io.netty.util.internal.ObjectUtil;

public final class DefaultHttpHeadersFactory implements HttpHeadersFactory {
    private static final DefaultHttpHeadersFactory DEFAULT;
    private static final DefaultHttpHeadersFactory DEFAULT_COMBINING;
    /* access modifiers changed from: private */
    public static final DefaultHeaders.NameValidator<CharSequence> DEFAULT_NAME_VALIDATOR;
    private static final DefaultHttpHeadersFactory DEFAULT_NO_VALIDATION;
    private static final DefaultHttpHeadersFactory DEFAULT_TRAILER;
    private static final DefaultHeaders.NameValidator<CharSequence> DEFAULT_TRAILER_NAME_VALIDATOR;
    private static final DefaultHeaders.ValueValidator<CharSequence> DEFAULT_VALUE_VALIDATOR;
    private static final DefaultHeaders.NameValidator<CharSequence> NO_NAME_VALIDATOR;
    private static final DefaultHeaders.ValueValidator<CharSequence> NO_VALUE_VALIDATOR;
    private final boolean combiningHeaders;
    private final DefaultHeaders.NameValidator<CharSequence> nameValidator;
    private final DefaultHeaders.ValueValidator<CharSequence> valueValidator;

    static {
        AnonymousClass1 r02 = new DefaultHeaders.NameValidator<CharSequence>() {
            public void validateName(CharSequence charSequence) {
                if (charSequence == null || charSequence.length() == 0) {
                    throw new IllegalArgumentException("empty headers are not allowed [" + charSequence + ']');
                }
                int validateToken = HttpHeaderValidationUtil.validateToken(charSequence);
                if (validateToken != -1) {
                    throw new IllegalArgumentException("a header name can only contain \"token\" characters, but found invalid character 0x" + Integer.toHexString(charSequence.charAt(validateToken)) + " at index " + validateToken + " of header '" + charSequence + "'.");
                }
            }
        };
        DEFAULT_NAME_VALIDATOR = r02;
        AnonymousClass2 r12 = new DefaultHeaders.ValueValidator<CharSequence>() {
            public void validate(CharSequence charSequence) {
                int validateValidHeaderValue = HttpHeaderValidationUtil.validateValidHeaderValue(charSequence);
                if (validateValidHeaderValue != -1) {
                    throw new IllegalArgumentException("a header value contains prohibited character 0x" + Integer.toHexString(charSequence.charAt(validateValidHeaderValue)) + " at index " + validateValidHeaderValue + '.');
                }
            }
        };
        DEFAULT_VALUE_VALIDATOR = r12;
        AnonymousClass3 r22 = new DefaultHeaders.NameValidator<CharSequence>() {
            public void validateName(CharSequence charSequence) {
                DefaultHttpHeadersFactory.DEFAULT_NAME_VALIDATOR.validateName(charSequence);
                if (HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(charSequence)) {
                    throw new IllegalArgumentException("prohibited trailing header: " + charSequence);
                }
            }
        };
        DEFAULT_TRAILER_NAME_VALIDATOR = r22;
        DefaultHeaders.NameValidator<CharSequence> nameValidator2 = DefaultHeaders.NameValidator.NOT_NULL;
        NO_NAME_VALIDATOR = nameValidator2;
        DefaultHeaders.ValueValidator<?> valueValidator2 = DefaultHeaders.ValueValidator.NO_VALIDATION;
        NO_VALUE_VALIDATOR = valueValidator2;
        DefaultHttpHeadersFactory defaultHttpHeadersFactory = new DefaultHttpHeadersFactory(r02, r12, false);
        DEFAULT = defaultHttpHeadersFactory;
        DEFAULT_TRAILER = new DefaultHttpHeadersFactory(r22, r12, false);
        DEFAULT_COMBINING = new DefaultHttpHeadersFactory(defaultHttpHeadersFactory.nameValidator, defaultHttpHeadersFactory.valueValidator, true);
        DEFAULT_NO_VALIDATION = new DefaultHttpHeadersFactory(nameValidator2, valueValidator2, false);
    }

    private DefaultHttpHeadersFactory(DefaultHeaders.NameValidator<CharSequence> nameValidator2, DefaultHeaders.ValueValidator<CharSequence> valueValidator2, boolean z10) {
        this.nameValidator = (DefaultHeaders.NameValidator) ObjectUtil.checkNotNull(nameValidator2, "nameValidator");
        this.valueValidator = (DefaultHeaders.ValueValidator) ObjectUtil.checkNotNull(valueValidator2, "valueValidator");
        this.combiningHeaders = z10;
    }

    public static DefaultHttpHeadersFactory headersFactory() {
        return DEFAULT;
    }

    public static DefaultHttpHeadersFactory trailersFactory() {
        return DEFAULT_TRAILER;
    }

    public DefaultHeaders.NameValidator<CharSequence> getNameValidator() {
        return this.nameValidator;
    }

    public DefaultHeaders.ValueValidator<CharSequence> getValueValidator() {
        return this.valueValidator;
    }

    public boolean isCombiningHeaders() {
        return this.combiningHeaders;
    }

    public boolean isValidatingHeaderNames() {
        return this.nameValidator != NO_NAME_VALIDATOR;
    }

    public boolean isValidatingHeaderValues() {
        return this.valueValidator != NO_VALUE_VALIDATOR;
    }

    public HttpHeaders newEmptyHeaders() {
        return isCombiningHeaders() ? new CombinedHttpHeaders(getNameValidator(), getValueValidator(), 2) : new DefaultHttpHeaders(getNameValidator(), getValueValidator(), 2);
    }

    public HttpHeaders newHeaders() {
        return isCombiningHeaders() ? new CombinedHttpHeaders(getNameValidator(), getValueValidator()) : new DefaultHttpHeaders(getNameValidator(), getValueValidator());
    }

    public DefaultHttpHeadersFactory withCombiningHeaders(boolean z10) {
        return this.combiningHeaders == z10 ? this : new DefaultHttpHeadersFactory(this.nameValidator, this.valueValidator, z10);
    }

    public DefaultHttpHeadersFactory withNameValidation(boolean z10) {
        return withNameValidator(z10 ? DEFAULT_NAME_VALIDATOR : NO_NAME_VALIDATOR);
    }

    public DefaultHttpHeadersFactory withNameValidator(DefaultHeaders.NameValidator<CharSequence> nameValidator2) {
        return this.nameValidator == ObjectUtil.checkNotNull(nameValidator2, "validator") ? this : (nameValidator2 == DEFAULT_NAME_VALIDATOR && this.valueValidator == DEFAULT_VALUE_VALIDATOR) ? this.combiningHeaders ? DEFAULT_COMBINING : DEFAULT : new DefaultHttpHeadersFactory(nameValidator2, this.valueValidator, this.combiningHeaders);
    }

    public DefaultHttpHeadersFactory withValidation(boolean z10) {
        DefaultHttpHeadersFactory defaultHttpHeadersFactory = DEFAULT;
        return (this != defaultHttpHeadersFactory || z10) ? (this != DEFAULT_NO_VALIDATION || !z10) ? withNameValidation(z10).withValueValidation(z10) : defaultHttpHeadersFactory : DEFAULT_NO_VALIDATION;
    }

    public DefaultHttpHeadersFactory withValueValidation(boolean z10) {
        return withValueValidator(z10 ? DEFAULT_VALUE_VALIDATOR : NO_VALUE_VALIDATOR);
    }

    public DefaultHttpHeadersFactory withValueValidator(DefaultHeaders.ValueValidator<CharSequence> valueValidator2) {
        if (this.valueValidator == ObjectUtil.checkNotNull(valueValidator2, "validator")) {
            return this;
        }
        DefaultHeaders.NameValidator<CharSequence> nameValidator2 = this.nameValidator;
        return (nameValidator2 == DEFAULT_NAME_VALIDATOR && valueValidator2 == DEFAULT_VALUE_VALIDATOR) ? this.combiningHeaders ? DEFAULT_COMBINING : DEFAULT : new DefaultHttpHeadersFactory(nameValidator2, valueValidator2, this.combiningHeaders);
    }
}
