package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: dq */
/* JADX INFO: loaded from: classes.dex */
public final class C0284dq extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0284dq> CREATOR = new c83(12);

    /* JADX INFO: renamed from: a */
    public final boolean f3133a;

    public C0284dq(boolean z) {
        this.f3133a = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f3133a ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
