package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: yt */
/* JADX INFO: loaded from: classes.dex */
public final class C1072yt extends AbstractC0333f1 {
    public static final Parcelable.Creator<C1072yt> CREATOR = new ue3(11);

    /* JADX INFO: renamed from: a */
    public final int f15109a;

    /* JADX INFO: renamed from: b */
    public final int f15110b;

    /* JADX INFO: renamed from: c */
    public final int f15111c;

    /* JADX INFO: renamed from: d */
    public final boolean f15112d;

    public C1072yt(int i, int i2, int i3, boolean z) {
        this.f15109a = i;
        this.f15110b = i2;
        this.f15111c = i3;
        this.f15112d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1072yt)) {
            return false;
        }
        C1072yt c1072yt = (C1072yt) obj;
        return this.f15109a == c1072yt.f15109a && this.f15110b == c1072yt.f15110b && this.f15111c == c1072yt.f15111c && this.f15112d == c1072yt.f15112d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15109a), Integer.valueOf(this.f15110b), Integer.valueOf(this.f15111c), Boolean.valueOf(this.f15112d)});
    }

    public final String toString() {
        int i = this.f15109a;
        int length = String.valueOf(i).length();
        int i2 = this.f15110b;
        int length2 = String.valueOf(i2).length();
        int i3 = this.f15111c;
        int length3 = String.valueOf(i3).length();
        boolean z = this.f15112d;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i);
        sb.append(", dataOwnerProductId=");
        sb.append(i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f15109a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f15110b);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f15111c);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f15112d ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
