package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: o3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0666o3 implements Parcelable {
    public static final Parcelable.Creator<C0666o3> CREATOR = new c83(1);

    /* JADX INFO: renamed from: a */
    public int f8821a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f8821a);
    }
}
