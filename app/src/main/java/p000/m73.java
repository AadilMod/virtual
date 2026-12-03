package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m73 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7653a;

    public /* synthetic */ m73(int i) {
        this.f7653a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long jM2518K = 0;
        boolean zM2513F = false;
        boolean zM2513F2 = false;
        int iM2516I = 0;
        boolean zM2513F3 = false;
        boolean zM2513F4 = false;
        GoogleSignInAccount googleSignInAccount = null;
        String strM2553k = null;
        String strM2553k2 = null;
        String strM2553k3 = null;
        String strM2553k4 = null;
        Intent intent = null;
        byte[] bArrM2545g = null;
        String strM2553k5 = null;
        PendingIntent pendingIntent = null;
        PendingIntent pendingIntent2 = null;
        byte[] bArrM2545g2 = null;
        String strM2553k6 = null;
        PendingIntent pendingIntent3 = null;
        switch (this.f7653a) {
            case 0:
                int iM2532Z = e20.m2532Z(parcel);
                String strM2553k7 = "";
                String strM2553k8 = "";
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 4) {
                        strM2553k7 = e20.m2553k(parcel, i);
                    } else if (c == 7) {
                        googleSignInAccount = (GoogleSignInAccount) e20.m2551j(parcel, i, GoogleSignInAccount.CREATOR);
                    } else if (c != '\b') {
                        e20.m2527U(parcel, i);
                    } else {
                        strM2553k8 = e20.m2553k(parcel, i);
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new SignInAccount(strM2553k7, googleSignInAccount, strM2553k8);
            case 1:
                int iM2532Z2 = e20.m2532Z(parcel);
                String strM2553k9 = null;
                String strM2553k10 = null;
                String strM2553k11 = null;
                ArrayList arrayListM2555l = null;
                GoogleSignInAccount googleSignInAccount2 = null;
                PendingIntent pendingIntent4 = null;
                while (parcel.dataPosition() < iM2532Z2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            strM2553k9 = e20.m2553k(parcel, i2);
                            break;
                        case 2:
                            strM2553k10 = e20.m2553k(parcel, i2);
                            break;
                        case 3:
                            strM2553k11 = e20.m2553k(parcel, i2);
                            break;
                        case 4:
                            arrayListM2555l = e20.m2555l(parcel, i2);
                            break;
                        case 5:
                            googleSignInAccount2 = (GoogleSignInAccount) e20.m2551j(parcel, i2, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent4 = (PendingIntent) e20.m2551j(parcel, i2, PendingIntent.CREATOR);
                            break;
                        default:
                            e20.m2527U(parcel, i2);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new C0758qc(strM2553k9, strM2553k10, strM2553k11, arrayListM2555l, googleSignInAccount2, pendingIntent4);
            case 2:
                int iM2532Z3 = e20.m2532Z(parcel);
                boolean zM2513F5 = false;
                int iM2516I2 = 0;
                boolean zM2513F6 = false;
                C0912uh c0912uh = null;
                C0800rh c0800rh = null;
                String strM2553k12 = null;
                C0875th c0875th = null;
                C0837sh c0837sh = null;
                while (parcel.dataPosition() < iM2532Z3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            c0912uh = (C0912uh) e20.m2551j(parcel, i3, C0912uh.CREATOR);
                            break;
                        case 2:
                            c0800rh = (C0800rh) e20.m2551j(parcel, i3, C0800rh.CREATOR);
                            break;
                        case 3:
                            strM2553k12 = e20.m2553k(parcel, i3);
                            break;
                        case 4:
                            zM2513F5 = e20.m2513F(parcel, i3);
                            break;
                        case 5:
                            iM2516I2 = e20.m2516I(parcel, i3);
                            break;
                        case 6:
                            c0875th = (C0875th) e20.m2551j(parcel, i3, C0875th.CREATOR);
                            break;
                        case 7:
                            c0837sh = (C0837sh) e20.m2551j(parcel, i3, C0837sh.CREATOR);
                            break;
                        case '\b':
                            zM2513F6 = e20.m2513F(parcel, i3);
                            break;
                        default:
                            e20.m2527U(parcel, i3);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z3);
                return new C0949vh(c0912uh, c0800rh, strM2553k12, zM2513F5, iM2516I2, c0875th, c0837sh, zM2513F6);
            case 3:
                int iM2532Z4 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z4) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        e20.m2527U(parcel, i4);
                    } else {
                        pendingIntent3 = (PendingIntent) e20.m2551j(parcel, i4, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z4);
                return new C0986wh(pendingIntent3);
            case 4:
                int iM2532Z5 = e20.m2532Z(parcel);
                boolean zM2513F7 = false;
                int iM2516I3 = 0;
                String strM2553k13 = null;
                String strM2553k14 = null;
                String strM2553k15 = null;
                String strM2553k16 = null;
                while (parcel.dataPosition() < iM2532Z5) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            strM2553k13 = e20.m2553k(parcel, i5);
                            break;
                        case 2:
                            strM2553k14 = e20.m2553k(parcel, i5);
                            break;
                        case 3:
                            strM2553k15 = e20.m2553k(parcel, i5);
                            break;
                        case 4:
                            strM2553k16 = e20.m2553k(parcel, i5);
                            break;
                        case 5:
                            zM2513F7 = e20.m2513F(parcel, i5);
                            break;
                        case 6:
                            iM2516I3 = e20.m2516I(parcel, i5);
                            break;
                        default:
                            e20.m2527U(parcel, i5);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z5);
                return new fx0(strM2553k13, strM2553k14, strM2553k15, strM2553k16, zM2513F7, iM2516I3);
            case 5:
                int iM2532Z6 = e20.m2532Z(parcel);
                boolean zM2513F8 = false;
                boolean zM2513F9 = false;
                boolean zM2513F10 = false;
                String strM2553k17 = null;
                String strM2553k18 = null;
                String strM2553k19 = null;
                ArrayList arrayListM2555l2 = null;
                while (parcel.dataPosition() < iM2532Z6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            zM2513F8 = e20.m2513F(parcel, i6);
                            break;
                        case 2:
                            strM2553k17 = e20.m2553k(parcel, i6);
                            break;
                        case 3:
                            strM2553k18 = e20.m2553k(parcel, i6);
                            break;
                        case 4:
                            zM2513F9 = e20.m2513F(parcel, i6);
                            break;
                        case 5:
                            strM2553k19 = e20.m2553k(parcel, i6);
                            break;
                        case 6:
                            arrayListM2555l2 = e20.m2555l(parcel, i6);
                            break;
                        case 7:
                            zM2513F10 = e20.m2513F(parcel, i6);
                            break;
                        default:
                            e20.m2527U(parcel, i6);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new C0800rh(zM2513F8, strM2553k17, strM2553k18, zM2513F9, strM2553k19, arrayListM2555l2, zM2513F10);
            case 6:
                int iM2532Z7 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z7) {
                    int i7 = parcel.readInt();
                    char c2 = (char) i7;
                    if (c2 == 1) {
                        zM2513F = e20.m2513F(parcel, i7);
                    } else if (c2 != 2) {
                        e20.m2527U(parcel, i7);
                    } else {
                        strM2553k6 = e20.m2553k(parcel, i7);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new C0837sh(strM2553k6, zM2513F);
            case 7:
                int iM2532Z8 = e20.m2532Z(parcel);
                String strM2553k20 = null;
                while (parcel.dataPosition() < iM2532Z8) {
                    int i8 = parcel.readInt();
                    char c3 = (char) i8;
                    if (c3 == 1) {
                        zM2513F4 = e20.m2513F(parcel, i8);
                    } else if (c3 == 2) {
                        bArrM2545g2 = e20.m2545g(parcel, i8);
                    } else if (c3 != 3) {
                        e20.m2527U(parcel, i8);
                    } else {
                        strM2553k20 = e20.m2553k(parcel, i8);
                    }
                }
                e20.m2563s(parcel, iM2532Z8);
                return new C0875th(zM2513F4, bArrM2545g2, strM2553k20);
            case 8:
                int iM2532Z9 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z9) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        e20.m2527U(parcel, i9);
                    } else {
                        zM2513F3 = e20.m2513F(parcel, i9);
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new C0912uh(zM2513F3);
            case 9:
                int iM2532Z10 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z10) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        e20.m2527U(parcel, i10);
                    } else {
                        pendingIntent2 = (PendingIntent) e20.m2551j(parcel, i10, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                return new hc2(pendingIntent2);
            case 10:
                int iM2532Z11 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z11) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        e20.m2527U(parcel, i11);
                    } else {
                        pendingIntent = (PendingIntent) e20.m2551j(parcel, i11, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z11);
                return new ic2(pendingIntent);
            case 11:
                int iM2532Z12 = e20.m2532Z(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iM2532Z12) {
                    int i12 = parcel.readInt();
                    char c4 = (char) i12;
                    if (c4 == 2) {
                        strM2553k5 = e20.m2553k(parcel, i12);
                    } else if (c4 != 5) {
                        e20.m2527U(parcel, i12);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) e20.m2551j(parcel, i12, GoogleSignInOptions.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z12);
                return new SignInConfiguration(strM2553k5, googleSignInOptions);
            case 12:
                int iM2532Z13 = e20.m2532Z(parcel);
                String strM2553k21 = null;
                String strM2553k22 = null;
                String strM2553k23 = null;
                String strM2553k24 = null;
                Uri uri = null;
                String strM2553k25 = null;
                String strM2553k26 = null;
                String strM2553k27 = null;
                p12 p12Var = null;
                while (parcel.dataPosition() < iM2532Z13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strM2553k21 = e20.m2553k(parcel, i13);
                            break;
                        case 2:
                            strM2553k22 = e20.m2553k(parcel, i13);
                            break;
                        case 3:
                            strM2553k23 = e20.m2553k(parcel, i13);
                            break;
                        case 4:
                            strM2553k24 = e20.m2553k(parcel, i13);
                            break;
                        case 5:
                            uri = (Uri) e20.m2551j(parcel, i13, Uri.CREATOR);
                            break;
                        case 6:
                            strM2553k25 = e20.m2553k(parcel, i13);
                            break;
                        case 7:
                            strM2553k26 = e20.m2553k(parcel, i13);
                            break;
                        case '\b':
                            strM2553k27 = e20.m2553k(parcel, i13);
                            break;
                        case '\t':
                            p12Var = (p12) e20.m2551j(parcel, i13, p12.CREATOR);
                            break;
                        default:
                            e20.m2527U(parcel, i13);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z13);
                return new ug2(strM2553k21, strM2553k22, strM2553k23, strM2553k24, uri, strM2553k25, strM2553k26, strM2553k27, p12Var);
            case 13:
                int iM2532Z14 = e20.m2532Z(parcel);
                String strM2553k28 = null;
                while (parcel.dataPosition() < iM2532Z14) {
                    int i14 = parcel.readInt();
                    char c5 = (char) i14;
                    if (c5 == 1) {
                        bArrM2545g = e20.m2545g(parcel, i14);
                    } else if (c5 != 2) {
                        e20.m2527U(parcel, i14);
                    } else {
                        strM2553k28 = e20.m2553k(parcel, i14);
                    }
                }
                e20.m2563s(parcel, iM2532Z14);
                return new z92(strM2553k28, bArrM2545g);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                int iM2532Z15 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z15) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        e20.m2527U(parcel, i15);
                    } else {
                        intent = (Intent) e20.m2551j(parcel, i15, Intent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z15);
                return new C0922ur(intent);
            case 15:
                int iM2532Z16 = e20.m2532Z(parcel);
                int iM2516I4 = 0;
                int iM2516I5 = 0;
                PendingIntent pendingIntent5 = null;
                String strM2553k29 = null;
                Integer numValueOf = null;
                while (parcel.dataPosition() < iM2532Z16) {
                    int i16 = parcel.readInt();
                    char c6 = (char) i16;
                    if (c6 == 1) {
                        iM2516I4 = e20.m2516I(parcel, i16);
                    } else if (c6 == 2) {
                        iM2516I5 = e20.m2516I(parcel, i16);
                    } else if (c6 == 3) {
                        pendingIntent5 = (PendingIntent) e20.m2551j(parcel, i16, PendingIntent.CREATOR);
                    } else if (c6 == 4) {
                        strM2553k29 = e20.m2553k(parcel, i16);
                    } else if (c6 != 5) {
                        e20.m2527U(parcel, i16);
                    } else {
                        int iM2524Q = e20.m2524Q(parcel, i16);
                        if (iM2524Q == 0) {
                            numValueOf = null;
                        } else {
                            e20.m2548h0(parcel, iM2524Q, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                e20.m2563s(parcel, iM2532Z16);
                return new C0926uv(iM2516I4, iM2516I5, pendingIntent5, strM2553k29, numValueOf);
            case 16:
                int iM2532Z17 = e20.m2532Z(parcel);
                long jM2518K2 = 0;
                int iM2516I6 = 0;
                int iM2516I7 = 0;
                int iM2516I8 = 0;
                String strM2553k30 = null;
                String strM2553k31 = null;
                while (parcel.dataPosition() < iM2532Z17) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            iM2516I6 = e20.m2516I(parcel, i17);
                            break;
                        case 2:
                            jM2518K2 = e20.m2518K(parcel, i17);
                            break;
                        case 3:
                            strM2553k30 = e20.m2553k(parcel, i17);
                            break;
                        case 4:
                            iM2516I7 = e20.m2516I(parcel, i17);
                            break;
                        case 5:
                            iM2516I8 = e20.m2516I(parcel, i17);
                            break;
                        case 6:
                            strM2553k31 = e20.m2553k(parcel, i17);
                            break;
                        default:
                            e20.m2527U(parcel, i17);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z17);
                return new C0860t2(iM2516I6, jM2518K2, strM2553k30, iM2516I7, iM2516I8, strM2553k31);
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int iM2532Z18 = e20.m2532Z(parcel);
                boolean zM2513F11 = false;
                String strM2553k32 = null;
                String strM2553k33 = null;
                String strM2553k34 = null;
                String strM2553k35 = null;
                String strM2553k36 = null;
                String strM2553k37 = null;
                String strM2553k38 = null;
                while (parcel.dataPosition() < iM2532Z18) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            strM2553k32 = e20.m2553k(parcel, i18);
                            break;
                        case 2:
                            strM2553k33 = e20.m2553k(parcel, i18);
                            break;
                        case 3:
                            strM2553k36 = e20.m2553k(parcel, i18);
                            break;
                        case 4:
                            strM2553k35 = e20.m2553k(parcel, i18);
                            break;
                        case 5:
                            strM2553k34 = e20.m2553k(parcel, i18);
                            break;
                        case 6:
                            strM2553k37 = e20.m2553k(parcel, i18);
                            break;
                        case 7:
                            zM2513F11 = e20.m2513F(parcel, i18);
                            break;
                        case '\b':
                            strM2553k38 = e20.m2553k(parcel, i18);
                            break;
                        default:
                            e20.m2527U(parcel, i18);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z18);
                return new h83(strM2553k32, strM2553k33, strM2553k34, strM2553k35, strM2553k36, strM2553k37, zM2513F11, strM2553k38);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                int iM2532Z19 = e20.m2532Z(parcel);
                boolean zM2513F12 = false;
                pc3 pc3Var = null;
                h83 h83Var = null;
                String strM2553k39 = null;
                String strM2553k40 = null;
                ArrayList arrayListM2559n = null;
                ArrayList arrayListM2555l3 = null;
                String strM2553k41 = null;
                Boolean boolValueOf = null;
                hb3 hb3Var = null;
                wh3 wh3Var = null;
                if3 if3Var = null;
                ArrayList arrayListM2559n2 = null;
                while (parcel.dataPosition() < iM2532Z19) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            pc3Var = (pc3) e20.m2551j(parcel, i19, pc3.CREATOR);
                            break;
                        case 2:
                            h83Var = (h83) e20.m2551j(parcel, i19, h83.CREATOR);
                            break;
                        case 3:
                            strM2553k39 = e20.m2553k(parcel, i19);
                            break;
                        case 4:
                            strM2553k40 = e20.m2553k(parcel, i19);
                            break;
                        case 5:
                            arrayListM2559n = e20.m2559n(parcel, i19, h83.CREATOR);
                            break;
                        case 6:
                            arrayListM2555l3 = e20.m2555l(parcel, i19);
                            break;
                        case 7:
                            strM2553k41 = e20.m2553k(parcel, i19);
                            break;
                        case '\b':
                            int iM2524Q2 = e20.m2524Q(parcel, i19);
                            if (iM2524Q2 != 0) {
                                e20.m2548h0(parcel, iM2524Q2, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            } else {
                                boolValueOf = null;
                            }
                            break;
                        case '\t':
                            hb3Var = (hb3) e20.m2551j(parcel, i19, hb3.CREATOR);
                            break;
                        case '\n':
                            zM2513F12 = e20.m2513F(parcel, i19);
                            break;
                        case 11:
                            wh3Var = (wh3) e20.m2551j(parcel, i19, wh3.CREATOR);
                            break;
                        case '\f':
                            if3Var = (if3) e20.m2551j(parcel, i19, if3.CREATOR);
                            break;
                        case '\r':
                            arrayListM2559n2 = e20.m2559n(parcel, i19, de3.CREATOR);
                            break;
                        default:
                            e20.m2527U(parcel, i19);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z19);
                return new va3(pc3Var, h83Var, strM2553k39, strM2553k40, arrayListM2559n, arrayListM2555l3, strM2553k41, boolValueOf, hb3Var, zM2513F12, wh3Var, if3Var, arrayListM2559n2);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                int iM2532Z20 = e20.m2532Z(parcel);
                int iM2516I9 = 0;
                boolean zM2513F13 = false;
                boolean zM2513F14 = false;
                int iM2516I10 = 0;
                int iM2516I11 = 0;
                while (parcel.dataPosition() < iM2532Z20) {
                    int i20 = parcel.readInt();
                    char c7 = (char) i20;
                    if (c7 == 1) {
                        iM2516I9 = e20.m2516I(parcel, i20);
                    } else if (c7 == 2) {
                        zM2513F13 = e20.m2513F(parcel, i20);
                    } else if (c7 == 3) {
                        zM2513F14 = e20.m2513F(parcel, i20);
                    } else if (c7 == 4) {
                        iM2516I10 = e20.m2516I(parcel, i20);
                    } else if (c7 != 5) {
                        e20.m2527U(parcel, i20);
                    } else {
                        iM2516I11 = e20.m2516I(parcel, i20);
                    }
                }
                e20.m2563s(parcel, iM2532Z20);
                return new ka2(iM2516I9, zM2513F13, zM2513F14, iM2516I10, iM2516I11);
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                int iM2532Z21 = e20.m2532Z(parcel);
                long jM2518K3 = 0;
                while (parcel.dataPosition() < iM2532Z21) {
                    int i21 = parcel.readInt();
                    char c8 = (char) i21;
                    if (c8 == 1) {
                        jM2518K = e20.m2518K(parcel, i21);
                    } else if (c8 != 2) {
                        e20.m2527U(parcel, i21);
                    } else {
                        jM2518K3 = e20.m2518K(parcel, i21);
                    }
                }
                e20.m2563s(parcel, iM2532Z21);
                return new hb3(jM2518K, jM2518K3);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                int iM2532Z22 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z22) {
                    int i22 = parcel.readInt();
                    if (((char) i22) != 1) {
                        e20.m2527U(parcel, i22);
                    } else {
                        iM2516I = e20.m2516I(parcel, i22);
                    }
                }
                e20.m2563s(parcel, iM2532Z22);
                return new ub3(iM2516I);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                int iM2532Z23 = e20.m2532Z(parcel);
                String strM2553k42 = null;
                String strM2553k43 = null;
                Long lM2519L = null;
                String strM2553k44 = null;
                Long lM2519L2 = null;
                while (parcel.dataPosition() < iM2532Z23) {
                    int i23 = parcel.readInt();
                    char c9 = (char) i23;
                    if (c9 == 2) {
                        strM2553k42 = e20.m2553k(parcel, i23);
                    } else if (c9 == 3) {
                        strM2553k43 = e20.m2553k(parcel, i23);
                    } else if (c9 == 4) {
                        lM2519L = e20.m2519L(parcel, i23);
                    } else if (c9 == 5) {
                        strM2553k44 = e20.m2553k(parcel, i23);
                    } else if (c9 != 6) {
                        e20.m2527U(parcel, i23);
                    } else {
                        lM2519L2 = e20.m2519L(parcel, i23);
                    }
                }
                e20.m2563s(parcel, iM2532Z23);
                return new pc3(strM2553k42, strM2553k43, lM2519L, strM2553k44, lM2519L2);
            case 23:
                int iM2532Z24 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z24) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z24);
                return new uc3();
            case 24:
                int iM2532Z25 = e20.m2532Z(parcel);
                boolean zM2513F15 = false;
                boolean zM2513F16 = false;
                String strM2553k45 = null;
                String strM2553k46 = null;
                String strM2553k47 = null;
                String strM2553k48 = null;
                String strM2553k49 = null;
                String strM2553k50 = null;
                String strM2553k51 = null;
                String strM2553k52 = null;
                String strM2553k53 = null;
                String strM2553k54 = null;
                String strM2553k55 = null;
                String strM2553k56 = null;
                while (parcel.dataPosition() < iM2532Z25) {
                    int i24 = parcel.readInt();
                    String str = strM2553k54;
                    switch ((char) i24) {
                        case 2:
                            strM2553k4 = e20.m2553k(parcel, i24);
                            break;
                        case 3:
                            strM2553k45 = e20.m2553k(parcel, i24);
                            break;
                        case 4:
                            strM2553k46 = e20.m2553k(parcel, i24);
                            break;
                        case 5:
                            strM2553k47 = e20.m2553k(parcel, i24);
                            break;
                        case 6:
                            strM2553k48 = e20.m2553k(parcel, i24);
                            break;
                        case 7:
                            strM2553k49 = e20.m2553k(parcel, i24);
                            break;
                        case '\b':
                            strM2553k50 = e20.m2553k(parcel, i24);
                            break;
                        case '\t':
                            strM2553k51 = e20.m2553k(parcel, i24);
                            break;
                        case '\n':
                            zM2513F2 = e20.m2513F(parcel, i24);
                            break;
                        case 11:
                            zM2513F15 = e20.m2513F(parcel, i24);
                            break;
                        case '\f':
                            strM2553k52 = e20.m2553k(parcel, i24);
                            break;
                        case '\r':
                            strM2553k53 = e20.m2553k(parcel, i24);
                            break;
                        case NativeBridge.STR_DF_PROJECT /* 14 */:
                            strM2553k54 = e20.m2553k(parcel, i24);
                            continue;
                        case 15:
                            strM2553k55 = e20.m2553k(parcel, i24);
                            break;
                        case 16:
                            zM2513F16 = e20.m2513F(parcel, i24);
                            break;
                        case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            strM2553k56 = e20.m2553k(parcel, i24);
                            break;
                        default:
                            e20.m2527U(parcel, i24);
                            break;
                    }
                    strM2553k54 = str;
                }
                e20.m2563s(parcel, iM2532Z25);
                vc3 vc3Var = new vc3();
                vc3Var.f13292a = strM2553k4;
                vc3Var.f13293b = strM2553k45;
                vc3Var.f13294c = strM2553k46;
                vc3Var.f13295d = strM2553k47;
                vc3Var.f13296e = strM2553k48;
                vc3Var.f13297f = strM2553k49;
                vc3Var.f13298m = strM2553k50;
                vc3Var.f13299n = strM2553k51;
                vc3Var.f13300o = zM2513F2;
                vc3Var.f13301p = zM2513F15;
                vc3Var.f13302q = strM2553k52;
                vc3Var.f13303r = strM2553k53;
                vc3Var.f13304s = strM2553k54;
                vc3Var.f13305t = strM2553k55;
                vc3Var.f13306u = zM2513F16;
                vc3Var.f13307v = strM2553k56;
                return vc3Var;
            case 25:
                int iM2532Z26 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z26) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 1) {
                        e20.m2527U(parcel, i25);
                    } else {
                        strM2553k3 = e20.m2553k(parcel, i25);
                    }
                }
                e20.m2563s(parcel, iM2532Z26);
                return new tx0(strM2553k3);
            case 26:
                int iM2532Z27 = e20.m2532Z(parcel);
                String strM2553k57 = null;
                while (parcel.dataPosition() < iM2532Z27) {
                    int i26 = parcel.readInt();
                    char c10 = (char) i26;
                    if (c10 == 1) {
                        strM2553k2 = e20.m2553k(parcel, i26);
                    } else if (c10 != 2) {
                        e20.m2527U(parcel, i26);
                    } else {
                        strM2553k57 = e20.m2553k(parcel, i26);
                    }
                }
                e20.m2563s(parcel, iM2532Z27);
                return new bz0(strM2553k2, strM2553k57);
            case 27:
                int iM2532Z28 = e20.m2532Z(parcel);
                String strM2553k58 = null;
                String strM2553k59 = null;
                byte[] bArrM2545g3 = null;
                C0675oc c0675oc = null;
                C0638nc c0638nc = null;
                C0720pc c0720pc = null;
                C0564lc c0564lc = null;
                String strM2553k60 = null;
                while (parcel.dataPosition() < iM2532Z28) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            strM2553k58 = e20.m2553k(parcel, i27);
                            break;
                        case 2:
                            strM2553k59 = e20.m2553k(parcel, i27);
                            break;
                        case 3:
                            bArrM2545g3 = e20.m2545g(parcel, i27);
                            break;
                        case 4:
                            c0675oc = (C0675oc) e20.m2551j(parcel, i27, C0675oc.CREATOR);
                            break;
                        case 5:
                            c0638nc = (C0638nc) e20.m2551j(parcel, i27, C0638nc.CREATOR);
                            break;
                        case 6:
                            c0720pc = (C0720pc) e20.m2551j(parcel, i27, C0720pc.CREATOR);
                            break;
                        case 7:
                            c0564lc = (C0564lc) e20.m2551j(parcel, i27, C0564lc.CREATOR);
                            break;
                        case '\b':
                            strM2553k60 = e20.m2553k(parcel, i27);
                            break;
                        case '\t':
                            e20.m2553k(parcel, i27);
                            break;
                        default:
                            e20.m2527U(parcel, i27);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z28);
                return new p12(strM2553k58, strM2553k59, bArrM2545g3, c0675oc, c0638nc, c0720pc, c0564lc, strM2553k60);
            case 28:
                int iM2532Z29 = e20.m2532Z(parcel);
                String strM2553k61 = null;
                String strM2553k62 = null;
                while (parcel.dataPosition() < iM2532Z29) {
                    int i28 = parcel.readInt();
                    char c11 = (char) i28;
                    if (c11 == 1) {
                        strM2553k = e20.m2553k(parcel, i28);
                    } else if (c11 == 2) {
                        strM2553k61 = e20.m2553k(parcel, i28);
                    } else if (c11 != 3) {
                        e20.m2527U(parcel, i28);
                    } else {
                        strM2553k62 = e20.m2553k(parcel, i28);
                    }
                }
                e20.m2563s(parcel, iM2532Z29);
                return new de3(strM2553k, strM2553k61, strM2553k62);
            default:
                int iM2532Z30 = e20.m2532Z(parcel);
                boolean zM2513F17 = false;
                String strM2553k63 = null;
                String strM2553k64 = null;
                String strM2553k65 = null;
                String strM2553k66 = null;
                while (parcel.dataPosition() < iM2532Z30) {
                    int i29 = parcel.readInt();
                    char c12 = (char) i29;
                    if (c12 == 1) {
                        strM2553k63 = e20.m2553k(parcel, i29);
                    } else if (c12 == 2) {
                        strM2553k64 = e20.m2553k(parcel, i29);
                    } else if (c12 == 4) {
                        strM2553k65 = e20.m2553k(parcel, i29);
                    } else if (c12 == 5) {
                        zM2513F17 = e20.m2513F(parcel, i29);
                    } else if (c12 != 6) {
                        e20.m2527U(parcel, i29);
                    } else {
                        strM2553k66 = e20.m2553k(parcel, i29);
                    }
                }
                e20.m2563s(parcel, iM2532Z30);
                return new gx1(strM2553k63, strM2553k64, strM2553k65, strM2553k66, zM2513F17);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f7653a) {
            case 0:
                return new SignInAccount[i];
            case 1:
                return new C0758qc[i];
            case 2:
                return new C0949vh[i];
            case 3:
                return new C0986wh[i];
            case 4:
                return new fx0[i];
            case 5:
                return new C0800rh[i];
            case 6:
                return new C0837sh[i];
            case 7:
                return new C0875th[i];
            case 8:
                return new C0912uh[i];
            case 9:
                return new hc2[i];
            case 10:
                return new ic2[i];
            case 11:
                return new SignInConfiguration[i];
            case 12:
                return new ug2[i];
            case 13:
                return new z92[i];
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return new C0922ur[i];
            case 15:
                return new C0926uv[i];
            case 16:
                return new C0860t2[i];
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new h83[i];
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new va3[i];
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return new ka2[i];
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new hb3[i];
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return new ub3[i];
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new pc3[i];
            case 23:
                return new uc3[i];
            case 24:
                return new vc3[i];
            case 25:
                return new tx0[i];
            case 26:
                return new bz0[i];
            case 27:
                return new p12[i];
            case 28:
                return new de3[i];
            default:
                return new gx1[i];
        }
    }
}
