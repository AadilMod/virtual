package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u80 extends AbstractC0333f1 {
    public static final Parcelable.Creator<u80> CREATOR = new in3(9);

    /* JADX INFO: renamed from: a */
    public final int f12692a;

    /* JADX INFO: renamed from: b */
    public final boolean f12693b;

    /* JADX INFO: renamed from: c */
    public final long f12694c;

    /* JADX INFO: renamed from: d */
    public final boolean f12695d;

    public u80(int i, boolean z, long j, boolean z2) {
        this.f12692a = i;
        this.f12693b = z;
        this.f12694c = j;
        this.f12695d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12692a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f12693b ? 1 : 0);
        f40.m2915V(parcel, 3, 8);
        parcel.writeLong(this.f12694c);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f12695d ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
