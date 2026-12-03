package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class t63 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM2532Z = e20.m2532Z(parcel);
        String strM2553k = null;
        String strM2553k2 = null;
        n53 n53Var = null;
        int iM2516I = 0;
        int iM2516I2 = 0;
        boolean zM2513F = false;
        int iM2516I3 = 0;
        boolean zM2513F2 = false;
        int iM2516I4 = 0;
        while (parcel.dataPosition() < iM2532Z) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iM2516I = e20.m2516I(parcel, i);
                    break;
                case 2:
                    iM2516I2 = e20.m2516I(parcel, i);
                    break;
                case 3:
                    zM2513F = e20.m2513F(parcel, i);
                    break;
                case 4:
                    iM2516I3 = e20.m2516I(parcel, i);
                    break;
                case 5:
                    zM2513F2 = e20.m2513F(parcel, i);
                    break;
                case 6:
                    strM2553k = e20.m2553k(parcel, i);
                    break;
                case 7:
                    iM2516I4 = e20.m2516I(parcel, i);
                    break;
                case '\b':
                    strM2553k2 = e20.m2553k(parcel, i);
                    break;
                case '\t':
                    n53Var = (n53) e20.m2551j(parcel, i, n53.CREATOR);
                    break;
                default:
                    e20.m2527U(parcel, i);
                    break;
            }
        }
        e20.m2563s(parcel, iM2532Z);
        return new ij0(iM2516I, iM2516I2, zM2513F, iM2516I3, zM2513F2, strM2553k, iM2516I4, strM2553k2, n53Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ij0[i];
    }
}
