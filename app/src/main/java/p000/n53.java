package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n53 extends AbstractC0333f1 {
    public static final Parcelable.Creator<n53> CREATOR = new a72(12);

    /* JADX INFO: renamed from: a */
    public final int f8234a;

    /* JADX INFO: renamed from: b */
    public final wk2 f8235b;

    public n53(wk2 wk2Var) {
        this.f8234a = 1;
        this.f8235b = wk2Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f8234a);
        f40.m2903H(parcel, 2, this.f8235b, i, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public n53(int i, wk2 wk2Var) {
        this.f8234a = i;
        this.f8235b = wk2Var;
    }
}
