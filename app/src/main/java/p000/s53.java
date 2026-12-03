package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s53 extends AbstractC0333f1 {
    public static final Parcelable.Creator<s53> CREATOR = new a72(15);

    /* JADX INFO: renamed from: a */
    public final int f11836a;

    /* JADX INFO: renamed from: b */
    public final String f11837b;

    /* JADX INFO: renamed from: c */
    public final long f11838c;

    /* JADX INFO: renamed from: d */
    public final int f11839d;

    /* JADX INFO: renamed from: e */
    public final boolean f11840e;

    public s53(int i, int i2, long j, String str, boolean z) {
        this.f11836a = i;
        this.f11837b = str;
        this.f11838c = j;
        this.f11839d = i2;
        this.f11840e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11836a);
        f40.m2904I(parcel, 2, this.f11837b, false);
        f40.m2915V(parcel, 3, 8);
        parcel.writeLong(this.f11838c);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f11839d);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f11840e ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
