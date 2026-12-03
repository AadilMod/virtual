package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class mn2 extends View.BaseSavedState {
    public static final Parcelable.Creator<mn2> CREATOR = new a72(6);

    /* JADX INFO: renamed from: a */
    public final boolean f7933a;

    public mn2(Parcel parcel) {
        super(parcel);
        this.f7933a = parcel.readByte() != 0;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f7933a ? (byte) 1 : (byte) 0);
    }

    public mn2(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.f7933a = z;
    }
}
