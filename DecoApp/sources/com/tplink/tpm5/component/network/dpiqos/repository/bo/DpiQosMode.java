package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DpiQosMode {
    public static final String CUSTOM = "custom";
    public static final String FILE_TRANSFER = "file_transfer";
    public static final String GAME = "game";
    public static final String ONLINE_CONFERENCE = "online_conference";
    public static final String SOCIAL = "social";
    public static final String STREAMING_MEDIA = "streaming_media";
}
