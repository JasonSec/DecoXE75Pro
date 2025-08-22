package com.tplink.tpm5.component.network.client.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface FingClientTypeGroup {
    public static final String FING_GROUP_AUDIO_VIDEO = "Audio & Video";
    public static final String FING_GROUP_HOME_OFFICE = "Home & Office";
    public static final String FING_GROUP_IOT_DEVICE = "IoT Device";
    public static final String FING_GROUP_MOBILE = "Mobile";
    public static final String FING_GROUP_MORE = "More";
    public static final String FING_GROUP_NETWORK = "Network";
}
