package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class bd1 implements Parcelable {
    public static final Parcelable.Creator<bd1> CREATOR = new ww0(8);

    /* JADX INFO: renamed from: a */
    public int f1251a;

    /* JADX INFO: renamed from: b */
    public int f1252b;

    /* JADX INFO: renamed from: c */
    public boolean f1253c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1251a);
        parcel.writeInt(this.f1252b);
        parcel.writeInt(this.f1253c ? 1 : 0);
    }
}
