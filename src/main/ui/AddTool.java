package ui;
import javax.swing.*;
import java.awt.*;

public class AddTool extends Tool{

    public AddTool(BistroAppUI appUI, JComponent parent) {
        super(appUI, parent);
        
    }

    // MODIFIES: this
    // EFFECTS:  constructs a move button which is then added to the JComponent (parent)
    //           which is passed in as a parameter
	@Override
	protected void createButton(JComponent parent) {
		button = new JButton("Adding the dishes");
		addToParent(parent);
	}

    @Override
    protected void addListener() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addListener'");
    }

}
