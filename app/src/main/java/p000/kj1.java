package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class kj1 extends AbstractC0588m {
    public static final Parcelable.Creator<kj1> CREATOR = new C0551l(4);

    /* JADX INFO: renamed from: c */
    public boolean f6805c;

    public kj1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            kj1.class.getClassLoader();
        }
        this.f6805c = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f6805c ? 1 : 0);
    }
}
