package p000;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0131b;

/* JADX INFO: loaded from: classes.dex */
public final class w63 extends AbstractC0333f1 {
    public static final Parcelable.Creator<w63> CREATOR = new a72(23);

    /* JADX INFO: renamed from: a */
    public final int f13721a;

    /* JADX INFO: renamed from: b */
    public final C0926uv f13722b;

    /* JADX INFO: renamed from: c */
    public final C0131b f13723c;

    public w63(int i, C0926uv c0926uv, C0131b c0131b) {
        this.f13721a = i;
        this.f13722b = c0926uv;
        this.f13723c = c0131b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13721a);
        f40.m2903H(parcel, 2, this.f13722b, i, false);
        f40.m2903H(parcel, 3, this.f13723c, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
