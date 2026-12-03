package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class rj0 extends AbstractC0333f1 {
    public static final Parcelable.Creator<rj0> CREATOR = new ue3(6);

    /* JADX INFO: renamed from: a */
    public final String f11565a;

    /* JADX INFO: renamed from: b */
    public final int f11566b;

    /* JADX INFO: renamed from: c */
    public final long f11567c;

    /* JADX INFO: renamed from: d */
    public final boolean f11568d;

    public rj0(String str, int i, long j, boolean z) {
        this.f11565a = str;
        this.f11566b = i;
        this.f11567c = j;
        this.f11568d = z;
    }

    /* JADX INFO: renamed from: c */
    public final long m7036c() {
        long j = this.f11567c;
        return j == -1 ? this.f11566b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rj0) {
            rj0 rj0Var = (rj0) obj;
            if (gf2.m3360n(this.f11565a, rj0Var.f11565a) && m7036c() == rj0Var.m7036c() && this.f11568d == rj0Var.f11568d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11565a, Long.valueOf(m7036c()), Boolean.valueOf(this.f11568d)});
    }

    public final String toString() {
        te0 te0Var = new te0(this);
        te0Var.m7515h(this.f11565a, "name");
        te0Var.m7515h(Long.valueOf(m7036c()), "version");
        te0Var.m7515h(Boolean.valueOf(this.f11568d), "is_fully_rolled_out");
        return te0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f11565a, false);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f11566b);
        long jM7036c = m7036c();
        f40.m2915V(parcel, 3, 8);
        parcel.writeLong(jM7036c);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f11568d ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }

    public rj0(String str, long j) {
        this(str, -1, j, false);
    }
}
