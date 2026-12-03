package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Xml;
import android.widget.ImageView;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d10 {

    /* JADX INFO: renamed from: e */
    public static final d10 f2807e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2808a;

    /* JADX INFO: renamed from: b */
    public int f2809b;

    /* JADX INFO: renamed from: c */
    public final Object f2810c;

    /* JADX INFO: renamed from: d */
    public Object f2811d;

    static {
        Object obj = null;
        f2807e = new d10(obj, 0, 0, obj);
    }

    public d10(int i, byte b) {
        this.f2808a = i;
        switch (i) {
            case 8:
                this.f2810c = Collections.synchronizedMap(new C0942va(0));
                this.f2809b = 0;
                break;
            default:
                Object[] objArr = new Object[5];
                this.f2810c = objArr;
                this.f2811d = objArr;
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static d10 m2143c(int i, Resources.Theme theme, Resources resources) {
        int next;
        float f;
        float f2;
        int i2;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        int i3 = 4;
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListM8036b = AbstractC0960vs.m8036b(resources, xml, attributeSetAsAttributeSet, theme);
                return new d10(obj, colorStateListM8036b.getDefaultColor(), i3, colorStateListM8036b);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayM8598p = xk1.m8598p(resources, theme, attributeSetAsAttributeSet, e32.f3323e);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayM8598p.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayM8598p.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayM8598p.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayM8598p.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayM8598p.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayM8598p.getFloat(4, 0.0f) : 0.0f;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayM8598p.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayM8598p.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayM8598p.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayM8598p.getColor(1, 0) : 0;
        int i5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayM8598p.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayM8598p.getFloat(5, 0.0f) : 0.0f;
        typedArrayM8598p.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f4;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayM8598p2 = xk1.m8598p(resources, theme, attributeSetAsAttributeSet, e32.f3324f);
                boolean zHasValue = typedArrayM8598p2.hasValue(0);
                boolean zHasValue2 = typedArrayM8598p2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayM8598p2.getColor(0, 0);
                float f11 = typedArrayM8598p2.getFloat(1, 0.0f);
                typedArrayM8598p2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f4 = f;
            f5 = f2;
        }
        te0 te0Var = arrayList2.size() > 0 ? new te0(arrayList2, arrayList) : null;
        if (te0Var == null) {
            te0Var = z ? new te0(color, color2, color3) : new te0(color, color3);
        }
        if (i4 == 1) {
            i2 = 0;
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr = (int[]) te0Var.f12359b;
            float[] fArr = (float[]) te0Var.f12360c;
            if (i5 != 1) {
                tileMode = i5 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr, fArr, tileMode);
        } else if (i4 != 2) {
            int[] iArr2 = (int[]) te0Var.f12359b;
            float[] fArr2 = (float[]) te0Var.f12360c;
            if (i5 != 1) {
                tileMode2 = i5 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            i2 = 0;
            radialGradient = new LinearGradient(f3, f, f2, f6, iArr2, fArr2, tileMode2);
        } else {
            i2 = 0;
            radialGradient = new SweepGradient(f7, f8, (int[]) te0Var.f12359b, (float[]) te0Var.f12360c);
        }
        return new d10(radialGradient, i2, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public static d10 m2144f(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        a12 a12Var = a12.HTTP_1_0;
        if (zStartsWith) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                a12Var = a12.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new d10(a12Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2145a() {
        C0963vv c0963vv;
        ImageView imageView = (ImageView) this.f2810c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            pc0.m6443a(drawable);
        }
        if (drawable == null || (c0963vv = (C0963vv) this.f2811d) == null) {
            return;
        }
        C0902u7.m7649e(drawable, c0963vv, imageView.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public d10 m2146b(String str) {
        return new d10(this, this.f2809b + 1, 0, str);
    }

    /* JADX INFO: renamed from: d */
    public boolean m2147d() {
        ColorStateList colorStateList;
        return ((Shader) this.f2810c) == null && (colorStateList = (ColorStateList) this.f2811d) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: e */
    public void m2148e(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f2810c;
        Context context = imageView.getContext();
        int[] iArr = k32.f6510f;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        fz2.m3212l(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = xk1.m8590h(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                pc0.m6443a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(s31VarM7171L.m7211v(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(pc0.m6445c(typedArray.getInt(3, -1), null));
            }
        } finally {
            s31VarM7171L.m7189Q();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m2149g(String str, zb1 zb1Var) {
        Map map = (Map) this.f2810c;
        if (map.containsKey(str)) {
            StringBuilder sb = new StringBuilder(str.length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(str, zb1Var);
        if (this.f2809b > 0) {
            new a73(Looper.getMainLooper(), 2).post(new RunnableC0624mz(this, zb1Var, str, 12, false));
        }
    }

    /* JADX INFO: renamed from: h */
    public void m2150h(Bundle bundle) {
        this.f2809b = 1;
        this.f2811d = bundle;
        for (Map.Entry entry : ((Map) this.f2810c).entrySet()) {
            ((zb1) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m2151i(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f2810c).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((zb1) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public String toString() {
        int i = this.f2808a;
        Object obj = this.f2810c;
        switch (i) {
            case 0:
                String str = (String) this.f2811d;
                int i2 = this.f2809b;
                if (i2 == 0) {
                    return "";
                }
                if (i2 == 1) {
                    return str;
                }
                return ((d10) obj).toString() + "." + str;
            case 6:
                String str2 = (String) this.f2811d;
                StringBuilder sb = new StringBuilder();
                sb.append(((a12) obj) == a12.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb.append(' ');
                sb.append(this.f2809b);
                sb.append(' ');
                sb.append(str2);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d10(a12 a12Var, int i, String str) {
        this.f2808a = 6;
        this.f2810c = a12Var;
        this.f2809b = i;
        this.f2811d = str;
    }

    public /* synthetic */ d10(Object obj, int i, int i2, Object obj2) {
        this.f2808a = i2;
        this.f2810c = obj;
        this.f2811d = obj2;
        this.f2809b = i;
    }

    public d10(ImageView imageView) {
        this.f2808a = 2;
        this.f2809b = 0;
        this.f2810c = imageView;
    }

    public d10(AbstractC0709p1 abstractC0709p1, C0444i1 c0444i1) {
        this.f2808a = 1;
        this.f2811d = abstractC0709p1;
        this.f2809b = 0;
        this.f2810c = c0444i1;
    }

    public d10(int i) {
        this.f2808a = 7;
        this.f2809b = i;
        this.f2810c = new HashSet();
        this.f2811d = new ArrayList();
    }

    public d10(i12 i12Var) {
        this.f2808a = 5;
        this.f2811d = f40.m2954w(150, new C0777qv(this, 17));
        this.f2810c = i12Var;
    }
}
