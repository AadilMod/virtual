package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k52 extends AbstractC0588m {
    public static final Parcelable.Creator<k52> CREATOR = new C0551l(7);

    /* JADX INFO: renamed from: c */
    public Parcelable f6600c;

    public k52(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6600c = parcel.readParcelable(classLoader == null ? b52.class.getClassLoader() : classLoader);
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f6600c, 0);
    }
}
