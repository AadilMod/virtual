package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vk3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<vk3> CREATOR = new ue3(24);

    /* JADX INFO: renamed from: a */
    public Bundle f13406a;

    /* JADX INFO: renamed from: b */
    public rj0[] f13407b;

    /* JADX INFO: renamed from: c */
    public int f13408c;

    /* JADX INFO: renamed from: d */
    public C1037xv f13409d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 1, this.f13406a);
        f40.m2906L(parcel, 2, this.f13407b, i);
        int i2 = this.f13408c;
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(i2);
        f40.m2903H(parcel, 4, this.f13409d, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
