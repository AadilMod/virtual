package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: gq */
/* JADX INFO: loaded from: classes.dex */
public final class C0395gq extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0395gq> CREATOR = new c83(14);

    /* JADX INFO: renamed from: a */
    public final boolean f4642a;

    public C0395gq(boolean z) {
        this.f4642a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f4642a ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
