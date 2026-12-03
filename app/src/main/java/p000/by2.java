package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.aadil.virtual.helper.NativeBridge;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class by2 extends sx2 {

    /* JADX INFO: renamed from: p */
    public static final PorterDuff.Mode f1491p = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public zx2 f1492b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f1493c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f1494d;

    /* JADX INFO: renamed from: e */
    public boolean f1495e;

    /* JADX INFO: renamed from: f */
    public boolean f1496f;

    /* JADX INFO: renamed from: m */
    public final float[] f1497m;

    /* JADX INFO: renamed from: n */
    public final Matrix f1498n;

    /* JADX INFO: renamed from: o */
    public final Rect f1499o;

    public by2() {
        this.f1496f = true;
        this.f1497m = new float[9];
        this.f1498n = new Matrix();
        this.f1499o = new Rect();
        zx2 zx2Var = new zx2();
        zx2Var.f15770c = null;
        zx2Var.f15771d = f1491p;
        zx2Var.f15769b = new yx2();
        this.f1492b = zx2Var;
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m1266a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f12157a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f1499o;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f1494d;
        if (colorFilter == null) {
            colorFilter = this.f1493c;
        }
        Matrix matrix = this.f1498n;
        canvas.getMatrix(matrix);
        float[] fArr = this.f1497m;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        zx2 zx2Var = this.f1492b;
        Bitmap bitmap = zx2Var.f15773f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != zx2Var.f15773f.getHeight()) {
            zx2Var.f15773f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            zx2Var.f15778k = true;
        }
        boolean z = this.f1496f;
        zx2 zx2Var2 = this.f1492b;
        if (!z) {
            zx2Var2.f15773f.eraseColor(0);
            Canvas canvas2 = new Canvas(zx2Var2.f15773f);
            yx2 yx2Var = zx2Var2.f15769b;
            yx2Var.m8985a(yx2Var.f15160g, yx2.f15153p, canvas2, iMin, iMin2);
        } else if (zx2Var2.f15778k || zx2Var2.f15774g != zx2Var2.f15770c || zx2Var2.f15775h != zx2Var2.f15771d || zx2Var2.f15777j != zx2Var2.f15772e || zx2Var2.f15776i != zx2Var2.f15769b.getRootAlpha()) {
            zx2 zx2Var3 = this.f1492b;
            zx2Var3.f15773f.eraseColor(0);
            Canvas canvas3 = new Canvas(zx2Var3.f15773f);
            yx2 yx2Var2 = zx2Var3.f15769b;
            yx2Var2.m8985a(yx2Var2.f15160g, yx2.f15153p, canvas3, iMin, iMin2);
            zx2 zx2Var4 = this.f1492b;
            zx2Var4.f15774g = zx2Var4.f15770c;
            zx2Var4.f15775h = zx2Var4.f15771d;
            zx2Var4.f15776i = zx2Var4.f15769b.getRootAlpha();
            zx2Var4.f15777j = zx2Var4.f15772e;
            zx2Var4.f15778k = false;
        }
        zx2 zx2Var5 = this.f1492b;
        if (zx2Var5.f15769b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (zx2Var5.f15779l == null) {
                Paint paint2 = new Paint();
                zx2Var5.f15779l = paint2;
                paint2.setFilterBitmap(true);
            }
            zx2Var5.f15779l.setAlpha(zx2Var5.f15769b.getRootAlpha());
            zx2Var5.f15779l.setColorFilter(colorFilter);
            paint = zx2Var5.f15779l;
        }
        canvas.drawBitmap(zx2Var5.f15773f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getAlpha() : this.f1492b.f15769b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f1492b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getColorFilter() : this.f1494d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f12157a != null) {
            return new ay2(this.f12157a.getConstantState());
        }
        this.f1492b.f15768a = getChangingConfigurations();
        return this.f1492b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f1492b.f15769b.f15162i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f1492b.f15769b.f15161h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        zx2 zx2Var = this.f1492b;
        zx2Var.f15769b = new yx2();
        TypedArray typedArrayM8598p = xk1.m8598p(resources, theme, attributeSet, AbstractC0694on.f9861a);
        zx2 zx2Var2 = this.f1492b;
        yx2 yx2Var = zx2Var2.f15769b;
        int i3 = !xk1.m8592j(xmlPullParser, "tintMode") ? -1 : typedArrayM8598p.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        zx2Var2.f15771d = mode;
        ColorStateList colorStateListM8035a = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayM8598p.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = typedArrayM8598p.getResources();
                int resourceId = typedArrayM8598p.getResourceId(1, 0);
                ThreadLocal threadLocal = AbstractC0960vs.f13535a;
                try {
                    colorStateListM8035a = AbstractC0960vs.m8035a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListM8035a = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListM8035a;
        if (colorStateList != null) {
            zx2Var2.f15770c = colorStateList;
        }
        boolean z = zx2Var2.f15772e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayM8598p.getBoolean(5, z);
        }
        zx2Var2.f15772e = z;
        float f = yx2Var.f15163j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayM8598p.getFloat(7, f);
        }
        yx2Var.f15163j = f;
        float f2 = yx2Var.f15164k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayM8598p.getFloat(8, f2);
        }
        yx2Var.f15164k = f2;
        if (yx2Var.f15163j <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8598p.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8598p.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        yx2Var.f15161h = typedArrayM8598p.getDimension(3, yx2Var.f15161h);
        float dimension = typedArrayM8598p.getDimension(2, yx2Var.f15162i);
        yx2Var.f15162i = dimension;
        if (yx2Var.f15161h <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8598p.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8598p.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = yx2Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayM8598p.getFloat(4, alpha);
        }
        yx2Var.setAlpha(alpha);
        String string = typedArrayM8598p.getString(0);
        if (string != null) {
            yx2Var.f15166m = string;
            yx2Var.f15168o.put(string, yx2Var);
        }
        typedArrayM8598p.recycle();
        zx2Var.f15768a = getChangingConfigurations();
        zx2Var.f15778k = true;
        zx2 zx2Var3 = this.f1492b;
        yx2 yx2Var2 = zx2Var3.f15769b;
        ArrayDeque arrayDeque = new ArrayDeque();
        vx2 vx2Var = yx2Var2.f15160g;
        C0942va c0942va = yx2Var2.f15168o;
        arrayDeque.push(vx2Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                vx2 vx2Var2 = (vx2) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    ux2 ux2Var = new ux2();
                    ux2Var.f13031e = 0.0f;
                    ux2Var.f13033g = 1.0f;
                    ux2Var.f13034h = 1.0f;
                    ux2Var.f13035i = 0.0f;
                    ux2Var.f13036j = 1.0f;
                    ux2Var.f13037k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    ux2Var.f13038l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    ux2Var.f13039m = join2;
                    ux2Var.f13040n = 4.0f;
                    TypedArray typedArrayM8598p2 = xk1.m8598p(resources, theme, attributeSet, AbstractC0694on.f9863c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayM8598p2.getString(0);
                        if (string2 != null) {
                            ux2Var.f14621b = string2;
                        }
                        String string3 = typedArrayM8598p2.getString(2);
                        if (string3 != null) {
                            ux2Var.f14620a = ye3.m8838f(string3);
                        }
                        ux2Var.f13032f = xk1.m8591i(typedArrayM8598p2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = ux2Var.f13034h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayM8598p2.getFloat(12, f3);
                        }
                        ux2Var.f13034h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM8598p2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = ux2Var.f13038l;
                        if (i6 == 0) {
                            cap = cap2;
                        } else if (i6 != 1) {
                            cap = i6 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        ux2Var.f13038l = cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM8598p2.getInt(9, -1) : -1;
                        Paint.Join join3 = ux2Var.f13039m;
                        if (i7 == 0) {
                            join = join2;
                        } else if (i7 != 1) {
                            join = i7 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        ux2Var.f13039m = join;
                        float f4 = ux2Var.f13040n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayM8598p2.getFloat(10, f4);
                        }
                        ux2Var.f13040n = f4;
                        ux2Var.f13030d = xk1.m8591i(typedArrayM8598p2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = ux2Var.f13033g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayM8598p2.getFloat(11, f5);
                        }
                        ux2Var.f13033g = f5;
                        float f6 = ux2Var.f13031e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayM8598p2.getFloat(4, f6);
                        }
                        ux2Var.f13031e = f6;
                        float f7 = ux2Var.f13036j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayM8598p2.getFloat(6, f7);
                        }
                        ux2Var.f13036j = f7;
                        float f8 = ux2Var.f13037k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayM8598p2.getFloat(7, f8);
                        }
                        ux2Var.f13037k = f8;
                        float f9 = ux2Var.f13035i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayM8598p2.getFloat(5, f9);
                        }
                        ux2Var.f13035i = f9;
                        int i8 = ux2Var.f14622c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = typedArrayM8598p2.getInt(13, i8);
                        }
                        ux2Var.f14622c = i8;
                    }
                    typedArrayM8598p2.recycle();
                    vx2Var2.f13639b.add(ux2Var);
                    if (ux2Var.getPathName() != null) {
                        c0942va.put(ux2Var.getPathName(), ux2Var);
                    }
                    zx2Var3.f15768a = zx2Var3.f15768a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        tx2 tx2Var = new tx2();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayM8598p3 = xk1.m8598p(resources, theme, attributeSet, AbstractC0694on.f9864d);
                            String string4 = typedArrayM8598p3.getString(0);
                            if (string4 != null) {
                                tx2Var.f14621b = string4;
                            }
                            String string5 = typedArrayM8598p3.getString(1);
                            if (string5 != null) {
                                tx2Var.f14620a = ye3.m8838f(string5);
                            }
                            tx2Var.f14622c = !xk1.m8592j(xmlPullParser, "fillType") ? 0 : typedArrayM8598p3.getInt(2, 0);
                            typedArrayM8598p3.recycle();
                        }
                        vx2Var2.f13639b.add(tx2Var);
                        if (tx2Var.getPathName() != null) {
                            c0942va.put(tx2Var.getPathName(), tx2Var);
                        }
                        zx2Var3.f15768a = zx2Var3.f15768a;
                    } else if ("group".equals(name)) {
                        vx2 vx2Var3 = new vx2();
                        TypedArray typedArrayM8598p4 = xk1.m8598p(resources, theme, attributeSet, AbstractC0694on.f9862b);
                        float f10 = vx2Var3.f13640c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = typedArrayM8598p4.getFloat(5, f10);
                        }
                        vx2Var3.f13640c = f10;
                        vx2Var3.f13641d = typedArrayM8598p4.getFloat(1, vx2Var3.f13641d);
                        vx2Var3.f13642e = typedArrayM8598p4.getFloat(2, vx2Var3.f13642e);
                        float f11 = vx2Var3.f13643f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayM8598p4.getFloat(3, f11);
                        }
                        vx2Var3.f13643f = f11;
                        float f12 = vx2Var3.f13644g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayM8598p4.getFloat(4, f12);
                        }
                        vx2Var3.f13644g = f12;
                        float f13 = vx2Var3.f13645h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayM8598p4.getFloat(6, f13);
                        }
                        vx2Var3.f13645h = f13;
                        float f14 = vx2Var3.f13646i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayM8598p4.getFloat(7, f14);
                        }
                        vx2Var3.f13646i = f14;
                        String string6 = typedArrayM8598p4.getString(0);
                        if (string6 != null) {
                            vx2Var3.f13648k = string6;
                        }
                        vx2Var3.m8084c();
                        typedArrayM8598p4.recycle();
                        vx2Var2.f13639b.add(vx2Var3);
                        arrayDeque.push(vx2Var3);
                        if (vx2Var3.getGroupName() != null) {
                            c0942va.put(vx2Var3.getGroupName(), vx2Var3);
                        }
                        zx2Var3.f15768a = zx2Var3.f15768a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f1493c = m1266a(zx2Var.f15770c, zx2Var.f15771d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.isAutoMirrored() : this.f1492b.f15772e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        zx2 zx2Var = this.f1492b;
        if (zx2Var == null) {
            return false;
        }
        yx2 yx2Var = zx2Var.f15769b;
        if (yx2Var.f15167n == null) {
            yx2Var.f15167n = Boolean.valueOf(yx2Var.f15160g.mo7848a());
        }
        if (yx2Var.f15167n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f1492b.f15770c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f1495e && super.mutate() == this) {
            zx2 zx2Var = this.f1492b;
            zx2 zx2Var2 = new zx2();
            zx2Var2.f15770c = null;
            zx2Var2.f15771d = f1491p;
            if (zx2Var != null) {
                zx2Var2.f15768a = zx2Var.f15768a;
                yx2 yx2Var = new yx2(zx2Var.f15769b);
                zx2Var2.f15769b = yx2Var;
                if (zx2Var.f15769b.f15158e != null) {
                    yx2Var.f15158e = new Paint(zx2Var.f15769b.f15158e);
                }
                if (zx2Var.f15769b.f15157d != null) {
                    zx2Var2.f15769b.f15157d = new Paint(zx2Var.f15769b.f15157d);
                }
                zx2Var2.f15770c = zx2Var.f15770c;
                zx2Var2.f15771d = zx2Var.f15771d;
                zx2Var2.f15772e = zx2Var.f15772e;
            }
            this.f1492b = zx2Var2;
            this.f1495e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        zx2 zx2Var = this.f1492b;
        ColorStateList colorStateList = zx2Var.f15770c;
        if (colorStateList == null || (mode = zx2Var.f15771d) == null) {
            z = false;
        } else {
            this.f1493c = m1266a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        yx2 yx2Var = zx2Var.f15769b;
        if (yx2Var.f15167n == null) {
            yx2Var.f15167n = Boolean.valueOf(yx2Var.f15160g.mo7848a());
        }
        if (yx2Var.f15167n.booleanValue()) {
            boolean zMo7849b = zx2Var.f15769b.f15160g.mo7849b(iArr);
            zx2Var.f15778k |= zMo7849b;
            if (zMo7849b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f1492b.f15769b.getRootAlpha() != i) {
            this.f1492b.f15769b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f1492b.f15772e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f1494d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        zx2 zx2Var = this.f1492b;
        if (zx2Var.f15770c != colorStateList) {
            zx2Var.f15770c = colorStateList;
            this.f1493c = m1266a(colorStateList, zx2Var.f15771d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        zx2 zx2Var = this.f1492b;
        if (zx2Var.f15771d != mode) {
            zx2Var.f15771d = mode;
            this.f1493c = m1266a(zx2Var.f15770c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public by2(zx2 zx2Var) {
        this.f1496f = true;
        this.f1497m = new float[9];
        this.f1498n = new Matrix();
        this.f1499o = new Rect();
        this.f1492b = zx2Var;
        this.f1493c = m1266a(zx2Var.f15770c, zx2Var.f15771d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
