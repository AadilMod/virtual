package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class xs0 implements Parcelable {
    public static final Parcelable.Creator<xs0> CREATOR = new c83(27);

    /* JADX INFO: renamed from: a */
    public String f14581a;

    /* JADX INFO: renamed from: b */
    public int f14582b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14581a);
        parcel.writeInt(this.f14582b);
    }
}
