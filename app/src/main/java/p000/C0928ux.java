package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: renamed from: ux */
/* JADX INFO: loaded from: classes.dex */
public final class C0928ux extends AbstractC0588m {
    public static final Parcelable.Creator<C0928ux> CREATOR = new C0551l(3);

    /* JADX INFO: renamed from: c */
    public SparseArray f13025c;

    public C0928ux(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        int[] iArr = new int[i];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f13025c = new SparseArray(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f13025c.append(iArr[i2], parcelableArray[i2]);
        }
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray sparseArray = this.f13025c;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = this.f13025c.keyAt(i2);
            parcelableArr[i2] = (Parcelable) this.f13025c.valueAt(i2);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
