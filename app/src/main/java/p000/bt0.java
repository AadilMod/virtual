package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bt0 implements Parcelable {
    public static final Parcelable.Creator<bt0> CREATOR = new c83(28);

    /* JADX INFO: renamed from: a */
    public ArrayList f1433a;

    /* JADX INFO: renamed from: b */
    public ArrayList f1434b;

    /* JADX INFO: renamed from: c */
    public C0678of[] f1435c;

    /* JADX INFO: renamed from: d */
    public int f1436d;

    /* JADX INFO: renamed from: e */
    public String f1437e;

    /* JADX INFO: renamed from: f */
    public ArrayList f1438f;

    /* JADX INFO: renamed from: m */
    public ArrayList f1439m;

    /* JADX INFO: renamed from: n */
    public ArrayList f1440n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f1433a);
        parcel.writeStringList(this.f1434b);
        parcel.writeTypedArray(this.f1435c, i);
        parcel.writeInt(this.f1436d);
        parcel.writeString(this.f1437e);
        parcel.writeStringList(this.f1438f);
        parcel.writeTypedList(this.f1439m);
        parcel.writeTypedList(this.f1440n);
    }
}
