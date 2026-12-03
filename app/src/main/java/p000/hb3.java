package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class hb3 implements gc2 {
    public static final Parcelable.Creator<hb3> CREATOR = new m73(20);

    /* JADX INFO: renamed from: a */
    public final long f4911a;

    /* JADX INFO: renamed from: b */
    public final long f4912b;

    public hb3(long j, long j2) {
        this.f4911a = j;
        this.f4912b = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 8);
        parcel.writeLong(this.f4911a);
        f40.m2915V(parcel, 2, 8);
        parcel.writeLong(this.f4912b);
        f40.m2926d0(parcel, iM2916W);
    }
}
