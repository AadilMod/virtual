package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class to1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<to1> CREATOR = new a72(9);

    /* JADX INFO: renamed from: a */
    public final boolean f12470a;

    /* JADX INFO: renamed from: b */
    public final int f12471b;

    public to1(int i, boolean z) {
        this.f12470a = z;
        this.f12471b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12470a ? 1 : 0);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f12471b);
        f40.m2926d0(parcel, iM2916W);
    }
}
