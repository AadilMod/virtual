package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0860t2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0860t2> CREATOR = new m73(16);

    /* JADX INFO: renamed from: a */
    public final int f12201a;

    /* JADX INFO: renamed from: b */
    public final long f12202b;

    /* JADX INFO: renamed from: c */
    public final String f12203c;

    /* JADX INFO: renamed from: d */
    public final int f12204d;

    /* JADX INFO: renamed from: e */
    public final int f12205e;

    /* JADX INFO: renamed from: f */
    public final String f12206f;

    public C0860t2(int i, long j, String str, int i2, int i3, String str2) {
        this.f12201a = i;
        this.f12202b = j;
        do0.m2306i(str);
        this.f12203c = str;
        this.f12204d = i2;
        this.f12205e = i3;
        this.f12206f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0860t2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0860t2 c0860t2 = (C0860t2) obj;
        return this.f12201a == c0860t2.f12201a && this.f12202b == c0860t2.f12202b && gf2.m3360n(this.f12203c, c0860t2.f12203c) && this.f12204d == c0860t2.f12204d && this.f12205e == c0860t2.f12205e && gf2.m3360n(this.f12206f, c0860t2.f12206f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12201a), Long.valueOf(this.f12202b), this.f12203c, Integer.valueOf(this.f12204d), Integer.valueOf(this.f12205e), this.f12206f});
    }

    public final String toString() {
        String str;
        int i = this.f12204d;
        if (i == 1) {
            str = "ADDED";
        } else if (i == 2) {
            str = "REMOVED";
        } else if (i != 3) {
            str = i != 4 ? "UNKNOWN" : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        StringBuilder sbM5074o = li2.m5074o("AccountChangeEvent {accountName = ", this.f12203c, ", changeType = ", str, ", changeData = ");
        sbM5074o.append(this.f12206f);
        sbM5074o.append(", eventIndex = ");
        sbM5074o.append(this.f12205e);
        sbM5074o.append("}");
        return sbM5074o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12201a);
        f40.m2915V(parcel, 2, 8);
        parcel.writeLong(this.f12202b);
        f40.m2904I(parcel, 3, this.f12203c, false);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f12204d);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f12205e);
        f40.m2904I(parcel, 6, this.f12206f, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
