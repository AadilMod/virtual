package p000;

import android.animation.TimeInterpolator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: renamed from: dn */
/* JADX INFO: loaded from: classes.dex */
public final class C0282dn extends Property {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3049a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0282dn(int i, Class cls, String str) {
        super(cls, str);
        this.f3049a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f3049a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((C0467ip) obj).f5707n);
            case 6:
                return Float.valueOf(((C0467ip) obj).f5708o);
            case 7:
                return Float.valueOf(((C0540kp) obj).f6885n);
            case 8:
                return Float.valueOf(((C0540kp) obj).f6886o);
            case 9:
                return Float.valueOf(((rc0) obj).m6945b());
            case 10:
                return Float.valueOf(((tc1) obj).f12340n);
            case 11:
                return Float.valueOf(((vc1) obj).f13290o);
            case 12:
                return Float.valueOf(((nn2) obj).f8556F);
            case 13:
                return Float.valueOf(l03.f7010a.mo7153n((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f3049a) {
            case 0:
                C0392gn c0392gn = (C0392gn) obj;
                PointF pointF = (PointF) obj2;
                c0392gn.getClass();
                c0392gn.f4577a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c0392gn.f4578b = iRound;
                int i = c0392gn.f4582f + 1;
                c0392gn.f4582f = i;
                if (i == c0392gn.f4583g) {
                    l03.m4911a(c0392gn.f4581e, c0392gn.f4577a, iRound, c0392gn.f4579c, c0392gn.f4580d);
                    c0392gn.f4582f = 0;
                    c0392gn.f4583g = 0;
                }
                break;
            case 1:
                C0392gn c0392gn2 = (C0392gn) obj;
                PointF pointF2 = (PointF) obj2;
                c0392gn2.getClass();
                c0392gn2.f4579c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c0392gn2.f4580d = iRound2;
                int i2 = c0392gn2.f4583g + 1;
                c0392gn2.f4583g = i2;
                if (c0392gn2.f4582f == i2) {
                    l03.m4911a(c0392gn2.f4581e, c0392gn2.f4577a, c0392gn2.f4578b, c0392gn2.f4579c, iRound2);
                    c0392gn2.f4582f = 0;
                    c0392gn2.f4583g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                l03.m4911a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                l03.m4911a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                l03.m4911a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                C0467ip c0467ip = (C0467ip) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                c0467ip.f5707n = fFloatValue;
                int i3 = (int) (fFloatValue * 5400.0f);
                jj0 jj0Var = c0467ip.f5704e;
                ArrayList arrayList = (ArrayList) c0467ip.f10622b;
                sc0 sc0Var = (sc0) arrayList.get(0);
                float f = c0467ip.f5707n * 1520.0f;
                sc0Var.f11898a = (-20.0f) + f;
                sc0Var.f11899b = f;
                for (int i4 = 0; i4 < 4; i4++) {
                    sc0Var.f11899b = (jj0Var.getInterpolation(AbstractC0746q1.m6618h(i3, C0467ip.f5697q[i4], 667)) * 250.0f) + sc0Var.f11899b;
                    sc0Var.f11898a = (jj0Var.getInterpolation(AbstractC0746q1.m6618h(i3, C0467ip.f5698r[i4], 667)) * 250.0f) + sc0Var.f11898a;
                }
                float f2 = sc0Var.f11898a;
                float f3 = sc0Var.f11899b;
                sc0Var.f11898a = (((f3 - f2) * c0467ip.f5708o) + f2) / 360.0f;
                sc0Var.f11899b = f3 / 360.0f;
                for (int i5 = 0; i5 < 4; i5++) {
                    float fM6618h = AbstractC0746q1.m6618h(i3, C0467ip.f5699s[i5], 333);
                    if (fM6618h > 0.0f && fM6618h < 1.0f) {
                        int i6 = i5 + c0467ip.f5706m;
                        int[] iArr = c0467ip.f5705f.f14951e;
                        int length = i6 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        ((sc0) arrayList.get(0)).f11900c = AbstractC0063ba.m997a(jj0Var.getInterpolation(fM6618h), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[length2])).intValue();
                        ((a51) c0467ip.f10621a).invalidateSelf();
                    }
                    break;
                }
                ((a51) c0467ip.f10621a).invalidateSelf();
                break;
            case 6:
                ((C0467ip) obj).f5708o = ((Float) obj2).floatValue();
                break;
            case 7:
                C0540kp c0540kp = (C0540kp) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                c0540kp.f6885n = fFloatValue2;
                int i7 = (int) (fFloatValue2 * 6000.0f);
                TimeInterpolator timeInterpolator = c0540kp.f6882e;
                ArrayList arrayList2 = (ArrayList) c0540kp.f10622b;
                sc0 sc0Var2 = (sc0) arrayList2.get(0);
                float f4 = c0540kp.f6885n * 1080.0f;
                int[] iArr2 = C0540kp.f6876r;
                float interpolation = 0.0f;
                for (int i8 : iArr2) {
                    interpolation += timeInterpolator.getInterpolation(AbstractC0746q1.m6618h(i7, i8, 500)) * 90.0f;
                }
                sc0Var2.f11904g = f4 + interpolation;
                float interpolation2 = timeInterpolator.getInterpolation(AbstractC0746q1.m6618h(i7, 0, 3000)) - timeInterpolator.getInterpolation(AbstractC0746q1.m6618h(i7, 3000, 3000));
                sc0Var2.f11898a = 0.0f;
                float[] fArr = C0540kp.f6877s;
                float fM6242h = AbstractC0694on.m6242h(fArr[0], fArr[1], interpolation2);
                sc0Var2.f11899b = fM6242h;
                float f5 = c0540kp.f6886o;
                if (f5 > 0.0f) {
                    sc0Var2.f11899b = (1.0f - f5) * fM6242h;
                }
                for (int i9 = 0; i9 < iArr2.length; i9++) {
                    float fM6618h2 = AbstractC0746q1.m6618h(i7, iArr2[i9], 100);
                    if (fM6618h2 >= 0.0f && fM6618h2 <= 1.0f) {
                        int i10 = i9 + c0540kp.f6884m;
                        int[] iArr3 = c0540kp.f6883f.f14951e;
                        int length3 = i10 % iArr3.length;
                        int length4 = (length3 + 1) % iArr3.length;
                        ((sc0) arrayList2.get(0)).f11900c = AbstractC0063ba.m997a(timeInterpolator.getInterpolation(fM6618h2), Integer.valueOf(iArr3[length3]), Integer.valueOf(iArr3[length4])).intValue();
                        ((a51) c0540kp.f10621a).invalidateSelf();
                    }
                    break;
                }
                ((a51) c0540kp.f10621a).invalidateSelf();
                break;
            case 8:
                ((C0540kp) obj).f6886o = ((Float) obj2).floatValue();
                break;
            case 9:
                rc0 rc0Var = (rc0) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                if (rc0Var.f11456o != fFloatValue3) {
                    rc0Var.f11456o = fFloatValue3;
                    rc0Var.invalidateSelf();
                }
                break;
            case 10:
                tc1 tc1Var = (tc1) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                tc1Var.f12340n = fFloatValue4;
                ArrayList arrayList3 = (ArrayList) tc1Var.f10622b;
                ((sc0) arrayList3.get(0)).f11898a = 0.0f;
                float fM6618h3 = AbstractC0746q1.m6618h((int) (fFloatValue4 * 333.0f), 0, 667);
                sc0 sc0Var3 = (sc0) arrayList3.get(0);
                sc0 sc0Var4 = (sc0) arrayList3.get(1);
                jj0 jj0Var2 = tc1Var.f12336d;
                float interpolation3 = jj0Var2.getInterpolation(fM6618h3);
                sc0Var4.f11898a = interpolation3;
                sc0Var3.f11899b = interpolation3;
                sc0 sc0Var5 = (sc0) arrayList3.get(1);
                sc0 sc0Var6 = (sc0) arrayList3.get(2);
                float interpolation4 = jj0Var2.getInterpolation(fM6618h3 + 0.49925038f);
                sc0Var6.f11898a = interpolation4;
                sc0Var5.f11899b = interpolation4;
                ((sc0) arrayList3.get(2)).f11899b = 1.0f;
                if (tc1Var.f12339m && ((sc0) arrayList3.get(1)).f11899b < 1.0f) {
                    ((sc0) arrayList3.get(2)).f11900c = ((sc0) arrayList3.get(1)).f11900c;
                    ((sc0) arrayList3.get(1)).f11900c = ((sc0) arrayList3.get(0)).f11900c;
                    ((sc0) arrayList3.get(0)).f11900c = tc1Var.f12337e.f14951e[tc1Var.f12338f];
                    tc1Var.f12339m = false;
                }
                ((a51) tc1Var.f10621a).invalidateSelf();
                break;
            case 11:
                vc1 vc1Var = (vc1) obj;
                float fFloatValue5 = ((Float) obj2).floatValue();
                vc1Var.f13290o = fFloatValue5;
                int i11 = (int) (fFloatValue5 * 1800.0f);
                Interpolator[] interpolatorArr = vc1Var.f13286e;
                ArrayList arrayList4 = (ArrayList) vc1Var.f10622b;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    sc0 sc0Var7 = (sc0) arrayList4.get(i12);
                    int[] iArr4 = vc1.f13282r;
                    int i13 = i12 * 2;
                    int i14 = iArr4[i13];
                    int[] iArr5 = vc1.f13281q;
                    sc0Var7.f11898a = e20.m2535b(interpolatorArr[i13].getInterpolation(AbstractC0746q1.m6618h(i11, i14, iArr5[i13])), 0.0f, 1.0f);
                    int i15 = i13 + 1;
                    sc0Var7.f11899b = e20.m2535b(interpolatorArr[i15].getInterpolation(AbstractC0746q1.m6618h(i11, iArr4[i15], iArr5[i15])), 0.0f, 1.0f);
                }
                if (vc1Var.f13289n) {
                    int size = arrayList4.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList4.get(i16);
                        i16++;
                        ((sc0) obj3).f11900c = vc1Var.f13287f.f14951e[vc1Var.f13288m];
                    }
                    vc1Var.f13289n = false;
                }
                ((a51) vc1Var.f10621a).invalidateSelf();
                break;
            case 12:
                ((nn2) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 13:
                l03.f7010a.mo7154u((View) obj, ((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
