package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class pr2 extends AbstractC0588m {
    public static final Parcelable.Creator<pr2> CREATOR = new C0551l(10);

    /* JADX INFO: renamed from: c */
    public int f10459c;

    /* JADX INFO: renamed from: d */
    public boolean f10460d;

    public pr2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f10459c = parcel.readInt();
        this.f10460d = parcel.readInt() != 0;
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f10459c);
        parcel.writeInt(this.f10460d ? 1 : 0);
    }
}
