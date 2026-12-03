package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: l */
/* JADX INFO: loaded from: classes.dex */
public final class C0551l implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7005a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7005a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0588m.f7565b;
                }
                C0933v1.m7860g("superState must be null");
                return null;
            case 1:
                return new C0461ij(parcel, null);
            case 2:
                return new C0807ro(parcel, null);
            case 3:
                return new C0928ux(parcel, null);
            case 4:
                return new kj1(parcel, null);
            case 5:
                return new pq1(parcel, null);
            case 6:
                return new yv1(parcel, null);
            case 7:
                return new k52(parcel, null);
            case 8:
                return new sg2(parcel, null);
            case 9:
                return new eq2(parcel, null);
            case 10:
                return new pr2(parcel, null);
            default:
                d03 d03Var = new d03(parcel, null);
                d03Var.f2801a = parcel.readInt();
                d03Var.f2802b = parcel.readInt();
                d03Var.f2803c = parcel.readParcelable(null);
                return d03Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f7005a) {
            case 0:
                return new AbstractC0588m[i];
            case 1:
                return new C0461ij[i];
            case 2:
                return new C0807ro[i];
            case 3:
                return new C0928ux[i];
            case 4:
                return new kj1[i];
            case 5:
                return new pq1[i];
            case 6:
                return new yv1[i];
            case 7:
                return new k52[i];
            case 8:
                return new sg2[i];
            case 9:
                return new eq2[i];
            case 10:
                return new pr2[i];
            default:
                return new d03[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f7005a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0588m.f7565b;
                }
                C0933v1.m7860g("superState must be null");
                return null;
            case 1:
                return new C0461ij(parcel, classLoader);
            case 2:
                return new C0807ro(parcel, classLoader);
            case 3:
                return new C0928ux(parcel, classLoader);
            case 4:
                return new kj1(parcel, classLoader);
            case 5:
                return new pq1(parcel, classLoader);
            case 6:
                return new yv1(parcel, classLoader);
            case 7:
                return new k52(parcel, classLoader);
            case 8:
                return new sg2(parcel, classLoader);
            case 9:
                return new eq2(parcel, classLoader);
            case 10:
                return new pr2(parcel, classLoader);
            default:
                d03 d03Var = new d03(parcel, classLoader);
                d03Var.f2801a = parcel.readInt();
                d03Var.f2802b = parcel.readInt();
                d03Var.f2803c = parcel.readParcelable(classLoader);
                return d03Var;
        }
    }
}
