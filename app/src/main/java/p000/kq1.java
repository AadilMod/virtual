package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class kq1 implements Parcelable {
    public static final Parcelable.Creator<kq1> CREATOR = new ww0(16);

    /* JADX INFO: renamed from: a */
    public int f6905a;

    /* JADX INFO: renamed from: b */
    public yv1 f6906b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f6905a);
        parcel.writeParcelable(this.f6906b, 0);
    }
}
