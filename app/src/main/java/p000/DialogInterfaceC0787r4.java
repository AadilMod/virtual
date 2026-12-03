package p000;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.aadil.virtual.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: r4 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceC0787r4 extends AbstractDialogC0827s7 implements DialogInterface {

    /* JADX INFO: renamed from: m */
    public final C0749q4 f11357m;

    public DialogInterfaceC0787r4(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, m6892g(contextThemeWrapper, i));
        this.f11357m = new C0749q4(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: g */
    public static int m6892g(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // p000.AbstractDialogC0827s7, p000.DialogC0738pu, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CharSequence charSequence;
        CharSequence charSequence2;
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        C0749q4 c0749q4 = this.f11357m;
        c0749q4.f10664b.setContentView(c0749q4.f10681s);
        Context context = c0749q4.f10663a;
        Window window = c0749q4.f10665c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = c0749q4.f10668f;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !C0749q4.m6637a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            charSequence = null;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c0749q4.f10669g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c0749q4.f10667e != null) {
                ((LinearLayout.LayoutParams) ((wc1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            charSequence = null;
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupM6638b = C0749q4.m6638b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupM6638b2 = C0749q4.m6638b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM6638b3 = C0749q4.m6638b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0749q4.f10673k = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0749q4.f10673k.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupM6638b2.findViewById(android.R.id.message);
        c0749q4.f10677o = textView;
        if (textView != null) {
            textView.setVisibility(8);
            c0749q4.f10673k.removeView(c0749q4.f10677o);
            if (c0749q4.f10667e != null) {
                ViewGroup viewGroup2 = (ViewGroup) c0749q4.f10673k.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(c0749q4.f10673k);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(c0749q4.f10667e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupM6638b2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupM6638b3.findViewById(android.R.id.button1);
        c0749q4.f10670h = button;
        ViewOnClickListenerC0004a3 viewOnClickListenerC0004a3 = c0749q4.f10687y;
        button.setOnClickListener(viewOnClickListenerC0004a3);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        Button button2 = c0749q4.f10670h;
        if (zIsEmpty) {
            button2.setVisibility(8);
            charSequence2 = charSequence;
            i = 0;
        } else {
            charSequence2 = charSequence;
            button2.setText(charSequence2);
            c0749q4.f10670h.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupM6638b3.findViewById(android.R.id.button2);
        c0749q4.f10671i = button3;
        button3.setOnClickListener(viewOnClickListenerC0004a3);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        Button button4 = c0749q4.f10671i;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(charSequence2);
            c0749q4.f10671i.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupM6638b3.findViewById(android.R.id.button3);
        c0749q4.f10672j = button5;
        button5.setOnClickListener(viewOnClickListenerC0004a3);
        boolean zIsEmpty3 = TextUtils.isEmpty(charSequence2);
        Button button6 = c0749q4.f10672j;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(charSequence2);
            c0749q4.f10672j.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = c0749q4.f10670h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = c0749q4.f10671i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = c0749q4.f10672j;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupM6638b3.setVisibility(8);
        }
        if (c0749q4.f10678p != null) {
            viewGroupM6638b.addView(c0749q4.f10678p, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c0749q4.f10675m = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c0749q4.f10666d) || !c0749q4.f10685w) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c0749q4.f10675m.setVisibility(8);
                viewGroupM6638b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c0749q4.f10676n = textView2;
                textView2.setText(c0749q4.f10666d);
                Drawable drawable = c0749q4.f10674l;
                if (drawable != null) {
                    c0749q4.f10675m.setImageDrawable(drawable);
                } else {
                    c0749q4.f10676n.setPadding(c0749q4.f10675m.getPaddingLeft(), c0749q4.f10675m.getPaddingTop(), c0749q4.f10675m.getPaddingRight(), c0749q4.f10675m.getPaddingBottom());
                    c0749q4.f10675m.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupM6638b == null || viewGroupM6638b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupM6638b3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupM6638b2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = c0749q4.f10673k;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            ?? FindViewById = c0749q4.f10667e != null ? viewGroupM6638b.findViewById(R.id.titleDividerNoCustom) : charSequence2;
            if (FindViewById != 0) {
                FindViewById.setVisibility(0);
            }
        } else {
            View viewFindViewById9 = viewGroupM6638b2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0749q4.f10667e;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f419a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f420b);
        }
        if (!z2) {
            View view2 = c0749q4.f10667e;
            if (view2 == null) {
                view2 = c0749q4.f10673k;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View viewFindViewById10 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = fz2.f4305a;
                view2.setScrollIndicators(i2 | i3, 3);
                if (viewFindViewById10 != null) {
                    viewGroupM6638b2.removeView(viewFindViewById10);
                }
                if (viewFindViewById11 != null) {
                    viewGroupM6638b2.removeView(viewFindViewById11);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0749q4.f10667e;
        if (alertController$RecycleListView2 == null || (listAdapter = c0749q4.f10679q) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = c0749q4.f10680r;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11357m.f10673k;
        if (nestedScrollView == null || !nestedScrollView.m396i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11357m.f10673k;
        if (nestedScrollView == null || !nestedScrollView.m396i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // p000.AbstractDialogC0827s7, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0749q4 c0749q4 = this.f11357m;
        c0749q4.f10666d = charSequence;
        TextView textView = c0749q4.f10676n;
        if (textView != null) {
            textView.setText(charSequence);
        }
        c0749q4.f10665c.setTitle(charSequence);
    }
}
