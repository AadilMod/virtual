package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public enum og0 implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);

    public static final Parcelable.Creator<og0> CREATOR = new in3(5);

    /* JADX INFO: renamed from: a */
    public final int f9028a;

    og0(int i) {
        this.f9028a = i;
    }

    /* JADX INFO: renamed from: a */
    public static og0 m5874a(int i) throws mg0 {
        for (og0 og0Var : values()) {
            if (i == og0Var.f9028a) {
                return og0Var;
            }
        }
        Locale locale = Locale.US;
        throw new mg0(li2.m5066g("Error code ", i, " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9028a);
    }
}
