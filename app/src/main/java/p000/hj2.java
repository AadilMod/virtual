package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hj2 implements Parcelable {
    public static final Parcelable.Creator<hj2> CREATOR = new a72(5);

    /* JADX INFO: renamed from: a */
    public int f5003a;

    /* JADX INFO: renamed from: b */
    public int f5004b;

    /* JADX INFO: renamed from: c */
    public int f5005c;

    /* JADX INFO: renamed from: d */
    public int[] f5006d;

    /* JADX INFO: renamed from: e */
    public int f5007e;

    /* JADX INFO: renamed from: f */
    public int[] f5008f;

    /* JADX INFO: renamed from: m */
    public ArrayList f5009m;

    /* JADX INFO: renamed from: n */
    public boolean f5010n;

    /* JADX INFO: renamed from: o */
    public boolean f5011o;

    /* JADX INFO: renamed from: p */
    public boolean f5012p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5003a);
        parcel.writeInt(this.f5004b);
        parcel.writeInt(this.f5005c);
        if (this.f5005c > 0) {
            parcel.writeIntArray(this.f5006d);
        }
        parcel.writeInt(this.f5007e);
        if (this.f5007e > 0) {
            parcel.writeIntArray(this.f5008f);
        }
        parcel.writeInt(this.f5010n ? 1 : 0);
        parcel.writeInt(this.f5011o ? 1 : 0);
        parcel.writeInt(this.f5012p ? 1 : 0);
        parcel.writeList(this.f5009m);
    }
}
