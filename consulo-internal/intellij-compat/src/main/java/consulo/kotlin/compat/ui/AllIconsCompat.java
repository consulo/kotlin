package consulo.kotlin.compat.ui;

import consulo.ui.image.Image;

/** IntelliJ {@code AllIcons} icons that Consulo's icon library lacks (their SVGs are IntelliJ's, in this jar). */
public final class AllIconsCompat {
    private static volatile Image ourBraces;

    private AllIconsCompat() {
    }

    /** IntelliJ {@code AllIcons.Actions.RealIntentionBulb} */
    public static Image actionsRealIntentionBulb() {
        return consulo.platform.base.icon.PlatformIconGroup.actionsIntentionbulb();
    }

    /** IntelliJ {@code AllIcons.Modifiers.Braces} */
    public static Image modifiersBraces() {
        Image braces = ourBraces;
        if (braces == null) {
            ourBraces = braces = IconManager.getInstance().getIcon("consulo/kotlin/compat/icons/braces.svg", AllIconsCompat.class);
        }
        return braces;
    }
}
