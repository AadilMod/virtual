package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class yp3 implements gc2 {
    public static final Parcelable.Creator<yp3> CREATOR = new in3(7);

    /* JADX INFO: renamed from: a */
    public final String f15080a;

    /* JADX INFO: renamed from: b */
    public final String f15081b;

    /* JADX INFO: renamed from: c */
    public final boolean f15082c;

    public yp3(String str, String str2, boolean z) {
        do0.m2304g(str);
        do0.m2304g(str2);
        this.f15080a = str;
        this.f15081b = str2;
        hf3.m3704c(str2);
        this.f15082c = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f15080a, false);
        f40.m2904I(parcel, 2, this.f15081b, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f15082c ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }

    public yp3(boolean z) {
        this.f15082c = z;
        this.f15081b = null;
        this.f15080a = null;
    }
}
