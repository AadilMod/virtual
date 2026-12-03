package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k01 extends AbstractC0333f1 {
    public static final Parcelable.Creator<k01> CREATOR = new a72(8);

    /* JADX INFO: renamed from: a */
    public final int f6466a;

    /* JADX INFO: renamed from: b */
    public final int f6467b;

    /* JADX INFO: renamed from: c */
    public final Bundle f6468c;

    public k01(int i, int i2, Bundle bundle) {
        this.f6466a = i;
        this.f6467b = i2;
        this.f6468c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f6466a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f6467b);
        f40.m2959z(parcel, 3, this.f6468c);
        f40.m2926d0(parcel, iM2916W);
    }
}
