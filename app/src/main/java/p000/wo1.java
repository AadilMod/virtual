package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class wo1 extends AbstractC0333f1 {
    public static final Parcelable.Creator<wo1> CREATOR = new a72(17);

    /* JADX INFO: renamed from: a */
    public final int f13995a;

    /* JADX INFO: renamed from: b */
    public final int f13996b;

    /* JADX INFO: renamed from: c */
    public final Long f13997c;

    /* JADX INFO: renamed from: d */
    public final Long f13998d;

    /* JADX INFO: renamed from: e */
    public final int f13999e;

    public wo1(int i, int i2, Long l, Long l2, int i3) {
        this.f13995a = i;
        this.f13996b = i2;
        this.f13997c = l;
        this.f13998d = l2;
        this.f13999e = i3;
        if (l == null || l2 == null || l2.longValue() == 0 || l2.longValue() != 0) {
            return;
        }
        pt1.m6581o("Given Long is zero");
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13995a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f13996b);
        f40.m2902G(parcel, 3, this.f13997c);
        f40.m2902G(parcel, 4, this.f13998d);
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f13999e);
        f40.m2926d0(parcel, iM2916W);
    }
}
