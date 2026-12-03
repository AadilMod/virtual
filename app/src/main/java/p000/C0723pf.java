package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: pf */
/* JADX INFO: loaded from: classes.dex */
public final class C0723pf implements Parcelable {
    public static final Parcelable.Creator<C0723pf> CREATOR = new c83(5);

    /* JADX INFO: renamed from: a */
    public final ArrayList f10300a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f10301b;

    public C0723pf(Parcel parcel) {
        this.f10300a = parcel.createStringArrayList();
        this.f10301b = parcel.createTypedArrayList(C0678of.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f10300a);
        parcel.writeTypedList(this.f10301b);
    }
}
