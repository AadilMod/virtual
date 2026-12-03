package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: ij */
/* JADX INFO: loaded from: classes.dex */
public final class C0461ij extends AbstractC0588m {
    public static final Parcelable.Creator<C0461ij> CREATOR = new C0551l(1);

    /* JADX INFO: renamed from: c */
    public final int f5604c;

    /* JADX INFO: renamed from: d */
    public final int f5605d;

    /* JADX INFO: renamed from: e */
    public final boolean f5606e;

    /* JADX INFO: renamed from: f */
    public final boolean f5607f;

    /* JADX INFO: renamed from: m */
    public final boolean f5608m;

    public C0461ij(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5604c = parcel.readInt();
        this.f5605d = parcel.readInt();
        this.f5606e = parcel.readInt() == 1;
        this.f5607f = parcel.readInt() == 1;
        this.f5608m = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f5604c);
        parcel.writeInt(this.f5605d);
        parcel.writeInt(this.f5606e ? 1 : 0);
        parcel.writeInt(this.f5607f ? 1 : 0);
        parcel.writeInt(this.f5608m ? 1 : 0);
    }

    public C0461ij(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f5604c = bottomSheetBehavior.f2015P;
        this.f5605d = bottomSheetBehavior.f2036f;
        this.f5606e = bottomSheetBehavior.f2028b;
        this.f5607f = bottomSheetBehavior.f2009J;
        this.f5608m = bottomSheetBehavior.f2010K;
    }
}
