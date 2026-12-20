package consulo.kotlin.compat.find;

import consulo.find.FindUsagesHandler;
import consulo.find.FindUsagesOptions;
import consulo.language.psi.PsiElement;
import consulo.project.Project;
import consulo.ui.ex.awt.SimpleColoredComponent;

import javax.swing.JPanel;

/** IntelliJ's {@code CommonFindUsagesDialog} (see {@link AbstractFindUsagesDialog}). */
public class CommonFindUsagesDialog extends AbstractFindUsagesDialog {
    protected final PsiElement myPsiElement;
    protected final FindUsagesHandler myUsagesHandler;

    public CommonFindUsagesDialog(PsiElement element,
                                  Project project,
                                  FindUsagesOptions findUsagesOptions,
                                  boolean toShowInNewTab,
                                  boolean mustOpenInNewTab,
                                  boolean isSingleFile,
                                  FindUsagesHandler handler) {
        super(project, findUsagesOptions);
        myPsiElement = element;
        myUsagesHandler = handler;
        init();
    }

    @Override
    protected JPanel createFindWhatPanel() {
        return null;
    }

    public void configureLabelComponent(SimpleColoredComponent coloredComponent) {
    }
}
