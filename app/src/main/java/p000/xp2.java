package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.TypedValue;
import android.util.Xml;

/* JADX INFO: loaded from: classes.dex */
public final class xp2 {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f14541a;

    /* JADX INFO: renamed from: b */
    public final String f14542b;

    /* JADX INFO: renamed from: c */
    public final String f14543c;

    /* JADX INFO: renamed from: d */
    public final int f14544d;

    /* JADX INFO: renamed from: e */
    public final int f14545e;

    /* JADX INFO: renamed from: f */
    public final float f14546f;

    /* JADX INFO: renamed from: g */
    public final float f14547g;

    /* JADX INFO: renamed from: h */
    public final float f14548h;

    /* JADX INFO: renamed from: i */
    public final boolean f14549i;

    /* JADX INFO: renamed from: j */
    public final float f14550j;

    /* JADX INFO: renamed from: k */
    public final ColorStateList f14551k;

    /* JADX INFO: renamed from: l */
    public final float f14552l;

    /* JADX INFO: renamed from: m */
    public final int f14553m;

    /* JADX INFO: renamed from: n */
    public boolean f14554n = false;

    /* JADX INFO: renamed from: o */
    public boolean f14555o = false;

    /* JADX INFO: renamed from: p */
    public Typeface f14556p;

    public xp2(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, k32.f6527w);
        this.f14552l = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f14551k = ho3.m3803g(context, typedArrayObtainStyledAttributes, 3);
        ho3.m3803g(context, typedArrayObtainStyledAttributes, 4);
        ho3.m3803g(context, typedArrayObtainStyledAttributes, 5);
        this.f14544d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f14545e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f14553m = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.f14542b = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f14541a = ho3.m3803g(context, typedArrayObtainStyledAttributes, 6);
        this.f14546f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f14547g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f14548h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, j32.f5979s);
        this.f14549i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f14550j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f14543c = typedArrayObtainStyledAttributes2.getString(typedArrayObtainStyledAttributes2.hasValue(3) ? 3 : 1);
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final void m8626a() {
        String str;
        Typeface typeface = this.f14556p;
        int i = this.f14544d;
        if (typeface == null && (str = this.f14542b) != null) {
            this.f14556p = Typeface.create(str, i);
        }
        if (this.f14556p == null) {
            int i2 = this.f14545e;
            if (i2 == 1) {
                this.f14556p = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.f14556p = Typeface.SERIF;
            } else if (i2 != 3) {
                this.f14556p = Typeface.DEFAULT;
            } else {
                this.f14556p = Typeface.MONOSPACE;
            }
            this.f14556p = Typeface.create(this.f14556p, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8627b(Context context, f40 f40Var) {
        if (!m8628c(context)) {
            m8626a();
        }
        int i = this.f14553m;
        if (i == 0) {
            this.f14554n = true;
        }
        if (this.f14554n) {
            f40Var.mo2971r(this.f14556p, true);
            return;
        }
        try {
            vp2 vp2Var = new vp2(this, f40Var);
            ThreadLocal threadLocal = z82.f15309a;
            if (context.isRestricted()) {
                vp2Var.m8850a(-4);
            } else {
                z82.m9085a(context, i, new TypedValue(), 0, vp2Var, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f14554n = true;
            f40Var.mo2970q(1);
        } catch (Exception unused2) {
            this.f14554n = true;
            f40Var.mo2970q(-3);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8628c(Context context) throws Throwable {
        Context context2;
        Typeface typefaceM9085a;
        String string;
        Typeface typefaceCreate;
        if (this.f14554n) {
            return true;
        }
        int i = this.f14553m;
        if (i != 0) {
            ThreadLocal threadLocal = z82.f15309a;
            Typeface typefaceCreate2 = null;
            if (context.isRestricted()) {
                context2 = context;
                typefaceM9085a = null;
            } else {
                context2 = context;
                typefaceM9085a = z82.m9085a(context2, i, new TypedValue(), 0, null, false, true);
            }
            if (typefaceM9085a != null) {
                this.f14556p = typefaceM9085a;
                this.f14554n = true;
                return true;
            }
            if (!this.f14555o) {
                this.f14555o = true;
                Resources resources = context2.getResources();
                int i2 = this.f14553m;
                if (i2 == 0 || !resources.getResourceTypeName(i2).equals("font")) {
                    string = null;
                    break;
                }
                try {
                    XmlResourceParser xml = resources.getXml(i2);
                    while (true) {
                        if (xml.getEventType() == 1) {
                            string = null;
                            break;
                        }
                        if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), e32.f3320b);
                            string = typedArrayObtainAttributes.getString(7);
                            typedArrayObtainAttributes.recycle();
                            break;
                        }
                        xml.next();
                        string = null;
                        break;
                    }
                } catch (Throwable unused) {
                }
                if (string != null && (typefaceCreate = Typeface.create(string, 0)) != Typeface.DEFAULT) {
                    typefaceCreate2 = Typeface.create(typefaceCreate, this.f14544d);
                }
            }
            if (typefaceCreate2 != null) {
                this.f14556p = typefaceCreate2;
                this.f14554n = true;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m8629d(Context context, TextPaint textPaint, f40 f40Var) {
        Typeface typeface;
        if (m8628c(context) && this.f14554n && (typeface = this.f14556p) != null) {
            m8630e(context, textPaint, typeface);
            return;
        }
        m8626a();
        m8630e(context, textPaint, this.f14556p);
        m8627b(context, new wp2(this, context, textPaint, f40Var));
    }

    /* JADX INFO: renamed from: e */
    public final void m8630e(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM6903n = r43.m6903n(context.getResources().getConfiguration(), typeface);
        if (typefaceM6903n != null) {
            typeface = typefaceM6903n;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f14544d;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f14552l);
        if (Build.VERSION.SDK_INT >= 26) {
            textPaint.setFontVariationSettings(null);
            textPaint.setFontVariationSettings(this.f14543c);
        }
        if (this.f14549i) {
            textPaint.setLetterSpacing(this.f14550j);
        }
    }
}
