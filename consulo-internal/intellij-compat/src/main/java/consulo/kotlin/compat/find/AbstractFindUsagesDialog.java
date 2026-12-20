package consulo.kotlin.compat.find;

import consulo.find.FindUsagesOptions;
import consulo.project.Project;
import consulo.ui.ex.awt.StateRestoringCheckBox;

import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * IntelliJ's Swing find usages dialog, as far as upstream Kotlin's dialogs build on it. Consulo dropped its AWT find
 * dialogs: it asks handlers for a dialog descriptor and never for these dialogs, so this layer only keeps the upstream
 * dialogs compiling; Kotlin elements get Consulo's standard find usages dialog.
 */
public abstract class AbstractFindUsagesDialog {
    protected final Project myProject;
    protected final FindUsagesOptions myFindUsagesOptions;
    protected StateRestoringCheckBox myCbToSearchForTextOccurrences;
    protected JComponent myCbToSkipResultsWhenOneUsage;

    protected AbstractFindUsagesDialog(Project project, FindUsagesOptions findUsagesOptions) {
        myProject = project;
        myFindUsagesOptions = findUsagesOptions;
    }

    public final Project getProject() {
        return myProject;
    }

    protected void init() {
    }

    protected abstract JPanel createFindWhatPanel();

    protected void addUsagesOptions(JPanel optionsPanel) {
    }

    protected void update() {
    }

    private boolean myOKActionEnabled = true;

    protected void setOKActionEnabled(boolean enabled) {
        myOKActionEnabled = enabled;
    }

    protected boolean isOKActionEnabled() {
        return myOKActionEnabled;
    }

    protected boolean shouldDoOkAction() {
        return true;
    }

    protected void doOKAction() {
    }

    public JComponent getPreferredFocusedControl() {
        return null;
    }

    public void calcFindUsagesOptions(FindUsagesOptions options) {
    }

    protected StateRestoringCheckBox addCheckboxToPanel(String text, boolean toSelect, JPanel panel, boolean toUpdate) {
        StateRestoringCheckBox checkBox = createCheckbox(text, toSelect, toUpdate);
        panel.add(checkBox);
        return checkBox;
    }

    protected StateRestoringCheckBox createCheckbox(String text, boolean toSelect, boolean toUpdate) {
        StateRestoringCheckBox checkBox = new StateRestoringCheckBox(text, toSelect);
        if (toUpdate) {
            checkBox.addItemListener(e -> update());
        }
        return checkBox;
    }

    protected static boolean isToChange(StateRestoringCheckBox cb) {
        return cb != null && cb.getParent() != null;
    }

    protected static boolean isSelected(StateRestoringCheckBox cb) {
        return cb != null && cb.getParent() != null && cb.isSelected();
    }
}
