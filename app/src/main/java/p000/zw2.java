package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zw2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<zw2> CREATOR = new ue3(9);

    /* JADX INFO: renamed from: a */
    public final int f15755a;

    /* JADX INFO: renamed from: b */
    public final short f15756b;

    /* JADX INFO: renamed from: c */
    public final short f15757c;

    public zw2(int i, short s, short s2) {
        this.f15755a = i;
        this.f15756b = s;
        this.f15757c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zw2)) {
            return false;
        }
        zw2 zw2Var = (zw2) obj;
        return this.f15755a == zw2Var.f15755a && this.f15756b == zw2Var.f15756b && this.f15757c == zw2Var.f15757c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15755a), Short.valueOf(this.f15756b), Short.valueOf(this.f15757c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f15755a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f15756b);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f15757c);
        f40.m2926d0(parcel, iM2916W);
    }
}
