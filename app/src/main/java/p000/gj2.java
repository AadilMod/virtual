package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gj2 implements Parcelable {
    public static final Parcelable.Creator<gj2> CREATOR = new a72(4);

    /* JADX INFO: renamed from: a */
    public int f4546a;

    /* JADX INFO: renamed from: b */
    public int f4547b;

    /* JADX INFO: renamed from: c */
    public int[] f4548c;

    /* JADX INFO: renamed from: d */
    public boolean f4549d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f4546a + ", mGapDir=" + this.f4547b + ", mHasUnwantedGapAfter=" + this.f4549d + ", mGapPerSpan=" + Arrays.toString(this.f4548c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4546a);
        parcel.writeInt(this.f4547b);
        parcel.writeInt(this.f4549d ? 1 : 0);
        int[] iArr = this.f4548c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f4548c);
        }
    }
}
