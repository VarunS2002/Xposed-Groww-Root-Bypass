package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-21a9944a44681e57ef900effb6fe524c7ea163245008a6decfd0ada2954fa897 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0016\u0010\u001dR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0011\u0010\u001dR\u001c\u0010$\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010'\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001c\u0010,\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\f\u0010+¨\u0006-"}, d2 = {"Luva;", "Landroid/os/Parcelable;", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "a", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "integrityEnabled", "b", "g", "isRootEnabled", "h", "isUsbDebuggingEnabled", DateTokenConverter.CONVERTER_KEY, "f", "isRootCloakingEnabled", "e", "isDeviceValid", "Lclm;", "Lclm;", "()Lclm;", "upeImplementation", "gupiImplementation", "", "Ljava/lang/String;", "getDisplayMessageGupi", "()Ljava/lang/String;", "displayMessageGupi", IntegerTokenConverter.CONVERTER_KEY, "getDisplayMessageUpe", "displayMessageUpe", "Lblm;", "j", "Lblm;", "()Lblm;", "errors", "groww-upi"}, k = 1, mv = {2, 3, 0}, xi = SyslogConstants.LOG_LPR)
public final /* data */ class uva implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<uva> CREATOR = new lga(14);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @bh50("integrityEnabled")
    @Nullable
    private final Boolean integrityEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @bh50("isRootEnabled")
    @Nullable
    private final Boolean isRootEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @bh50("isUsbDebuggingEnabled")
    @Nullable
    private final Boolean isUsbDebuggingEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @bh50("isRootCloakingEnabled")
    @Nullable
    private final Boolean isRootCloakingEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @bh50("isDeviceValid")
    @Nullable
    private final Boolean isDeviceValid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @bh50("upeImplementation")
    @Nullable
    private final clm upeImplementation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @bh50("gupiImplementation")
    @Nullable
    private final clm gupiImplementation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @bh50("displayMessageGupi")
    @Nullable
    private final String displayMessageGupi;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @bh50("displayMessageUpe")
    @Nullable
    private final String displayMessageUpe;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @bh50("integrityErrors")
    @Nullable
    private final blm errors;

    public uva(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, clm clmVar, clm clmVar2, String str, String str2, blm blmVar) {
        this.integrityEnabled = bool;
        this.isRootEnabled = bool2;
        this.isUsbDebuggingEnabled = bool3;
        this.isRootCloakingEnabled = bool4;
        this.isDeviceValid = bool5;
        this.upeImplementation = clmVar;
        this.gupiImplementation = clmVar2;
        this.displayMessageGupi = str;
        this.displayMessageUpe = str2;
        this.errors = blmVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final blm getErrors() {
        return this.errors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final clm getGupiImplementation() {
        return this.gupiImplementation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIntegrityEnabled() {
        return this.integrityEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final clm getUpeImplementation() {
        return this.upeImplementation;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getIsDeviceValid() {
        return this.isDeviceValid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uva)) {
            return false;
        }
        uva uvaVar = (uva) obj;
        return Intrinsics.g(this.integrityEnabled, uvaVar.integrityEnabled) && Intrinsics.g(this.isRootEnabled, uvaVar.isRootEnabled) && Intrinsics.g(this.isUsbDebuggingEnabled, uvaVar.isUsbDebuggingEnabled) && Intrinsics.g(this.isRootCloakingEnabled, uvaVar.isRootCloakingEnabled) && Intrinsics.g(this.isDeviceValid, uvaVar.isDeviceValid) && this.upeImplementation == uvaVar.upeImplementation && this.gupiImplementation == uvaVar.gupiImplementation && Intrinsics.g(this.displayMessageGupi, uvaVar.displayMessageGupi) && Intrinsics.g(this.displayMessageUpe, uvaVar.displayMessageUpe) && Intrinsics.g(this.errors, uvaVar.errors);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsRootCloakingEnabled() {
        return this.isRootCloakingEnabled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsRootEnabled() {
        return this.isRootEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getIsUsbDebuggingEnabled() {
        return this.isUsbDebuggingEnabled;
    }

    public final int hashCode() {
        Boolean bool = this.integrityEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isRootEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isUsbDebuggingEnabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isRootCloakingEnabled;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isDeviceValid;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        clm clmVar = this.upeImplementation;
        int iHashCode6 = (iHashCode5 + (clmVar == null ? 0 : clmVar.hashCode())) * 31;
        clm clmVar2 = this.gupiImplementation;
        int iHashCode7 = (iHashCode6 + (clmVar2 == null ? 0 : clmVar2.hashCode())) * 31;
        String str = this.displayMessageGupi;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayMessageUpe;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        blm blmVar = this.errors;
        return iHashCode9 + (blmVar != null ? blmVar.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.integrityEnabled;
        Boolean bool2 = this.isRootEnabled;
        Boolean bool3 = this.isUsbDebuggingEnabled;
        Boolean bool4 = this.isRootCloakingEnabled;
        Boolean bool5 = this.isDeviceValid;
        clm clmVar = this.upeImplementation;
        clm clmVar2 = this.gupiImplementation;
        String str = this.displayMessageGupi;
        String str2 = this.displayMessageUpe;
        blm blmVar = this.errors;
        StringBuilder sbT = ik40.t(bool, bool2, "DeviceIntegrityConfig(integrityEnabled=", ", isRootEnabled=", ", isUsbDebuggingEnabled=");
        nd40.A(sbT, bool3, ", isRootCloakingEnabled=", bool4, ", isDeviceValid=");
        sbT.append(bool5);
        sbT.append(", upeImplementation=");
        sbT.append(clmVar);
        sbT.append(", gupiImplementation=");
        sbT.append(clmVar2);
        sbT.append(", displayMessageGupi=");
        sbT.append(str);
        sbT.append(", displayMessageUpe=");
        sbT.append(str2);
        sbT.append(", errors=");
        sbT.append(blmVar);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        Boolean bool = this.integrityEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            nd40.v(dest, 1, bool);
        }
        Boolean bool2 = this.isRootEnabled;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            nd40.v(dest, 1, bool2);
        }
        Boolean bool3 = this.isUsbDebuggingEnabled;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            nd40.v(dest, 1, bool3);
        }
        Boolean bool4 = this.isRootCloakingEnabled;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            nd40.v(dest, 1, bool4);
        }
        Boolean bool5 = this.isDeviceValid;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            nd40.v(dest, 1, bool5);
        }
        clm clmVar = this.upeImplementation;
        if (clmVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clmVar.writeToParcel(dest, flags);
        }
        clm clmVar2 = this.gupiImplementation;
        if (clmVar2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clmVar2.writeToParcel(dest, flags);
        }
        dest.writeString(this.displayMessageGupi);
        dest.writeString(this.displayMessageUpe);
        blm blmVar = this.errors;
        if (blmVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            blmVar.writeToParcel(dest, flags);
        }
    }

    public uva() {
        this(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ uva(int i) {
        Boolean bool = Boolean.FALSE;
        this(bool, bool, bool, bool, Boolean.TRUE, null, null, "Device verification failed.", "Device verification failed.", null);
    }
}
