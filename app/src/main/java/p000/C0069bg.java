package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.aadil.virtual.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: bg */
/* JADX INFO: loaded from: classes.dex */
public final class C0069bg {

    /* JADX INFO: renamed from: a */
    public final C0017ag f1265a;

    /* JADX INFO: renamed from: b */
    public final C0017ag f1266b;

    /* JADX INFO: renamed from: c */
    public final float f1267c;

    /* JADX INFO: renamed from: d */
    public final float f1268d;

    /* JADX INFO: renamed from: e */
    public final float f1269e;

    /* JADX INFO: renamed from: f */
    public final float f1270f;

    /* JADX INFO: renamed from: g */
    public final float f1271g;

    /* JADX INFO: renamed from: h */
    public final float f1272h;

    /* JADX INFO: renamed from: i */
    public final int f1273i;

    /* JADX INFO: renamed from: j */
    public final int f1274j;

    /* JADX INFO: renamed from: k */
    public final int f1275k;

    /* JADX INFO: renamed from: l */
    public int f1276l;

    public C0069bg(Context context, C0017ag c0017ag) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        C0017ag c0017ag2 = new C0017ag();
        c0017ag2.f252o = 255;
        c0017ag2.f254q = -2;
        c0017ag2.f255r = -2;
        c0017ag2.f256s = -2;
        c0017ag2.f263z = Boolean.TRUE;
        this.f1266b = c0017ag2;
        int i = c0017ag.f244a;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayM2464o = dy0.m2464o(context, attributeSetAsAttributeSet, j32.f5961a, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f1267c = typedArrayM2464o.getDimensionPixelSize(5, -1);
        this.f1273i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f1274j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f1268d = typedArrayM2464o.getDimensionPixelSize(15, -1);
        this.f1269e = typedArrayM2464o.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.f1271g = typedArrayM2464o.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f1270f = typedArrayM2464o.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.f1272h = typedArrayM2464o.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f1275k = typedArrayM2464o.getInt(25, 1);
        this.f1276l = typedArrayM2464o.getInt(2, 0);
        C0017ag c0017ag3 = this.f1266b;
        int i2 = c0017ag.f252o;
        c0017ag3.f252o = i2 != -2 ? i2 : 255;
        int i3 = c0017ag.f254q;
        if (i3 != -2) {
            c0017ag3.f254q = i3;
        } else {
            boolean zHasValue = typedArrayM2464o.hasValue(24);
            C0017ag c0017ag4 = this.f1266b;
            if (zHasValue) {
                c0017ag4.f254q = typedArrayM2464o.getInt(24, 0);
            } else {
                c0017ag4.f254q = -1;
            }
        }
        String str = c0017ag.f253p;
        if (str != null) {
            this.f1266b.f253p = str;
        } else if (typedArrayM2464o.hasValue(8)) {
            this.f1266b.f253p = typedArrayM2464o.getString(8);
        }
        C0017ag c0017ag5 = this.f1266b;
        c0017ag5.f258u = c0017ag.f258u;
        CharSequence charSequence = c0017ag.f259v;
        c0017ag5.f259v = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C0017ag c0017ag6 = this.f1266b;
        int i4 = c0017ag.f260w;
        c0017ag6.f260w = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = c0017ag.f261x;
        c0017ag6.f261x = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = c0017ag.f263z;
        c0017ag6.f263z = Boolean.valueOf(bool == null || bool.booleanValue());
        C0017ag c0017ag7 = this.f1266b;
        int i6 = c0017ag.f255r;
        c0017ag7.f255r = i6 == -2 ? typedArrayM2464o.getInt(22, -2) : i6;
        C0017ag c0017ag8 = this.f1266b;
        int i7 = c0017ag.f256s;
        c0017ag8.f256s = i7 == -2 ? typedArrayM2464o.getInt(23, -2) : i7;
        C0017ag c0017ag9 = this.f1266b;
        Integer num = c0017ag.f248e;
        c0017ag9.f248e = Integer.valueOf(num == null ? typedArrayM2464o.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        C0017ag c0017ag10 = this.f1266b;
        Integer num2 = c0017ag.f249f;
        c0017ag10.f249f = Integer.valueOf(num2 == null ? typedArrayM2464o.getResourceId(7, 0) : num2.intValue());
        C0017ag c0017ag11 = this.f1266b;
        Integer num3 = c0017ag.f250m;
        c0017ag11.f250m = Integer.valueOf(num3 == null ? typedArrayM2464o.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        C0017ag c0017ag12 = this.f1266b;
        Integer num4 = c0017ag.f251n;
        c0017ag12.f251n = Integer.valueOf(num4 == null ? typedArrayM2464o.getResourceId(17, 0) : num4.intValue());
        C0017ag c0017ag13 = this.f1266b;
        Integer num5 = c0017ag.f245b;
        c0017ag13.f245b = Integer.valueOf(num5 == null ? ho3.m3803g(context, typedArrayM2464o, 1).getDefaultColor() : num5.intValue());
        C0017ag c0017ag14 = this.f1266b;
        Integer num6 = c0017ag.f247d;
        c0017ag14.f247d = Integer.valueOf(num6 == null ? typedArrayM2464o.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = c0017ag.f246c;
        if (num7 != null) {
            this.f1266b.f246c = num7;
        } else {
            boolean zHasValue2 = typedArrayM2464o.hasValue(10);
            C0017ag c0017ag15 = this.f1266b;
            if (zHasValue2) {
                c0017ag15.f246c = Integer.valueOf(ho3.m3803g(context, typedArrayM2464o, 10).getDefaultColor());
            } else {
                this.f1266b.f246c = Integer.valueOf(new xp2(context, c0017ag15.f247d.intValue()).f14551k.getDefaultColor());
            }
        }
        C0017ag c0017ag16 = this.f1266b;
        Integer num8 = c0017ag.f262y;
        c0017ag16.f262y = Integer.valueOf(num8 == null ? typedArrayM2464o.getInt(3, 8388661) : num8.intValue());
        C0017ag c0017ag17 = this.f1266b;
        Integer num9 = c0017ag.f233A;
        c0017ag17.f233A = Integer.valueOf(num9 == null ? typedArrayM2464o.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        C0017ag c0017ag18 = this.f1266b;
        Integer num10 = c0017ag.f234B;
        c0017ag18.f234B = Integer.valueOf(num10 == null ? typedArrayM2464o.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        C0017ag c0017ag19 = this.f1266b;
        Integer num11 = c0017ag.f235C;
        c0017ag19.f235C = Integer.valueOf(num11 == null ? typedArrayM2464o.getDimensionPixelOffset(19, 0) : num11.intValue());
        C0017ag c0017ag20 = this.f1266b;
        Integer num12 = c0017ag.f236D;
        c0017ag20.f236D = Integer.valueOf(num12 == null ? typedArrayM2464o.getDimensionPixelOffset(26, 0) : num12.intValue());
        C0017ag c0017ag21 = this.f1266b;
        Integer num13 = c0017ag.f237E;
        c0017ag21.f237E = Integer.valueOf(num13 == null ? typedArrayM2464o.getDimensionPixelOffset(20, c0017ag21.f235C.intValue()) : num13.intValue());
        C0017ag c0017ag22 = this.f1266b;
        Integer num14 = c0017ag.f238F;
        c0017ag22.f238F = Integer.valueOf(num14 == null ? typedArrayM2464o.getDimensionPixelOffset(27, c0017ag22.f236D.intValue()) : num14.intValue());
        C0017ag c0017ag23 = this.f1266b;
        Integer num15 = c0017ag.f241I;
        c0017ag23.f241I = Integer.valueOf(num15 == null ? typedArrayM2464o.getDimensionPixelOffset(21, 0) : num15.intValue());
        C0017ag c0017ag24 = this.f1266b;
        Integer num16 = c0017ag.f239G;
        c0017ag24.f239G = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C0017ag c0017ag25 = this.f1266b;
        Integer num17 = c0017ag.f240H;
        c0017ag25.f240H = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C0017ag c0017ag26 = this.f1266b;
        Boolean bool2 = c0017ag.f242J;
        c0017ag26.f242J = Boolean.valueOf(bool2 == null ? typedArrayM2464o.getBoolean(0, false) : bool2.booleanValue());
        typedArrayM2464o.recycle();
        Locale locale = c0017ag.f257t;
        C0017ag c0017ag27 = this.f1266b;
        if (locale == null) {
            c0017ag27.f257t = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            c0017ag27.f257t = locale;
        }
        this.f1265a = c0017ag;
    }
}
