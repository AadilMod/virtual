package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gr3 implements gc2 {
    public static final Parcelable.Creator<gr3> CREATOR = new in3(10);

    /* JADX INFO: renamed from: a */
    public va3 f4665a;

    /* JADX INFO: renamed from: b */
    public yp3 f4666b;

    /* JADX INFO: renamed from: c */
    public wh3 f4667c;

    public gr3(va3 va3Var) {
        this.f4665a = va3Var;
        List list = va3Var.f13243e;
        this.f4666b = null;
        for (int i = 0; i < list.size(); i++) {
            if (!TextUtils.isEmpty(((h83) list.get(i)).f4871o)) {
                this.f4666b = new yp3(((h83) list.get(i)).f4864b, ((h83) list.get(i)).f4871o, va3Var.f13248p);
            }
        }
        if (this.f4666b == null) {
            this.f4666b = new yp3(va3Var.f13248p);
        }
        this.f4667c = va3Var.f13249q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f4665a, i, false);
        f40.m2903H(parcel, 2, this.f4666b, i, false);
        f40.m2903H(parcel, 3, this.f4667c, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
