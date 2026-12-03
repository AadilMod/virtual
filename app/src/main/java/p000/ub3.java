package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ub3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<ub3> CREATOR = new m73(21);

    /* JADX INFO: renamed from: a */
    public final int f12732a;

    public ub3(int i) {
        this.f12732a = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12732a);
        f40.m2926d0(parcel, iM2916W);
    }
}
