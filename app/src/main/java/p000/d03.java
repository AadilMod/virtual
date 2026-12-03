package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d03 extends View.BaseSavedState {
    public static final Parcelable.Creator<d03> CREATOR = new C0551l(11);

    /* JADX INFO: renamed from: a */
    public int f2801a;

    /* JADX INFO: renamed from: b */
    public int f2802b;

    /* JADX INFO: renamed from: c */
    public Parcelable f2803c;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f2801a);
        parcel.writeInt(this.f2802b);
        parcel.writeParcelable(this.f2803c, i);
    }
}
