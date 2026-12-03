package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class rp2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<rp2> CREATOR = new a72(10);

    /* JADX INFO: renamed from: a */
    public final int f11632a;

    /* JADX INFO: renamed from: b */
    public List f11633b;

    public rp2(int i, List list) {
        this.f11632a = i;
        this.f11633b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11632a);
        f40.m2907M(parcel, 2, this.f11633b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
