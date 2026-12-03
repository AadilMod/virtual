package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ro */
/* JADX INFO: loaded from: classes.dex */
public final class C0807ro extends AbstractC0588m {
    public static final Parcelable.Creator<C0807ro> CREATOR = new C0551l(2);

    /* JADX INFO: renamed from: c */
    public boolean f11616c;

    public C0807ro(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f11616c = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f11616c ? 1 : 0);
    }
}
