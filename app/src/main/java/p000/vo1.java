package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<vo1> CREATOR = new a72(16);

    /* JADX INFO: renamed from: a */
    public final int f13483a;

    /* JADX INFO: renamed from: b */
    public final boolean f13484b;

    public vo1(int i, boolean z) {
        this.f13483a = i;
        this.f13484b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13483a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f13484b ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
