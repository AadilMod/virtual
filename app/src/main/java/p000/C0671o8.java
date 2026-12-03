package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: o8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0671o8 extends View.BaseSavedState {
    public static final Parcelable.Creator<C0671o8> CREATOR = new c83(3);

    /* JADX INFO: renamed from: a */
    public boolean f8885a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f8885a ? (byte) 1 : (byte) 0);
    }
}
