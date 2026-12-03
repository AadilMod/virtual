package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: yp */
/* JADX INFO: loaded from: classes.dex */
public final class C1068yp extends AbstractC0333f1 {
    public static final Parcelable.Creator<C1068yp> CREATOR = new c83(9);

    /* JADX INFO: renamed from: a */
    public final boolean f15071a;

    public C1068yp(boolean z) {
        this.f15071a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f15071a ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
