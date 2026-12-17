package com.nextbillion.groww.core.security.integrity.models;

import androidx.annotation.Keep;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.bh50;
import defpackage.ik40;
import defpackage.l4q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/nextbillion/groww/core/security/integrity/models/PlayIntegrityResponse;", "", "customAttributes", "Lcom/nextbillion/groww/core/security/integrity/models/CustomAttributes;", "isUserTrusted", "", "timestamp", "", "<init>", "(Lcom/nextbillion/groww/core/security/integrity/models/CustomAttributes;ZLjava/lang/String;)V", "getCustomAttributes", "()Lcom/nextbillion/groww/core/security/integrity/models/CustomAttributes;", "()Z", "getTimestamp", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "core"}, k = 1, mv = {2, 3, 0}, xi = SyslogConstants.LOG_LPR)
public final /* data */ class PlayIntegrityResponse {
    public static final int $stable = 8;

    @bh50("customAttributes")
    @NotNull
    private final CustomAttributes customAttributes;

    @bh50("isUserTrusted")
    private final boolean isUserTrusted;

    @bh50("timestamp")
    @NotNull
    private final String timestamp;

    public PlayIntegrityResponse(CustomAttributes customAttributes, boolean z, String str) {
        customAttributes.getClass();
        str.getClass();
        this.customAttributes = customAttributes;
        this.isUserTrusted = z;
        this.timestamp = str;
    }

    public static /* synthetic */ PlayIntegrityResponse copy$default(PlayIntegrityResponse playIntegrityResponse, CustomAttributes customAttributes, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            customAttributes = playIntegrityResponse.customAttributes;
        }
        if ((i & 2) != 0) {
            z = playIntegrityResponse.isUserTrusted;
        }
        if ((i & 4) != 0) {
            str = playIntegrityResponse.timestamp;
        }
        return playIntegrityResponse.copy(customAttributes, z, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomAttributes getCustomAttributes() {
        return this.customAttributes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsUserTrusted() {
        return this.isUserTrusted;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final PlayIntegrityResponse copy(CustomAttributes customAttributes, boolean isUserTrusted, String timestamp) {
        customAttributes.getClass();
        timestamp.getClass();
        return new PlayIntegrityResponse(customAttributes, isUserTrusted, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayIntegrityResponse)) {
            return false;
        }
        PlayIntegrityResponse playIntegrityResponse = (PlayIntegrityResponse) other;
        return Intrinsics.g(this.customAttributes, playIntegrityResponse.customAttributes) && this.isUserTrusted == playIntegrityResponse.isUserTrusted && Intrinsics.g(this.timestamp, playIntegrityResponse.timestamp);
    }

    @NotNull
    public final CustomAttributes getCustomAttributes() {
        return this.customAttributes;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode() + l4q.d(this.customAttributes.hashCode() * 31, 31, this.isUserTrusted);
    }

    public final boolean isUserTrusted() {
        return this.isUserTrusted;
    }

    @NotNull
    public String toString() {
        CustomAttributes customAttributes = this.customAttributes;
        boolean z = this.isUserTrusted;
        String str = this.timestamp;
        StringBuilder sb = new StringBuilder("PlayIntegrityResponse(customAttributes=");
        sb.append(customAttributes);
        sb.append(", isUserTrusted=");
        sb.append(z);
        sb.append(", timestamp=");
        return ik40.p(sb, str, ")");
    }
}
