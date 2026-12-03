package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: q4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0749q4 {

    /* JADX INFO: renamed from: a */
    public final Context f10663a;

    /* JADX INFO: renamed from: b */
    public final DialogInterfaceC0787r4 f10664b;

    /* JADX INFO: renamed from: c */
    public final Window f10665c;

    /* JADX INFO: renamed from: d */
    public CharSequence f10666d;

    /* JADX INFO: renamed from: e */
    public AlertController$RecycleListView f10667e;

    /* JADX INFO: renamed from: f */
    public View f10668f;

    /* JADX INFO: renamed from: h */
    public Button f10670h;

    /* JADX INFO: renamed from: i */
    public Button f10671i;

    /* JADX INFO: renamed from: j */
    public Button f10672j;

    /* JADX INFO: renamed from: k */
    public NestedScrollView f10673k;

    /* JADX INFO: renamed from: l */
    public Drawable f10674l;

    /* JADX INFO: renamed from: m */
    public ImageView f10675m;

    /* JADX INFO: renamed from: n */
    public TextView f10676n;

    /* JADX INFO: renamed from: o */
    public TextView f10677o;

    /* JADX INFO: renamed from: p */
    public View f10678p;

    /* JADX INFO: renamed from: q */
    public ListAdapter f10679q;

    /* JADX INFO: renamed from: s */
    public final int f10681s;

    /* JADX INFO: renamed from: t */
    public final int f10682t;

    /* JADX INFO: renamed from: u */
    public final int f10683u;

    /* JADX INFO: renamed from: v */
    public final int f10684v;

    /* JADX INFO: renamed from: w */
    public final boolean f10685w;

    /* JADX INFO: renamed from: x */
    public final HandlerC0667o4 f10686x;

    /* JADX INFO: renamed from: g */
    public boolean f10669g = false;

    /* JADX INFO: renamed from: r */
    public int f10680r = -1;

    /* JADX INFO: renamed from: y */
    public final ViewOnClickListenerC0004a3 f10687y = new ViewOnClickListenerC0004a3(this, 1);

    public C0749q4(Context context, DialogInterfaceC0787r4 dialogInterfaceC0787r4, Window window) {
        this.f10663a = context;
        this.f10664b = dialogInterfaceC0787r4;
        this.f10665c = window;
        HandlerC0667o4 handlerC0667o4 = new HandlerC0667o4();
        handlerC0667o4.f8838b = new WeakReference(dialogInterfaceC0787r4);
        this.f10686x = handlerC0667o4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, k32.f6509e, R.attr.alertDialogStyle, 0);
        this.f10681s = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f10682t = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f10683u = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f10684v = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f10685w = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC0787r4.m7219e().mo3981e(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6637a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m6637a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ViewGroup m6638b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
