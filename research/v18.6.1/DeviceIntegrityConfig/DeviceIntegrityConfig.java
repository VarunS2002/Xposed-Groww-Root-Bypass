package com.nextbillion.groww.upi.autopay.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import no.SerializedName;
import org.conscrypt.BuildConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DefaultDeviceIntegrityArgs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m152630d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b(\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010-\u001a\u0004\b&\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b0\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010/\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\"\u00104¨\u00065"}, m152631d2 = {"Lcom/nextbillion/groww/upi/autopay/model/DeviceIntegrityConfig;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "integrityEnabled", "isRootEnabled", "isUsbDebuggingEnabled", "isRootCloakingEnabled", "isDeviceValid", "Lcom/nextbillion/groww/upi/autopay/model/IntegrityImplementation;", "upeImplementation", "gupiImplementation", BuildConfig.FLAVOR, "displayMessageGupi", "displayMessageUpe", "Lcom/nextbillion/groww/upi/autopay/model/IntegrityErrors;", "errors", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/nextbillion/groww/upi/autopay/model/IntegrityImplementation;Lcom/nextbillion/groww/upi/autopay/model/IntegrityImplementation;Ljava/lang/String;Ljava/lang/String;Lcom/nextbillion/groww/upi/autopay/model/IntegrityErrors;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "b", "h", "i", "d", "g", "e", "f", "Lcom/nextbillion/groww/upi/autopay/model/IntegrityImplementation;", "()Lcom/nextbillion/groww/upi/autopay/model/IntegrityImplementation;", "Ljava/lang/String;", "getDisplayMessageGupi", "getDisplayMessageUpe", "j", "Lcom/nextbillion/groww/upi/autopay/model/IntegrityErrors;", "()Lcom/nextbillion/groww/upi/autopay/model/IntegrityErrors;", "groww-upi_prodRelease"}, m152632k = 1, m152633mv = {2, 2, 0}, m152635xi = 48)
public final /* data */ class DeviceIntegrityConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeviceIntegrityConfig> CREATOR = new C18021a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("integrityEnabled")
    private final Boolean integrityEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("isRootEnabled")
    private final Boolean isRootEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("isUsbDebuggingEnabled")
    private final Boolean isUsbDebuggingEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("isRootCloakingEnabled")
    private final Boolean isRootCloakingEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("isDeviceValid")
    private final Boolean isDeviceValid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("upeImplementation")
    private final DefaultDeviceIntegrityArgs3 upeImplementation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @SerializedName("gupiImplementation")
    private final DefaultDeviceIntegrityArgs3 gupiImplementation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @SerializedName("displayMessageGupi")
    private final String displayMessageGupi;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @SerializedName("displayMessageUpe")
    private final String displayMessageUpe;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @SerializedName("integrityErrors")
    private final IntegrityErrors errors;

    /* JADX INFO: renamed from: com.nextbillion.groww.upi.autopay.model.DeviceIntegrityConfig$a */
    /* JADX INFO: compiled from: DefaultDeviceIntegrityArgs.kt */
    @Metadata(m152632k = 3, m152633mv = {2, 2, 0}, m152635xi = 48)
    public static final class C18021a implements Parcelable.Creator<DeviceIntegrityConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeviceIntegrityConfig createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DeviceIntegrityConfig(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, parcel.readInt() == 0 ? null : DefaultDeviceIntegrityArgs3.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DefaultDeviceIntegrityArgs3.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? IntegrityErrors.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DeviceIntegrityConfig[] newArray(int i13) {
            return new DeviceIntegrityConfig[i13];
        }
    }

    public DeviceIntegrityConfig() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final IntegrityErrors getErrors() {
        return this.errors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DefaultDeviceIntegrityArgs3 getGupiImplementation() {
        return this.gupiImplementation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIntegrityEnabled() {
        return this.integrityEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DefaultDeviceIntegrityArgs3 getUpeImplementation() {
        return this.upeImplementation;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceIntegrityConfig)) {
            return false;
        }
        DeviceIntegrityConfig deviceIntegrityConfig = (DeviceIntegrityConfig) other;
        return Intrinsics.m153104g(this.integrityEnabled, deviceIntegrityConfig.integrityEnabled) && Intrinsics.m153104g(this.isRootEnabled, deviceIntegrityConfig.isRootEnabled) && Intrinsics.m153104g(this.isUsbDebuggingEnabled, deviceIntegrityConfig.isUsbDebuggingEnabled) && Intrinsics.m153104g(this.isRootCloakingEnabled, deviceIntegrityConfig.isRootCloakingEnabled) && Intrinsics.m153104g(this.isDeviceValid, deviceIntegrityConfig.isDeviceValid) && this.upeImplementation == deviceIntegrityConfig.upeImplementation && this.gupiImplementation == deviceIntegrityConfig.gupiImplementation && Intrinsics.m153104g(this.displayMessageGupi, deviceIntegrityConfig.displayMessageGupi) && Intrinsics.m153104g(this.displayMessageUpe, deviceIntegrityConfig.displayMessageUpe) && Intrinsics.m153104g(this.errors, deviceIntegrityConfig.errors);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsDeviceValid() {
        return this.isDeviceValid;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsRootCloakingEnabled() {
        return this.isRootCloakingEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getIsRootEnabled() {
        return this.isRootEnabled;
    }

    public int hashCode() {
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
        DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs3 = this.upeImplementation;
        int iHashCode6 = (iHashCode5 + (defaultDeviceIntegrityArgs3 == null ? 0 : defaultDeviceIntegrityArgs3.hashCode())) * 31;
        DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs32 = this.gupiImplementation;
        int iHashCode7 = (iHashCode6 + (defaultDeviceIntegrityArgs32 == null ? 0 : defaultDeviceIntegrityArgs32.hashCode())) * 31;
        String str = this.displayMessageGupi;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayMessageUpe;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IntegrityErrors integrityErrors = this.errors;
        return iHashCode9 + (integrityErrors != null ? integrityErrors.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getIsUsbDebuggingEnabled() {
        return this.isUsbDebuggingEnabled;
    }

    @NotNull
    public String toString() {
        return "DeviceIntegrityConfig(integrityEnabled=" + this.integrityEnabled + ", isRootEnabled=" + this.isRootEnabled + ", isUsbDebuggingEnabled=" + this.isUsbDebuggingEnabled + ", isRootCloakingEnabled=" + this.isRootCloakingEnabled + ", isDeviceValid=" + this.isDeviceValid + ", upeImplementation=" + this.upeImplementation + ", gupiImplementation=" + this.gupiImplementation + ", displayMessageGupi=" + this.displayMessageGupi + ", displayMessageUpe=" + this.displayMessageUpe + ", errors=" + this.errors + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.integrityEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isRootEnabled;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isUsbDebuggingEnabled;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isRootCloakingEnabled;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isDeviceValid;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs3 = this.upeImplementation;
        if (defaultDeviceIntegrityArgs3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            defaultDeviceIntegrityArgs3.writeToParcel(dest, flags);
        }
        DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs32 = this.gupiImplementation;
        if (defaultDeviceIntegrityArgs32 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            defaultDeviceIntegrityArgs32.writeToParcel(dest, flags);
        }
        dest.writeString(this.displayMessageGupi);
        dest.writeString(this.displayMessageUpe);
        IntegrityErrors integrityErrors = this.errors;
        if (integrityErrors == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            integrityErrors.writeToParcel(dest, flags);
        }
    }

    public DeviceIntegrityConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs3, DefaultDeviceIntegrityArgs3 defaultDeviceIntegrityArgs32, String str, String str2, IntegrityErrors integrityErrors) {
        this.integrityEnabled = bool;
        this.isRootEnabled = bool2;
        this.isUsbDebuggingEnabled = bool3;
        this.isRootCloakingEnabled = bool4;
        this.isDeviceValid = bool5;
        this.upeImplementation = defaultDeviceIntegrityArgs3;
        this.gupiImplementation = defaultDeviceIntegrityArgs32;
        this.displayMessageGupi = str;
        this.displayMessageUpe = str2;
        this.errors = integrityErrors;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DeviceIntegrityConfig(java.lang.Boolean r3, java.lang.Boolean r4, java.lang.Boolean r5, java.lang.Boolean r6, java.lang.Boolean r7, com.nextbillion.groww.upi.autopay.model.DefaultDeviceIntegrityArgs3 r8, com.nextbillion.groww.upi.autopay.model.DefaultDeviceIntegrityArgs3 r9, java.lang.String r10, java.lang.String r11, com.nextbillion.groww.upi.autopay.model.IntegrityErrors r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r2 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L6
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
        Lc:
            r14 = r13 & 4
            if (r14 == 0) goto L12
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L12:
            r14 = r13 & 8
            if (r14 == 0) goto L18
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        L18:
            r14 = r13 & 16
            if (r14 == 0) goto L1e
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
        L1e:
            r14 = r13 & 32
            r0 = 0
            if (r14 == 0) goto L24
            r8 = r0
        L24:
            r14 = r13 & 64
            if (r14 == 0) goto L29
            r9 = r0
        L29:
            r14 = r13 & 128(0x80, float:1.794E-43)
            java.lang.String r1 = "Device verification failed."
            if (r14 == 0) goto L30
            r10 = r1
        L30:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L35
            r11 = r1
        L35:
            r13 = r13 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L45
            r14 = r0
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            goto L50
        L45:
            r14 = r12
            r13 = r11
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
        L50:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nextbillion.groww.upi.autopay.model.DeviceIntegrityConfig.<init>(java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, com.nextbillion.groww.upi.autopay.model.IntegrityImplementation, com.nextbillion.groww.upi.autopay.model.IntegrityImplementation, java.lang.String, java.lang.String, com.nextbillion.groww.upi.autopay.model.IntegrityErrors, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
