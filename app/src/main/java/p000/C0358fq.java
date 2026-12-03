package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: fq */
/* JADX INFO: loaded from: classes.dex */
public final class C0358fq extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0358fq> CREATOR = new c83(13);

    /* JADX INFO: renamed from: a */
    public final boolean f4098a;

    /* JADX INFO: renamed from: b */
    public final C0321eq f4099b;

    public C0358fq(boolean z, C0321eq c0321eq) {
        this.f4098a = z;
        this.f4099b = c0321eq;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f4098a ? 1 : 0);
        f40.m2903H(parcel, 2, this.f4099b, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
