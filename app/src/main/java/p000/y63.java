package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y63 extends AbstractC0333f1 {
    public static final Parcelable.Creator<y63> CREATOR = new a72(22);

    /* JADX INFO: renamed from: a */
    public final int f14755a;

    /* JADX INFO: renamed from: b */
    public final String f14756b;

    /* JADX INFO: renamed from: c */
    public final ij0 f14757c;

    public y63(String str, ij0 ij0Var) {
        this.f14755a = 1;
        this.f14756b = str;
        this.f14757c = ij0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f14755a);
        f40.m2904I(parcel, 2, this.f14756b, false);
        f40.m2903H(parcel, 3, this.f14757c, i, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public y63(int i, String str, ij0 ij0Var) {
        this.f14755a = i;
        this.f14756b = str;
        this.f14757c = ij0Var;
    }
}
