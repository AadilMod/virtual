package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.aadil.virtual.helper.NativeBridge;
import java.util.Arrays;

/* JADX INFO: renamed from: uv */
/* JADX INFO: loaded from: classes.dex */
public final class C0926uv extends AbstractC0333f1 {

    /* JADX INFO: renamed from: a */
    public final int f13007a;

    /* JADX INFO: renamed from: b */
    public final int f13008b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f13009c;

    /* JADX INFO: renamed from: d */
    public final String f13010d;

    /* JADX INFO: renamed from: e */
    public final Integer f13011e;

    /* JADX INFO: renamed from: f */
    public static final C0926uv f13006f = new C0926uv(0, null, null);
    public static final Parcelable.Creator<C0926uv> CREATOR = new m73(15);

    public C0926uv(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.f13007a = i;
        this.f13008b = i2;
        this.f13009c = pendingIntent;
        this.f13010d = str;
        this.f13011e = num;
    }

    /* JADX INFO: renamed from: c */
    public static String m7815c(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        return "SIGN_IN_FAILED";
                    case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        return "SERVICE_UPDATING";
                    case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        return "RESTRICTED_PROFILE";
                    case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0926uv)) {
            return false;
        }
        C0926uv c0926uv = (C0926uv) obj;
        return this.f13008b == c0926uv.f13008b && gf2.m3360n(this.f13009c, c0926uv.f13009c) && gf2.m3360n(this.f13010d, c0926uv.f13010d) && gf2.m3360n(this.f13011e, c0926uv.f13011e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13008b), this.f13009c, this.f13010d, this.f13011e});
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(m7815c(this.f13008b), "statusCode");
        te0Var.m7515h(this.f13009c, "resolution");
        te0Var.m7515h(this.f13010d, "message");
        te0Var.m7515h(this.f13011e, "clientMethodKey");
        return te0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13007a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f13008b);
        f40.m2903H(parcel, 3, this.f13009c, i, false);
        f40.m2904I(parcel, 4, this.f13010d, false);
        Integer num = this.f13011e;
        if (num != null) {
            f40.m2915V(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        f40.m2926d0(parcel, iM2916W);
    }

    public C0926uv(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
