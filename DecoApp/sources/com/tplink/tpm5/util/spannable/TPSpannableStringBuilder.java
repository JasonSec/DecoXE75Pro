package com.tplink.tpm5.util.spannable;

import android.text.SpannableStringBuilder;
import java.io.Serializable;

public class TPSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
    public TPSpannableStringBuilder() {
        this("");
    }

    public TPSpannableStringBuilder(CharSequence charSequence) {
        super(charSequence);
    }
}
