package p000;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.C0129d;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class in3 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5683a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean zM2513F = false;
        String strM2553k = null;
        va3 va3Var = null;
        String strM2553k2 = null;
        switch (this.f5683a) {
            case 0:
                int iM2532Z = e20.m2532Z(parcel);
                boolean zM2513F2 = false;
                boolean zM2513F3 = false;
                boolean zM2513F4 = false;
                boolean zM2513F5 = false;
                boolean zM2513F6 = false;
                String strM2553k3 = null;
                IBinder iBinderM2515H = null;
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 1:
                            strM2553k3 = e20.m2553k(parcel, i);
                            break;
                        case 2:
                            zM2513F2 = e20.m2513F(parcel, i);
                            break;
                        case 3:
                            zM2513F3 = e20.m2513F(parcel, i);
                            break;
                        case 4:
                            iBinderM2515H = e20.m2515H(parcel, i);
                            break;
                        case 5:
                            zM2513F4 = e20.m2513F(parcel, i);
                            break;
                        case 6:
                            zM2513F5 = e20.m2513F(parcel, i);
                            break;
                        case 7:
                        default:
                            e20.m2527U(parcel, i);
                            break;
                        case '\b':
                            zM2513F6 = e20.m2513F(parcel, i);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new vm3(strM2553k3, zM2513F2, zM2513F3, iBinderM2515H, zM2513F4, zM2513F5, zM2513F6);
            case 1:
                int iM2532Z2 = e20.m2532Z(parcel);
                int iM2516I = 0;
                int iM2516I2 = 0;
                boolean zM2513F7 = false;
                String strM2553k4 = null;
                long jM2518K = -1;
                while (parcel.dataPosition() < iM2532Z2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        zM2513F7 = e20.m2513F(parcel, i2);
                    } else if (c == 2) {
                        strM2553k4 = e20.m2553k(parcel, i2);
                    } else if (c == 3) {
                        iM2516I = e20.m2516I(parcel, i2);
                    } else if (c == 4) {
                        iM2516I2 = e20.m2516I(parcel, i2);
                    } else if (c != 5) {
                        e20.m2527U(parcel, i2);
                    } else {
                        jM2518K = e20.m2518K(parcel, i2);
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new tn3(iM2516I, iM2516I2, jM2518K, strM2553k4, zM2513F7);
            case 2:
                int iM2532Z3 = e20.m2532Z(parcel);
                int iM2516I3 = 0;
                ArrayList arrayListM2555l = null;
                ArrayList arrayListM2555l2 = null;
                ArrayList arrayListM2555l3 = null;
                ArrayList arrayListM2555l4 = null;
                ArrayList arrayListM2555l5 = null;
                while (parcel.dataPosition() < iM2532Z3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            iM2516I3 = e20.m2516I(parcel, i3);
                            break;
                        case 2:
                            arrayListM2555l = e20.m2555l(parcel, i3);
                            break;
                        case 3:
                            arrayListM2555l2 = e20.m2555l(parcel, i3);
                            break;
                        case 4:
                            arrayListM2555l3 = e20.m2555l(parcel, i3);
                            break;
                        case 5:
                            arrayListM2555l4 = e20.m2555l(parcel, i3);
                            break;
                        case 6:
                            arrayListM2555l5 = e20.m2555l(parcel, i3);
                            break;
                        default:
                            e20.m2527U(parcel, i3);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z3);
                return new jo3(iM2516I3, arrayListM2555l, arrayListM2555l2, arrayListM2555l3, arrayListM2555l4, arrayListM2555l5);
            case 3:
                int iM2532Z4 = e20.m2532Z(parcel);
                boolean zM2513F8 = false;
                IBinder iBinderM2515H2 = null;
                while (parcel.dataPosition() < iM2532Z4) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        strM2553k = e20.m2553k(parcel, i4);
                    } else if (c2 == 2) {
                        iBinderM2515H2 = e20.m2515H(parcel, i4);
                    } else if (c2 == 3) {
                        zM2513F = e20.m2513F(parcel, i4);
                    } else if (c2 != 4) {
                        e20.m2527U(parcel, i4);
                    } else {
                        zM2513F8 = e20.m2513F(parcel, i4);
                    }
                }
                e20.m2563s(parcel, iM2532Z4);
                return new C0129d(strM2553k, iBinderM2515H2, zM2513F, zM2513F8);
            case 4:
                int iM2532Z5 = e20.m2532Z(parcel);
                HashSet hashSet = new HashSet();
                int iM2516I4 = 0;
                zp3 zp3Var = null;
                String strM2553k5 = null;
                String strM2553k6 = null;
                String strM2553k7 = null;
                while (parcel.dataPosition() < iM2532Z5) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        iM2516I4 = e20.m2516I(parcel, i5);
                        hashSet.add(1);
                    } else if (c3 == 2) {
                        zp3Var = (zp3) e20.m2551j(parcel, i5, zp3.CREATOR);
                        hashSet.add(2);
                    } else if (c3 == 3) {
                        strM2553k5 = e20.m2553k(parcel, i5);
                        hashSet.add(3);
                    } else if (c3 == 4) {
                        strM2553k6 = e20.m2553k(parcel, i5);
                        hashSet.add(4);
                    } else if (c3 != 5) {
                        e20.m2527U(parcel, i5);
                    } else {
                        strM2553k7 = e20.m2553k(parcel, i5);
                        hashSet.add(5);
                    }
                }
                if (parcel.dataPosition() == iM2532Z5) {
                    return new hp3(hashSet, iM2516I4, zp3Var, strM2553k5, strM2553k6, strM2553k7);
                }
                throw new C0961vt(hl0.m3740e(iM2532Z5, "Overread allowed size end="), parcel);
            case 5:
                try {
                    return og0.m5874a(parcel.readInt());
                } catch (mg0 e) {
                    throw new IllegalArgumentException(e);
                }
            case 6:
                int iM2532Z6 = e20.m2532Z(parcel);
                int iM2516I5 = 0;
                String strM2553k8 = null;
                String strM2553k9 = null;
                String strM2553k10 = null;
                String strM2553k11 = null;
                String strM2553k12 = null;
                String strM2553k13 = null;
                while (parcel.dataPosition() < iM2532Z6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            strM2553k8 = e20.m2553k(parcel, i6);
                            break;
                        case 2:
                            strM2553k9 = e20.m2553k(parcel, i6);
                            break;
                        case 3:
                            strM2553k10 = e20.m2553k(parcel, i6);
                            break;
                        case 4:
                            strM2553k11 = e20.m2553k(parcel, i6);
                            break;
                        case 5:
                            strM2553k12 = e20.m2553k(parcel, i6);
                            break;
                        case 6:
                            iM2516I5 = e20.m2516I(parcel, i6);
                            break;
                        case 7:
                            strM2553k13 = e20.m2553k(parcel, i6);
                            break;
                        default:
                            e20.m2527U(parcel, i6);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new j62(strM2553k8, strM2553k9, strM2553k10, strM2553k11, strM2553k12, iM2516I5, strM2553k13);
            case 7:
                int iM2532Z7 = e20.m2532Z(parcel);
                String strM2553k14 = null;
                while (parcel.dataPosition() < iM2532Z7) {
                    int i7 = parcel.readInt();
                    char c4 = (char) i7;
                    if (c4 == 1) {
                        strM2553k2 = e20.m2553k(parcel, i7);
                    } else if (c4 == 2) {
                        strM2553k14 = e20.m2553k(parcel, i7);
                    } else if (c4 != 3) {
                        e20.m2527U(parcel, i7);
                    } else {
                        zM2513F = e20.m2513F(parcel, i7);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new yp3(strM2553k2, strM2553k14, zM2513F);
            case 8:
                int iM2532Z8 = e20.m2532Z(parcel);
                HashSet hashSet2 = new HashSet();
                int iM2516I6 = 0;
                int iM2516I7 = 0;
                String strM2553k15 = null;
                byte[] bArrM2545g = null;
                PendingIntent pendingIntent = null;
                u80 u80Var = null;
                while (parcel.dataPosition() < iM2532Z8) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iM2516I6 = e20.m2516I(parcel, i8);
                            hashSet2.add(1);
                            break;
                        case 2:
                            strM2553k15 = e20.m2553k(parcel, i8);
                            hashSet2.add(2);
                            break;
                        case 3:
                            iM2516I7 = e20.m2516I(parcel, i8);
                            hashSet2.add(3);
                            break;
                        case 4:
                            bArrM2545g = e20.m2545g(parcel, i8);
                            hashSet2.add(4);
                            break;
                        case 5:
                            pendingIntent = (PendingIntent) e20.m2551j(parcel, i8, PendingIntent.CREATOR);
                            hashSet2.add(5);
                            break;
                        case 6:
                            u80Var = (u80) e20.m2551j(parcel, i8, u80.CREATOR);
                            hashSet2.add(6);
                            break;
                        default:
                            e20.m2527U(parcel, i8);
                            break;
                    }
                }
                if (parcel.dataPosition() == iM2532Z8) {
                    return new zp3(hashSet2, iM2516I6, strM2553k15, iM2516I7, bArrM2545g, pendingIntent, u80Var);
                }
                throw new C0961vt(hl0.m3740e(iM2532Z8, "Overread allowed size end="), parcel);
            case 9:
                int iM2532Z9 = e20.m2532Z(parcel);
                long jM2518K2 = 0;
                int iM2516I8 = 0;
                boolean zM2513F9 = false;
                boolean zM2513F10 = false;
                while (parcel.dataPosition() < iM2532Z9) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 1) {
                        iM2516I8 = e20.m2516I(parcel, i9);
                    } else if (c5 == 2) {
                        zM2513F9 = e20.m2513F(parcel, i9);
                    } else if (c5 == 3) {
                        jM2518K2 = e20.m2518K(parcel, i9);
                    } else if (c5 != 4) {
                        e20.m2527U(parcel, i9);
                    } else {
                        zM2513F10 = e20.m2513F(parcel, i9);
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new u80(iM2516I8, zM2513F9, jM2518K2, zM2513F10);
            default:
                int iM2532Z10 = e20.m2532Z(parcel);
                yp3 yp3Var = null;
                wh3 wh3Var = null;
                while (parcel.dataPosition() < iM2532Z10) {
                    int i10 = parcel.readInt();
                    char c6 = (char) i10;
                    if (c6 == 1) {
                        va3Var = (va3) e20.m2551j(parcel, i10, va3.CREATOR);
                    } else if (c6 == 2) {
                        yp3Var = (yp3) e20.m2551j(parcel, i10, yp3.CREATOR);
                    } else if (c6 != 3) {
                        e20.m2527U(parcel, i10);
                    } else {
                        wh3Var = (wh3) e20.m2551j(parcel, i10, wh3.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                gr3 gr3Var = new gr3();
                gr3Var.f4665a = va3Var;
                gr3Var.f4666b = yp3Var;
                gr3Var.f4667c = wh3Var;
                return gr3Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f5683a) {
            case 0:
                return new vm3[i];
            case 1:
                return new tn3[i];
            case 2:
                return new jo3[i];
            case 3:
                return new C0129d[i];
            case 4:
                return new hp3[i];
            case 5:
                return new og0[i];
            case 6:
                return new j62[i];
            case 7:
                return new yp3[i];
            case 8:
                return new zp3[i];
            case 9:
                return new u80[i];
            default:
                return new gr3[i];
        }
    }
}
