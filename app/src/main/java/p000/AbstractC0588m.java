package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0588m implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f7566a;

    /* JADX INFO: renamed from: b */
    public static final C0514k f7565b = new C0514k();
    public static final Parcelable.Creator<AbstractC0588m> CREATOR = new C0551l(0);

    public AbstractC0588m(Parcelable parcelable) {
        if (parcelable != null) {
            this.f7566a = parcelable == f7565b ? null : parcelable;
        } else {
            pt1.m6581o("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f7566a, i);
    }

    public AbstractC0588m() {
        this.f7566a = null;
    }

    public AbstractC0588m(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f7566a = parcelable == null ? f7565b : parcelable;
    }
}
