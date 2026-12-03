package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import com.aadil.virtual.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class tj2 implements rf2 {

    /* JADX INFO: renamed from: a */
    public final int f12416a;

    /* JADX INFO: renamed from: b */
    public final sf2 f12417b;

    /* JADX INFO: renamed from: c */
    public final int[][] f12418c;

    /* JADX INFO: renamed from: d */
    public final sf2[] f12419d;

    public tj2(pp3 pp3Var) {
        this.f12416a = pp3Var.f10438b;
        this.f12417b = (sf2) pp3Var.f10439c;
        this.f12418c = (int[][]) pp3Var.f10440d;
        this.f12419d = (sf2[]) pp3Var.f10441e;
    }

    /* JADX INFO: renamed from: e */
    public static void m7546e(pp3 pp3Var, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = j32.f5977q;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                C0625n c0625n = new C0625n(0.0f);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
                if (resourceId2 != 0) {
                    contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
                }
                sf2 sf2VarM8534d = sf2.m7273f(contextThemeWrapper.obtainStyledAttributes(j32.f5984x), c0625n).m8534d();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i);
                int i4 = pp3Var.f10438b;
                if (i4 == 0 || iArrTrimStateSet.length == 0) {
                    pp3Var.f10439c = sf2VarM8534d;
                }
                int[][] iArr3 = (int[][]) pp3Var.f10440d;
                if (i4 >= iArr3.length) {
                    int i5 = i4 + 10;
                    int[][] iArr4 = new int[i5][];
                    System.arraycopy(iArr3, 0, iArr4, 0, i4);
                    pp3Var.f10440d = iArr4;
                    sf2[] sf2VarArr = new sf2[i5];
                    System.arraycopy((sf2[]) pp3Var.f10441e, 0, sf2VarArr, 0, i4);
                    pp3Var.f10441e = sf2VarArr;
                }
                int[][] iArr5 = (int[][]) pp3Var.f10440d;
                int i6 = pp3Var.f10438b;
                iArr5[i6] = iArrTrimStateSet;
                ((sf2[]) pp3Var.f10441e)[i6] = sf2VarM8534d;
                pp3Var.f10438b = i6 + 1;
            }
        }
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: a */
    public final sf2 mo6986a(float f) {
        return this.f12417b.mo6986a(f);
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: b */
    public final sf2 mo6987b(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        while (true) {
            i = -1;
            i2 = this.f12416a;
            iArr2 = this.f12418c;
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            for (int i4 = 0; i4 < i2; i4++) {
                if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                    i = i4;
                    break;
                }
            }
            i3 = i;
        }
        return this.f12419d[i3];
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: c */
    public final sf2 mo6988c() {
        return this.f12417b;
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: d */
    public final boolean mo6989d() {
        return this.f12416a > 1;
    }
}
