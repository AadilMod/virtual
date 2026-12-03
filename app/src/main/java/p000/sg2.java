package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class sg2 extends AbstractC0588m {
    public static final Parcelable.Creator<sg2> CREATOR = new C0551l(8);

    /* JADX INFO: renamed from: c */
    public final int f11962c;

    public sg2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f11962c = parcel.readInt();
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f11962c);
    }

    public sg2(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f11962c = sideSheetBehavior.f2139h;
    }
}
