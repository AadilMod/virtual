package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: xv */
/* JADX INFO: loaded from: classes.dex */
public final class C1037xv extends AbstractC0333f1 {
    public static final Parcelable.Creator<C1037xv> CREATOR = new ue3(26);

    /* JADX INFO: renamed from: a */
    public final ka2 f14591a;

    /* JADX INFO: renamed from: b */
    public final boolean f14592b;

    /* JADX INFO: renamed from: c */
    public final boolean f14593c;

    /* JADX INFO: renamed from: d */
    public final int[] f14594d;

    /* JADX INFO: renamed from: e */
    public final int f14595e;

    /* JADX INFO: renamed from: f */
    public final int[] f14596f;

    public C1037xv(ka2 ka2Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f14591a = ka2Var;
        this.f14592b = z;
        this.f14593c = z2;
        this.f14594d = iArr;
        this.f14595e = i;
        this.f14596f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f14591a, i, false);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f14592b ? 1 : 0);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f14593c ? 1 : 0);
        int[] iArr = this.f14594d;
        if (iArr != null) {
            int iM2916W2 = f40.m2916W(parcel, 4);
            parcel.writeIntArray(iArr);
            f40.m2926d0(parcel, iM2916W2);
        }
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(this.f14595e);
        int[] iArr2 = this.f14596f;
        if (iArr2 != null) {
            int iM2916W3 = f40.m2916W(parcel, 6);
            parcel.writeIntArray(iArr2);
            f40.m2926d0(parcel, iM2916W3);
        }
        f40.m2926d0(parcel, iM2916W);
    }
}
